package Zg;

/* JADX INFO: renamed from: Zg.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2810b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f28481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zg.p f28482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Zg.C2809a f28483c;

    public C2810b(java.lang.String r4, Zg.p r5, Zg.C2809a r6) {
            r3 = this;
            java.lang.String r0 = android.os.Build.MODEL
            java.lang.String r1 = android.os.Build.VERSION.RELEASE
            java.lang.String r2 = "appId"
            kotlin.jvm.internal.l.g(r4, r2)
            java.lang.String r2 = "deviceModel"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r0 = "osVersion"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "logEnvironment"
            kotlin.jvm.internal.l.g(r5, r0)
            r3.<init>()
            r3.f28481a = r4
            r3.f28482b = r5
            r3.f28483c = r6
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L3a
        L3:
            boolean r0 = r3 instanceof Zg.C2810b
            if (r0 != 0) goto L8
            goto L38
        L8:
            Zg.b r3 = (Zg.C2810b) r3
            java.lang.String r0 = r3.f28481a
            java.lang.String r1 = r2.f28481a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L38
        L15:
            java.lang.String r0 = android.os.Build.MODEL
            boolean r0 = kotlin.jvm.internal.l.c(r0, r0)
            if (r0 != 0) goto L1e
            goto L38
        L1e:
            java.lang.String r0 = android.os.Build.VERSION.RELEASE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r0)
            if (r0 != 0) goto L27
            goto L38
        L27:
            Zg.p r0 = r2.f28482b
            Zg.p r1 = r3.f28482b
            if (r0 == r1) goto L2e
            goto L38
        L2e:
            Zg.a r2 = r2.f28483c
            Zg.a r3 = r3.f28483c
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L3a
        L38:
            r2 = 0
            return r2
        L3a:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f28481a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = android.os.Build.MODEL
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            r0 = 47594047(0x2d63a3f, float:3.1477906E-37)
            int r2 = r2 + r0
            int r2 = r2 * r1
            java.lang.String r0 = android.os.Build.VERSION.RELEASE
            int r0 = J3.C.a(r2, r1, r0)
            Zg.p r2 = r3.f28482b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            Zg.a r3 = r3.f28483c
            int r3 = r3.hashCode()
            int r3 = r3 + r2
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ApplicationInfo(appId="
            r0.<init>(r1)
            java.lang.String r1 = r2.f28481a
            r0.append(r1)
            java.lang.String r1 = ", deviceModel="
            r0.append(r1)
            java.lang.String r1 = android.os.Build.MODEL
            r0.append(r1)
            java.lang.String r1 = ", sessionSdkVersion=2.0.9, osVersion="
            r0.append(r1)
            java.lang.String r1 = android.os.Build.VERSION.RELEASE
            r0.append(r1)
            java.lang.String r1 = ", logEnvironment="
            r0.append(r1)
            Zg.p r1 = r2.f28482b
            r0.append(r1)
            java.lang.String r1 = ", androidAppInfo="
            r0.append(r1)
            Zg.a r2 = r2.f28483c
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
