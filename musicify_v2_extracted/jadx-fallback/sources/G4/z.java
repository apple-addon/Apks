package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.U f5008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f5009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f5014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f5015h;

    public z() {
            r3 = this;
            r3.<init>()
            C3.U r0 = new C3.U
            r1 = 0
            r0.<init>(r1)
            r3.f5008a = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.f5013f = r0
            r3.f5014g = r0
            r3.f5015h = r0
            C3.K r0 = new C3.K
            r0.<init>()
            r3.f5009b = r0
            return
    }

    public static int b(byte[] r2, int r3) {
            r0 = r2[r3]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 24
            int r1 = r3 + 1
            r1 = r2[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 16
            r0 = r0 | r1
            int r1 = r3 + 2
            r1 = r2[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 8
            r0 = r0 | r1
            int r3 = r3 + 3
            r2 = r2[r3]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r2 = r2 | r0
            return r2
    }

    public static long c(C3.K r17) {
            r0 = r17
            int r1 = r0.f1639b
            int r2 = r0.a()
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = 9
            if (r2 >= r5) goto L12
            return r3
        L12:
            byte[] r2 = new byte[r5]
            r6 = 0
            r0.k(r2, r6, r5)
            r0.N(r1)
            r0 = r2[r6]
            r1 = r0 & 196(0xc4, float:2.75E-43)
            r5 = 68
            if (r1 == r5) goto L24
            goto L78
        L24:
            r1 = 2
            r1 = r2[r1]
            r5 = r1 & 4
            r6 = 4
            if (r5 == r6) goto L2d
            goto L78
        L2d:
            r5 = r2[r6]
            r7 = r5 & 4
            if (r7 == r6) goto L34
            goto L78
        L34:
            r6 = 5
            r7 = r2[r6]
            r8 = 1
            r7 = r7 & r8
            if (r7 == r8) goto L3c
            goto L78
        L3c:
            r7 = 8
            r7 = r2[r7]
            r9 = 3
            r7 = r7 & r9
            if (r7 != r9) goto L78
            long r3 = (long) r0
            r10 = 56
            long r10 = r10 & r3
            long r10 = r10 >> r9
            r0 = 30
            long r10 = r10 << r0
            r12 = 3
            long r3 = r3 & r12
            r0 = 28
            long r3 = r3 << r0
            long r3 = r3 | r10
            r0 = r2[r8]
            long r7 = (long) r0
            r10 = 255(0xff, double:1.26E-321)
            long r7 = r7 & r10
            r0 = 20
            long r7 = r7 << r0
            long r3 = r3 | r7
            long r0 = (long) r1
            r7 = 248(0xf8, double:1.225E-321)
            long r14 = r0 & r7
            long r14 = r14 >> r9
            r16 = 15
            long r14 = r14 << r16
            long r3 = r3 | r14
            long r0 = r0 & r12
            r12 = 13
            long r0 = r0 << r12
            long r0 = r0 | r3
            r2 = r2[r9]
            long r2 = (long) r2
            long r2 = r2 & r10
            long r2 = r2 << r6
            long r0 = r0 | r2
            long r2 = (long) r5
            long r2 = r2 & r7
            long r2 = r2 >> r9
            long r0 = r0 | r2
            return r0
        L78:
            return r3
    }

    public final void a(Z3.C2802j r4) {
            r3 = this;
            byte[] r0 = C3.d0.f1725f
            C3.K r1 = r3.f5009b
            r1.getClass()
            int r2 = r0.length
            r1.L(r0, r2)
            r0 = 1
            r3.f5010c = r0
            r3 = 0
            r4.f28094f = r3
            return
    }
}
