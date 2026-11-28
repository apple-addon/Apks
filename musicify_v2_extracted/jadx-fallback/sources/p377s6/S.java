package p377s6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {
    public static android.os.Bundle a(com.google.android.gms.internal.play_billing.E0 r2, com.google.android.gms.internal.play_billing.C4751c2 r3) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            byte[] r2 = r2.b()
            java.lang.String r1 = "REQUEST_METADATA"
            r0.putByteArray(r1, r2)
            byte[] r2 = r3.b()
            java.lang.String r3 = "REQUEST_PARAMS"
            r0.putByteArray(r3, r2)
            return r0
    }

    public static com.google.android.gms.internal.play_billing.E0 b(android.content.Context r3, java.lang.String r4) {
            com.google.android.gms.internal.play_billing.D0 r0 = com.google.android.gms.internal.play_billing.E0.t()
            r0.e()
            com.google.android.gms.internal.play_billing.p1 r1 = r0.f54127b
            com.google.android.gms.internal.play_billing.E0 r1 = (com.google.android.gms.internal.play_billing.E0) r1
            com.google.android.gms.internal.play_billing.E0.x(r1)
            r0.e()
            com.google.android.gms.internal.play_billing.p1 r1 = r0.f54127b
            com.google.android.gms.internal.play_billing.E0 r1 = (com.google.android.gms.internal.play_billing.E0) r1
            com.google.android.gms.internal.play_billing.E0.y(r1)
            java.lang.String r1 = r3.getPackageName()
            r0.e()
            com.google.android.gms.internal.play_billing.p1 r2 = r0.f54127b
            com.google.android.gms.internal.play_billing.E0 r2 = (com.google.android.gms.internal.play_billing.E0) r2
            com.google.android.gms.internal.play_billing.E0.v(r2, r1)
            r0.e()
            com.google.android.gms.internal.play_billing.p1 r1 = r0.f54127b
            com.google.android.gms.internal.play_billing.E0 r1 = (com.google.android.gms.internal.play_billing.E0) r1
            com.google.android.gms.internal.play_billing.E0.w(r1, r4)
            android.content.pm.PackageManager r4 = r3.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44
            java.lang.String r3 = r3.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44
            r1 = 0
            android.content.pm.PackageInfo r3 = r4.getPackageInfo(r3, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44
            int r3 = r3.versionCode     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44
            goto L4d
        L44:
            int r3 = com.google.android.gms.internal.play_billing.C.f53942a
            r3 = 5
            java.lang.String r4 = "DelegationApiParamsBuilder"
            android.util.Log.isLoggable(r4, r3)
            r3 = 0
        L4d:
            if (r3 == 0) goto L59
            r0.e()
            com.google.android.gms.internal.play_billing.p1 r4 = r0.f54127b
            com.google.android.gms.internal.play_billing.E0 r4 = (com.google.android.gms.internal.play_billing.E0) r4
            com.google.android.gms.internal.play_billing.E0.u(r4, r3)
        L59:
            com.google.android.gms.internal.play_billing.p1 r3 = r0.b()
            com.google.android.gms.internal.play_billing.E0 r3 = (com.google.android.gms.internal.play_billing.E0) r3
            return r3
    }
}
