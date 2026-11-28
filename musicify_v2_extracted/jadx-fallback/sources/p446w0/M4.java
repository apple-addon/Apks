package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M4 implements O.InterfaceC1747e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f78384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p308oi.a<kotlin.Unit> f78385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p425ui.b<java.lang.Float> f78386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C7012z0 f78387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p308oi.l<? super java.lang.Float, kotlin.Unit> f78388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f78389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f78390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.A0 f78391h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p506z0.A0 f78392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f78393j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p506z0.A0 f78394k;
    public final p506z0.A0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final O.D0 f78395m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p506z0.C0 f78396n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Aa.f f78397o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p506z0.C7012z0 f78398p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p506z0.C7012z0 f78399q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final w0.M4.a f78400r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final K.Q0 f78401s;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements O.X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p446w0.M4 f78402a;

        public a(p446w0.M4 r1) {
                r0 = this;
                r0.<init>()
                r0.f78402a = r1
                return
        }

        @Override // O.X
        public final void a(float r1) {
                r0 = this;
                w0.M4 r0 = r0.f78402a
                r0.b(r1)
                return
        }
    }

    public M4() {
            r4 = this;
            ui.a r0 = new ui.a
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 0
            r0.<init>(r2, r1)
            r1 = 0
            r3 = 0
            r4.<init>(r2, r1, r3, r0)
            return
    }

    public M4(float r6, int r7, p308oi.a<kotlin.Unit> r8, p425ui.b<java.lang.Float> r9) {
            r5 = this;
            r0 = 1
            r5.<init>()
            r5.f78384a = r7
            r5.f78385b = r8
            r5.f78386c = r9
            z0.z0 r8 = new z0.z0
            r8.<init>(r6)
            r5.f78387d = r8
            r5.f78389f = r0
            float r8 = p446w0.D4.f78056a
            r8 = 0
            if (r7 != 0) goto L1b
            float[] r7 = new float[r8]
            goto L2c
        L1b:
            int r9 = r7 + 2
            float[] r1 = new float[r9]
            r2 = r8
        L20:
            if (r2 >= r9) goto L2b
            float r3 = (float) r2
            int r4 = r7 + 1
            float r4 = (float) r4
            float r3 = r3 / r4
            r1[r2] = r3
            int r2 = r2 + r0
            goto L20
        L2b:
            r7 = r1
        L2c:
            r5.f78390g = r7
            z0.A0 r7 = new z0.A0
            r7.<init>(r8)
            r5.f78391h = r7
            z0.A0 r7 = new z0.A0
            r7.<init>(r8)
            r5.f78392i = r7
            z0.A0 r7 = new z0.A0
            r7.<init>(r8)
            r5.f78394k = r7
            z0.A0 r7 = new z0.A0
            r7.<init>(r8)
            r5.l = r7
            O.D0 r7 = O.D0.Horizontal
            r5.f78395m = r7
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            z0.C0 r7 = C4.f.h(r7)
            r5.f78396n = r7
            Aa.f r7 = new Aa.f
            r8 = 16
            r7.<init>(r5, r8)
            r5.f78397o = r7
            ui.b<java.lang.Float> r7 = r5.f78386c
            java.lang.Comparable r8 = r7.e()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            java.lang.Comparable r7 = r7.f()
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            float r7 = r7 - r8
            r9 = 0
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 != 0) goto L7d
            r6 = r9
            goto L7f
        L7d:
            float r6 = r6 - r8
            float r6 = r6 / r7
        L7f:
            r7 = 1065353216(0x3f800000, float:1.0)
            float r6 = p425ui.j.g(r6, r9, r7)
            float r6 = O1.q.m(r9, r9, r6)
            z0.z0 r7 = new z0.z0
            r7.<init>(r6)
            r5.f78398p = r7
            z0.z0 r6 = new z0.z0
            r6.<init>(r9)
            r5.f78399q = r6
            w0.M4$a r6 = new w0.M4$a
            r6.<init>(r5)
            r5.f78400r = r6
            K.Q0 r6 = new K.Q0
            r6.<init>()
            r5.f78401s = r6
            return
    }

    @Override // O.InterfaceC1747e0
    public final java.lang.Object a(K.O0 r3, O.C1743c0 r4, O.T.b r5) {
            r2 = this;
            w0.L4 r0 = new w0.L4
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            java.lang.Object r2 = Nj.H.e(r0, r5)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto Lf
            return r2
        Lf:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public final void b(float r7) {
            r6 = this;
            O.D0 r0 = r6.f78395m
            O.D0 r1 = O.D0.Vertical
            r2 = 0
            r3 = 1073741824(0x40000000, float:2.0)
            if (r0 != r1) goto L28
            z0.A0 r0 = r6.f78392i
            int r0 = r0.p()
            float r0 = (float) r0
            z0.A0 r1 = r6.l
            int r4 = r1.p()
            float r4 = (float) r4
            float r4 = r4 / r3
            float r0 = r0 - r4
            float r0 = java.lang.Math.max(r0, r2)
            int r1 = r1.p()
            float r1 = (float) r1
            float r1 = r1 / r3
            float r1 = java.lang.Math.min(r1, r0)
            goto L46
        L28:
            z0.A0 r0 = r6.f78391h
            int r0 = r0.p()
            float r0 = (float) r0
            z0.A0 r1 = r6.f78394k
            int r4 = r1.p()
            float r4 = (float) r4
            float r4 = r4 / r3
            float r0 = r0 - r4
            float r0 = java.lang.Math.max(r0, r2)
            int r1 = r1.p()
            float r1 = (float) r1
            float r1 = r1 / r3
            float r1 = java.lang.Math.min(r1, r0)
        L46:
            z0.z0 r3 = r6.f78398p
            float r4 = r3.a()
            float r4 = r4 + r7
            z0.z0 r7 = r6.f78399q
            float r5 = r7.a()
            float r5 = r5 + r4
            r3.o(r5)
            r7.o(r2)
            float r7 = r3.a()
            float[] r3 = r6.f78390g
            float r7 = p446w0.D4.e(r7, r3, r1, r0)
            ui.b<java.lang.Float> r3 = r6.f78386c
            java.lang.Comparable r4 = r3.e()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            java.lang.Comparable r3 = r3.f()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r0 = r0 - r1
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L81
            r7 = r2
            goto L83
        L81:
            float r7 = r7 - r1
            float r7 = r7 / r0
        L83:
            r0 = 1065353216(0x3f800000, float:1.0)
            float r7 = p425ui.j.g(r7, r2, r0)
            float r7 = O1.q.m(r4, r3, r7)
            z0.z0 r0 = r6.f78387d
            float r0 = r0.a()
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 != 0) goto L98
            return
        L98:
            oi.l<? super java.lang.Float, kotlin.Unit> r0 = r6.f78388e
            if (r0 == 0) goto La4
            java.lang.Float r6 = java.lang.Float.valueOf(r7)
            r0.invoke(r6)
            return
        La4:
            r6.d(r7)
            return
    }

    public final float c() {
            r4 = this;
            ui.b<java.lang.Float> r0 = r4.f78386c
            java.lang.Comparable r1 = r0.e()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.Comparable r2 = r0.f()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            z0.z0 r4 = r4.f78387d
            float r4 = r4.a()
            java.lang.Comparable r3 = r0.e()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            java.lang.Comparable r0 = r0.f()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r4 = p425ui.j.g(r4, r3, r0)
            float r0 = p446w0.D4.f78056a
            float r2 = r2 - r1
            r0 = 0
            int r3 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r3 != 0) goto L3e
            r4 = r0
            goto L40
        L3e:
            float r4 = r4 - r1
            float r4 = r4 / r2
        L40:
            r1 = 1065353216(0x3f800000, float:1.0)
            float r4 = p425ui.j.g(r4, r0, r1)
            return r4
    }

    public final void d(float r4) {
            r3 = this;
            boolean r0 = r3.f78389f
            if (r0 == 0) goto L38
            ui.b<java.lang.Float> r0 = r3.f78386c
            java.lang.Comparable r1 = r0.e()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.Comparable r2 = r0.f()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r4 = p425ui.j.g(r4, r1, r2)
            java.lang.Comparable r1 = r0.e()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.Comparable r0 = r0.f()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float[] r2 = r3.f78390g
            float r4 = p446w0.D4.e(r4, r2, r1, r0)
        L38:
            z0.z0 r3 = r3.f78387d
            r3.o(r4)
            return
    }
}
