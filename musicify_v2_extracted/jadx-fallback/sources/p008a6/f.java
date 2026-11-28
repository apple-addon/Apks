package p008a6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements p008a6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wk.t f28818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p008a6.b f28819b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a6.b.a f28820a;

        public a(a6.b.a r1) {
                r0 = this;
                r0.<init>()
                r0.f28820a = r1
                return
        }

        public final a6.f.b a() {
                r2 = this;
                a6.b$a r2 = r2.f28820a
                a6.b r0 = r2.f28799d
                monitor-enter(r0)
                r1 = 1
                r2.a(r1)     // Catch: java.lang.Throwable -> L1c
                a6.b$b r2 = r2.f28796a     // Catch: java.lang.Throwable -> L1c
                java.lang.String r2 = r2.f28800a     // Catch: java.lang.Throwable -> L1c
                a6.b$c r2 = r0.c(r2)     // Catch: java.lang.Throwable -> L1c
                monitor-exit(r0)
                if (r2 == 0) goto L1a
                a6.f$b r0 = new a6.f$b
                r0.<init>(r2)
                return r0
            L1a:
                r2 = 0
                return r2
            L1c:
                r2 = move-exception
                monitor-exit(r0)
                throw r2
        }

        public final wk.z b() {
                r1 = this;
                a6.b$a r1 = r1.f28820a
                r0 = 0
                wk.z r1 = r1.b(r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements a6.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a6.b.c f28821a;

        public b(a6.b.c r1) {
                r0 = this;
                r0.<init>()
                r0.f28821a = r1
                return
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
                r0 = this;
                a6.b$c r0 = r0.f28821a
                r0.close()
                return
        }

        @Override // a6.a.b
        public final wk.z getData() {
                r1 = this;
                a6.b$c r1 = r1.f28821a
                boolean r0 = r1.f28810b
                if (r0 != 0) goto L12
                a6.b$b r1 = r1.f28809a
                java.util.ArrayList<wk.z> r1 = r1.f28802c
                r0 = 1
                java.lang.Object r1 = r1.get(r0)
                wk.z r1 = (wk.z) r1
                return r1
            L12:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "snapshot is closed"
                r1.<init>(r0)
                throw r1
        }

        @Override // a6.a.b
        public final wk.z getMetadata() {
                r1 = this;
                a6.b$c r1 = r1.f28821a
                boolean r0 = r1.f28810b
                if (r0 != 0) goto L12
                a6.b$b r1 = r1.f28809a
                java.util.ArrayList<wk.z> r1 = r1.f28802c
                r0 = 0
                java.lang.Object r1 = r1.get(r0)
                wk.z r1 = (wk.z) r1
                return r1
            L12:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "snapshot is closed"
                r1.<init>(r0)
                throw r1
        }

        @Override // a6.a.b
        public final a6.f.a r0() {
                r1 = this;
                a6.b$c r1 = r1.f28821a
                a6.b r0 = r1.f28811c
                monitor-enter(r0)
                r1.close()     // Catch: java.lang.Throwable -> L1b
                a6.b$b r1 = r1.f28809a     // Catch: java.lang.Throwable -> L1b
                java.lang.String r1 = r1.f28800a     // Catch: java.lang.Throwable -> L1b
                a6.b$a r1 = r0.b(r1)     // Catch: java.lang.Throwable -> L1b
                monitor-exit(r0)
                if (r1 == 0) goto L19
                a6.f$a r0 = new a6.f$a
                r0.<init>(r1)
                return r0
            L19:
                r1 = 0
                return r1
            L1b:
                r1 = move-exception
                monitor-exit(r0)
                throw r1
        }
    }

    public f(long r7, Xj.b r9, wk.t r10, wk.z r11) {
            r6 = this;
            r6.<init>()
            r6.f28818a = r10
            a6.b r0 = new a6.b
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r3, r4, r5)
            r6.f28819b = r0
            return
    }

    @Override // p008a6.a
    public final a6.f.a a(java.lang.String r2) {
            r1 = this;
            wk.i r0 = wk.C6719i.f82416d
            wk.i r2 = wk.C6719i.a.c(r2)
            java.lang.String r0 = "SHA-256"
            wk.i r2 = r2.g(r0)
            java.lang.String r2 = r2.o()
            a6.b r1 = r1.f28819b
            a6.b$a r1 = r1.b(r2)
            if (r1 == 0) goto L1e
            a6.f$a r2 = new a6.f$a
            r2.<init>(r1)
            return r2
        L1e:
            r1 = 0
            return r1
    }

    @Override // p008a6.a
    public final a6.f.b b(java.lang.String r2) {
            r1 = this;
            wk.i r0 = wk.C6719i.f82416d
            wk.i r2 = wk.C6719i.a.c(r2)
            java.lang.String r0 = "SHA-256"
            wk.i r2 = r2.g(r0)
            java.lang.String r2 = r2.o()
            a6.b r1 = r1.f28819b
            a6.b$c r1 = r1.c(r2)
            if (r1 == 0) goto L1e
            a6.f$b r2 = new a6.f$b
            r2.<init>(r1)
            return r2
        L1e:
            r1 = 0
            return r1
    }

    @Override // p008a6.a
    public final wk.l c() {
            r0 = this;
            wk.t r0 = r0.f28818a
            return r0
    }
}
