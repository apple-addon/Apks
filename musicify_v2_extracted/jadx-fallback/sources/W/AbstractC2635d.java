package W;

/* JADX INFO: renamed from: W.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2635d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.B<java.util.List<W.C2640f0.b>> f24484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.B<java.lang.Object> f24485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24487d;

    public AbstractC2635d(C3.C0984b r2) {
            r1 = this;
            r1.<init>()
            F.B r2 = F.C1104l.f3644a
            F.B r2 = new F.B
            r2.<init>()
            r1.f24484a = r2
            int[] r2 = F.C1106n.f3649a
            F.C r2 = new F.C
            r0 = 0
            r2.<init>(r0)
            F.B r2 = new F.B
            r2.<init>()
            r1.f24485b = r2
            r2 = 2147483647(0x7fffffff, float:NaN)
            r1.f24486c = r2
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1.f24487d = r2
            return
    }

    public final boolean a() {
            r2 = this;
            int r0 = r2.f24486c
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r1) goto Lf
            int r2 = r2.f24487d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 == r0) goto Lf
            r2 = 1
            return r2
        Lf:
            r2 = 0
            return r2
    }

    public final void b() {
            r14 = this;
            r0 = 2147483647(0x7fffffff, float:NaN)
            r14.f24486c = r0
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r14.f24487d = r0
            r0 = 0
            F.B<java.lang.Object> r1 = r14.f24485b
            r1.c()
            F.B<java.util.List<W.f0$b>> r14 = r14.f24484a
            long[] r1 = r14.f3639a
            int r2 = r1.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L6f
            r3 = r0
        L19:
            r4 = r1[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L6a
            int r6 = r3 - r2
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r0
        L33:
            if (r8 >= r6) goto L68
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L64
            int r9 = r3 << 3
            int r9 = r9 + r8
            int[] r10 = r14.f3640b
            r10 = r10[r9]
            java.lang.Object[] r10 = r14.f3641c
            r10 = r10[r9]
            java.util.List r10 = (java.util.List) r10
            r11 = r10
            java.util.Collection r11 = (java.util.Collection) r11
            int r11 = r11.size()
            r12 = r0
        L53:
            if (r12 >= r11) goto L61
            java.lang.Object r13 = r10.get(r12)
            W.f0$b r13 = (W.C2640f0.b) r13
            r13.cancel()
            int r12 = r12 + 1
            goto L53
        L61:
            r14.h(r9)
        L64:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L33
        L68:
            if (r6 != r7) goto L6f
        L6a:
            if (r3 == r2) goto L6f
            int r3 = r3 + 1
            goto L19
        L6f:
            return
    }
}
