package com.pocketpcb.app;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import org.apache.cordova.*;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends CordovaActivity {
    private final List<File> cachedProjectFiles = new ArrayList<>();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.getBoolean("cdvStartInBackground", false)) {
            moveTaskToBack(true);
        }
        requestRootStoragePermission();
        loadUrl(launchUrl);
        WebView wv = (WebView) appView.getEngine().getView();
        wv.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void saveFile(String base64Data, String projectFolder, String filename, String mimeType) {
                if (!hasRootStoragePermission()) {
                    runOnUiThread(() -> {
                        Toast.makeText(MainActivity.this, "Please enable All Files Access for PocketPCB", Toast.LENGTH_LONG).show();
                        requestRootStoragePermission();
                    });
                    return;
                }
                try {
                    String pureBase64 = base64Data.contains(",") ? base64Data.split(",")[1] : base64Data;
                    byte[] bytes = Base64.decode(pureBase64, Base64.DEFAULT);

                    File rootDir = new File(Environment.getExternalStorageDirectory(), "PocketPCB/" + projectFolder);
                    if (!rootDir.exists() && !rootDir.mkdirs()) {
                        throw new Exception("Could not create folder: " + rootDir.getAbsolutePath());
                    }
                    File outFile = new File(rootDir, filename);
                    try (FileOutputStream fos = new FileOutputStream(outFile)) {
                        fos.write(bytes);
                    }
                    runOnUiThread(() -> Toast.makeText(MainActivity.this, "Saved: Internal Storage/PocketPCB/" + projectFolder + "/" + filename, Toast.LENGTH_LONG).show());
                } catch (Exception e) {
                    runOnUiThread(() -> Toast.makeText(MainActivity.this, "Save error: " + e.getMessage(), Toast.LENGTH_LONG).show());
                }
            }

            @JavascriptInterface
            public String listDiskProjects() {
                JSONArray list = new JSONArray();
                cachedProjectFiles.clear();
                try {
                    File baseDir = new File(Environment.getExternalStorageDirectory(), "PocketPCB");
                    if (baseDir.exists() && baseDir.isDirectory()) {
                        File[] folders = baseDir.listFiles();
                        if (folders != null) {
                            for (File sub : folders) {
                                if (sub.isDirectory()) {
                                    File[] files = sub.listFiles((d, name) -> name.toLowerCase().endsWith(".json"));
                                    if (files != null) {
                                        for (File jf : files) {
                                            int idx = cachedProjectFiles.size();
                                            cachedProjectFiles.add(jf);
                                            JSONObject obj = new JSONObject();
                                            obj.put("idx", idx);
                                            obj.put("folder", sub.getName());
                                            obj.put("file", jf.getName());
                                            list.put(obj);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception ignored) {}
                return list.toString();
            }

            @JavascriptInterface
            public String readDiskProjectByIndex(int idx) {
                try {
                    if (idx < 0 || idx >= cachedProjectFiles.size()) return "";
                    File f = cachedProjectFiles.get(idx);
                    StringBuilder sb = new StringBuilder();
                    try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8))) {
                        String line;
                        while ((line = br.readLine()) != null) sb.append(line).append('\n');
                    }
                    return sb.toString();
                } catch (Exception e) {
                    return "";
                }
            }
        }, "AndroidSaver");
    }

    private boolean hasRootStoragePermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            return Environment.isExternalStorageManager();
        }
        return ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED;
    }

    private void requestRootStoragePermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            if (!Environment.isExternalStorageManager()) {
                try {
                    Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
                    intent.setData(Uri.parse("package:" + getPackageName()));
                    startActivity(intent);
                } catch (Exception e) {
                    startActivity(new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION));
                }
            }
        } else if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE}, 101);
        }
    }
}
