# Amethyst engine attribution

Orbit's Android Java Edition engine build is based on the upstream Amethyst-Android project.

- Upstream: https://github.com/AngelAuraMC/Amethyst-Android
- Pinned upstream commit: 9423d6054115767b56de7ed0b83ed18fc1eba3c2
- Upstream license: GNU Lesser General Public License, version 3 (LGPL-3.0)
- Upstream copyright and contributor notices remain with the upstream project.

The engine build workflow applies a small branding/application-ID patch at build time. It does not change the upstream source repository. The full upstream source, its submodules, dependency licenses, and notices must be preserved and made available as required by their respective licenses when distributing builds.

Other components bundled by Amethyst have their own licenses; see the upstream repository's README and component notices.


# Fold Craft Launcher (FCL) candidate engine attribution

The ARM64 candidate build is based on Fold Craft Launcher.

- Upstream: https://github.com/FCL-Team/FoldCraftLauncher
- Pinned upstream commit: 5b503c050b011566ab5d5f9357300365dfcd3874
- Upstream license: GNU General Public License, version 3 (GPL-3.0)
- The full upstream GPL-3.0 license text is included in `LICENSE-FCL-GPL-3.0.txt`.
- FCL credits and incorporates the HMCL launcher core and the Amethyst-Android backend, plus additional components with their own licenses. Preserve the upstream notices and consult the upstream source tree for the complete component inventory.

Orbit's build applies an unofficial-modification notice, application ID and app-name changes. It excludes FCL-Team's proprietary EULA and Privacy Policy documents rather than copying or redistributing them. The upstream copyright notices and GPL licensing remain applicable. The exact source revision and build-time modifications are documented in `.github/workflows/android.yml`.
