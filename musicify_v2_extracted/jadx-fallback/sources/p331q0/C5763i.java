package p331q0;

/* JADX INFO: renamed from: q0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5763i implements O.InterfaceC1747e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p331q0.C5763i.a f69193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p331q0.C5765j<java.lang.Object> f69194b;

    /* JADX INFO: renamed from: q0.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements O.X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p331q0.C5765j<java.lang.Object> f69195a;

        public a(p331q0.C5765j<java.lang.Object> r1) {
                r0 = this;
                r0.<init>()
                r0.f69195a = r1
                return
        }

        @Override // O.X
        public final void a(float r4) {
                r3 = this;
                q0.j<java.lang.Object> r3 = r3.f69195a
                q0.g r0 = r3.f69211k
                z0.z0 r1 = r3.f69207g
                float r2 = r1.a()
                boolean r2 = java.lang.Float.isNaN(r2)
                if (r2 == 0) goto L12
                r1 = 0
                goto L16
            L12:
                float r1 = r1.a()
            L16:
                float r1 = r1 + r4
                q0.J r4 = r3.b()
                float r4 = r4.d()
                q0.J r3 = r3.b()
                float r3 = r3.e()
                float r3 = p425ui.j.g(r1, r4, r3)
                r4 = 0
                q0.j<java.lang.Object> r0 = r0.f69174a
                z0.z0 r1 = r0.f69207g
                r1.o(r3)
                z0.z0 r3 = r0.f69208h
                r3.o(r4)
                return
        }
    }

    public C5763i(p331q0.C5765j<java.lang.Object> r2) {
            r1 = this;
            r1.<init>()
            r1.f69194b = r2
            q0.i$a r0 = new q0.i$a
            r0.<init>(r2)
            r1.f69193a = r0
            return
    }

    @Override // O.InterfaceC1747e0
    public final java.lang.Object a(K.O0 r3, O.C1743c0 r4, O.T.b r5) {
            r2 = this;
            q0.h r0 = new q0.h
            r1 = 0
            r0.<init>(r2, r4, r1)
            q0.j<java.lang.Object> r2 = r2.f69194b
            java.lang.Object r2 = r2.a(r3, r0, r5)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L11
            return r2
        L11:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
