package p506z0;

/* JADX INFO: renamed from: z0.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6965e implements p506z0.InterfaceC6983k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f86009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H0.c<p506z0.C6965e.a<?>> f86010b;

    /* JADX INFO: renamed from: z0.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<R> extends H0.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Nj.C1709l f86011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p308oi.l<? super java.lang.Long, ? extends R> f86012b;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // H0.c.a
        public final void a() {
                r1 = this;
                r0 = 0
                r1.f86012b = r0
                r1.f86011a = r0
                return
        }

        @Override // H0.c.a
        public final void b(java.lang.Throwable r1) {
                r0 = this;
                Nj.l r0 = r0.f86011a
                if (r0 == 0) goto Lb
                ai.q$a r1 = p020ai.r.a(r1)
                r0.resumeWith(r1)
            Lb:
                return
        }
    }

    /* JADX INFO: renamed from: z0.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6968f f86013a;

        public b(p506z0.InterfaceC6968f r1) {
                r0 = this;
                r0.<init>()
                r0.f86013a = r1
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Throwable r1) {
                r0 = this;
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                z0.f r0 = r0.f86013a
                r0.cancel()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public C6965e(p308oi.a<kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.f86009a = r1
            H0.c r1 = new H0.c
            r1.<init>()
            r0.f86010b = r1
            return
    }

    @Override // p108ei.e
    public final <R> R fold(R r1, p308oi.p<? super R, ? super ei.e.a, ? extends R> r2) {
            r0 = this;
            java.lang.Object r0 = r2.invoke(r1, r0)
            return r0
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> r1) {
            r0 = this;
            ei.e$a r0 = ei.e.a.C0675a.a(r0, r1)
            return r0
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.b(r0, r1)
            return r0
    }

    @Override // p506z0.InterfaceC6983k0
    public final <R> java.lang.Object o(p308oi.l<? super java.lang.Long, ? extends R> r3, kotlin.coroutines.Continuation<? super R> r4) {
            r2 = this;
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)
            r1 = 1
            r0.<init>(r1, r4)
            r0.s()
            z0.e$a r4 = new z0.e$a
            r4.<init>()
            r4.f86011a = r0
            r4.f86012b = r3
            oi.a<kotlin.Unit> r3 = r2.f86009a
            H0.c<z0.e$a<?>> r2 = r2.f86010b
            z0.f r2 = r2.a(r4, r3)
            z0.e$b r3 = new z0.e$b
            r3.<init>(r2)
            r0.u(r3)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            return r0
    }
}
