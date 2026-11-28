package Fh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Fh.a.h f4428a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Fh.a.g f4429b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Fh.a.d f4430c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Fh.a.e f4431d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Fh.a.j f4432e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Fh.a.f f4433f = null;

    /* JADX INFO: renamed from: Fh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0050a<T1, T2, R> implements Dh.g<java.lang.Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Dh.c<? super T1, ? super T2, ? extends R> f4434a;

        public C0050a(Dh.c<? super T1, ? super T2, ? extends R> r1) {
                r0 = this;
                r0.<init>()
                r0.f4434a = r1
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final java.lang.Object mo3apply(java.lang.Object[] r3) throws java.lang.Throwable {
                r2 = this;
                java.lang.Object[] r3 = (java.lang.Object[]) r3
                int r0 = r3.length
                r1 = 2
                if (r0 != r1) goto L13
                r0 = 0
                r0 = r3[r0]
                r1 = 1
                r3 = r3[r1]
                Dh.c<? super T1, ? super T2, ? extends R> r2 = r2.f4434a
                java.lang.Object r2 = r2.apply(r0, r3)
                return r2
            L13:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Array of size 2 expected but got "
                r0.<init>(r1)
                int r3 = r3.length
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                r2.<init>(r3)
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T1, T2, T3, R> implements Dh.g<java.lang.Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.metrics.e f4435a;

        public b(com.apple.android.music.metrics.e r1) {
                r0 = this;
                r0.<init>()
                r0.f4435a = r1
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final java.lang.Object mo3apply(java.lang.Object[] r4) throws java.lang.Throwable {
                r3 = this;
                java.lang.Object[] r4 = (java.lang.Object[]) r4
                int r0 = r4.length
                r1 = 3
                if (r0 != r1) goto L16
                r0 = 0
                r0 = r4[r0]
                r1 = 1
                r1 = r4[r1]
                r2 = 2
                r4 = r4[r2]
                com.apple.android.music.metrics.e r3 = r3.f4435a
                java.util.Map r3 = r3.a(r0, r1, r4)
                return r3
            L16:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Array of size 3 expected but got "
                r0.<init>(r1)
                int r4 = r4.length
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                r3.<init>(r4)
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T1, T2, T3, T4, R> implements Dh.g<java.lang.Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Dh.f<T1, T2, T3, T4, R> f4436a;

        public c(Dh.f<T1, T2, T3, T4, R> r1) {
                r0 = this;
                r0.<init>()
                r0.f4436a = r1
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final java.lang.Object mo3apply(java.lang.Object[] r5) throws java.lang.Throwable {
                r4 = this;
                java.lang.Object[] r5 = (java.lang.Object[]) r5
                int r0 = r5.length
                r1 = 4
                if (r0 != r1) goto L19
                r0 = 0
                r0 = r5[r0]
                r1 = 1
                r1 = r5[r1]
                r2 = 2
                r2 = r5[r2]
                r3 = 3
                r5 = r5[r3]
                Dh.f<T1, T2, T3, T4, R> r4 = r4.f4436a
                java.lang.Object r4 = r4.a(r0, r1, r2, r5)
                return r4
            L19:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Array of size 4 expected but got "
                r0.<init>(r1)
                int r5 = r5.length
                r0.append(r5)
                java.lang.String r5 = r0.toString()
                r4.<init>(r5)
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements Dh.a {
        @Override // Dh.a
        public final void run() {
                r0 = this;
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "EmptyAction"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements Dh.e<java.lang.Object> {
        @Override // Dh.e
        public final void accept(java.lang.Object r1) {
                r0 = this;
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "EmptyConsumer"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements java.lang.Runnable {
        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "EmptyRunnable"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements Dh.g<java.lang.Object, java.lang.Object> {
        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final java.lang.Object mo3apply(java.lang.Object r1) {
                r0 = this;
                return r1
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "IdentityFunction"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i<T, U> implements java.util.concurrent.Callable<U>, Dh.i<U>, Dh.g<T, U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Throwable f4437a;

        public i(java.lang.Throwable r1) {
                r0 = this;
                r0.<init>()
                r0.f4437a = r1
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final U mo3apply(T r1) {
                r0 = this;
                java.lang.Throwable r0 = r0.f4437a
                return r0
        }

        @Override // java.util.concurrent.Callable
        public final U call() {
                r0 = this;
                java.lang.Throwable r0 = r0.f4437a
                return r0
        }

        @Override // Dh.i
        public final U get() {
                r0 = this;
                java.lang.Throwable r0 = r0.f4437a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements Dh.e<java.lang.Throwable> {
        @Override // Dh.e
        public final void accept(java.lang.Throwable r3) throws java.lang.Throwable {
                r2 = this;
                java.lang.Throwable r3 = (java.lang.Throwable) r3
                Bh.d r2 = new Bh.d
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | "
                r0.<init>(r1)
                r0.append(r3)
                java.lang.String r0 = r0.toString()
                if (r3 == 0) goto L15
                goto L1a
            L15:
                java.lang.NullPointerException r3 = new java.lang.NullPointerException
                r3.<init>()
            L1a:
                r2.<init>(r0, r3)
                Vh.a.a(r2)
                return
        }
    }

    static {
            Fh.a$h r0 = new Fh.a$h
            r0.<init>()
            Fh.a.f4428a = r0
            Fh.a$g r0 = new Fh.a$g
            r0.<init>()
            Fh.a.f4429b = r0
            Fh.a$d r0 = new Fh.a$d
            r0.<init>()
            Fh.a.f4430c = r0
            Fh.a$e r0 = new Fh.a$e
            r0.<init>()
            Fh.a.f4431d = r0
            Fh.a$j r0 = new Fh.a$j
            r0.<init>()
            Fh.a.f4432e = r0
            Fh.a$f r0 = new Fh.a$f
            r0.<init>()
            Fh.a.f4433f = r0
            return
    }
}
