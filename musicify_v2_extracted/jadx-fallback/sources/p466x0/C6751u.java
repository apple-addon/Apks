package p466x0;

/* JADX INFO: renamed from: x0.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6751u implements O.InterfaceC1747e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p466x0.C6751u.a f82706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p466x0.C6752v<java.lang.Object> f82707b;

    /* JADX INFO: renamed from: x0.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements O.X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p466x0.C6752v<java.lang.Object> f82708a;

        public a(p466x0.C6752v<java.lang.Object> r1) {
                r0 = this;
                r0.<init>()
                r0.f82708a = r1
                return
        }

        @Override // O.X
        public final void a(float r2) {
                r1 = this;
                x0.v<java.lang.Object> r1 = r1.f82708a
                x0.s r0 = r1.f82721n
                float r1 = r1.f(r2)
                p466x0.InterfaceC6738i.b(r0, r1)
                return
        }
    }

    public C6751u(p466x0.C6752v<java.lang.Object> r2) {
            r1 = this;
            r1.<init>()
            r1.f82707b = r2
            x0.u$a r0 = new x0.u$a
            r0.<init>(r2)
            r1.f82706a = r0
            return
    }

    @Override // O.InterfaceC1747e0
    public final java.lang.Object a(K.O0 r3, O.C1743c0 r4, O.T.b r5) {
            r2 = this;
            x0.t r0 = new x0.t
            r1 = 0
            r0.<init>(r2, r4, r1)
            x0.v<java.lang.Object> r2 = r2.f82707b
            java.lang.Object r2 = r2.a(r3, r0, r5)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L11
            return r2
        L11:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
