package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends Ak.InterfaceC0951e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.Executor f662a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Ak.InterfaceC0950d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.concurrent.Executor f663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ak.InterfaceC0950d<T> f664b;

        /* JADX INFO: renamed from: Ak.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0008a implements Ak.InterfaceC0952f<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Ak.InterfaceC0952f f665a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Ak.l.a f666b;

            public C0008a(Ak.l.a r1, Ak.InterfaceC0952f r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f666b = r1
                    r0.f665a = r2
                    return
            }

            @Override // Ak.InterfaceC0952f
            public final void c(Ak.InterfaceC0950d<T> r4, java.lang.Throwable r5) {
                    r3 = this;
                    Ak.l$a r4 = r3.f666b
                    java.util.concurrent.Executor r4 = r4.f663a
                    Ak.k r0 = new Ak.k
                    Ak.f r1 = r3.f665a
                    r2 = 0
                    r0.<init>(r3, r1, r5, r2)
                    r4.execute(r0)
                    return
            }

            @Override // Ak.InterfaceC0952f
            public final void g(Ak.InterfaceC0950d<T> r3, Ak.E<T> r4) {
                    r2 = this;
                    Ak.l$a r3 = r2.f666b
                    java.util.concurrent.Executor r3 = r3.f663a
                    Ak.j r0 = new Ak.j
                    Ak.f r1 = r2.f665a
                    r0.<init>(r2, r1, r4)
                    r3.execute(r0)
                    return
            }
        }

        public a(java.util.concurrent.Executor r1, Ak.InterfaceC0950d<T> r2) {
                r0 = this;
                r0.<init>()
                r0.f663a = r1
                r0.f664b = r2
                return
        }

        @Override // Ak.InterfaceC0950d
        public final boolean L() {
                r0 = this;
                Ak.d<T> r0 = r0.f664b
                boolean r0 = r0.L()
                return r0
        }

        @Override // Ak.InterfaceC0950d
        public final void cancel() {
                r0 = this;
                Ak.d<T> r0 = r0.f664b
                r0.cancel()
                return
        }

        @Override // Ak.InterfaceC0950d
        public final Ak.InterfaceC0950d<T> clone() {
                r2 = this;
                Ak.l$a r0 = new Ak.l$a
                Ak.d<T> r1 = r2.f664b
                Ak.d r1 = r1.clone()
                java.util.concurrent.Executor r2 = r2.f663a
                r0.<init>(r2, r1)
                return r0
        }

        /* JADX INFO: renamed from: clone, reason: collision with other method in class */
        public final /* bridge */ /* synthetic */ java.lang.Object m0clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                Ak.d r0 = r0.clone()
                return r0
        }

        @Override // Ak.InterfaceC0950d
        public final Ak.E<T> d() throws java.io.IOException {
                r0 = this;
                Ak.d<T> r0 = r0.f664b
                Ak.E r0 = r0.d()
                return r0
        }

        @Override // Ak.InterfaceC0950d
        public final boolean isCanceled() {
                r0 = this;
                Ak.d<T> r0 = r0.f664b
                boolean r0 = r0.isCanceled()
                return r0
        }

        @Override // Ak.InterfaceC0950d
        public final void l0(Ak.InterfaceC0952f<T> r2) {
                r1 = this;
                Ak.l$a$a r0 = new Ak.l$a$a
                r0.<init>(r1, r2)
                Ak.d<T> r1 = r1.f664b
                r1.l0(r0)
                return
        }

        @Override // Ak.InterfaceC0950d
        public final jk.A u() {
                r0 = this;
                Ak.d<T> r0 = r0.f664b
                jk.A r0 = r0.u()
                return r0
        }
    }

    public l(java.util.concurrent.Executor r1) {
            r0 = this;
            r0.<init>()
            r0.f662a = r1
            return
    }

    @Override // Ak.InterfaceC0951e.a
    public final Ak.InterfaceC0951e a(java.lang.reflect.Type r4, java.lang.annotation.Annotation[] r5) {
            r3 = this;
            java.lang.Class r0 = Ak.K.e(r4)
            java.lang.Class<Ak.d> r1 = Ak.InterfaceC0950d.class
            r2 = 0
            if (r0 == r1) goto La
            return r2
        La:
            boolean r0 = r4 instanceof java.lang.reflect.ParameterizedType
            if (r0 == 0) goto L26
            r0 = 0
            java.lang.reflect.ParameterizedType r4 = (java.lang.reflect.ParameterizedType) r4
            java.lang.reflect.Type r4 = Ak.K.d(r0, r4)
            java.lang.Class<Ak.I> r0 = Ak.I.class
            boolean r5 = Ak.K.h(r0, r5)
            if (r5 == 0) goto L1e
            goto L20
        L1e:
            java.util.concurrent.Executor r2 = r3.f662a
        L20:
            Ak.i r3 = new Ak.i
            r3.<init>(r4, r2)
            return r3
        L26:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Call return type must be parameterized as Call<Foo> or Call<? extends Foo>"
            r3.<init>(r4)
            throw r3
    }
}
