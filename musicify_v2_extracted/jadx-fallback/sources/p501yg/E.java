package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends yg.G.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f85284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f85286c;

    public E(boolean r3) {
            r2 = this;
            java.lang.String r0 = android.os.Build.VERSION.RELEASE
            java.lang.String r1 = android.os.Build.VERSION.CODENAME
            r2.<init>()
            if (r0 == 0) goto L1a
            r2.f85284a = r0
            if (r1 == 0) goto L12
            r2.f85285b = r1
            r2.f85286c = r3
            return
        L12:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "Null osCodeName"
            r2.<init>(r3)
            throw r2
        L1a:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "Null osRelease"
            r2.<init>(r3)
            throw r2
    }

    @Override // yg.G.c
    public final boolean a() {
            r0 = this;
            boolean r0 = r0.f85286c
            return r0
    }

    @Override // yg.G.c
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f85285b
            return r0
    }

    @Override // yg.G.c
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = r0.f85284a
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L29
        L3:
            boolean r0 = r3 instanceof yg.G.c
            if (r0 == 0) goto L2b
            yg.G$c r3 = (yg.G.c) r3
            java.lang.String r0 = r3.c()
            java.lang.String r1 = r2.f85284a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2b
            java.lang.String r0 = r2.f85285b
            java.lang.String r1 = r3.b()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2b
            boolean r2 = r2.f85286c
            boolean r3 = r3.a()
            if (r2 != r3) goto L2b
        L29:
            r2 = 1
            return r2
        L2b:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f85284a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r3.f85285b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            boolean r3 = r3.f85286c
            if (r3 == 0) goto L1a
            r3 = 1231(0x4cf, float:1.725E-42)
            goto L1c
        L1a:
            r3 = 1237(0x4d5, float:1.733E-42)
        L1c:
            r3 = r3 ^ r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OsData{osRelease="
            r0.<init>(r1)
            java.lang.String r1 = r2.f85284a
            r0.append(r1)
            java.lang.String r1 = ", osCodeName="
            r0.append(r1)
            java.lang.String r1 = r2.f85285b
            r0.append(r1)
            java.lang.String r1 = ", isRooted="
            r0.append(r1)
            boolean r2 = r2.f85286c
            java.lang.String r1 = "}"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
