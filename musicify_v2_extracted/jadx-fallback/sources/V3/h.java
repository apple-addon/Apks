package V3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements V3.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23408a;

    public h(int r1) {
            r0 = this;
            r0.<init>()
            r0.f23408a = r1
            return
    }

    @Override // V3.i
    public final long a(V3.i.c r3) {
            r2 = this;
            java.io.IOException r2 = r3.f23415a
        L2:
            if (r2 == 0) goto L2d
            boolean r0 = r2 instanceof p509z3.B
            if (r0 != 0) goto L27
            boolean r0 = r2 instanceof java.io.FileNotFoundException
            if (r0 != 0) goto L27
            boolean r0 = r2 instanceof F3.t
            if (r0 != 0) goto L27
            boolean r0 = r2 instanceof V3.j.g
            if (r0 != 0) goto L27
            boolean r0 = r2 instanceof F3.k
            if (r0 == 0) goto L22
            r0 = r2
            F3.k r0 = (F3.k) r0
            int r0 = r0.f3751a
            r1 = 2008(0x7d8, float:2.814E-42)
            if (r0 != r1) goto L22
            goto L27
        L22:
            java.lang.Throwable r2 = r2.getCause()
            goto L2
        L27:
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r2
        L2d:
            int r2 = r3.f23416b
            int r2 = r2 + (-1)
            int r2 = r2 * 1000
            r3 = 5000(0x1388, float:7.006E-42)
            int r2 = java.lang.Math.min(r2, r3)
            long r2 = (long) r2
            return r2
    }

    public final V3.i.b b(V3.i.a r3, V3.i.c r4) {
            r2 = this;
            java.io.IOException r2 = r4.f23415a
            r4 = r2
        L3:
            r0 = 0
            if (r4 == 0) goto L1e
            java.lang.Throwable r1 = r4.getCause()
            if (r4 == r1) goto L1e
            boolean r1 = r4 instanceof javax.net.ssl.SSLException
            if (r1 != 0) goto L45
            boolean r1 = r4 instanceof java.net.SocketException
            if (r1 != 0) goto L45
            boolean r1 = r4 instanceof java.net.UnknownHostException
            if (r1 == 0) goto L19
            goto L45
        L19:
            java.lang.Throwable r4 = r4.getCause()
            goto L3
        L1e:
            boolean r4 = r2 instanceof F3.w
            if (r4 != 0) goto L23
            goto L44
        L23:
            F3.w r2 = (F3.w) r2
            int r2 = r2.f3811c
            r4 = 400(0x190, float:5.6E-43)
            if (r2 == r4) goto L45
            r4 = 403(0x193, float:5.65E-43)
            if (r2 == r4) goto L45
            r4 = 404(0x194, float:5.66E-43)
            if (r2 == r4) goto L45
            r4 = 410(0x19a, float:5.75E-43)
            if (r2 == r4) goto L45
            r4 = 416(0x1a0, float:5.83E-43)
            if (r2 == r4) goto L45
            r4 = 500(0x1f4, float:7.0E-43)
            if (r2 == r4) goto L45
            r4 = 503(0x1f7, float:7.05E-43)
            if (r2 != r4) goto L44
            goto L45
        L44:
            return r0
        L45:
            int r2 = r3.f23409a
            int r4 = r3.f23410b
            int r2 = r2 - r4
            r4 = 1
            if (r2 <= r4) goto L56
            V3.i$b r2 = new V3.i$b
            r0 = 300000(0x493e0, double:1.482197E-318)
            r2.<init>(r4, r0)
            return r2
        L56:
            int r2 = r3.f23411c
            int r3 = r3.f23412d
            int r2 = r2 - r3
            if (r2 <= r4) goto L67
            V3.i$b r2 = new V3.i$b
            r3 = 180000(0x2bf20, double:8.8932E-319)
            r0 = 2
            r2.<init>(r0, r3)
            return r2
        L67:
            return r0
    }

    @Override // V3.i
    public final int getMinimumLoadableRetryCount(int r2) {
            r1 = this;
            r0 = -1
            int r1 = r1.f23408a
            if (r1 != r0) goto Lb
            r1 = 7
            if (r2 != r1) goto La
            r1 = 6
            return r1
        La:
            r1 = 3
        Lb:
            return r1
    }
}
