package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Re.R0 f17206a;

    public C0(Re.c4 r1) {
            r0 = this;
            r0.<init>()
            Re.R0 r1 = r1.f17778x
            r0.f17206a = r1
            return
    }

    public final boolean a() {
            r4 = this;
            Re.R0 r4 = r4.f17206a
            r0 = 0
            android.content.Context r1 = r4.f17583a     // Catch: java.lang.Exception -> L18
            ue.b r1 = p423ue.c.a(r1)     // Catch: java.lang.Exception -> L18
            if (r1 != 0) goto L1a
            Re.m0 r1 = r4.f17600j     // Catch: java.lang.Exception -> L18
            Re.R0.h(r1)     // Catch: java.lang.Exception -> L18
            Re.o0 r1 = r1.f17987H     // Catch: java.lang.Exception -> L18
            java.lang.String r2 = "Failed to get PackageManager for Install Referrer Play Store compatibility check"
            r1.b(r2)     // Catch: java.lang.Exception -> L18
            return r0
        L18:
            r1 = move-exception
            goto L2c
        L1a:
            java.lang.String r2 = "com.android.vending"
            r3 = 128(0x80, float:1.8E-43)
            android.content.pm.PackageInfo r1 = r1.b(r3, r2)     // Catch: java.lang.Exception -> L18
            int r4 = r1.versionCode     // Catch: java.lang.Exception -> L18
            r1 = 80837300(0x4d17ab4, float:4.924835E-36)
            if (r4 < r1) goto L2b
            r4 = 1
            return r4
        L2b:
            return r0
        L2c:
            Re.m0 r4 = r4.f17600j
            Re.R0.h(r4)
            java.lang.String r2 = "Failed to retrieve Play Store version for Install Referrer"
            Re.o0 r4 = r4.f17987H
            r4.a(r1, r2)
            return r0
    }
}
