package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends Gd.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Gd.e f5388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Integer f5389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f5390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList f5391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Gd.x f5392g;

    public k() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public k(long r1, long r3, Gd.e r5, java.lang.Integer r6, java.lang.String r7, java.util.ArrayList r8, Gd.x r9) {
            r0 = this;
            r0.<init>()
            r0.f5386a = r1
            r0.f5387b = r3
            r0.f5388c = r5
            r0.f5389d = r6
            r0.f5390e = r7
            r0.f5391f = r8
            r0.f5392g = r9
            return
    }

    @Override // Gd.u
    public final Gd.o a() {
            r0 = this;
            Gd.e r0 = r0.f5388c
            return r0
    }

    @Override // Gd.u
    public final java.util.List<Gd.t> b() {
            r0 = this;
            java.util.ArrayList r0 = r0.f5391f
            return r0
    }

    @Override // Gd.u
    public final java.lang.Integer c() {
            r0 = this;
            java.lang.Integer r0 = r0.f5389d
            return r0
    }

    @Override // Gd.u
    public final java.lang.String d() {
            r0 = this;
            java.lang.String r0 = r0.f5390e
            return r0
    }

    @Override // Gd.u
    public final Gd.x e() {
            r0 = this;
            Gd.x r0 = r0.f5392g
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L4
            goto L87
        L4:
            boolean r0 = r5 instanceof Gd.u
            if (r0 == 0) goto L89
            Gd.u r5 = (Gd.u) r5
            long r0 = r5.f()
            long r2 = r4.f5386a
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L89
            long r0 = r4.f5387b
            long r2 = r5.g()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L89
            Gd.e r0 = r4.f5388c
            if (r0 != 0) goto L29
            Gd.o r0 = r5.a()
            if (r0 != 0) goto L89
            goto L33
        L29:
            Gd.o r1 = r5.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L89
        L33:
            java.lang.Integer r0 = r4.f5389d
            if (r0 != 0) goto L3e
            java.lang.Integer r0 = r5.c()
            if (r0 != 0) goto L89
            goto L48
        L3e:
            java.lang.Integer r1 = r5.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L89
        L48:
            java.lang.String r0 = r4.f5390e
            if (r0 != 0) goto L53
            java.lang.String r0 = r5.d()
            if (r0 != 0) goto L89
            goto L5d
        L53:
            java.lang.String r1 = r5.d()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L89
        L5d:
            java.util.ArrayList r0 = r4.f5391f
            if (r0 != 0) goto L68
            java.util.List r0 = r5.b()
            if (r0 != 0) goto L89
            goto L72
        L68:
            java.util.List r1 = r5.b()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L89
        L72:
            Gd.x r4 = r4.f5392g
            if (r4 != 0) goto L7d
            Gd.x r4 = r5.e()
            if (r4 != 0) goto L89
            goto L87
        L7d:
            Gd.x r5 = r5.e()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L89
        L87:
            r4 = 1
            return r4
        L89:
            r4 = 0
            return r4
    }

    @Override // Gd.u
    public final long f() {
            r2 = this;
            long r0 = r2.f5386a
            return r0
    }

    @Override // Gd.u
    public final long g() {
            r2 = this;
            long r0 = r2.f5387b
            return r0
    }

    public final int hashCode() {
            r7 = this;
            long r0 = r7.f5386a
            r2 = 32
            long r3 = r0 >>> r2
            long r0 = r0 ^ r3
            int r0 = (int) r0
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            long r3 = r7.f5387b
            long r5 = r3 >>> r2
            long r2 = r5 ^ r3
            int r2 = (int) r2
            r0 = r0 ^ r2
            int r0 = r0 * r1
            r2 = 0
            Gd.e r3 = r7.f5388c
            if (r3 != 0) goto L1d
            r3 = r2
            goto L21
        L1d:
            int r3 = r3.hashCode()
        L21:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.lang.Integer r3 = r7.f5389d
            if (r3 != 0) goto L29
            r3 = r2
            goto L2d
        L29:
            int r3 = r3.hashCode()
        L2d:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.lang.String r3 = r7.f5390e
            if (r3 != 0) goto L35
            r3 = r2
            goto L39
        L35:
            int r3 = r3.hashCode()
        L39:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.util.ArrayList r3 = r7.f5391f
            if (r3 != 0) goto L41
            r3 = r2
            goto L45
        L41:
            int r3 = r3.hashCode()
        L45:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            Gd.x r7 = r7.f5392g
            if (r7 != 0) goto L4c
            goto L50
        L4c:
            int r2 = r7.hashCode()
        L50:
            r7 = r0 ^ r2
            return r7
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LogRequest{requestTimeMs="
            r0.<init>(r1)
            long r1 = r3.f5386a
            r0.append(r1)
            java.lang.String r1 = ", requestUptimeMs="
            r0.append(r1)
            long r1 = r3.f5387b
            r0.append(r1)
            java.lang.String r1 = ", clientInfo="
            r0.append(r1)
            Gd.e r1 = r3.f5388c
            r0.append(r1)
            java.lang.String r1 = ", logSource="
            r0.append(r1)
            java.lang.Integer r1 = r3.f5389d
            r0.append(r1)
            java.lang.String r1 = ", logSourceName="
            r0.append(r1)
            java.lang.String r1 = r3.f5390e
            r0.append(r1)
            java.lang.String r1 = ", logEvents="
            r0.append(r1)
            java.util.ArrayList r1 = r3.f5391f
            r0.append(r1)
            java.lang.String r1 = ", qosTier="
            r0.append(r1)
            Gd.x r3 = r3.f5392g
            r0.append(r3)
            java.lang.String r3 = "}"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
