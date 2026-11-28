package androidx.car.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class AppInfo {
    public static final java.lang.String MIN_API_LEVEL_METADATA_KEY = "androidx.car.app.minCarApiLevel";
    private final int mLatestCarAppApiLevel;
    private final java.lang.String mLibraryVersion;
    private final int mMinCarAppApiLevel;

    private AppInfo() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mMinCarAppApiLevel = r0
            r1 = 0
            r2.mLibraryVersion = r1
            r2.mLatestCarAppApiLevel = r0
            return
    }

    public AppInfo(int r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.mMinCarAppApiLevel = r1
            r0.mLibraryVersion = r3
            r0.mLatestCarAppApiLevel = r2
            return
    }

    public static androidx.car.app.AppInfo create(android.content.Context r4) {
            int r0 = retrieveMinCarAppApiLevel(r4)
            r1 = 1
            if (r0 < r1) goto L22
            int r1 = C.a.a()
            if (r0 > r1) goto L22
            androidx.car.app.AppInfo r1 = new androidx.car.app.AppInfo
            int r2 = C.a.a()
            android.content.res.Resources r4 = r4.getResources()
            r3 = 2132017822(0x7f14029e, float:1.9673933E38)
            java.lang.String r4 = r4.getString(r3)
            r1.<init>(r0, r2, r4)
            return r1
        L22:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Min API level (androidx.car.app.minCarApiLevel="
            java.lang.String r2 = ") is out of range (1-"
            java.lang.StringBuilder r0 = J3.C1334e.c(r0, r1, r2)
            int r1 = C.a.a()
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
    }

    public static int retrieveMinCarAppApiLevel(android.content.Context r2) {
            android.content.pm.PackageManager r0 = r2.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L24
            java.lang.String r2 = r2.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L24
            r1 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r2 = r0.getApplicationInfo(r2, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L24
            android.os.Bundle r2 = r2.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L24
            r0 = 0
            if (r2 == 0) goto L19
            java.lang.String r1 = "androidx.car.app.minCarApiLevel"
            int r0 = r2.getInt(r1, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L24
        L19:
            if (r0 == 0) goto L1c
            return r0
        L1c:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L24
            java.lang.String r0 = "Min API level not declared in manifest (androidx.car.app.minCarApiLevel)"
            r2.<init>(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L24
            throw r2     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L24
        L24:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unable to read min API level from manifest"
            r2.<init>(r0)
            throw r2
    }

    public int getLatestCarAppApiLevel() {
            r0 = this;
            int r0 = r0.mLatestCarAppApiLevel
            return r0
    }

    public java.lang.String getLibraryDisplayVersion() {
            r0 = this;
            java.lang.String r0 = r0.mLibraryVersion
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int getMinCarAppApiLevel() {
            r0 = this;
            int r0 = r0.mMinCarAppApiLevel
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Library version: ["
            r0.<init>(r1)
            java.lang.String r1 = r2.getLibraryDisplayVersion()
            r0.append(r1)
            java.lang.String r1 = "] Min Car Api Level: ["
            r0.append(r1)
            int r1 = r2.getMinCarAppApiLevel()
            r0.append(r1)
            java.lang.String r1 = "] Latest Car App Api Level: ["
            r0.append(r1)
            int r2 = r2.getLatestCarAppApiLevel()
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
