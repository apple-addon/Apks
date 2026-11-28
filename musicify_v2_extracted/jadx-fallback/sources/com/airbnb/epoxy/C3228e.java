package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3228e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.airbnb.epoxy.O f37474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.airbnb.epoxy.C3241s f37475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.airbnb.epoxy.C3241s.a f37476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.airbnb.epoxy.C3228e.b f37477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile java.util.ArrayList f37478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> f37479f;

    /* JADX INFO: renamed from: com.airbnb.epoxy.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.recyclerview.widget.m.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f37480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.airbnb.epoxy.C3234k f37481b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.airbnb.epoxy.C3241s.a f37482c;

        public a(java.util.ArrayList r1, com.airbnb.epoxy.C3234k r2, com.airbnb.epoxy.C3241s.a r3) {
                r0 = this;
                r0.<init>()
                r0.f37480a = r1
                r0.f37481b = r2
                r0.f37482c = r3
                return
        }

        @Override // androidx.recyclerview.widget.m.b
        public final boolean a(int r2, int r3) {
                r1 = this;
                java.util.ArrayList r0 = r1.f37480a
                java.lang.Object r2 = r0.get(r2)
                com.airbnb.epoxy.w r2 = (com.airbnb.epoxy.AbstractC3245w) r2
                com.airbnb.epoxy.k r0 = r1.f37481b
                java.lang.Object r3 = r0.get(r3)
                com.airbnb.epoxy.w r3 = (com.airbnb.epoxy.AbstractC3245w) r3
                com.airbnb.epoxy.s$a r1 = r1.f37482c
                r1.getClass()
                boolean r1 = r2.equals(r3)
                return r1
        }

        @Override // androidx.recyclerview.widget.m.b
        public final boolean b(int r2, int r3) {
                r1 = this;
                java.util.ArrayList r0 = r1.f37480a
                java.lang.Object r2 = r0.get(r2)
                com.airbnb.epoxy.w r2 = (com.airbnb.epoxy.AbstractC3245w) r2
                com.airbnb.epoxy.k r0 = r1.f37481b
                java.lang.Object r3 = r0.get(r3)
                com.airbnb.epoxy.w r3 = (com.airbnb.epoxy.AbstractC3245w) r3
                com.airbnb.epoxy.s$a r1 = r1.f37482c
                boolean r1 = r1.b(r2, r3)
                return r1
        }

        @Override // androidx.recyclerview.widget.m.b
        public final java.lang.Object c(int r2, int r3) {
                r1 = this;
                java.util.ArrayList r0 = r1.f37480a
                java.lang.Object r2 = r0.get(r2)
                com.airbnb.epoxy.w r2 = (com.airbnb.epoxy.AbstractC3245w) r2
                com.airbnb.epoxy.k r0 = r1.f37481b
                java.lang.Object r3 = r0.get(r3)
                com.airbnb.epoxy.w r3 = (com.airbnb.epoxy.AbstractC3245w) r3
                com.airbnb.epoxy.s$a r1 = r1.f37482c
                r1.getClass()
                com.airbnb.epoxy.n r1 = new com.airbnb.epoxy.n
                r1.<init>(r2)
                return r1
        }

        @Override // androidx.recyclerview.widget.m.b
        public final int d() {
                r0 = this;
                com.airbnb.epoxy.k r0 = r0.f37481b
                int r0 = r0.size()
                return r0
        }

        @Override // androidx.recyclerview.widget.m.b
        public final int e() {
                r0 = this;
                java.util.ArrayList r0 = r0.f37480a
                int r0 = r0.size()
                return r0
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile int f37483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile int f37484b;
    }

    public C3228e(android.os.Handler r2, com.airbnb.epoxy.C3241s r3, com.airbnb.epoxy.C3241s.a r4) {
            r1 = this;
            r1.<init>()
            com.airbnb.epoxy.e$b r0 = new com.airbnb.epoxy.e$b
            r0.<init>()
            r1.f37477d = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.f37479f = r0
            com.airbnb.epoxy.O r0 = new com.airbnb.epoxy.O
            r0.<init>(r2)
            r1.f37474a = r0
            r1.f37475b = r3
            r1.f37476c = r4
            return
    }

    public final synchronized boolean a(java.util.ArrayList r5) {
            r4 = this;
            monitor-enter(r4)
            com.airbnb.epoxy.e$b r0 = r4.f37477d     // Catch: java.lang.Throwable -> L26
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L26
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L28
            int r1 = r0.f37483a     // Catch: java.lang.Throwable -> L2a
            int r2 = r0.f37484b     // Catch: java.lang.Throwable -> L2a
            r3 = 1
            if (r1 <= r2) goto Le
            r1 = r3
            goto Lf
        Le:
            r1 = 0
        Lf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            int r2 = r0.f37483a     // Catch: java.lang.Throwable -> L28
            r0.f37484b = r2     // Catch: java.lang.Throwable -> L28
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            com.airbnb.epoxy.e$b r0 = r4.f37477d     // Catch: java.lang.Throwable -> L26
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L26
            int r2 = r0.f37483a     // Catch: java.lang.Throwable -> L23
            int r2 = r2 + r3
            r0.f37483a = r2     // Catch: java.lang.Throwable -> L23
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            r4.b(r2, r5)     // Catch: java.lang.Throwable -> L26
            monitor-exit(r4)
            return r1
        L23:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            throw r5     // Catch: java.lang.Throwable -> L26
        L26:
            r5 = move-exception
            goto L2f
        L28:
            r5 = move-exception
            goto L2d
        L2a:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            throw r5     // Catch: java.lang.Throwable -> L28
        L2d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            throw r5     // Catch: java.lang.Throwable -> L26
        L2f:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L26
            throw r5
    }

    public final synchronized boolean b(int r5, java.util.ArrayList r6) {
            r4 = this;
            monitor-enter(r4)
            com.airbnb.epoxy.e$b r0 = r4.f37477d     // Catch: java.lang.Throwable -> L23
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L23
            int r1 = r0.f37483a     // Catch: java.lang.Throwable -> L10
            r2 = 0
            r3 = 1
            if (r1 != r5) goto L12
            int r1 = r0.f37484b     // Catch: java.lang.Throwable -> L10
            if (r5 <= r1) goto L12
            r1 = r3
            goto L13
        L10:
            r5 = move-exception
            goto L2f
        L12:
            r1 = r2
        L13:
            if (r1 == 0) goto L17
            r0.f37484b = r5     // Catch: java.lang.Throwable -> L10
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto L2d
            r4.f37478e = r6     // Catch: java.lang.Throwable -> L23
            if (r6 != 0) goto L25
            java.util.List r5 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L23
            r4.f37479f = r5     // Catch: java.lang.Throwable -> L23
            goto L2b
        L23:
            r5 = move-exception
            goto L31
        L25:
            java.util.List r5 = java.util.Collections.unmodifiableList(r6)     // Catch: java.lang.Throwable -> L23
            r4.f37479f = r5     // Catch: java.lang.Throwable -> L23
        L2b:
            monitor-exit(r4)
            return r3
        L2d:
            monitor-exit(r4)
            return r2
        L2f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r5     // Catch: java.lang.Throwable -> L23
        L31:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            throw r5
    }
}
