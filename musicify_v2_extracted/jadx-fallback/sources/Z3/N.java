package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f28000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f28002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28005g;

    public N() {
            r1 = this;
            r1.<init>()
            r0 = 10
            byte[] r0 = new byte[r0]
            r1.f27999a = r0
            return
    }

    public final void a(Z3.M r9, Z3.M.a r10) {
            r8 = this;
            int r0 = r8.f28001c
            if (r0 <= 0) goto L14
            long r2 = r8.f28002d
            int r4 = r8.f28003e
            int r5 = r8.f28004f
            int r6 = r8.f28005g
            r1 = r9
            r7 = r10
            r1.e(r2, r4, r5, r6, r7)
            r9 = 0
            r8.f28001c = r9
        L14:
            return
    }

    public final void b(Z3.M r4, long r5, int r7, int r8, int r9, Z3.M.a r10) {
            r3 = this;
            int r0 = r3.f28005g
            int r1 = r8 + r9
            r2 = 0
            if (r0 > r1) goto L9
            r0 = 1
            goto La
        L9:
            r0 = r2
        La:
            java.lang.String r1 = "TrueHD chunk samples must be contiguous in the sample queue."
            F3.m.x(r1, r0)
            boolean r0 = r3.f28000b
            if (r0 != 0) goto L14
            goto L30
        L14:
            int r0 = r3.f28001c
            int r1 = r0 + 1
            r3.f28001c = r1
            if (r0 != 0) goto L22
            r3.f28002d = r5
            r3.f28003e = r7
            r3.f28004f = r2
        L22:
            int r5 = r3.f28004f
            int r5 = r5 + r8
            r3.f28004f = r5
            r3.f28005g = r9
            r5 = 16
            if (r1 < r5) goto L30
            r3.a(r4, r10)
        L30:
            return
    }

    public final void c(Z3.InterfaceC2807o r7) throws java.io.IOException {
            r6 = this;
            boolean r0 = r6.f28000b
            if (r0 == 0) goto L5
            goto L44
        L5:
            byte[] r0 = r6.f27999a
            r1 = 0
            r2 = 10
            r7.peekFully(r0, r1, r2)
            r7.resetPeekPosition()
            r7 = 4
            r2 = r0[r7]
            r3 = -8
            if (r2 != r3) goto L42
            r2 = 5
            r2 = r0[r2]
            r3 = 114(0x72, float:1.6E-43)
            if (r2 != r3) goto L42
            r2 = 6
            r2 = r0[r2]
            r3 = 111(0x6f, float:1.56E-43)
            if (r2 != r3) goto L42
            r2 = 7
            r3 = r0[r2]
            r4 = r3 & 254(0xfe, float:3.56E-43)
            r5 = 186(0xba, float:2.6E-43)
            if (r4 == r5) goto L2e
            goto L42
        L2e:
            r1 = r3 & 255(0xff, float:3.57E-43)
            r3 = 187(0xbb, float:2.62E-43)
            if (r1 != r3) goto L37
            r1 = 9
            goto L39
        L37:
            r1 = 8
        L39:
            r0 = r0[r1]
            int r7 = r0 >> 4
            r7 = r7 & r2
            r0 = 40
            int r1 = r0 << r7
        L42:
            if (r1 != 0) goto L45
        L44:
            return
        L45:
            r7 = 1
            r6.f28000b = r7
            return
    }
}
