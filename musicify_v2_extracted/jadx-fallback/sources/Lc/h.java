package Lc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Lc.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final android.graphics.Bitmap.Config f11675f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lc.j f11676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Set<android.graphics.Bitmap.Config> f11677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lc.h.a f11678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f11679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11680e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            Lc.h.f11675f = r0
            return
    }

    public h(long r4) {
            r3 = this;
            Lc.j r0 = new Lc.j
            r0.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            android.graphics.Bitmap$Config[] r2 = android.graphics.Bitmap.Config.values()
            java.util.List r2 = java.util.Arrays.asList(r2)
            r1.<init>(r2)
            r2 = 0
            r1.add(r2)
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.HARDWARE
            r1.remove(r2)
            java.util.Set r1 = java.util.Collections.unmodifiableSet(r1)
            r3.<init>()
            r3.f11679d = r4
            r3.f11676a = r0
            r3.f11677b = r1
            Lc.h$a r4 = new Lc.h$a
            r4.<init>()
            r3.f11678c = r4
            return
    }

    @Override // Lc.b
    @android.annotation.SuppressLint({"InlinedApi"})
    public final void a(int r5) {
            r4 = this;
            java.lang.String r0 = "LruBitmapPool"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            r0 = 40
            if (r5 >= r0) goto L20
            r0 = 20
            if (r5 < r0) goto Lf
            goto L20
        Lf:
            if (r5 >= r0) goto L17
            r0 = 15
            if (r5 != r0) goto L16
            goto L17
        L16:
            return
        L17:
            r0 = 2
            long r2 = r4.f11679d
            long r2 = r2 / r0
            r4.g(r2)
            return
        L20:
            r4.d()
            return
    }

    @Override // Lc.b
    public final android.graphics.Bitmap b(int r1, int r2, android.graphics.Bitmap.Config r3) {
            r0 = this;
            android.graphics.Bitmap r0 = r0.f(r1, r2, r3)
            if (r0 != 0) goto Lf
            if (r3 == 0) goto L9
            goto Lb
        L9:
            android.graphics.Bitmap$Config r3 = Lc.h.f11675f
        Lb:
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r1, r2, r3)
        Lf:
            return r0
    }

    @Override // Lc.b
    public final synchronized void c(android.graphics.Bitmap r7) {
            r6 = this;
            monitor-enter(r6)
            if (r7 == 0) goto La6
            boolean r0 = r7.isRecycled()     // Catch: java.lang.Throwable -> L5f
            if (r0 != 0) goto L9e
            boolean r0 = r7.isMutable()     // Catch: java.lang.Throwable -> L5f
            r1 = 2
            if (r0 == 0) goto L75
            Lc.j r0 = r6.f11676a     // Catch: java.lang.Throwable -> L5f
            r0.getClass()     // Catch: java.lang.Throwable -> L5f
            int r0 = p103ed.l.c(r7)     // Catch: java.lang.Throwable -> L5f
            long r2 = (long) r0     // Catch: java.lang.Throwable -> L5f
            long r4 = r6.f11679d     // Catch: java.lang.Throwable -> L5f
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L75
            java.util.Set<android.graphics.Bitmap$Config> r0 = r6.f11677b     // Catch: java.lang.Throwable -> L5f
            android.graphics.Bitmap$Config r2 = r7.getConfig()     // Catch: java.lang.Throwable -> L5f
            boolean r0 = r0.contains(r2)     // Catch: java.lang.Throwable -> L5f
            if (r0 != 0) goto L2d
            goto L75
        L2d:
            Lc.j r0 = r6.f11676a     // Catch: java.lang.Throwable -> L5f
            r0.getClass()     // Catch: java.lang.Throwable -> L5f
            int r0 = p103ed.l.c(r7)     // Catch: java.lang.Throwable -> L5f
            Lc.j r2 = r6.f11676a     // Catch: java.lang.Throwable -> L5f
            r2.e(r7)     // Catch: java.lang.Throwable -> L5f
            Lc.h$a r2 = r6.f11678c     // Catch: java.lang.Throwable -> L5f
            r2.getClass()     // Catch: java.lang.Throwable -> L5f
            long r2 = r6.f11680e     // Catch: java.lang.Throwable -> L5f
            long r4 = (long) r0     // Catch: java.lang.Throwable -> L5f
            long r2 = r2 + r4
            r6.f11680e = r2     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = "LruBitmapPool"
            boolean r0 = android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L5f
            if (r0 == 0) goto L61
            Lc.j r0 = r6.f11676a     // Catch: java.lang.Throwable -> L5f
            r0.getClass()     // Catch: java.lang.Throwable -> L5f
            int r0 = p103ed.l.c(r7)     // Catch: java.lang.Throwable -> L5f
            android.graphics.Bitmap$Config r7 = r7.getConfig()     // Catch: java.lang.Throwable -> L5f
            Lc.j.c(r0, r7)     // Catch: java.lang.Throwable -> L5f
            goto L61
        L5f:
            r7 = move-exception
            goto Lae
        L61:
            java.lang.String r7 = "LruBitmapPool"
            boolean r7 = android.util.Log.isLoggable(r7, r1)     // Catch: java.lang.Throwable -> L5f
            if (r7 == 0) goto L6e
            Lc.j r7 = r6.f11676a     // Catch: java.lang.Throwable -> L5f
            java.util.Objects.toString(r7)     // Catch: java.lang.Throwable -> L5f
        L6e:
            long r0 = r6.f11679d     // Catch: java.lang.Throwable -> L5f
            r6.g(r0)     // Catch: java.lang.Throwable -> L5f
            monitor-exit(r6)
            return
        L75:
            java.lang.String r0 = "LruBitmapPool"
            boolean r0 = android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L5f
            if (r0 == 0) goto L99
            Lc.j r0 = r6.f11676a     // Catch: java.lang.Throwable -> L5f
            r0.getClass()     // Catch: java.lang.Throwable -> L5f
            int r0 = p103ed.l.c(r7)     // Catch: java.lang.Throwable -> L5f
            android.graphics.Bitmap$Config r1 = r7.getConfig()     // Catch: java.lang.Throwable -> L5f
            Lc.j.c(r0, r1)     // Catch: java.lang.Throwable -> L5f
            r7.isMutable()     // Catch: java.lang.Throwable -> L5f
            java.util.Set<android.graphics.Bitmap$Config> r0 = r6.f11677b     // Catch: java.lang.Throwable -> L5f
            android.graphics.Bitmap$Config r1 = r7.getConfig()     // Catch: java.lang.Throwable -> L5f
            r0.contains(r1)     // Catch: java.lang.Throwable -> L5f
        L99:
            r7.recycle()     // Catch: java.lang.Throwable -> L5f
            monitor-exit(r6)
            return
        L9e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = "Cannot pool recycled bitmap"
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L5f
            throw r7     // Catch: java.lang.Throwable -> L5f
        La6:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = "Bitmap must not be null"
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L5f
            throw r7     // Catch: java.lang.Throwable -> L5f
        Lae:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L5f
            throw r7
    }

    @Override // Lc.b
    public final void d() {
            r2 = this;
            java.lang.String r0 = "LruBitmapPool"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            r0 = 0
            r2.g(r0)
            return
    }

    @Override // Lc.b
    public final android.graphics.Bitmap e(int r1, int r2, android.graphics.Bitmap.Config r3) {
            r0 = this;
            android.graphics.Bitmap r0 = r0.f(r1, r2, r3)
            if (r0 == 0) goto Lb
            r1 = 0
            r0.eraseColor(r1)
            return r0
        Lb:
            if (r3 == 0) goto Le
            goto L10
        Le:
            android.graphics.Bitmap$Config r3 = Lc.h.f11675f
        L10:
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r1, r2, r3)
            return r0
    }

    public final synchronized android.graphics.Bitmap f(int r6, int r7, android.graphics.Bitmap.Config r8) {
            r5 = this;
            monitor-enter(r5)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.HARDWARE     // Catch: java.lang.Throwable -> L2c
            if (r8 == r0) goto L6f
            Lc.j r0 = r5.f11676a     // Catch: java.lang.Throwable -> L2c
            if (r8 == 0) goto Lb
            r1 = r8
            goto Ld
        Lb:
            android.graphics.Bitmap$Config r1 = Lc.h.f11675f     // Catch: java.lang.Throwable -> L2c
        Ld:
            android.graphics.Bitmap r0 = r0.b(r6, r7, r1)     // Catch: java.lang.Throwable -> L2c
            if (r0 != 0) goto L2e
            java.lang.String r1 = "LruBitmapPool"
            r2 = 3
            boolean r1 = android.util.Log.isLoggable(r1, r2)     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L49
            Lc.j r1 = r5.f11676a     // Catch: java.lang.Throwable -> L2c
            r1.getClass()     // Catch: java.lang.Throwable -> L2c
            int r1 = r6 * r7
            int r2 = p103ed.l.d(r8)     // Catch: java.lang.Throwable -> L2c
            int r2 = r2 * r1
            Lc.j.c(r2, r8)     // Catch: java.lang.Throwable -> L2c
            goto L49
        L2c:
            r6 = move-exception
            goto L88
        L2e:
            long r1 = r5.f11680e     // Catch: java.lang.Throwable -> L2c
            Lc.j r3 = r5.f11676a     // Catch: java.lang.Throwable -> L2c
            r3.getClass()     // Catch: java.lang.Throwable -> L2c
            int r3 = p103ed.l.c(r0)     // Catch: java.lang.Throwable -> L2c
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L2c
            long r1 = r1 - r3
            r5.f11680e = r1     // Catch: java.lang.Throwable -> L2c
            Lc.h$a r1 = r5.f11678c     // Catch: java.lang.Throwable -> L2c
            r1.getClass()     // Catch: java.lang.Throwable -> L2c
            r1 = 1
            r0.setHasAlpha(r1)     // Catch: java.lang.Throwable -> L2c
            r0.setPremultiplied(r1)     // Catch: java.lang.Throwable -> L2c
        L49:
            java.lang.String r1 = "LruBitmapPool"
            r2 = 2
            boolean r1 = android.util.Log.isLoggable(r1, r2)     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L60
            Lc.j r1 = r5.f11676a     // Catch: java.lang.Throwable -> L2c
            r1.getClass()     // Catch: java.lang.Throwable -> L2c
            int r6 = r6 * r7
            int r7 = p103ed.l.d(r8)     // Catch: java.lang.Throwable -> L2c
            int r7 = r7 * r6
            Lc.j.c(r7, r8)     // Catch: java.lang.Throwable -> L2c
        L60:
            java.lang.String r6 = "LruBitmapPool"
            boolean r6 = android.util.Log.isLoggable(r6, r2)     // Catch: java.lang.Throwable -> L2c
            if (r6 == 0) goto L6d
            Lc.j r6 = r5.f11676a     // Catch: java.lang.Throwable -> L2c
            java.util.Objects.toString(r6)     // Catch: java.lang.Throwable -> L2c
        L6d:
            monitor-exit(r5)
            return r0
        L6f:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L2c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2c
            java.lang.String r0 = "Cannot create a mutable Bitmap with config: "
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L2c
            r7.append(r8)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r8 = ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions"
            r7.append(r8)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L2c
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L2c
            throw r6     // Catch: java.lang.Throwable -> L2c
        L88:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2c
            throw r6
    }

    public final synchronized void g(long r7) {
            r6 = this;
            monitor-enter(r6)
        L1:
            long r0 = r6.f11680e     // Catch: java.lang.Throwable -> L34
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 <= 0) goto L75
            Lc.j r0 = r6.f11676a     // Catch: java.lang.Throwable -> L34
            Lc.e<Lc.j$b, android.graphics.Bitmap> r1 = r0.f11687b     // Catch: java.lang.Throwable -> L34
            java.lang.Object r1 = r1.c()     // Catch: java.lang.Throwable -> L34
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L1e
            int r2 = p103ed.l.c(r1)     // Catch: java.lang.Throwable -> L34
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L34
            r0.a(r2, r1)     // Catch: java.lang.Throwable -> L34
        L1e:
            if (r1 != 0) goto L36
            java.lang.String r7 = "LruBitmapPool"
            r8 = 5
            boolean r7 = android.util.Log.isLoggable(r7, r8)     // Catch: java.lang.Throwable -> L34
            if (r7 == 0) goto L2e
            Lc.j r7 = r6.f11676a     // Catch: java.lang.Throwable -> L34
            java.util.Objects.toString(r7)     // Catch: java.lang.Throwable -> L34
        L2e:
            r7 = 0
            r6.f11680e = r7     // Catch: java.lang.Throwable -> L34
            monitor-exit(r6)
            return
        L34:
            r7 = move-exception
            goto L77
        L36:
            Lc.h$a r0 = r6.f11678c     // Catch: java.lang.Throwable -> L34
            r0.getClass()     // Catch: java.lang.Throwable -> L34
            long r2 = r6.f11680e     // Catch: java.lang.Throwable -> L34
            Lc.j r0 = r6.f11676a     // Catch: java.lang.Throwable -> L34
            r0.getClass()     // Catch: java.lang.Throwable -> L34
            int r0 = p103ed.l.c(r1)     // Catch: java.lang.Throwable -> L34
            long r4 = (long) r0     // Catch: java.lang.Throwable -> L34
            long r2 = r2 - r4
            r6.f11680e = r2     // Catch: java.lang.Throwable -> L34
            java.lang.String r0 = "LruBitmapPool"
            r2 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L34
            if (r0 == 0) goto L63
            Lc.j r0 = r6.f11676a     // Catch: java.lang.Throwable -> L34
            r0.getClass()     // Catch: java.lang.Throwable -> L34
            int r0 = p103ed.l.c(r1)     // Catch: java.lang.Throwable -> L34
            android.graphics.Bitmap$Config r2 = r1.getConfig()     // Catch: java.lang.Throwable -> L34
            Lc.j.c(r0, r2)     // Catch: java.lang.Throwable -> L34
        L63:
            java.lang.String r0 = "LruBitmapPool"
            r2 = 2
            boolean r0 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L34
            if (r0 == 0) goto L71
            Lc.j r0 = r6.f11676a     // Catch: java.lang.Throwable -> L34
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L34
        L71:
            r1.recycle()     // Catch: java.lang.Throwable -> L34
            goto L1
        L75:
            monitor-exit(r6)
            return
        L77:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L34
            throw r7
    }
}
