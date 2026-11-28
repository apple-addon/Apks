package p138g6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements p138g6.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p138g6.h f58639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g6.e.b f58640b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.Bitmap f58641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.Map<java.lang.String, java.lang.Object> f58642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f58643c;

        public a(android.graphics.Bitmap r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f58641a = r1
                r0.f58642b = r2
                r0.f58643c = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends F.C1114w<g6.b.a, g6.e.a> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p138g6.e f58644g;

        public b(int r1, p138g6.e r2) {
                r0 = this;
                r0.f58644g = r2
                r0.<init>(r1)
                return
        }

        @Override // F.C1114w
        public final void b(java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
                r1 = this;
                g6.b$a r2 = (g6.b.a) r2
                g6.e$a r3 = (g6.e.a) r3
                g6.e$a r4 = (g6.e.a) r4
                g6.e r1 = r1.f58644g
                g6.h r1 = r1.f58639a
                android.graphics.Bitmap r4 = r3.f58641a
                java.util.Map<java.lang.String, java.lang.Object> r0 = r3.f58642b
                int r3 = r3.f58643c
                r1.c(r2, r4, r0, r3)
                return
        }

        @Override // F.C1114w
        public final int g(g6.b.a r1, g6.e.a r2) {
                r0 = this;
                g6.b$a r1 = (g6.b.a) r1
                g6.e$a r2 = (g6.e.a) r2
                int r0 = r2.f58643c
                return r0
        }
    }

    public e(int r1, p138g6.h r2) {
            r0 = this;
            r0.<init>()
            r0.f58639a = r2
            g6.e$b r2 = new g6.e$b
            r2.<init>(r1, r0)
            r0.f58640b = r2
            return
    }

    @Override // p138g6.g
    public final void a(int r2) {
            r1 = this;
            r0 = 40
            if (r2 < r0) goto Lb
            r2 = -1
            g6.e$b r1 = r1.f58640b
            r1.i(r2)
            return
        Lb:
            r0 = 10
            if (r0 > r2) goto L24
            r0 = 20
            if (r2 >= r0) goto L24
            g6.e$b r1 = r1.f58640b
            G.b r2 = r1.f3681c
            monitor-enter(r2)
            int r0 = r1.f3682d     // Catch: java.lang.Throwable -> L21
            monitor-exit(r2)
            int r0 = r0 / 2
            r1.i(r0)
            return
        L21:
            r1 = move-exception
            monitor-exit(r2)
            throw r1
        L24:
            return
    }

    @Override // p138g6.g
    public final p138g6.b.C0694b b(g6.b.a r2) {
            r1 = this;
            g6.e$b r1 = r1.f58640b
            java.lang.Object r1 = r1.c(r2)
            g6.e$a r1 = (g6.e.a) r1
            if (r1 == 0) goto L14
            g6.b$b r2 = new g6.b$b
            android.graphics.Bitmap r0 = r1.f58641a
            java.util.Map<java.lang.String, java.lang.Object> r1 = r1.f58642b
            r2.<init>(r0, r1)
            return r2
        L14:
            r1 = 0
            return r1
    }

    @Override // p138g6.g
    public final void c(g6.b.a r4, android.graphics.Bitmap r5, java.util.Map<java.lang.String, ? extends java.lang.Object> r6) {
            r3 = this;
            int r0 = p276n6.a.a(r5)
            g6.e$b r1 = r3.f58640b
            G.b r2 = r1.f3681c
            monitor-enter(r2)
            int r1 = r1.f3679a     // Catch: java.lang.Throwable -> L24
            monitor-exit(r2)
            if (r0 > r1) goto L19
            g6.e$b r3 = r3.f58640b
            g6.e$a r1 = new g6.e$a
            r1.<init>(r5, r6, r0)
            r3.d(r4, r1)
            return
        L19:
            g6.e$b r1 = r3.f58640b
            r1.e(r4)
            g6.h r3 = r3.f58639a
            r3.c(r4, r5, r6, r0)
            return
        L24:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
    }
}
