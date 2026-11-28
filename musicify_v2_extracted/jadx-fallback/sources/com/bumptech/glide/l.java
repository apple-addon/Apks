package com.bumptech.glide;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class l implements android.content.ComponentCallbacks2, Xc.f {
    public static final p015ad.h l = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final p015ad.h f52410x = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.c f52411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f52412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Xc.d f52413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Xc.k f52414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Xc.j f52415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Xc.n f52416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.bumptech.glide.l.a f52417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Xc.a f52418h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<p015ad.g<java.lang.Object>> f52419j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p015ad.h f52420k;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.bumptech.glide.l f52421a;

        public a(com.bumptech.glide.l r1) {
                r0 = this;
                r0.<init>()
                r0.f52421a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                com.bumptech.glide.l r1 = r1.f52421a
                Xc.d r0 = r1.f52413c
                r0.c(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends p037bd.d<android.view.View, java.lang.Object> {
        @Override // p037bd.i
        public final void d(java.lang.Object r1) {
                r0 = this;
                return
        }

        @Override // p037bd.i
        public final void i(android.graphics.drawable.Drawable r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Xc.a.InterfaceC0277a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Xc.k f52422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.bumptech.glide.l f52423b;

        public c(com.bumptech.glide.l r1, Xc.k r2) {
                r0 = this;
                r0.<init>()
                r0.f52423b = r1
                r0.f52422a = r2
                return
        }

        @Override // Xc.a.InterfaceC0277a
        public final void a(boolean r4) {
                r3 = this;
                if (r4 == 0) goto L3f
                com.bumptech.glide.l r4 = r3.f52423b
                monitor-enter(r4)
                Xc.k r3 = r3.f52422a     // Catch: java.lang.Throwable -> L3c
                java.util.Set<ad.d> r0 = r3.f26303a     // Catch: java.lang.Throwable -> L3c
                java.util.ArrayList r0 = p103ed.l.e(r0)     // Catch: java.lang.Throwable -> L3c
                java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L3c
            L11:
                boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L3c
                if (r1 == 0) goto L3a
                java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L3c
                ad.d r1 = (p015ad.d) r1     // Catch: java.lang.Throwable -> L3c
                boolean r2 = r1.a()     // Catch: java.lang.Throwable -> L3c
                if (r2 != 0) goto L11
                boolean r2 = r1.f()     // Catch: java.lang.Throwable -> L3c
                if (r2 != 0) goto L11
                r1.clear()     // Catch: java.lang.Throwable -> L3c
                boolean r2 = r3.f26305c     // Catch: java.lang.Throwable -> L3c
                if (r2 != 0) goto L34
                r1.j()     // Catch: java.lang.Throwable -> L3c
                goto L11
            L34:
                java.util.HashSet r2 = r3.f26304b     // Catch: java.lang.Throwable -> L3c
                r2.add(r1)     // Catch: java.lang.Throwable -> L3c
                goto L11
            L3a:
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
                return
            L3c:
                r3 = move-exception
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
                throw r3
            L3f:
                return
        }
    }

    static {
            ad.h r0 = new ad.h
            r0.<init>()
            java.lang.Class<android.graphics.Bitmap> r1 = android.graphics.Bitmap.class
            ad.a r0 = r0.f(r1)
            ad.h r0 = (p015ad.h) r0
            ad.a r0 = r0.n()
            ad.h r0 = (p015ad.h) r0
            com.bumptech.glide.l.l = r0
            ad.h r0 = new ad.h
            r0.<init>()
            java.lang.Class<Vc.c> r1 = Vc.c.class
            ad.a r0 = r0.f(r1)
            ad.h r0 = (p015ad.h) r0
            ad.a r0 = r0.n()
            ad.h r0 = (p015ad.h) r0
            Kc.l$c r0 = Kc.l.f10847b
            ad.h r1 = new ad.h
            r1.<init>()
            ad.a r0 = r1.g(r0)
            ad.h r0 = (p015ad.h) r0
            com.bumptech.glide.g r1 = com.bumptech.glide.g.LOW
            ad.a r0 = r0.v(r1)
            ad.h r0 = (p015ad.h) r0
            r1 = 1
            ad.a r0 = r0.A(r1)
            ad.h r0 = (p015ad.h) r0
            com.bumptech.glide.l.f52410x = r0
            return
    }

    public l(com.bumptech.glide.c r7, Xc.d r8, Xc.j r9, android.content.Context r10) {
            r6 = this;
            Xc.k r0 = new Xc.k
            r0.<init>()
            Xc.c r1 = r7.f52349f
            r6.<init>()
            Xc.n r2 = new Xc.n
            r2.<init>()
            r6.f52416f = r2
            com.bumptech.glide.l$a r2 = new com.bumptech.glide.l$a
            r2.<init>(r6)
            r6.f52417g = r2
            r6.f52411a = r7
            r6.f52413c = r8
            r6.f52415e = r9
            r6.f52414d = r0
            r6.f52412b = r10
            android.content.Context r9 = r10.getApplicationContext()
            com.bumptech.glide.l$c r10 = new com.bumptech.glide.l$c
            r10.<init>(r6, r0)
            r1.getClass()
            java.lang.String r0 = "android.permission.ACCESS_NETWORK_STATE"
            int r0 = p235l2.a.a(r9, r0)
            r1 = 0
            r3 = 1
            if (r0 != 0) goto L3a
            r0 = r3
            goto L3b
        L3a:
            r0 = r1
        L3b:
            java.lang.String r4 = "ConnectivityMonitor"
            r5 = 3
            android.util.Log.isLoggable(r4, r5)
            if (r0 == 0) goto L49
            Xc.b r0 = new Xc.b
            r0.<init>(r9, r10)
            goto L4e
        L49:
            Xc.h r0 = new Xc.h
            r0.<init>()
        L4e:
            r6.f52418h = r0
            java.util.ArrayList r9 = r7.f52350g
            monitor-enter(r9)
            java.util.ArrayList r10 = r7.f52350g     // Catch: java.lang.Throwable -> Laa
            boolean r10 = r10.contains(r6)     // Catch: java.lang.Throwable -> Laa
            if (r10 != 0) goto Lac
            java.util.ArrayList r10 = r7.f52350g     // Catch: java.lang.Throwable -> Laa
            r10.add(r6)     // Catch: java.lang.Throwable -> Laa
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Laa
            char[] r9 = p103ed.l.f57242a
            android.os.Looper r9 = android.os.Looper.myLooper()
            android.os.Looper r10 = android.os.Looper.getMainLooper()
            if (r9 != r10) goto L6e
            r1 = r3
        L6e:
            if (r1 != 0) goto L78
            android.os.Handler r9 = p103ed.l.f()
            r9.post(r2)
            goto L7b
        L78:
            r8.c(r6)
        L7b:
            r8.c(r0)
            java.util.concurrent.CopyOnWriteArrayList r8 = new java.util.concurrent.CopyOnWriteArrayList
            com.bumptech.glide.e r9 = r7.f52346c
            java.util.List<ad.g<java.lang.Object>> r9 = r9.f52371e
            r8.<init>(r9)
            r6.f52419j = r8
            com.bumptech.glide.e r7 = r7.f52346c
            monitor-enter(r7)
            ad.h r8 = r7.f52376j     // Catch: java.lang.Throwable -> L9f
            if (r8 != 0) goto La1
            com.bumptech.glide.d$a r8 = r7.f52370d     // Catch: java.lang.Throwable -> L9f
            r8.getClass()     // Catch: java.lang.Throwable -> L9f
            ad.h r8 = new ad.h     // Catch: java.lang.Throwable -> L9f
            r8.<init>()     // Catch: java.lang.Throwable -> L9f
            r8.f28989L = r3     // Catch: java.lang.Throwable -> L9f
            r7.f52376j = r8     // Catch: java.lang.Throwable -> L9f
            goto La1
        L9f:
            r6 = move-exception
            goto La8
        La1:
            ad.h r8 = r7.f52376j     // Catch: java.lang.Throwable -> L9f
            monitor-exit(r7)
            r6.v(r8)
            return
        La8:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L9f
            throw r6
        Laa:
            r6 = move-exception
            goto Lb4
        Lac:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Laa
            java.lang.String r7 = "Cannot register already registered manager"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> Laa
            throw r6     // Catch: java.lang.Throwable -> Laa
        Lb4:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Laa
            throw r6
    }

    @Override // Xc.f
    public final synchronized void a() {
            r1 = this;
            monitor-enter(r1)
            Xc.n r0 = r1.f52416f     // Catch: java.lang.Throwable -> Lb
            r0.a()     // Catch: java.lang.Throwable -> Lb
            r1.t()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return
        Lb:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    public <ResourceType> com.bumptech.glide.k<ResourceType> c(java.lang.Class<ResourceType> r4) {
            r3 = this;
            com.bumptech.glide.k r0 = new com.bumptech.glide.k
            com.bumptech.glide.c r1 = r3.f52411a
            android.content.Context r2 = r3.f52412b
            r0.<init>(r1, r3, r4, r2)
            return r0
    }

    public com.bumptech.glide.k<android.graphics.Bitmap> j() {
            r1 = this;
            java.lang.Class<android.graphics.Bitmap> r0 = android.graphics.Bitmap.class
            com.bumptech.glide.k r1 = r1.c(r0)
            ad.h r0 = com.bumptech.glide.l.l
            com.bumptech.glide.k r1 = r1.J(r0)
            return r1
    }

    @Override // Xc.f
    public final synchronized void k() {
            r1 = this;
            monitor-enter(r1)
            r1.u()     // Catch: java.lang.Throwable -> Lb
            Xc.n r0 = r1.f52416f     // Catch: java.lang.Throwable -> Lb
            r0.k()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return
        Lb:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    public com.bumptech.glide.k<android.graphics.drawable.Drawable> l() {
            r1 = this;
            java.lang.Class<android.graphics.drawable.Drawable> r0 = android.graphics.drawable.Drawable.class
            com.bumptech.glide.k r1 = r1.c(r0)
            return r1
    }

    public com.bumptech.glide.k<java.io.File> m() {
            r2 = this;
            java.lang.Class<java.io.File> r0 = java.io.File.class
            com.bumptech.glide.k r2 = r2.c(r0)
            ad.h r0 = p015ad.h.f29019W
            if (r0 != 0) goto L1e
            ad.h r0 = new ad.h
            r0.<init>()
            r1 = 1
            ad.a r0 = r0.A(r1)
            ad.h r0 = (p015ad.h) r0
            ad.a r0 = r0.b()
            ad.h r0 = (p015ad.h) r0
            p015ad.h.f29019W = r0
        L1e:
            ad.h r0 = p015ad.h.f29019W
            com.bumptech.glide.k r2 = r2.J(r0)
            return r2
    }

    public final void n(p037bd.i<?> r4) {
            r3 = this;
            if (r4 != 0) goto L3
            goto L3b
        L3:
            boolean r0 = r3.w(r4)
            ad.d r1 = r4.getRequest()
            if (r0 != 0) goto L3b
            com.bumptech.glide.c r3 = r3.f52411a
            java.util.ArrayList r0 = r3.f52350g
            monitor-enter(r0)
            java.util.ArrayList r3 = r3.f52350g     // Catch: java.lang.Throwable -> L2c
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L2c
        L18:
            boolean r2 = r3.hasNext()     // Catch: java.lang.Throwable -> L2c
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L2c
            com.bumptech.glide.l r2 = (com.bumptech.glide.l) r2     // Catch: java.lang.Throwable -> L2c
            boolean r2 = r2.w(r4)     // Catch: java.lang.Throwable -> L2c
            if (r2 == 0) goto L18
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            return
        L2c:
            r3 = move-exception
            goto L39
        L2e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L3b
            r3 = 0
            r4.b(r3)
            r1.clear()
            return
        L39:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            throw r3
        L3b:
            return
    }

    public final synchronized void o() {
            r2 = this;
            monitor-enter(r2)
            Xc.n r0 = r2.f52416f     // Catch: java.lang.Throwable -> L1d
            java.util.Set<bd.i<?>> r0 = r0.f26319a     // Catch: java.lang.Throwable -> L1d
            java.util.ArrayList r0 = p103ed.l.e(r0)     // Catch: java.lang.Throwable -> L1d
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L1d
        Ld:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L1d
            bd.i r1 = (p037bd.i) r1     // Catch: java.lang.Throwable -> L1d
            r2.n(r1)     // Catch: java.lang.Throwable -> L1d
            goto Ld
        L1d:
            r0 = move-exception
            goto L28
        L1f:
            Xc.n r0 = r2.f52416f     // Catch: java.lang.Throwable -> L1d
            java.util.Set<bd.i<?>> r0 = r0.f26319a     // Catch: java.lang.Throwable -> L1d
            r0.clear()     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r2)
            return
        L28:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            throw r0
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(android.content.res.Configuration r1) {
            r0 = this;
            return
    }

    @Override // Xc.f
    public final synchronized void onDestroy() {
            r3 = this;
            monitor-enter(r3)
            Xc.n r0 = r3.f52416f     // Catch: java.lang.Throwable -> L60
            r0.onDestroy()     // Catch: java.lang.Throwable -> L60
            r3.o()     // Catch: java.lang.Throwable -> L60
            Xc.k r0 = r3.f52414d     // Catch: java.lang.Throwable -> L60
            java.util.Set<ad.d> r1 = r0.f26303a     // Catch: java.lang.Throwable -> L60
            java.util.ArrayList r1 = p103ed.l.e(r1)     // Catch: java.lang.Throwable -> L60
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L60
        L15:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L60
            if (r2 == 0) goto L25
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L60
            ad.d r2 = (p015ad.d) r2     // Catch: java.lang.Throwable -> L60
            r0.a(r2)     // Catch: java.lang.Throwable -> L60
            goto L15
        L25:
            java.util.HashSet r0 = r0.f26304b     // Catch: java.lang.Throwable -> L60
            r0.clear()     // Catch: java.lang.Throwable -> L60
            Xc.d r0 = r3.f52413c     // Catch: java.lang.Throwable -> L60
            r0.d(r3)     // Catch: java.lang.Throwable -> L60
            Xc.d r0 = r3.f52413c     // Catch: java.lang.Throwable -> L60
            Xc.a r1 = r3.f52418h     // Catch: java.lang.Throwable -> L60
            r0.d(r1)     // Catch: java.lang.Throwable -> L60
            com.bumptech.glide.l$a r0 = r3.f52417g     // Catch: java.lang.Throwable -> L60
            android.os.Handler r1 = p103ed.l.f()     // Catch: java.lang.Throwable -> L60
            r1.removeCallbacks(r0)     // Catch: java.lang.Throwable -> L60
            com.bumptech.glide.c r0 = r3.f52411a     // Catch: java.lang.Throwable -> L60
            java.util.ArrayList r1 = r0.f52350g     // Catch: java.lang.Throwable -> L60
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L60
            java.util.ArrayList r2 = r0.f52350g     // Catch: java.lang.Throwable -> L54
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L56
            java.util.ArrayList r0 = r0.f52350g     // Catch: java.lang.Throwable -> L54
            r0.remove(r3)     // Catch: java.lang.Throwable -> L54
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L54
            monitor-exit(r3)
            return
        L54:
            r0 = move-exception
            goto L5e
        L56:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L54
            java.lang.String r2 = "Cannot unregister not yet registered manager"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L54
            throw r0     // Catch: java.lang.Throwable -> L54
        L5e:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L54
            throw r0     // Catch: java.lang.Throwable -> L60
        L60:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L60
            throw r0
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
            r0 = this;
            return
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int r1) {
            r0 = this;
            return
    }

    public com.bumptech.glide.k p(java.lang.String r1) {
            r0 = this;
            com.bumptech.glide.k r0 = r0.q()
            com.bumptech.glide.k r0 = r0.S(r1)
            return r0
    }

    public com.bumptech.glide.k<java.io.File> q() {
            r1 = this;
            java.lang.Class<java.io.File> r0 = java.io.File.class
            com.bumptech.glide.k r1 = r1.c(r0)
            ad.h r0 = com.bumptech.glide.l.f52410x
            com.bumptech.glide.k r1 = r1.J(r0)
            return r1
    }

    public com.bumptech.glide.k<android.graphics.drawable.Drawable> r(java.lang.Integer r1) {
            r0 = this;
            com.bumptech.glide.k r0 = r0.l()
            com.bumptech.glide.k r0 = r0.R(r1)
            return r0
    }

    public com.bumptech.glide.k<android.graphics.drawable.Drawable> s(java.lang.String r1) {
            r0 = this;
            com.bumptech.glide.k r0 = r0.l()
            com.bumptech.glide.k r0 = r0.T(r1)
            return r0
    }

    public final synchronized void t() {
            r4 = this;
            monitor-enter(r4)
            Xc.k r0 = r4.f52414d     // Catch: java.lang.Throwable -> L2d
            r1 = 1
            r0.f26305c = r1     // Catch: java.lang.Throwable -> L2d
            java.util.Set<ad.d> r1 = r0.f26303a     // Catch: java.lang.Throwable -> L2d
            java.util.ArrayList r1 = p103ed.l.e(r1)     // Catch: java.lang.Throwable -> L2d
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L2d
        L10:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L2d
            if (r2 == 0) goto L2b
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L2d
            ad.d r2 = (p015ad.d) r2     // Catch: java.lang.Throwable -> L2d
            boolean r3 = r2.isRunning()     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L10
            r2.pause()     // Catch: java.lang.Throwable -> L2d
            java.util.HashSet r3 = r0.f26304b     // Catch: java.lang.Throwable -> L2d
            r3.add(r2)     // Catch: java.lang.Throwable -> L2d
            goto L10
        L2b:
            monitor-exit(r4)
            return
        L2d:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2d
            throw r0
    }

    public final synchronized java.lang.String toString() {
            r2 = this;
            monitor-enter(r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2c
            r0.<init>()     // Catch: java.lang.Throwable -> L2c
            java.lang.String r1 = super.toString()     // Catch: java.lang.Throwable -> L2c
            r0.append(r1)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r1 = "{tracker="
            r0.append(r1)     // Catch: java.lang.Throwable -> L2c
            Xc.k r1 = r2.f52414d     // Catch: java.lang.Throwable -> L2c
            r0.append(r1)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r1 = ", treeNode="
            r0.append(r1)     // Catch: java.lang.Throwable -> L2c
            Xc.j r1 = r2.f52415e     // Catch: java.lang.Throwable -> L2c
            r0.append(r1)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r1 = "}"
            r0.append(r1)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r2)
            return r0
        L2c:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2c
            throw r0
    }

    public final synchronized void u() {
            r4 = this;
            monitor-enter(r4)
            Xc.k r0 = r4.f52414d     // Catch: java.lang.Throwable -> L33
            r1 = 0
            r0.f26305c = r1     // Catch: java.lang.Throwable -> L33
            java.util.Set<ad.d> r1 = r0.f26303a     // Catch: java.lang.Throwable -> L33
            java.util.ArrayList r1 = p103ed.l.e(r1)     // Catch: java.lang.Throwable -> L33
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L33
        L10:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L33
            if (r2 == 0) goto L2c
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L33
            ad.d r2 = (p015ad.d) r2     // Catch: java.lang.Throwable -> L33
            boolean r3 = r2.a()     // Catch: java.lang.Throwable -> L33
            if (r3 != 0) goto L10
            boolean r3 = r2.isRunning()     // Catch: java.lang.Throwable -> L33
            if (r3 != 0) goto L10
            r2.j()     // Catch: java.lang.Throwable -> L33
            goto L10
        L2c:
            java.util.HashSet r0 = r0.f26304b     // Catch: java.lang.Throwable -> L33
            r0.clear()     // Catch: java.lang.Throwable -> L33
            monitor-exit(r4)
            return
        L33:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L33
            throw r0
    }

    public synchronized void v(p015ad.h r1) {
            r0 = this;
            monitor-enter(r0)
            ad.a r1 = r1.e()     // Catch: java.lang.Throwable -> L11
            ad.h r1 = (p015ad.h) r1     // Catch: java.lang.Throwable -> L11
            ad.a r1 = r1.b()     // Catch: java.lang.Throwable -> L11
            ad.h r1 = (p015ad.h) r1     // Catch: java.lang.Throwable -> L11
            r0.f52420k = r1     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)
            return
        L11:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r1
    }

    public final synchronized boolean w(p037bd.i<?> r4) {
            r3 = this;
            monitor-enter(r3)
            ad.d r0 = r4.getRequest()     // Catch: java.lang.Throwable -> L1f
            r1 = 1
            if (r0 != 0) goto La
            monitor-exit(r3)
            return r1
        La:
            Xc.k r2 = r3.f52414d     // Catch: java.lang.Throwable -> L1f
            boolean r0 = r2.a(r0)     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L21
            Xc.n r0 = r3.f52416f     // Catch: java.lang.Throwable -> L1f
            java.util.Set<bd.i<?>> r0 = r0.f26319a     // Catch: java.lang.Throwable -> L1f
            r0.remove(r4)     // Catch: java.lang.Throwable -> L1f
            r0 = 0
            r4.b(r0)     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r3)
            return r1
        L1f:
            r4 = move-exception
            goto L24
        L21:
            monitor-exit(r3)
            r3 = 0
            return r3
        L24:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1f
            throw r4
    }
}
