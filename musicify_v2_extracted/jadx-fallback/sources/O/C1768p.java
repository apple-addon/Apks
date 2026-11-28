package O;

/* JADX INFO: renamed from: O.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1768p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<? super T, java.lang.Boolean> f14160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Sb.C2223k0 f14161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Sb.C2255o4 f14162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public I.R0 f14163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I.InterfaceC1274y<java.lang.Float> f14164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K.Q0 f14165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p506z0.C0 f14166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.C0 f14167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p506z0.M f14168i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p506z0.C7012z0 f14169j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p506z0.C7012z0 f14170k;
    public final p506z0.C0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p506z0.C0 f14171m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final O.C1766o f14172n;

    public C1768p() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @p020ai.InterfaceC2824d
    public C1768p(Sb.C4 r10, O.C1787z r11, E7.b r12) {
            r9 = this;
            r9.<init>()
            E7.b r0 = new E7.b
            r1 = 1
            r0.<init>(r1)
            r9.f14160a = r0
            K.Q0 r0 = new K.Q0
            r0.<init>()
            r9.f14165f = r0
            z0.C0 r1 = C4.f.h(r10)
            r9.f14166g = r1
            z0.C0 r2 = C4.f.h(r10)
            r9.f14167h = r2
            O.l r3 = new O.l
            r4 = 0
            r3.<init>(r9, r4)
            z0.M r3 = C4.f.f(r3)
            r9.f14168i = r3
            z0.z0 r3 = new z0.z0
            r4 = 2143289344(0x7fc00000, float:NaN)
            r3.<init>(r4)
            r9.f14169j = r3
            z0.G1 r3 = p506z0.G1.f85886a
            Ck.d0 r4 = new Ck.d0
            r5 = 1
            r4.<init>(r9, r5)
            C4.f.g(r4, r3)
            z0.z0 r3 = new z0.z0
            r4 = 0
            r3.<init>(r4)
            r9.f14170k = r3
            r3 = 0
            z0.C0 r5 = C4.f.h(r3)
            r9.l = r5
            O.z r6 = new O.z
            bi.x r7 = p042bi.x.f36258a
            r8 = 0
            float[] r8 = new float[r8]
            r6.<init>(r7, r8)
            z0.C0 r6 = C4.f.h(r6)
            r9.f14171m = r6
            O.o r7 = new O.o
            r7.<init>(r9)
            r9.f14172n = r7
            r9.f14160a = r12
            r6.setValue(r11)
            Zj.c r11 = r0.f9521b
            boolean r12 = r11.f()
            if (r12 == 0) goto L94
            O.Y r9 = r9.c()     // Catch: java.lang.Throwable -> L8f
            float r9 = r9.c(r10)     // Catch: java.lang.Throwable -> L8f
            boolean r12 = java.lang.Float.isNaN(r9)     // Catch: java.lang.Throwable -> L8f
            if (r12 != 0) goto L85
            r7.a(r9, r4)     // Catch: java.lang.Throwable -> L8f
            r5.setValue(r3)     // Catch: java.lang.Throwable -> L8f
        L85:
            r1.setValue(r10)     // Catch: java.lang.Throwable -> L8f
            r2.setValue(r10)     // Catch: java.lang.Throwable -> L8f
            r11.b(r3)
            return
        L8f:
            r9 = move-exception
            r11.b(r3)
            throw r9
        L94:
            return
    }

    public final java.lang.Object a(java.lang.Object r7, K.O0 r8, p308oi.r r9, p150gi.c r10) {
            r6 = this;
            boolean r0 = r10 instanceof O.C1762m
            if (r0 == 0) goto L13
            r0 = r10
            O.m r0 = (O.C1762m) r0
            int r1 = r0.f14087c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14087c = r1
            goto L18
        L13:
            O.m r0 = new O.m
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f14085a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f14087c
            z0.C0 r3 = r6.l
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L34
            if (r2 != r5) goto L2c
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L2a
            goto L59
        L2a:
            r6 = move-exception
            goto L5d
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            p020ai.r.b(r10)
            O.Y r10 = r6.c()
            boolean r10 = r10.d(r7)
            if (r10 == 0) goto L61
            K.Q0 r10 = r6.f14165f     // Catch: java.lang.Throwable -> L2a
            O.n r2 = new O.n     // Catch: java.lang.Throwable -> L2a
            r2.<init>(r6, r7, r9, r4)     // Catch: java.lang.Throwable -> L2a
            r0.f14087c = r5     // Catch: java.lang.Throwable -> L2a
            r10.getClass()     // Catch: java.lang.Throwable -> L2a
            K.R0 r6 = new K.R0     // Catch: java.lang.Throwable -> L2a
            r6.<init>(r8, r10, r2, r4)     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r6 = Nj.H.e(r6, r0)     // Catch: java.lang.Throwable -> L2a
            if (r6 != r1) goto L59
            return r1
        L59:
            r3.setValue(r4)
            goto L79
        L5d:
            r3.setValue(r4)
            throw r6
        L61:
            oi.l<? super T, java.lang.Boolean> r8 = r6.f14160a
            java.lang.Object r8 = r8.invoke(r7)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L79
            z0.C0 r8 = r6.f14167h
            r8.setValue(r7)
            z0.C0 r6 = r6.f14166g
            r6.setValue(r7)
        L79:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final void b(float r3) {
            r2 = this;
            z0.z0 r0 = r2.f14169j
            float r1 = r0.a()
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto Le
            r0 = 0
            goto L12
        Le:
            float r0 = r0.a()
        L12:
            float r0 = r0 + r3
            O.Y r3 = r2.c()
            float r3 = r3.e()
            O.Y r1 = r2.c()
            float r1 = r1.f()
            float r3 = p425ui.j.g(r0, r3, r1)
            r2.e()
            O.o r2 = r2.f14172n
            O.InterfaceC1739b.b(r2, r3)
            return
    }

    public final O.Y<T> c() {
            r0 = this;
            z0.C0 r0 = r0.f14171m
            java.lang.Object r0 = r0.getValue()
            O.Y r0 = (O.Y) r0
            return r0
    }

    public final boolean d() {
            r1 = this;
            Sb.k0 r0 = r1.f14161b
            if (r0 == 0) goto L12
            Sb.o4 r0 = r1.f14162c
            if (r0 == 0) goto L12
            I.R0 r0 = r1.f14163d
            if (r0 == 0) goto L12
            I.y<java.lang.Float> r1 = r1.f14164e
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final float e() {
            r1 = this;
            z0.z0 r1 = r1.f14169j
            float r0 = r1.a()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L11
            java.lang.String r0 = "The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?"
            R.d.c(r0)
        L11:
            float r1 = r1.a()
            return r1
    }
}
