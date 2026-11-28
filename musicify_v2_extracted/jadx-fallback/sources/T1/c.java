package T1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f20781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public T1.c.d<T> f20782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T1.f<java.lang.Void> f20783c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f20784d;

        public a() {
                r1 = this;
                r1.<init>()
                T1.f r0 = new T1.f
                r0.<init>()
                r1.f20783c = r0
                return
        }

        public final void a(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                r1.f20784d = r0
                T1.c$d<T> r0 = r1.f20782b
                if (r0 == 0) goto L16
                T1.c$d$a r0 = r0.f20786b
                boolean r2 = r0.u(r2)
                if (r2 == 0) goto L16
                r2 = 0
                r1.f20781a = r2
                r1.f20782b = r2
                r1.f20783c = r2
            L16:
                return
        }

        public final void b() {
                r2 = this;
                r0 = 1
                r2.f20784d = r0
                T1.c$d<T> r1 = r2.f20782b
                if (r1 == 0) goto L16
                T1.c$d$a r1 = r1.f20786b
                boolean r0 = r1.cancel(r0)
                if (r0 == 0) goto L16
                r0 = 0
                r2.f20781a = r0
                r2.f20782b = r0
                r2.f20783c = r0
            L16:
                return
        }

        public final void c(java.lang.Throwable r2) {
                r1 = this;
                r0 = 1
                r1.f20784d = r0
                T1.c$d<T> r0 = r1.f20782b
                if (r0 == 0) goto L16
                T1.c$d$a r0 = r0.f20786b
                boolean r2 = r0.v(r2)
                if (r2 == 0) goto L16
                r2 = 0
                r1.f20781a = r2
                r1.f20782b = r2
                r1.f20783c = r2
            L16:
                return
        }

        public final void finalize() {
                r4 = this;
                T1.c$d<T> r0 = r4.f20782b
                if (r0 == 0) goto L24
                T1.c$d$a r0 = r0.f20786b
                boolean r1 = r0.isDone()
                if (r1 != 0) goto L24
                T1.c$b r1 = new T1.c$b
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "The completer object was garbage collected - this future would otherwise never complete. The tag was: "
                r2.<init>(r3)
                java.lang.Object r3 = r4.f20781a
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                r0.v(r1)
            L24:
                boolean r0 = r4.f20784d
                if (r0 != 0) goto L30
                T1.f<java.lang.Void> r4 = r4.f20783c
                if (r4 == 0) goto L30
                r0 = 0
                r4.u(r0)
            L30:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends java.lang.Throwable {
        @Override // java.lang.Throwable
        public final synchronized java.lang.Throwable fillInStackTrace() {
                r0 = this;
                monitor-enter(r0)
                monitor-exit(r0)
                return r0
        }
    }

    /* JADX INFO: renamed from: T1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0208c<T> {
        java.lang.Object g(T1.c.a<T> r1) throws java.lang.Exception;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> implements Zf.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.ref.WeakReference<T1.c.a<T>> f20785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T1.c.d.a f20786b;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends T1.b<T> {

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ T1.c.d f20787h;

            public a(T1.c.d r1) {
                    r0 = this;
                    r0.f20787h = r1
                    r0.<init>()
                    return
            }

            @Override // T1.b
            public final java.lang.String s() {
                    r2 = this;
                    T1.c$d r2 = r2.f20787h
                    java.lang.ref.WeakReference<T1.c$a<T>> r2 = r2.f20785a
                    java.lang.Object r2 = r2.get()
                    T1.c$a r2 = (T1.c.a) r2
                    if (r2 != 0) goto Lf
                    java.lang.String r2 = "Completer object has been garbage collected, future will fail soon"
                    return r2
                Lf:
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "tag=["
                    r0.<init>(r1)
                    java.lang.Object r2 = r2.f20781a
                    r0.append(r2)
                    java.lang.String r2 = "]"
                    r0.append(r2)
                    java.lang.String r2 = r0.toString()
                    return r2
            }
        }

        public d(T1.c.a<T> r2) {
                r1 = this;
                r1.<init>()
                T1.c$d$a r0 = new T1.c$d$a
                r0.<init>(r1)
                r1.f20786b = r0
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r2)
                r1.f20785a = r0
                return
        }

        @Override // java.util.concurrent.Future
        public final boolean cancel(boolean r2) {
                r1 = this;
                java.lang.ref.WeakReference<T1.c$a<T>> r0 = r1.f20785a
                java.lang.Object r0 = r0.get()
                T1.c$a r0 = (T1.c.a) r0
                T1.c$d$a r1 = r1.f20786b
                boolean r1 = r1.cancel(r2)
                if (r1 == 0) goto L1c
                if (r0 == 0) goto L1c
                r2 = 0
                r0.f20781a = r2
                r0.f20782b = r2
                T1.f<java.lang.Void> r0 = r0.f20783c
                r0.u(r2)
            L1c:
                return r1
        }

        @Override // java.util.concurrent.Future
        public final T get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
                r0 = this;
                T1.c$d$a r0 = r0.f20786b
                java.lang.Object r0 = r0.get()
                return r0
        }

        @Override // java.util.concurrent.Future
        public final T get(long r1, java.util.concurrent.TimeUnit r3) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
                r0 = this;
                T1.c$d$a r0 = r0.f20786b
                java.lang.Object r0 = r0.get(r1, r3)
                return r0
        }

        @Override // java.util.concurrent.Future
        public final boolean isCancelled() {
                r0 = this;
                T1.c$d$a r0 = r0.f20786b
                java.lang.Object r0 = r0.f20761a
                boolean r0 = r0 instanceof T1.b.C0207b
                return r0
        }

        @Override // java.util.concurrent.Future
        public final boolean isDone() {
                r0 = this;
                T1.c$d$a r0 = r0.f20786b
                boolean r0 = r0.isDone()
                return r0
        }

        @Override // Zf.q
        public final void o(java.lang.Runnable r1, java.util.concurrent.Executor r2) {
                r0 = this;
                T1.c$d$a r0 = r0.f20786b
                r0.o(r1, r2)
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                T1.c$d$a r0 = r0.f20786b
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    public static T1.c.d a(T1.c.InterfaceC0208c r3) {
            T1.c$a r0 = new T1.c$a
            r0.<init>()
            T1.c$d r1 = new T1.c$d
            r1.<init>(r0)
            r0.f20782b = r1
            java.lang.Class r2 = r3.getClass()
            r0.f20781a = r2
            java.lang.Object r3 = r3.g(r0)     // Catch: java.lang.Exception -> L1b
            if (r3 == 0) goto L21
            r0.f20781a = r3     // Catch: java.lang.Exception -> L1b
            return r1
        L1b:
            r3 = move-exception
            T1.c$d$a r0 = r1.f20786b
            r0.v(r3)
        L21:
            return r1
    }
}
