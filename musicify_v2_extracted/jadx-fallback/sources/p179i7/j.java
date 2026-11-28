package p179i7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum j extends java.lang.Enum<p179i7.j> {
    private static final /* synthetic */ p179i7.j[] $VALUES = null;
    public static final p179i7.j INSTANCE = null;
    private static final int MEMORY_CACHE_MAX_ENTRIES = 2000;
    private static final java.lang.String TAG = null;
    private static final java.lang.String imageDir = "imageUrlCache";
    private static final java.lang.String versionDir = "versionCache";
    private p230kh.a lruCache;
    private final android.util.LruCache<java.lang.String, java.lang.String> memoryCache;
    private p230kh.a versionCache;
    private final java.util.concurrent.atomic.AtomicLong writeCount;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p179i7.j f59718a;

        public a(p179i7.j r1) {
                r0 = this;
                r0.<init>()
                r0.f59718a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r4 = this;
                i7.j r4 = r4.f59718a
                r4.getClass()     // Catch: java.io.IOException -> L36
                com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.io.IOException -> L36
                android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.io.IOException -> L36
                java.io.File r1 = new java.io.File     // Catch: java.io.IOException -> L36
                java.io.File r0 = r0.getCacheDir()     // Catch: java.io.IOException -> L36
                java.lang.String r2 = "imageUrlCache"
                r1.<init>(r0, r2)     // Catch: java.io.IOException -> L36
                int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.io.IOException -> L36
                kh.a r1 = p230kh.a.j(r0, r1)     // Catch: java.io.IOException -> L36
                p179i7.j.a(r4, r1)     // Catch: java.io.IOException -> L36
                android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.io.IOException -> L36
                java.io.File r2 = new java.io.File     // Catch: java.io.IOException -> L36
                java.io.File r1 = r1.getCacheDir()     // Catch: java.io.IOException -> L36
                java.lang.String r3 = "versionCache"
                r2.<init>(r1, r3)     // Catch: java.io.IOException -> L36
                kh.a r0 = p230kh.a.j(r0, r2)     // Catch: java.io.IOException -> L36
                p179i7.j.e(r4, r0)     // Catch: java.io.IOException -> L36
                return
            L36:
                i7.j r4 = p179i7.j.INSTANCE
                return
        }
    }

    static {
            i7.j r0 = new i7.j
            r0.<init>()
            p179i7.j.INSTANCE = r0
            i7.j[] r0 = new p179i7.j[]{r0}
            p179i7.j.$VALUES = r0
            java.lang.Class<i7.j> r0 = p179i7.j.class
            java.lang.String r0 = r0.getSimpleName()
            p179i7.j.TAG = r0
            return
    }

    public j() {
            r2 = this;
            java.lang.String r0 = "INSTANCE"
            r1 = 0
            r2.<init>(r0, r1)
            android.util.LruCache r0 = new android.util.LruCache
            r1 = 2000(0x7d0, float:2.803E-42)
            r0.<init>(r1)
            r2.memoryCache = r0
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r0.<init>()
            r2.writeCount = r0
            return
    }

    public static /* bridge */ /* synthetic */ void a(p179i7.j r0, p230kh.a r1) {
            r0.lruCache = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(p179i7.j r0, p230kh.a r1) {
            r0.versionCache = r1
            return
    }

    public static p179i7.j valueOf(java.lang.String r1) {
            java.lang.Class<i7.j> r0 = p179i7.j.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            i7.j r1 = (p179i7.j) r1
            return r1
    }

    public static p179i7.j[] values() {
            i7.j[] r0 = p179i7.j.$VALUES
            java.lang.Object r0 = r0.clone()
            i7.j[] r0 = (p179i7.j[]) r0
            return r0
    }

    public final void g(java.lang.String r3, java.lang.String r4) throws java.io.IOException {
            r2 = this;
            kh.a r0 = r2.lruCache
            if (r0 != 0) goto L5
            return
        L5:
            kh.a$c r0 = r0.c(r3)     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L27
            r0.c(r4)     // Catch: java.lang.Throwable -> L25
            boolean r4 = r0.f62931c     // Catch: java.lang.Throwable -> L25
            kh.a r1 = r0.f62932d     // Catch: java.lang.Throwable -> L25
            if (r4 == 0) goto L20
            r4 = 0
            p230kh.a.a(r1, r0, r4)     // Catch: java.lang.Throwable -> L25
            kh.a$d r4 = r0.f62929a     // Catch: java.lang.Throwable -> L25
            java.lang.String r4 = r4.f62934a     // Catch: java.lang.Throwable -> L25
            r1.o(r4)     // Catch: java.lang.Throwable -> L25
            goto L27
        L20:
            r4 = 1
            p230kh.a.a(r1, r0, r4)     // Catch: java.lang.Throwable -> L25
            goto L27
        L25:
            r4 = move-exception
            goto L2b
        L27:
            r2.o(r3)
            return
        L2b:
            r2.o(r3)
            throw r4
    }

    public final void n(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            kh.a r0 = r3.lruCache
            if (r0 != 0) goto L5
            goto L3b
        L5:
            r0.o(r4)     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L2d
            android.util.LruCache<java.lang.String, java.lang.String> r0 = r3.memoryCache
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicLong r1 = r3.writeCount     // Catch: java.lang.Throwable -> L17
            r1.incrementAndGet()     // Catch: java.lang.Throwable -> L17
            android.util.LruCache<java.lang.String, java.lang.String> r3 = r3.memoryCache     // Catch: java.lang.Throwable -> L17
            r3.put(r4, r5)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            return
        L17:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r3
        L1a:
            r0 = move-exception
            android.util.LruCache<java.lang.String, java.lang.String> r1 = r3.memoryCache
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLong r2 = r3.writeCount     // Catch: java.lang.Throwable -> L2a
            r2.incrementAndGet()     // Catch: java.lang.Throwable -> L2a
            android.util.LruCache<java.lang.String, java.lang.String> r3 = r3.memoryCache     // Catch: java.lang.Throwable -> L2a
            r3.put(r4, r5)     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2a
            throw r0
        L2a:
            r3 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2a
            throw r3
        L2d:
            android.util.LruCache<java.lang.String, java.lang.String> r0 = r3.memoryCache
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicLong r1 = r3.writeCount     // Catch: java.lang.Throwable -> L3c
            r1.incrementAndGet()     // Catch: java.lang.Throwable -> L3c
            android.util.LruCache<java.lang.String, java.lang.String> r3 = r3.memoryCache     // Catch: java.lang.Throwable -> L3c
            r3.put(r4, r5)     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
        L3b:
            return
        L3c:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            throw r3
    }

    public final void o(java.lang.String r3) {
            r2 = this;
            android.util.LruCache<java.lang.String, java.lang.String> r0 = r2.memoryCache
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicLong r1 = r2.writeCount     // Catch: java.lang.Throwable -> L10
            r1.incrementAndGet()     // Catch: java.lang.Throwable -> L10
            if (r3 == 0) goto L12
            android.util.LruCache<java.lang.String, java.lang.String> r2 = r2.memoryCache     // Catch: java.lang.Throwable -> L10
            r2.remove(r3)     // Catch: java.lang.Throwable -> L10
            goto L12
        L10:
            r2 = move-exception
            goto L14
        L12:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return
        L14:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r2
    }

    public final java.lang.String p(long r5) throws java.io.IOException {
            r4 = this;
            kh.a r0 = r4.lruCache
            r1 = 0
            if (r0 != 0) goto L6
            goto L46
        L6:
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            android.util.LruCache<java.lang.String, java.lang.String> r6 = r4.memoryCache     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            java.lang.Object r6 = r6.get(r5)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            if (r6 == 0) goto L15
            return r6
        L15:
            java.util.concurrent.atomic.AtomicLong r6 = r4.writeCount     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            long r2 = r6.get()     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            kh.a r6 = r4.lruCache     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            kh.a$e r6 = r6.h(r5)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            if (r6 == 0) goto L31
            java.lang.String r0 = r6.a()     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L41
            r4.w(r2, r5, r0)     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L41
            r6.close()     // Catch: java.lang.Exception -> L2d
        L2d:
            return r0
        L2e:
            r4 = move-exception
            r1 = r6
            goto L3b
        L31:
            if (r6 == 0) goto L46
            r6.close()     // Catch: java.lang.Exception -> L46
            return r1
        L37:
            r4 = move-exception
            goto L3b
        L39:
            r6 = r1
            goto L41
        L3b:
            if (r1 == 0) goto L40
            r1.close()     // Catch: java.lang.Exception -> L40
        L40:
            throw r4
        L41:
            if (r6 == 0) goto L46
            r6.close()     // Catch: java.lang.Exception -> L46
        L46:
            return r1
    }

    public final java.lang.String q(java.lang.String r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            r1 = 0
            if (r0 == 0) goto L8
            goto L49
        L8:
            kh.a r0 = r5.lruCache
            if (r0 != 0) goto Ld
            goto L49
        Ld:
            android.util.LruCache<java.lang.String, java.lang.String> r0 = r5.memoryCache
            java.lang.Object r0 = r0.get(r6)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L18
            return r0
        L18:
            java.util.concurrent.atomic.AtomicLong r0 = r5.writeCount
            long r2 = r0.get()
            kh.a r0 = r5.lruCache     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            kh.a$e r0 = r0.h(r6)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            if (r0 == 0) goto L34
            java.lang.String r4 = r0.a()     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L44
            r5.w(r2, r6, r4)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L44
            r0.close()     // Catch: java.lang.Exception -> L30
        L30:
            return r4
        L31:
            r5 = move-exception
            r1 = r0
            goto L3e
        L34:
            if (r0 == 0) goto L49
            r0.close()     // Catch: java.lang.Exception -> L49
            return r1
        L3a:
            r5 = move-exception
            goto L3e
        L3c:
            r0 = r1
            goto L44
        L3e:
            if (r1 == 0) goto L43
            r1.close()     // Catch: java.lang.Exception -> L43
        L43:
            throw r5
        L44:
            if (r0 == 0) goto L49
            r0.close()     // Catch: java.lang.Exception -> L49
        L49:
            return r1
    }

    public final java.lang.String r(long r2) {
            r1 = this;
            r0 = 0
            kh.a r1 = r1.versionCache     // Catch: java.lang.Throwable -> L15 java.io.IOException -> L23
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L15 java.io.IOException -> L23
            kh.a$e r0 = r1.h(r2)     // Catch: java.lang.Throwable -> L15 java.io.IOException -> L23
            if (r0 == 0) goto L17
            java.lang.String r1 = r0.a()     // Catch: java.lang.Throwable -> L15 java.io.IOException -> L23
            r0.close()
            return r1
        L15:
            r1 = move-exception
            goto L1d
        L17:
            if (r0 == 0) goto L26
        L19:
            r0.close()
            goto L26
        L1d:
            if (r0 == 0) goto L22
            r0.close()
        L22:
            throw r1
        L23:
            if (r0 == 0) goto L26
            goto L19
        L26:
            java.lang.String r1 = "1"
            return r1
    }

    public final void s(long r3) {
            r2 = this;
            kh.a r0 = r2.versionCache     // Catch: java.io.IOException -> L3a
            java.lang.String r1 = java.lang.String.valueOf(r3)     // Catch: java.io.IOException -> L3a
            kh.a$c r0 = r0.c(r1)     // Catch: java.io.IOException -> L3a
            if (r0 == 0) goto L3a
            java.lang.String r2 = r2.r(r3)     // Catch: java.io.IOException -> L3a
            r3 = 0
            if (r2 == 0) goto L1c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.io.IOException -> L3a
            int r2 = r2.intValue()     // Catch: java.io.IOException -> L3a
            goto L1d
        L1c:
            r2 = r3
        L1d:
            r4 = 1
            int r2 = r2 + r4
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.io.IOException -> L3a
            r0.c(r2)     // Catch: java.io.IOException -> L3a
            boolean r2 = r0.f62931c     // Catch: java.io.IOException -> L3a
            kh.a r1 = r0.f62932d     // Catch: java.io.IOException -> L3a
            if (r2 == 0) goto L37
            p230kh.a.a(r1, r0, r3)     // Catch: java.io.IOException -> L3a
            kh.a$d r2 = r0.f62929a     // Catch: java.io.IOException -> L3a
            java.lang.String r2 = r2.f62934a     // Catch: java.io.IOException -> L3a
            r1.o(r2)     // Catch: java.io.IOException -> L3a
            return
        L37:
            p230kh.a.a(r1, r0, r4)     // Catch: java.io.IOException -> L3a
        L3a:
            return
    }

    public final void t() {
            r2 = this;
            kh.a r0 = r2.lruCache
            if (r0 != 0) goto L11
            java.lang.Thread r0 = new java.lang.Thread
            i7.j$a r1 = new i7.j$a
            r1.<init>(r2)
            r0.<init>(r1)
            r0.start()
        L11:
            return
    }

    public final void u(long r3) {
            r2 = this;
            kh.a r0 = r2.lruCache
            if (r0 != 0) goto L5
            goto L24
        L5:
            java.lang.String r1 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L14 java.io.IOException -> L1d
            r0.o(r1)     // Catch: java.lang.Throwable -> L14 java.io.IOException -> L1d
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.o(r3)
            return
        L14:
            r0 = move-exception
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.o(r3)
            throw r0
        L1d:
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.o(r3)
        L24:
            return
    }

    public final void v(java.lang.String r2) {
            r1 = this;
            kh.a r0 = r1.lruCache     // Catch: java.lang.Throwable -> L9 java.lang.Exception -> Le
            r0.o(r2)     // Catch: java.lang.Throwable -> L9 java.lang.Exception -> Le
            r1.o(r2)
            return
        L9:
            r0 = move-exception
            r1.o(r2)
            throw r0
        Le:
            r1.o(r2)
            return
    }

    public final void w(long r4, java.lang.String r6, java.lang.String r7) {
            r3 = this;
            if (r7 != 0) goto L3
            return
        L3:
            android.util.LruCache<java.lang.String, java.lang.String> r0 = r3.memoryCache
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicLong r1 = r3.writeCount     // Catch: java.lang.Throwable -> L16
            long r1 = r1.get()     // Catch: java.lang.Throwable -> L16
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 != 0) goto L18
            android.util.LruCache<java.lang.String, java.lang.String> r3 = r3.memoryCache     // Catch: java.lang.Throwable -> L16
            r3.put(r6, r7)     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r3 = move-exception
            goto L1a
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            return
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r3
    }
}
