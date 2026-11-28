package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/J0;", "Lo1/Y;", "LK/M0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class J0 extends p291o1.Y<K.M0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p033b9.C3099m f9463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O.X0 f9464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f9469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9470h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final K.c1 f9471j;

    public J0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public J0(p033b9.C3099m r3, O.X0 r4, K.c1 r5) {
            r2 = this;
            r2.<init>()
            r2.f9463a = r3
            r2.f9464b = r4
            r3 = 2143289344(0x7fc00000, float:NaN)
            r2.f9465c = r3
            r4 = 1
            r2.f9466d = r4
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r2.f9467e = r0
            r2.f9468f = r3
            r2.f9469g = r3
            r2.f9470h = r4
            r2.f9471j = r5
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r11 = this;
            K.M0 r0 = new K.M0
            float r7 = r11.f9468f
            float r8 = r11.f9469g
            b9.m r1 = r11.f9463a
            O.X0 r2 = r11.f9464b
            float r3 = r11.f9465c
            boolean r4 = r11.f9466d
            long r5 = r11.f9467e
            boolean r9 = r11.f9470h
            K.c1 r10 = r11.f9471j
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9, r10)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r22) {
            r21 = this;
            r0 = r21
            r1 = r22
            K.M0 r1 = (K.M0) r1
            float r2 = r1.f9488Q
            long r3 = r1.f9490U
            float r5 = r1.f9491V
            boolean r6 = r1.f9489T
            float r7 = r1.f9492W
            boolean r8 = r1.f9493X
            K.c1 r9 = r1.f9494Y
            android.view.View r10 = r1.f9495Z
            O1.c r11 = r1.f9496a0
            b9.m r12 = r0.f9463a
            r1.f9486L = r12
            float r12 = r0.f9465c
            r1.f9488Q = r12
            boolean r13 = r0.f9466d
            r1.f9489T = r13
            long r14 = r0.f9467e
            r1.f9490U = r14
            r22 = r2
            float r2 = r0.f9468f
            r1.f9491V = r2
            r16 = r3
            float r3 = r0.f9469g
            r1.f9492W = r3
            boolean r4 = r0.f9470h
            r1.f9493X = r4
            r18 = r12
            O.X0 r12 = r0.f9464b
            r1.f9487M = r12
            K.c1 r0 = r0.f9471j
            r1.f9494Y = r0
            android.view.View r12 = p291o1.C5573l.a(r1)
            r19 = r14
            o1.E r14 = p291o1.C5571k.g(r1)
            O1.c r14 = r14.f66481b0
            K.b1 r15 = r1.f9497b0
            if (r15 == 0) goto L95
            w1.K<oi.a<U0.c>> r15 = K.N0.f9509a
            boolean r15 = java.lang.Float.isNaN(r18)
            if (r15 == 0) goto L61
            boolean r15 = java.lang.Float.isNaN(r22)
            if (r15 == 0) goto L61
            goto L6c
        L61:
            int r15 = (r18 > r22 ? 1 : (r18 == r22 ? 0 : -1))
            if (r15 != 0) goto L66
            goto L6c
        L66:
            boolean r15 = r0.b()
            if (r15 == 0) goto L92
        L6c:
            int r15 = (r19 > r16 ? 1 : (r19 == r16 ? 0 : -1))
            if (r15 != 0) goto L92
            boolean r2 = O1.f.e(r2, r5)
            if (r2 == 0) goto L92
            boolean r2 = O1.f.e(r3, r7)
            if (r2 == 0) goto L92
            if (r13 != r6) goto L92
            if (r4 != r8) goto L92
            boolean r0 = kotlin.jvm.internal.l.c(r0, r9)
            if (r0 == 0) goto L92
            boolean r0 = r12.equals(r10)
            if (r0 == 0) goto L92
            boolean r0 = kotlin.jvm.internal.l.c(r14, r11)
            if (r0 != 0) goto L95
        L92:
            r1.s2()
        L95:
            r1.t2()
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            if (r6 != r7) goto L3
            goto L58
        L3:
            boolean r0 = r7 instanceof K.J0
            r1 = 0
            if (r0 != 0) goto L9
            goto L5a
        L9:
            K.J0 r7 = (K.J0) r7
            b9.m r0 = r7.f9463a
            b9.m r2 = r6.f9463a
            if (r2 == r0) goto L12
            goto L5a
        L12:
            float r0 = r6.f9465c
            float r2 = r7.f9465c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L5a
            boolean r0 = r6.f9466d
            boolean r2 = r7.f9466d
            if (r0 == r2) goto L21
            goto L5a
        L21:
            long r2 = r6.f9467e
            long r4 = r7.f9467e
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L5a
            float r0 = r6.f9468f
            float r2 = r7.f9468f
            boolean r0 = O1.f.e(r0, r2)
            if (r0 != 0) goto L34
            goto L5a
        L34:
            float r0 = r6.f9469g
            float r2 = r7.f9469g
            boolean r0 = O1.f.e(r0, r2)
            if (r0 != 0) goto L3f
            goto L5a
        L3f:
            boolean r0 = r6.f9470h
            boolean r2 = r7.f9470h
            if (r0 == r2) goto L46
            goto L5a
        L46:
            O.X0 r0 = r6.f9464b
            O.X0 r2 = r7.f9464b
            if (r0 == r2) goto L4d
            goto L5a
        L4d:
            K.c1 r6 = r6.f9471j
            K.c1 r7 = r7.f9471j
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 != 0) goto L58
            goto L5a
        L58:
            r6 = 1
            return r6
        L5a:
            return r1
    }

    public final int hashCode() {
            r5 = this;
            b9.m r0 = r5.f9463a
            int r0 = r0.hashCode()
            int r0 = r0 * 961
            float r1 = r5.f9465c
            r2 = 31
            int r0 = F9.g.b(r1, r0, r2)
            boolean r1 = r5.f9466d
            int r0 = F9.j.b(r0, r2, r1)
            long r3 = r5.f9467e
            int r0 = F9.h.b(r0, r2, r3)
            float r1 = r5.f9468f
            int r0 = F9.g.b(r1, r0, r2)
            float r1 = r5.f9469g
            int r0 = F9.g.b(r1, r0, r2)
            boolean r1 = r5.f9470h
            int r0 = F9.j.b(r0, r2, r1)
            O.X0 r1 = r5.f9464b
            if (r1 == 0) goto L37
            int r1 = r1.hashCode()
            goto L38
        L37:
            r1 = 0
        L38:
            int r0 = r0 + r1
            int r0 = r0 * r2
            K.c1 r5 = r5.f9471j
            int r5 = r5.hashCode()
            int r5 = r5 + r0
            return r5
    }
}
