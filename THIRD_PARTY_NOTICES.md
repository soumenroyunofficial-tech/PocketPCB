# Third-Party Notices

PocketPCB includes or uses third-party software. PocketPCB's MIT license applies only to original PocketPCB material; it does not replace the licenses of third-party components.

## Direct Node/Cordova dependencies

The versions below are recorded in `package-lock.json`:

| Package | Locked version | Declared license |
|---|---:|---|
| cordova-android | 15.1.0 | Apache-2.0 |
| cordova-plugin-file | 8.1.3 | Apache-2.0 |
| cordova-plugin-x-socialsharing | 6.0.4 | MIT |
| es6-promise-plugin | 4.2.2 | MIT |

## Transitive npm dependency license metadata

The following package names and SPDX-style license identifiers are transcribed from the `license` metadata in the committed npm lockfile. They are an inventory aid, not a substitute for reviewing and retaining each package's complete license and copyright notices when redistributing that package.

| Package | Declared license |
|---|---|
| @netflix/nerror | MIT |
| @nodelib/fs.scandir | MIT |
| @nodelib/fs.stat | MIT |
| @nodelib/fs.walk | MIT |
| @xmldom/xmldom | MIT |
| abbrev | ISC |
| android-versions | MIT |
| ansi | MIT |
| assert-plus | MIT |
| base64-js | MIT |
| big-integer | Unlicense |
| bplist-parser | MIT |
| braces | MIT |
| cordova-common | Apache-2.0 |
| cross-spawn | MIT |
| isexe (cross-spawn nested) | ISC |
| which (cross-spawn nested) | ISC |
| dedent | MIT |
| elementtree | Apache-2.0 |
| endent | MIT |
| dedent (endent nested) | MIT |
| execa | MIT |
| extsprintf | MIT |
| fast-glob | MIT |
| fast-json-parse | MIT |
| fastq | ISC |
| fill-range | MIT |
| get-stream | MIT |
| glob-parent | ISC |
| human-signals | Apache-2.0 |
| is-extglob | MIT |
| is-glob | MIT |
| is-number | MIT |
| is-path-inside | MIT |
| is-stream | MIT |
| isexe | ISC |
| lodash | MIT |
| merge-stream | MIT |
| merge2 | MIT |
| micromatch | MIT |
| mimic-fn | MIT |
| nopt | ISC |
| npm-run-path | MIT |
| objectorarray | ISC |
| onetime | MIT |
| path-key | MIT |
| picomatch | MIT |
| plist | MIT |
| properties-parser | MIT |
| queue-microtask | MIT |
| reusify | MIT |
| run-parallel | MIT |
| sax | ISC |
| semver | ISC |
| shebang-command | MIT |
| shebang-regex | MIT |
| signal-exit | ISC |
| string-argv | MIT |
| strip-final-newline | MIT |
| to-regex-range | MIT |
| untildify | MIT |
| which | ISC |
| xmlbuilder | MIT |

## Android platform dependencies

The checked-in Cordova Android project also references AndroidX and Android Gradle tooling dependencies, including AppCompat, Core SplashScreen, WebKit and Legacy Support. Their own license and notice files are supplied by their respective upstream projects and dependency artifacts. Review the resolved Gradle dependency graph and preserve required notices when redistributing binaries.

## Maintainer checklist for releases

Before publishing a new binary:
1. Review the complete resolved npm and Gradle dependency graphs.
2. Verify each dependency's actual license and any required copyright notices.
3. Include required license texts and notices in redistributed source or binary packages.
4. Update this inventory when dependencies or versions change.

Upstream license references: [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0), [MIT License](https://opensource.org/license/mit), [ISC License](https://opensource.org/license/isc-license-txt), [Unlicense](https://unlicense.org/).
