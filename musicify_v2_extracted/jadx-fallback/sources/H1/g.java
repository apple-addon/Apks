package H1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends android.text.TextPaint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public V0.C2543i f5988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public K1.i f5989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V0.e0 f5991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public V0.C2558y f5992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public V0.AbstractC2555v f5993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p506z0.M f5994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public U0.f f5995h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public X0.f f5996i;

    public final V0.W a() {
            r1 = this;
            V0.i r0 = r1.f5988a
            if (r0 == 0) goto L5
            return r0
        L5:
            V0.i r0 = new V0.i
            r0.<init>(r1)
            r1.f5988a = r0
            return r0
    }

    public final void b(int r2) {
            r1 = this;
            int r0 = r1.f5990c
            if (r2 != r0) goto L5
            return
        L5:
            V0.W r0 = r1.a()
            V0.i r0 = (V0.C2543i) r0
            r0.e(r2)
            r1.f5990c = r2
            return
    }

    public final void c(V0.AbstractC2555v r6, long r7, float r9) {
            r5 = this;
            r0 = 0
            if (r6 != 0) goto Ld
            r5.f5994g = r0
            r5.f5993f = r0
            r5.f5995h = r0
            r5.setShader(r0)
            return
        Ld:
            boolean r1 = r6 instanceof V0.i0
            if (r1 == 0) goto L1d
            V0.i0 r6 = (V0.i0) r6
            long r6 = r6.f23277a
            long r6 = C3.C0984b.k(r6, r9)
            r5.d(r6)
            return
        L1d:
            boolean r1 = r6 instanceof V0.d0
            if (r1 == 0) goto L73
            V0.v r1 = r5.f5993f
            boolean r1 = kotlin.jvm.internal.l.c(r1, r6)
            r2 = 0
            if (r1 == 0) goto L38
            U0.f r1 = r5.f5995h
            if (r1 != 0) goto L30
            r1 = r2
            goto L36
        L30:
            long r3 = r1.f21757a
            boolean r1 = U0.f.a(r3, r7)
        L36:
            if (r1 != 0) goto L58
        L38:
            r3 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r1 == 0) goto L42
            r2 = 1
        L42:
            if (r2 == 0) goto L58
            r5.f5993f = r6
            U0.f r1 = new U0.f
            r1.<init>(r7)
            r5.f5995h = r1
            H1.f r1 = new H1.f
            r1.<init>(r6, r7)
            z0.M r6 = C4.f.f(r1)
            r5.f5994g = r6
        L58:
            V0.W r6 = r5.a()
            z0.M r7 = r5.f5994g
            if (r7 == 0) goto L67
            java.lang.Object r7 = r7.getValue()
            android.graphics.Shader r7 = (android.graphics.Shader) r7
            goto L68
        L67:
            r7 = r0
        L68:
            V0.i r6 = (V0.C2543i) r6
            r6.f(r7)
            r5.f5992e = r0
            Fi.i.k(r5, r9)
            return
        L73:
            ai.n r5 = new ai.n
            r5.<init>()
            throw r5
    }

    public final void d(long r5) {
            r4 = this;
            V0.y r0 = r4.f5992e
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Ld
        L7:
            long r2 = r0.f23313a
            boolean r0 = V0.C2558y.c(r2, r5)
        Ld:
            if (r0 != 0) goto L30
            r2 = 16
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 == 0) goto L16
            r1 = 1
        L16:
            if (r1 == 0) goto L30
            V0.y r0 = new V0.y
            r0.<init>(r5)
            r4.f5992e = r0
            int r5 = F3.m.L(r5)
            r4.setColor(r5)
            r5 = 0
            r4.f5994g = r5
            r4.f5993f = r5
            r4.f5995h = r5
            r4.setShader(r5)
        L30:
            return
    }

    public final void e(X0.f r3) {
            r2 = this;
            if (r3 != 0) goto L3
            goto L6a
        L3:
            X0.f r0 = r2.f5996i
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r0 != 0) goto L6a
            r2.f5996i = r3
            X0.i r0 = X0.i.f25382a
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1b
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.FILL
            r2.setStyle(r3)
            return
        L1b:
            boolean r0 = r3 instanceof X0.j
            if (r0 == 0) goto L64
            V0.W r0 = r2.a()
            r1 = 1
            V0.i r0 = (V0.C2543i) r0
            r0.i(r1)
            V0.W r0 = r2.a()
            X0.j r3 = (X0.j) r3
            float r1 = r3.f25383a
            V0.i r0 = (V0.C2543i) r0
            r0.p(r1)
            V0.W r0 = r2.a()
            float r1 = r3.f25384b
            V0.i r0 = (V0.C2543i) r0
            r0.o(r1)
            V0.W r0 = r2.a()
            int r1 = r3.f25386d
            V0.i r0 = (V0.C2543i) r0
            r0.n(r1)
            V0.W r0 = r2.a()
            int r3 = r3.f25385c
            V0.i r0 = (V0.C2543i) r0
            r0.m(r3)
            V0.W r2 = r2.a()
            V0.i r2 = (V0.C2543i) r2
            android.graphics.Paint r2 = r2.f23273a
            r3 = 0
            r2.setPathEffect(r3)
            return
        L64:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L6a:
            return
    }

    public final void f(V0.e0 r6) {
            r5 = this;
            if (r6 != 0) goto L3
            goto L47
        L3:
            V0.e0 r0 = r5.f5991d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r6)
            if (r0 != 0) goto L47
            r5.f5991d = r6
            V0.e0 r0 = V0.e0.f23245d
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L19
            r5.clearShadowLayer()
            return
        L19:
            V0.e0 r6 = r5.f5991d
            float r0 = r6.f23248c
            r1 = 0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 != 0) goto L23
            r0 = 1
        L23:
            long r1 = r6.f23247b
            r6 = 32
            long r1 = r1 >> r6
            int r6 = (int) r1
            float r6 = java.lang.Float.intBitsToFloat(r6)
            V0.e0 r1 = r5.f5991d
            long r1 = r1.f23247b
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            V0.e0 r2 = r5.f5991d
            long r2 = r2.f23246a
            int r2 = F3.m.L(r2)
            r5.setShadowLayer(r0, r6, r1, r2)
        L47:
            return
    }

    public final void g(K1.i r4) {
            r3 = this;
            if (r4 != 0) goto L3
            goto L2a
        L3:
            K1.i r0 = r3.f5989b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r4)
            if (r0 != 0) goto L2a
            r3.f5989b = r4
            int r4 = r4.f9878a
            r0 = r4 | 1
            r1 = 0
            r2 = 1
            if (r0 != r4) goto L17
            r4 = r2
            goto L18
        L17:
            r4 = r1
        L18:
            r3.setUnderlineText(r4)
            K1.i r4 = r3.f5989b
            r4.getClass()
            int r4 = r4.f9878a
            r0 = r4 | 2
            if (r0 != r4) goto L27
            r1 = r2
        L27:
            r3.setStrikeThruText(r1)
        L2a:
            return
    }
}
