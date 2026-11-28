package Zg;

/* JADX INFO: renamed from: Zg.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2809a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f28476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f28477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f28478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Zg.q f28479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList f28480e;

    public C2809a(java.lang.String r3, java.lang.String r4, java.lang.String r5, Zg.q r6, java.util.ArrayList r7) {
            r2 = this;
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r1 = "versionName"
            kotlin.jvm.internal.l.g(r4, r1)
            java.lang.String r1 = "appBuildVersion"
            kotlin.jvm.internal.l.g(r5, r1)
            java.lang.String r1 = "deviceManufacturer"
            kotlin.jvm.internal.l.g(r0, r1)
            r2.<init>()
            r2.f28476a = r3
            r2.f28477b = r4
            r2.f28478c = r5
            r2.f28479d = r6
            r2.f28480e = r7
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L4b
        L3:
            boolean r0 = r3 instanceof Zg.C2809a
            if (r0 != 0) goto L8
            goto L49
        L8:
            Zg.a r3 = (Zg.C2809a) r3
            java.lang.String r0 = r3.f28476a
            java.lang.String r1 = r2.f28476a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            goto L49
        L15:
            java.lang.String r0 = r2.f28477b
            java.lang.String r1 = r3.f28477b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L49
        L20:
            java.lang.String r0 = r2.f28478c
            java.lang.String r1 = r3.f28478c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2b
            goto L49
        L2b:
            java.lang.String r0 = android.os.Build.MANUFACTURER
            boolean r0 = kotlin.jvm.internal.l.c(r0, r0)
            if (r0 != 0) goto L34
            goto L49
        L34:
            Zg.q r0 = r2.f28479d
            Zg.q r1 = r3.f28479d
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3f
            goto L49
        L3f:
            java.util.ArrayList r2 = r2.f28480e
            java.util.ArrayList r3 = r3.f28480e
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L4b
        L49:
            r2 = 0
            return r2
        L4b:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f28476a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f28477b
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.f28478c
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = android.os.Build.MANUFACTURER
            int r0 = J3.C.a(r0, r1, r2)
            Zg.q r2 = r3.f28479d
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            java.util.ArrayList r3 = r3.f28480e
            int r3 = r3.hashCode()
            int r3 = r3 + r2
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AndroidApplicationInfo(packageName="
            r0.<init>(r1)
            java.lang.String r1 = r2.f28476a
            r0.append(r1)
            java.lang.String r1 = ", versionName="
            r0.append(r1)
            java.lang.String r1 = r2.f28477b
            r0.append(r1)
            java.lang.String r1 = ", appBuildVersion="
            r0.append(r1)
            java.lang.String r1 = r2.f28478c
            r0.append(r1)
            java.lang.String r1 = ", deviceManufacturer="
            r0.append(r1)
            java.lang.String r1 = android.os.Build.MANUFACTURER
            r0.append(r1)
            java.lang.String r1 = ", currentProcessDetails="
            r0.append(r1)
            Zg.q r1 = r2.f28479d
            r0.append(r1)
            java.lang.String r1 = ", appProcessDetails="
            r0.append(r1)
            java.util.ArrayList r2 = r2.f28480e
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
