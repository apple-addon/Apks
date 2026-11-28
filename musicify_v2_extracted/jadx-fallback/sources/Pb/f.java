package Pb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public f() {
            r0 = this;
            r0.<init>()
            return
    }

    public static boolean a() {
            java.lang.String r0 = android.os.Build.PRODUCT
            java.lang.String r1 = android.os.Build.FINGERPRINT
            java.lang.String r1 = android.os.Build.BRAND
            java.lang.String r1 = android.os.Build.DEVICE
            java.lang.String r1 = android.os.Build.MODEL
            java.lang.String r1 = "PRODUCT"
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r1 = "emulator"
            r2 = 0
            boolean r1 = Gj.A.F(r0, r1, r2)
            if (r1 != 0) goto L35
            java.lang.String r1 = "sdk_gcar"
            boolean r1 = Gj.A.F(r0, r1, r2)
            if (r1 != 0) goto L35
            java.lang.String r1 = "sdk_gphone64"
            boolean r0 = Gj.A.F(r0, r1, r2)
            if (r0 == 0) goto L34
            goto L35
        L34:
            return r2
        L35:
            r0 = 1
            return r0
    }
}
