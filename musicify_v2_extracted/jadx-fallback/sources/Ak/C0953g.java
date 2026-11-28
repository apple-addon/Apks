package Ak;

/* JADX INFO: renamed from: Ak.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.TargetApi(24)
@org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
public final class C0953g extends Ak.InterfaceC0951e.a {

    /* JADX INFO: renamed from: Ak.g$a */
    /* JADX INFO: compiled from: MusicApp */
    @org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
    public static final class a<R> implements Ak.InterfaceC0951e<R, java.util.concurrent.CompletableFuture<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Type f648a;

        /* JADX INFO: renamed from: Ak.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
        public class C0007a implements Ak.InterfaceC0952f<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Ak.C0953g.b f649a;

            public C0007a(Ak.C0953g.b r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f649a = r1
                    return
            }

            @Override // Ak.InterfaceC0952f
            public final void c(Ak.InterfaceC0950d<R> r1, java.lang.Throwable r2) {
                    r0 = this;
                    Ak.g$b r0 = r0.f649a
                    r0.completeExceptionally(r2)
                    return
            }

            @Override // Ak.InterfaceC0952f
            public final void g(Ak.InterfaceC0950d<R> r1, Ak.E<R> r2) {
                    r0 = this;
                    jk.D r1 = r2.f622a
                    boolean r1 = r1.c()
                    Ak.g$b r0 = r0.f649a
                    if (r1 == 0) goto L10
                    T r1 = r2.f623b
                    r0.complete(r1)
                    return
                L10:
                    Ak.n r1 = new Ak.n
                    r1.<init>(r2)
                    r0.completeExceptionally(r1)
                    return
            }
        }

        public a(java.lang.reflect.Type r1) {
                r0 = this;
                r0.<init>()
                r0.f648a = r1
                return
        }

        @Override // Ak.InterfaceC0951e
        public final java.lang.reflect.Type a() {
                r0 = this;
                java.lang.reflect.Type r0 = r0.f648a
                return r0
        }

        @Override // Ak.InterfaceC0951e
        public final java.lang.Object b(Ak.v r2) {
                r1 = this;
                Ak.g$b r1 = new Ak.g$b
                r1.<init>(r2)
                Ak.g$a$a r0 = new Ak.g$a$a
                r0.<init>(r1)
                r2.l0(r0)
                return r1
        }
    }

    /* JADX INFO: renamed from: Ak.g$b */
    /* JADX INFO: compiled from: MusicApp */
    @org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
    public static final class b<T> extends java.util.concurrent.CompletableFuture<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ak.v f650a;

        public b(Ak.v r1) {
                r0 = this;
                r0.<init>()
                r0.f650a = r1
                return
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public final boolean cancel(boolean r2) {
                r1 = this;
                if (r2 == 0) goto L7
                Ak.v r0 = r1.f650a
                r0.cancel()
            L7:
                boolean r1 = super.cancel(r2)
                return r1
        }
    }

    /* JADX INFO: renamed from: Ak.g$c */
    /* JADX INFO: compiled from: MusicApp */
    @org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
    public static final class c<R> implements Ak.InterfaceC0951e<R, java.util.concurrent.CompletableFuture<Ak.E<R>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Type f651a;

        /* JADX INFO: renamed from: Ak.g$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
        public class a implements Ak.InterfaceC0952f<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Ak.C0953g.b f652a;

            public a(Ak.C0953g.b r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f652a = r1
                    return
            }

            @Override // Ak.InterfaceC0952f
            public final void c(Ak.InterfaceC0950d<R> r1, java.lang.Throwable r2) {
                    r0 = this;
                    Ak.g$b r0 = r0.f652a
                    r0.completeExceptionally(r2)
                    return
            }

            @Override // Ak.InterfaceC0952f
            public final void g(Ak.InterfaceC0950d<R> r1, Ak.E<R> r2) {
                    r0 = this;
                    Ak.g$b r0 = r0.f652a
                    r0.complete(r2)
                    return
            }
        }

        public c(java.lang.reflect.Type r1) {
                r0 = this;
                r0.<init>()
                r0.f651a = r1
                return
        }

        @Override // Ak.InterfaceC0951e
        public final java.lang.reflect.Type a() {
                r0 = this;
                java.lang.reflect.Type r0 = r0.f651a
                return r0
        }

        @Override // Ak.InterfaceC0951e
        public final java.lang.Object b(Ak.v r2) {
                r1 = this;
                Ak.g$b r1 = new Ak.g$b
                r1.<init>(r2)
                Ak.g$c$a r0 = new Ak.g$c$a
                r0.<init>(r1)
                r2.l0(r0)
                return r1
        }
    }

    @Override // Ak.InterfaceC0951e.a
    public final Ak.InterfaceC0951e a(java.lang.reflect.Type r2, java.lang.annotation.Annotation[] r3) {
            r1 = this;
            java.lang.Class r1 = Ak.K.e(r2)
            java.lang.Class<java.util.concurrent.CompletableFuture> r3 = java.util.concurrent.CompletableFuture.class
            if (r1 == r3) goto La
            r1 = 0
            return r1
        La:
            boolean r1 = r2 instanceof java.lang.reflect.ParameterizedType
            if (r1 == 0) goto L3b
            java.lang.reflect.ParameterizedType r2 = (java.lang.reflect.ParameterizedType) r2
            r1 = 0
            java.lang.reflect.Type r2 = Ak.K.d(r1, r2)
            java.lang.Class r3 = Ak.K.e(r2)
            java.lang.Class<Ak.E> r0 = Ak.E.class
            if (r3 == r0) goto L23
            Ak.g$a r1 = new Ak.g$a
            r1.<init>(r2)
            return r1
        L23:
            boolean r3 = r2 instanceof java.lang.reflect.ParameterizedType
            if (r3 == 0) goto L33
            java.lang.reflect.ParameterizedType r2 = (java.lang.reflect.ParameterizedType) r2
            java.lang.reflect.Type r1 = Ak.K.d(r1, r2)
            Ak.g$c r2 = new Ak.g$c
            r2.<init>(r1)
            return r2
        L33:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Response must be parameterized as Response<Foo> or Response<? extends Foo>"
            r1.<init>(r2)
            throw r1
        L3b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>"
            r1.<init>(r2)
            throw r1
    }
}
