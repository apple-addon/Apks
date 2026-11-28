package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p1 implements O.e1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final L0.u f9758j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.A0 f9759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.A0 f9760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.A0 f9761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Q.l f9762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.A0 f9763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final O.D f9765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.M f9766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p506z0.M f9767i;

    static {
            K.o1 r0 = new K.o1
            r1 = 0
            r0.<init>(r1)
            I.b1 r1 = new I.b1
            r2 = 1
            r1.<init>(r2)
            L0.u r2 = new L0.u
            r2.<init>(r0, r1)
            K.p1.f9758j = r2
            return
    }

    public p1(int r2) {
            r1 = this;
            r1.<init>()
            z0.A0 r0 = new z0.A0
            r0.<init>(r2)
            r1.f9759a = r0
            z0.A0 r2 = new z0.A0
            r0 = 0
            r2.<init>(r0)
            r1.f9760b = r2
            z0.A0 r2 = new z0.A0
            r2.<init>(r0)
            r1.f9761c = r2
            Q.l r2 = new Q.l
            r2.<init>()
            r1.f9762d = r2
            z0.A0 r2 = new z0.A0
            r0 = 2147483647(0x7fffffff, float:NaN)
            r2.<init>(r0)
            r1.f9763e = r2
            K.n1 r2 = new K.n1
            r0 = 0
            r2.<init>(r1, r0)
            O.D r0 = new O.D
            r0.<init>(r2)
            r1.f9765g = r0
            Aa.f r2 = new Aa.f
            r0 = 2
            r2.<init>(r1, r0)
            z0.M r2 = C4.f.f(r2)
            r1.f9766h = r2
            Ba.A r2 = new Ba.A
            r2.<init>(r1, r0)
            z0.M r2 = C4.f.f(r2)
            r1.f9767i = r2
            return
    }

    @Override // O.e1
    public final java.lang.Object a(K.O0 r1, p308oi.p<? super O.O0, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            O.D r0 = r0.f9765g
            java.lang.Object r0 = r0.a(r1, r2, r3)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto Lb
            return r0
        Lb:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // O.e1
    public final boolean b() {
            r0 = this;
            O.D r0 = r0.f9765g
            boolean r0 = r0.b()
            return r0
    }

    @Override // O.e1
    public final boolean c() {
            r0 = this;
            z0.M r0 = r0.f9767i
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // O.e1
    public final boolean d() {
            r0 = this;
            z0.M r0 = r0.f9766h
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // O.e1
    public final float e(float r1) {
            r0 = this;
            O.D r0 = r0.f9765g
            float r0 = r0.e(r1)
            return r0
    }

    public final void f(int r5) {
            r4 = this;
            z0.A0 r0 = r4.f9759a
            z0.A0 r4 = r4.f9763e
            r4.f(r5)
            M0.g r4 = M0.g.a.a()
            if (r4 == 0) goto L12
            oi.l r1 = r4.e()
            goto L13
        L12:
            r1 = 0
        L13:
            M0.g r2 = M0.g.a.b(r4)
            int r3 = r0.p()     // Catch: java.lang.Throwable -> L26
            if (r3 <= r5) goto L20
            r0.f(r5)     // Catch: java.lang.Throwable -> L26
        L20:
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L26
            M0.g.a.d(r4, r2, r1)
            return
        L26:
            r5 = move-exception
            M0.g.a.d(r4, r2, r1)
            throw r5
    }
}
