package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f85888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f85890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f85891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F.B<p506z0.Y> f85892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p020ai.t f85893f;

    public I0(int r6, java.util.ArrayList r7) {
            r5 = this;
            r5.<init>()
            r5.f85888a = r7
            r5.f85889b = r6
            if (r6 < 0) goto La
            goto Lf
        La:
            java.lang.String r6 = "Invalid start index"
            p506z0.K0.a(r6)
        Lf:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r5.f85891d = r6
            F.B r6 = new F.B
            r6.<init>()
            int r7 = r7.size()
            r0 = 0
            r1 = r0
        L21:
            if (r0 >= r7) goto L3b
            java.util.ArrayList r2 = r5.f85888a
            java.lang.Object r2 = r2.get(r0)
            z0.e0 r2 = (p506z0.C6966e0) r2
            int r3 = r2.f86016c
            z0.Y r4 = new z0.Y
            int r2 = r2.f86017d
            r4.<init>(r0, r1, r2)
            r6.i(r3, r4)
            int r1 = r1 + r2
            int r0 = r0 + 1
            goto L21
        L3b:
            r5.f85892e = r6
            yi.W r6 = new yi.W
            r7 = 1
            r6.<init>(r5, r7)
            ai.t r6 = p020ai.l.b(r6)
            r5.f85893f = r6
            return
    }

    public final boolean a(int r18, int r19) {
            r17 = this;
            r0 = r17
            r1 = r19
            F.B<z0.Y> r0 = r0.f85892e
            r2 = r18
            java.lang.Object r2 = r0.b(r2)
            z0.Y r2 = (p506z0.Y) r2
            r3 = 0
            if (r2 == 0) goto L6f
            int r4 = r2.f85976b
            int r5 = r2.f85977c
            int r5 = r1 - r5
            r2.f85977c = r1
            if (r5 == 0) goto L6d
            java.lang.Object[] r1 = r0.f3641c
            long[] r0 = r0.f3639a
            int r6 = r0.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L6d
            r7 = r3
        L25:
            r8 = r0[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L68
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r3
        L3f:
            if (r12 >= r10) goto L66
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L62
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r1[r13]
            z0.Y r13 = (p506z0.Y) r13
            int r14 = r13.f85976b
            if (r14 < r4) goto L62
            boolean r14 = r13.equals(r2)
            if (r14 != 0) goto L62
            int r14 = r13.f85976b
            int r14 = r14 + r5
            if (r14 < 0) goto L62
            r13.f85976b = r14
        L62:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L3f
        L66:
            if (r10 != r11) goto L6d
        L68:
            if (r7 == r6) goto L6d
            int r7 = r7 + 1
            goto L25
        L6d:
            r0 = 1
            return r0
        L6f:
            return r3
    }
}
