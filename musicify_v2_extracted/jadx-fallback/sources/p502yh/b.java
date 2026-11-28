package p502yh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p522zh.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Handler f85637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f85638d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends zh.l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Handler f85639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f85640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f85641c;

        public a(android.os.Handler r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f85639a = r1
                r0.f85640b = r2
                return
        }

        @Override // zh.l.b
        @android.annotation.SuppressLint({"NewApi"})
        public final Ah.b c(java.lang.Runnable r3, long r4, java.util.concurrent.TimeUnit r6) {
                r2 = this;
                if (r6 == 0) goto L34
                boolean r0 = r2.f85641c
                if (r0 == 0) goto L9
                Eh.c r2 = Eh.c.INSTANCE
                return r2
            L9:
                yh.b$b r0 = new yh.b$b
                android.os.Handler r1 = r2.f85639a
                r0.<init>(r1, r3)
                android.os.Message r3 = android.os.Message.obtain(r1, r0)
                r3.obj = r2
                boolean r1 = r2.f85640b
                if (r1 == 0) goto L1e
                r1 = 1
                r3.setAsynchronous(r1)
            L1e:
                android.os.Handler r1 = r2.f85639a
                long r4 = r6.toMillis(r4)
                r1.sendMessageDelayed(r3, r4)
                boolean r3 = r2.f85641c
                if (r3 == 0) goto L33
                android.os.Handler r2 = r2.f85639a
                r2.removeCallbacks(r0)
                Eh.c r2 = Eh.c.INSTANCE
                return r2
            L33:
                return r0
            L34:
                java.lang.NullPointerException r2 = new java.lang.NullPointerException
                java.lang.String r3 = "unit == null"
                r2.<init>(r3)
                throw r2
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                r0 = 1
                r1.f85641c = r0
                android.os.Handler r0 = r1.f85639a
                r0.removeCallbacksAndMessages(r1)
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                boolean r0 = r0.f85641c
                return r0
        }
    }

    /* JADX INFO: renamed from: yh.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC0910b implements java.lang.Runnable, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Handler f85642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Runnable f85643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f85644c;

        public RunnableC0910b(android.os.Handler r1, java.lang.Runnable r2) {
                r0 = this;
                r0.<init>()
                r0.f85642a = r1
                r0.f85643b = r2
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                android.os.Handler r0 = r1.f85642a
                r0.removeCallbacks(r1)
                r0 = 1
                r1.f85644c = r0
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                boolean r0 = r0.f85644c
                return r0
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                java.lang.Runnable r0 = r0.f85643b     // Catch: java.lang.Throwable -> L6
                r0.run()     // Catch: java.lang.Throwable -> L6
                return
            L6:
                r0 = move-exception
                Vh.a.a(r0)
                return
        }
    }

    public b(android.os.Handler r1) {
            r0 = this;
            r0.<init>()
            r0.f85637c = r1
            r1 = 1
            r0.f85638d = r1
            return
    }

    @Override // p522zh.l
    public final zh.l.b b() {
            r2 = this;
            yh.b$a r0 = new yh.b$a
            android.os.Handler r1 = r2.f85637c
            boolean r2 = r2.f85638d
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p522zh.l
    @android.annotation.SuppressLint({"NewApi"})
    public final Ah.b d(java.lang.Runnable r3, long r4, java.util.concurrent.TimeUnit r6) {
            r2 = this;
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.NANOSECONDS
            if (r4 == 0) goto L21
            yh.b$b r5 = new yh.b$b
            android.os.Handler r6 = r2.f85637c
            r5.<init>(r6, r3)
            android.os.Message r3 = android.os.Message.obtain(r6, r5)
            boolean r2 = r2.f85638d
            if (r2 == 0) goto L17
            r2 = 1
            r3.setAsynchronous(r2)
        L17:
            r0 = 0
            long r0 = r4.toMillis(r0)
            r6.sendMessageDelayed(r3, r0)
            return r5
        L21:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "unit == null"
            r2.<init>(r3)
            throw r2
    }
}
