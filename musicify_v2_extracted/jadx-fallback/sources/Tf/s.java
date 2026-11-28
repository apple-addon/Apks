package Tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<T> implements Tf.r<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Tf.r<T> f21508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile transient boolean f21509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public transient T f21510c;

        public a(Tf.r<T> r1) {
                r0 = this;
                r0.<init>()
                r0.f21508a = r1
                return
        }

        @Override // Tf.r
        public final T get() {
                r2 = this;
                boolean r0 = r2.f21509b
                if (r0 != 0) goto L1c
                monitor-enter(r2)
                boolean r0 = r2.f21509b     // Catch: java.lang.Throwable -> L16
                if (r0 != 0) goto L18
                Tf.r<T> r0 = r2.f21508a     // Catch: java.lang.Throwable -> L16
                java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L16
                r2.f21510c = r0     // Catch: java.lang.Throwable -> L16
                r1 = 1
                r2.f21509b = r1     // Catch: java.lang.Throwable -> L16
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
                return r0
            L16:
                r0 = move-exception
                goto L1a
            L18:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
                goto L1c
            L1a:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
                throw r0
            L1c:
                T r2 = r2.f21510c
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                boolean r0 = r2.f21509b
                if (r0 == 0) goto L27
                T r2 = r2.f21510c
                java.lang.String r2 = java.lang.String.valueOf(r2)
                int r0 = r2.length()
                int r0 = r0 + 25
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r0)
                java.lang.String r0 = "<supplier that returned "
                r1.append(r0)
                r1.append(r2)
                java.lang.String r2 = ">"
                r1.append(r2)
                java.lang.String r2 = r1.toString()
                goto L29
            L27:
                Tf.r<T> r2 = r2.f21508a
            L29:
                java.lang.String r2 = java.lang.String.valueOf(r2)
                int r0 = r2.length()
                int r0 = r0 + 19
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r0)
                java.lang.String r0 = "Suppliers.memoize("
                r1.append(r0)
                r1.append(r2)
                java.lang.String r2 = ")"
                r1.append(r2)
                java.lang.String r2 = r1.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<T> implements Tf.r<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile Tf.r<T> f21511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f21512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f21513c;

        @Override // Tf.r
        public final T get() {
                r2 = this;
                boolean r0 = r2.f21512b
                if (r0 != 0) goto L22
                monitor-enter(r2)
                boolean r0 = r2.f21512b     // Catch: java.lang.Throwable -> L1c
                if (r0 != 0) goto L1e
                Tf.r<T> r0 = r2.f21511a     // Catch: java.lang.Throwable -> L1c
                java.util.Objects.requireNonNull(r0)     // Catch: java.lang.Throwable -> L1c
                java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L1c
                r2.f21513c = r0     // Catch: java.lang.Throwable -> L1c
                r1 = 1
                r2.f21512b = r1     // Catch: java.lang.Throwable -> L1c
                r1 = 0
                r2.f21511a = r1     // Catch: java.lang.Throwable -> L1c
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
                return r0
            L1c:
                r0 = move-exception
                goto L20
            L1e:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
                goto L22
            L20:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
                throw r0
            L22:
                T r2 = r2.f21513c
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                Tf.r<T> r0 = r2.f21511a
                if (r0 != 0) goto L26
                T r2 = r2.f21513c
                java.lang.String r2 = java.lang.String.valueOf(r2)
                int r0 = r2.length()
                int r0 = r0 + 25
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r0)
                java.lang.String r0 = "<supplier that returned "
                r1.append(r0)
                r1.append(r2)
                java.lang.String r2 = ">"
                r1.append(r2)
                java.lang.String r0 = r1.toString()
            L26:
                java.lang.String r2 = java.lang.String.valueOf(r0)
                int r0 = r2.length()
                int r0 = r0 + 19
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r0)
                java.lang.String r0 = "Suppliers.memoize("
                r1.append(r0)
                r1.append(r2)
                java.lang.String r2 = ")"
                r1.append(r2)
                java.lang.String r2 = r1.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c<T> implements Tf.r<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f21514a;

        public c(T r1) {
                r0 = this;
                r0.<init>()
                r0.f21514a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof Tf.s.c
                if (r0 == 0) goto Lf
                Tf.s$c r2 = (Tf.s.c) r2
                T r1 = r1.f21514a
                T r2 = r2.f21514a
                boolean r1 = p242la.C5335f0.r(r1, r2)
                return r1
            Lf:
                r1 = 0
                return r1
        }

        @Override // Tf.r
        public final T get() {
                r0 = this;
                T r0 = r0.f21514a
                return r0
        }

        public final int hashCode() {
                r0 = this;
                T r0 = r0.f21514a
                java.lang.Object[] r0 = new java.lang.Object[]{r0}
                int r0 = java.util.Arrays.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                T r2 = r2.f21514a
                java.lang.String r2 = java.lang.String.valueOf(r2)
                int r0 = r2.length()
                int r0 = r0 + 22
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r0)
                java.lang.String r0 = "Suppliers.ofInstance("
                r1.append(r0)
                r1.append(r2)
                java.lang.String r2 = ")"
                r1.append(r2)
                java.lang.String r2 = r1.toString()
                return r2
        }
    }

    public static <T> Tf.r<T> a(Tf.r<T> r1) {
            boolean r0 = r1 instanceof Tf.s.b
            if (r0 != 0) goto L1b
            boolean r0 = r1 instanceof Tf.s.a
            if (r0 == 0) goto L9
            return r1
        L9:
            boolean r0 = r1 instanceof java.io.Serializable
            if (r0 == 0) goto L13
            Tf.s$a r0 = new Tf.s$a
            r0.<init>(r1)
            return r0
        L13:
            Tf.s$b r0 = new Tf.s$b
            r0.<init>()
            r0.f21511a = r1
            return r0
        L1b:
            return r1
    }
}
