package p138g6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements p138g6.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap<g6.b.a, java.util.ArrayList<g6.f.a>> f58645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58646b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.ref.WeakReference<android.graphics.Bitmap> f58648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.Map<java.lang.String, java.lang.Object> f58649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f58650d;

        public a(int r1, java.lang.ref.WeakReference<android.graphics.Bitmap> r2, java.util.Map<java.lang.String, ? extends java.lang.Object> r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.f58647a = r1
                r0.f58648b = r2
                r0.f58649c = r3
                r0.f58650d = r4
                return
        }
    }

    public f() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f58645a = r0
            return
    }

    @Override // p138g6.h
    public final synchronized void a(int r2) {
            r1 = this;
            monitor-enter(r1)
            r0 = 10
            if (r2 < r0) goto L10
            r0 = 20
            if (r2 == r0) goto L10
            r1.d()     // Catch: java.lang.Throwable -> Ld
            goto L10
        Ld:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r2
        L10:
            monitor-exit(r1)
            return
    }

    @Override // p138g6.h
    public final synchronized p138g6.b.C0694b b(g6.b.a r7) {
            r6 = this;
            monitor-enter(r6)
            java.util.LinkedHashMap<g6.b$a, java.util.ArrayList<g6.f$a>> r0 = r6.f58645a     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r7 = r0.get(r7)     // Catch: java.lang.Throwable -> L2d
            java.util.ArrayList r7 = (java.util.ArrayList) r7     // Catch: java.lang.Throwable -> L2d
            r0 = 0
            if (r7 != 0) goto Le
            monitor-exit(r6)
            return r0
        Le:
            int r1 = r7.size()     // Catch: java.lang.Throwable -> L2d
            r2 = 0
        L13:
            if (r2 >= r1) goto L37
            java.lang.Object r3 = r7.get(r2)     // Catch: java.lang.Throwable -> L2d
            g6.f$a r3 = (g6.f.a) r3     // Catch: java.lang.Throwable -> L2d
            java.lang.ref.WeakReference<android.graphics.Bitmap> r4 = r3.f58648b     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r4 = r4.get()     // Catch: java.lang.Throwable -> L2d
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4     // Catch: java.lang.Throwable -> L2d
            if (r4 == 0) goto L2f
            g6.b$b r5 = new g6.b$b     // Catch: java.lang.Throwable -> L2d
            java.util.Map<java.lang.String, java.lang.Object> r3 = r3.f58649c     // Catch: java.lang.Throwable -> L2d
            r5.<init>(r4, r3)     // Catch: java.lang.Throwable -> L2d
            goto L30
        L2d:
            r7 = move-exception
            goto L46
        L2f:
            r5 = r0
        L30:
            if (r5 == 0) goto L34
            r0 = r5
            goto L37
        L34:
            int r2 = r2 + 1
            goto L13
        L37:
            int r7 = r6.f58646b     // Catch: java.lang.Throwable -> L2d
            int r1 = r7 + 1
            r6.f58646b = r1     // Catch: java.lang.Throwable -> L2d
            r1 = 10
            if (r7 < r1) goto L44
            r6.d()     // Catch: java.lang.Throwable -> L2d
        L44:
            monitor-exit(r6)
            return r0
        L46:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L2d
            throw r7
    }

    @Override // p138g6.h
    public final synchronized void c(g6.b.a r6, android.graphics.Bitmap r7, java.util.Map<java.lang.String, ? extends java.lang.Object> r8, int r9) {
            r5 = this;
            monitor-enter(r5)
            java.util.LinkedHashMap<g6.b$a, java.util.ArrayList<g6.f$a>> r0 = r5.f58645a     // Catch: java.lang.Throwable -> L12
            java.lang.Object r1 = r0.get(r6)     // Catch: java.lang.Throwable -> L12
            if (r1 != 0) goto L14
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L12
            r1.<init>()     // Catch: java.lang.Throwable -> L12
            r0.put(r6, r1)     // Catch: java.lang.Throwable -> L12
            goto L14
        L12:
            r6 = move-exception
            goto L5e
        L14:
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L12
            int r6 = java.lang.System.identityHashCode(r7)     // Catch: java.lang.Throwable -> L12
            g6.f$a r0 = new g6.f$a     // Catch: java.lang.Throwable -> L12
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L12
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L12
            r0.<init>(r6, r2, r8, r9)     // Catch: java.lang.Throwable -> L12
            int r8 = r1.size()     // Catch: java.lang.Throwable -> L12
            r2 = 0
        L29:
            if (r2 >= r8) goto L4c
            java.lang.Object r3 = r1.get(r2)     // Catch: java.lang.Throwable -> L12
            g6.f$a r3 = (g6.f.a) r3     // Catch: java.lang.Throwable -> L12
            int r4 = r3.f58650d     // Catch: java.lang.Throwable -> L12
            if (r9 < r4) goto L49
            int r8 = r3.f58647a     // Catch: java.lang.Throwable -> L12
            if (r8 != r6) goto L45
            java.lang.ref.WeakReference<android.graphics.Bitmap> r6 = r3.f58648b     // Catch: java.lang.Throwable -> L12
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L12
            if (r6 != r7) goto L45
            r1.set(r2, r0)     // Catch: java.lang.Throwable -> L12
            goto L4f
        L45:
            r1.add(r2, r0)     // Catch: java.lang.Throwable -> L12
            goto L4f
        L49:
            int r2 = r2 + 1
            goto L29
        L4c:
            r1.add(r0)     // Catch: java.lang.Throwable -> L12
        L4f:
            int r6 = r5.f58646b     // Catch: java.lang.Throwable -> L12
            int r7 = r6 + 1
            r5.f58646b = r7     // Catch: java.lang.Throwable -> L12
            r7 = 10
            if (r6 < r7) goto L5c
            r5.d()     // Catch: java.lang.Throwable -> L12
        L5c:
            monitor-exit(r5)
            return
        L5e:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            throw r6
    }

    public final void d() {
            r7 = this;
            r0 = 0
            r7.f58646b = r0
            java.util.LinkedHashMap<g6.b$a, java.util.ArrayList<g6.f$a>> r7 = r7.f58645a
            java.util.Collection r7 = r7.values()
            java.util.Iterator r7 = r7.iterator()
        Ld:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L64
            java.lang.Object r1 = r7.next()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r2 = r1.size()
            r3 = 1
            if (r2 > r3) goto L3a
            java.lang.Object r1 = p042bi.v.d0(r1)
            g6.f$a r1 = (g6.f.a) r1
            if (r1 == 0) goto L33
            java.lang.ref.WeakReference<android.graphics.Bitmap> r1 = r1.f58648b
            if (r1 == 0) goto L33
            java.lang.Object r1 = r1.get()
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            goto L34
        L33:
            r1 = 0
        L34:
            if (r1 != 0) goto Ld
            r7.remove()
            goto Ld
        L3a:
            int r2 = r1.size()
            r3 = r0
            r4 = r3
        L40:
            if (r3 >= r2) goto L5a
            int r5 = r3 - r4
            java.lang.Object r6 = r1.get(r5)
            g6.f$a r6 = (g6.f.a) r6
            java.lang.ref.WeakReference<android.graphics.Bitmap> r6 = r6.f58648b
            java.lang.Object r6 = r6.get()
            if (r6 != 0) goto L57
            r1.remove(r5)
            int r4 = r4 + 1
        L57:
            int r3 = r3 + 1
            goto L40
        L5a:
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto Ld
            r7.remove()
            goto Ld
        L64:
            return
    }
}
