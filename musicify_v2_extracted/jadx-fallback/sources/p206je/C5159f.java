package p206je;

/* JADX INFO: renamed from: je.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C5159f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f61154a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p206je.C5159f f61155b = null;

    static {
            java.util.concurrent.atomic.AtomicBoolean r0 = p206je.i.f61157a
            r0 = 12451000(0xbdfcb8, float:1.7447567E-38)
            p206je.C5159f.f61154a = r0
            je.f r0 = new je.f
            r0.<init>()
            p206je.C5159f.f61155b = r0
            return
    }

    public C5159f() {
            r0 = this;
            r0.<init>()
            return
    }

    public android.content.Intent a(int r3, android.content.Context r4, java.lang.String r5) {
            r2 = this;
            r2 = 1
            java.lang.String r0 = "com.google.android.gms"
            if (r3 == r2) goto L1e
            r2 = 2
            if (r3 == r2) goto L1e
            r2 = 3
            r4 = 0
            if (r3 == r2) goto Ld
            return r4
        Ld:
            java.lang.String r2 = "package"
            android.net.Uri r2 = android.net.Uri.fromParts(r2, r0, r4)
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r4 = "android.settings.APPLICATION_DETAILS_SETTINGS"
            r3.<init>(r4)
            r3.setData(r2)
            return r3
        L1e:
            if (r4 == 0) goto L34
            boolean r2 = p384se.b.a(r4)
            if (r2 != 0) goto L27
            goto L34
        L27:
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION"
            r2.<init>(r3)
            java.lang.String r3 = "com.google.android.wearable.app"
            r2.setPackage(r3)
            return r2
        L34:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "gcore_"
            r2.<init>(r3)
            int r3 = p206je.C5159f.f61154a
            r2.append(r3)
            java.lang.String r3 = "-"
            r2.append(r3)
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            if (r1 != 0) goto L4e
            r2.append(r5)
        L4e:
            r2.append(r3)
            if (r4 == 0) goto L5a
            java.lang.String r5 = r4.getPackageName()
            r2.append(r5)
        L5a:
            r2.append(r3)
            if (r4 == 0) goto L71
            ue.b r3 = p423ue.c.a(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L71
            java.lang.String r4 = r4.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L71
            r5 = 0
            android.content.pm.PackageInfo r3 = r3.b(r5, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L71
            int r3 = r3.versionCode     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L71
            r2.append(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L71
        L71:
            java.lang.String r2 = r2.toString()
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r4 = "android.intent.action.VIEW"
            r3.<init>(r4)
            java.lang.String r4 = "market://details"
            android.net.Uri r4 = android.net.Uri.parse(r4)
            android.net.Uri$Builder r4 = r4.buildUpon()
            java.lang.String r5 = "id"
            android.net.Uri$Builder r4 = r4.appendQueryParameter(r5, r0)
            boolean r5 = android.text.TextUtils.isEmpty(r2)
            if (r5 != 0) goto L97
            java.lang.String r5 = "pcampaignid"
            r4.appendQueryParameter(r5, r2)
        L97:
            android.net.Uri r2 = r4.build()
            r3.setData(r2)
            java.lang.String r2 = "com.android.vending"
            r3.setPackage(r2)
            r2 = 524288(0x80000, float:7.34684E-40)
            r3.addFlags(r2)
            return r3
    }

    public int b(android.content.Context r9, int r10) {
            r8 = this;
            java.util.concurrent.atomic.AtomicBoolean r8 = p206je.i.f61157a
            android.content.res.Resources r8 = r9.getResources()     // Catch: java.lang.Throwable -> Lc
            r0 = 2132018015(0x7f14035f, float:1.9674325E38)
            r8.getString(r0)     // Catch: java.lang.Throwable -> Lc
        Lc:
            java.lang.String r8 = r9.getPackageName()
            java.lang.String r0 = "com.google.android.gms"
            boolean r8 = r0.equals(r8)
            r0 = 1
            if (r8 != 0) goto L9f
            java.util.concurrent.atomic.AtomicBoolean r8 = p206je.i.f61160d
            boolean r8 = r8.get()
            if (r8 == 0) goto L23
            goto L9f
        L23:
            java.lang.Object r8 = p283ne.M.f65915a
            monitor-enter(r8)
            boolean r1 = p283ne.M.f65916b     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L2e
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L2c
            goto L52
        L2c:
            r9 = move-exception
            goto L9d
        L2e:
            p283ne.M.f65916b = r0     // Catch: java.lang.Throwable -> L2c
            java.lang.String r1 = r9.getPackageName()     // Catch: java.lang.Throwable -> L2c
            ue.b r2 = p423ue.c.a(r9)     // Catch: java.lang.Throwable -> L2c
            r3 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r1 = r2.a(r3, r1)     // Catch: java.lang.Throwable -> L2c android.content.pm.PackageManager.NameNotFoundException -> L51
            android.os.Bundle r1 = r1.metaData     // Catch: java.lang.Throwable -> L2c android.content.pm.PackageManager.NameNotFoundException -> L51
            if (r1 != 0) goto L44
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L2c
            goto L52
        L44:
            java.lang.String r2 = "com.google.app.id"
            r1.getString(r2)     // Catch: java.lang.Throwable -> L2c android.content.pm.PackageManager.NameNotFoundException -> L51
            java.lang.String r2 = "com.google.android.gms.version"
            int r1 = r1.getInt(r2)     // Catch: java.lang.Throwable -> L2c android.content.pm.PackageManager.NameNotFoundException -> L51
            p283ne.M.f65917c = r1     // Catch: java.lang.Throwable -> L2c android.content.pm.PackageManager.NameNotFoundException -> L51
        L51:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L2c
        L52:
            int r8 = p283ne.M.f65917c
            if (r8 == 0) goto L97
            r1 = 12451000(0xbdfcb8, float:1.7447567E-38)
            if (r8 != r1) goto L5c
            goto L9f
        L5c:
            com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException r9 = new com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException
            int r10 = p206je.C5159f.f61154a
            java.lang.String r0 = java.lang.String.valueOf(r10)
            int r0 = r0.length()
            java.lang.String r1 = java.lang.String.valueOf(r8)
            int r1 = r1.length()
            int r0 = r0 + 104
            int r0 = r0 + r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 194
            r1.<init>(r0)
            java.lang.String r0 = "The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r10 = " but found "
            r1.append(r10)
            r1.append(r8)
            java.lang.String r8 = ".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />"
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r9.<init>(r8)
            throw r9
        L97:
            com.google.android.gms.common.GooglePlayServicesMissingManifestValueException r8 = new com.google.android.gms.common.GooglePlayServicesMissingManifestValueException
            r8.<init>()
            throw r8
        L9d:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L2c
            throw r9
        L9f:
            boolean r8 = p384se.b.a(r9)
            r1 = 0
            if (r8 != 0) goto Lc4
            java.lang.Boolean r8 = p384se.b.f75678c
            if (r8 != 0) goto Lba
            android.content.pm.PackageManager r8 = r9.getPackageManager()
            java.lang.String r2 = "android.hardware.type.embedded"
            boolean r8 = r8.hasSystemFeature(r2)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            p384se.b.f75678c = r8
        Lba:
            java.lang.Boolean r8 = p384se.b.f75678c
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto Lc4
            r8 = r0
            goto Lc5
        Lc4:
            r8 = r1
        Lc5:
            if (r10 < 0) goto Lc9
            r2 = r0
            goto Lca
        Lc9:
            r2 = r1
        Lca:
            p283ne.C5538m.b(r2)
            java.lang.String r2 = r9.getPackageName()
            android.content.pm.PackageManager r3 = r9.getPackageManager()
            r4 = 9
            if (r8 == 0) goto Lee
            java.lang.String r5 = "com.android.vending"
            r6 = 134225984(0x8002040, float:3.855651E-34)
            android.content.pm.PackageInfo r5 = r3.getPackageInfo(r5, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Le3
            goto Lef
        Le3:
            java.lang.String r8 = java.lang.String.valueOf(r2)
            java.lang.String r10 = " requires the Google Play Store, but it is missing."
            r8.concat(r10)
            goto L19b
        Lee:
            r5 = 0
        Lef:
            java.lang.String r6 = "com.google.android.gms"
            r7 = 134217792(0x8000040, float:3.8518893E-34)
            android.content.pm.PackageInfo r6 = r3.getPackageInfo(r6, r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L191
            p206je.j.a(r9)
            boolean r7 = p206je.j.c(r6, r0)
            if (r7 != 0) goto L10c
            java.lang.String r8 = java.lang.String.valueOf(r2)
            java.lang.String r10 = " requires Google Play services, but their signature is invalid."
            r8.concat(r10)
            goto L19b
        L10c:
            if (r8 == 0) goto L122
            p283ne.C5538m.h(r5)
            boolean r7 = p206je.j.c(r5, r0)
            if (r7 != 0) goto L122
            java.lang.String r8 = java.lang.String.valueOf(r2)
            java.lang.String r10 = " requires Google Play Store, but its signature is invalid."
            r8.concat(r10)
            goto L19b
        L122:
            if (r8 == 0) goto L13e
            if (r5 == 0) goto L13e
            android.content.pm.Signature[] r8 = r5.signatures
            r8 = r8[r1]
            android.content.pm.Signature[] r5 = r6.signatures
            r5 = r5[r1]
            boolean r8 = r8.equals(r5)
            if (r8 != 0) goto L13e
            java.lang.String r8 = java.lang.String.valueOf(r2)
            java.lang.String r10 = " requires Google Play Store, but its signature doesn't match that of Google Play services."
            r8.concat(r10)
            goto L19b
        L13e:
            int r8 = r6.versionCode
            r4 = -1
            if (r8 != r4) goto L145
            r5 = r4
            goto L147
        L145:
            int r5 = r8 / 1000
        L147:
            if (r10 != r4) goto L14a
            goto L14c
        L14a:
            int r4 = r10 / 1000
        L14c:
            if (r5 >= r4) goto L173
            java.lang.String r2 = java.lang.String.valueOf(r2)
            int r2 = r2.length()
            java.lang.String r10 = java.lang.String.valueOf(r10)
            int r2 = r2 + 49
            int r10 = r10.length()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            int r2 = r2 + r10
            int r2 = r2 + 11
            int r8 = r8.length()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            int r2 = r2 + r8
            r10.<init>(r2)
            r4 = 2
            goto L19b
        L173:
            android.content.pm.ApplicationInfo r8 = r6.applicationInfo
            if (r8 != 0) goto L189
            java.lang.String r8 = "com.google.android.gms"
            android.content.pm.ApplicationInfo r8 = r3.getApplicationInfo(r8, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L17e
            goto L189
        L17e:
            java.lang.String r8 = java.lang.String.valueOf(r2)
            java.lang.String r10 = " requires Google Play services, but they're missing when getting application info."
            r8.concat(r10)
        L187:
            r4 = r0
            goto L19b
        L189:
            boolean r8 = r8.enabled
            if (r8 != 0) goto L18f
            r4 = 3
            goto L19b
        L18f:
            r4 = r1
            goto L19b
        L191:
            java.lang.String r8 = java.lang.String.valueOf(r2)
            java.lang.String r10 = " requires Google Play services, but they are missing."
            r8.concat(r10)
            goto L187
        L19b:
            r8 = 18
            if (r4 != r8) goto L1a0
            goto L1a8
        L1a0:
            if (r4 != r0) goto L1a7
            boolean r0 = p206je.i.b(r9)
            goto L1a8
        L1a7:
            r0 = r1
        L1a8:
            if (r0 == 0) goto L1ab
            return r8
        L1ab:
            return r4
    }
}
