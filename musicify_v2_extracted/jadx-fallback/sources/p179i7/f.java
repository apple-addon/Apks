package p179i7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public final enum f extends java.lang.Enum<p179i7.f> {
    private static final /* synthetic */ p179i7.f[] $VALUES = null;
    public static final java.lang.String DISK_LRU_CACHE_SCHEME = "disk_lru_cache:";
    public static final p179i7.f INSTANCE = null;
    private static java.lang.String TAG;
    private static final java.util.Map<java.lang.String, java.util.concurrent.locks.ReentrantLock> locks = null;
    private boolean isInitializing;
    private p230kh.a lruCache;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.e<java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p179i7.f f59711a;

        public a(p179i7.f r1) {
                r0 = this;
                r0.<init>()
                r0.f59711a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Integer r3) throws java.lang.Throwable {
                r2 = this;
                java.lang.Integer r3 = (java.lang.Integer) r3
                i7.f r2 = r2.f59711a
                r2.getClass()     // Catch: java.io.IOException -> L25
                com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.io.IOException -> L25
                android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.io.IOException -> L25
                java.io.File r0 = new java.io.File     // Catch: java.io.IOException -> L25
                java.io.File r3 = r3.getCacheDir()     // Catch: java.io.IOException -> L25
                java.lang.String r1 = "diskLruCache"
                r0.<init>(r3, r1)     // Catch: java.io.IOException -> L25
                int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.io.IOException -> L25
                kh.a r3 = p230kh.a.j(r3, r0)     // Catch: java.io.IOException -> L25
                p179i7.f.e(r2, r3)     // Catch: java.io.IOException -> L25
                p179i7.f.a(r2)     // Catch: java.io.IOException -> L25
                return
            L25:
                i7.f r2 = p179i7.f.INSTANCE
                return
        }
    }

    static {
            i7.f r0 = new i7.f
            java.lang.String r1 = "INSTANCE"
            r2 = 0
            r0.<init>(r1, r2)
            r0.isInitializing = r2
            p179i7.f.INSTANCE = r0
            i7.f[] r0 = new p179i7.f[]{r0}
            p179i7.f.$VALUES = r0
            java.lang.Class<i7.f> r0 = p179i7.f.class
            java.lang.String r0 = r0.getSimpleName()
            p179i7.f.TAG = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            p179i7.f.locks = r0
            return
    }

    public f() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static /* bridge */ /* synthetic */ void a(p179i7.f r1) {
            r0 = 0
            r1.isInitializing = r0
            return
    }

    public static /* bridge */ /* synthetic */ void e(p179i7.f r0, p230kh.a r1) {
            r0.lruCache = r1
            return
    }

    public static p179i7.f valueOf(java.lang.String r1) {
            java.lang.Class<i7.f> r0 = p179i7.f.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            i7.f r1 = (p179i7.f) r1
            return r1
    }

    public static p179i7.f[] values() {
            i7.f[] r0 = p179i7.f.$VALUES
            java.lang.Object r0 = r0.clone()
            i7.f[] r0 = (p179i7.f[]) r0
            return r0
    }

    public final java.io.InputStream g(long r1) {
            r0 = this;
            kh.a r0 = r0.lruCache     // Catch: java.io.IOException -> L12
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.io.IOException -> L12
            kh.a$e r0 = r0.h(r1)     // Catch: java.io.IOException -> L12
            if (r0 == 0) goto L12
            java.io.InputStream[] r0 = r0.f62939a     // Catch: java.io.IOException -> L12
            r1 = 0
            r0 = r0[r1]     // Catch: java.io.IOException -> L12
            return r0
        L12:
            r0 = 0
            return r0
    }

    public final synchronized void n() {
            r3 = this;
            monitor-enter(r3)
            kh.a r0 = r3.lruCache     // Catch: java.lang.Throwable -> L25
            if (r0 != 0) goto L27
            boolean r0 = r3.isInitializing     // Catch: java.lang.Throwable -> L25
            if (r0 != 0) goto L27
            r0 = 1
            r3.isInitializing = r0     // Catch: java.lang.Throwable -> L25
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L25
            Kh.n r0 = p522zh.i.h(r0)     // Catch: java.lang.Throwable -> L25
            Oh.f r1 = Wh.a.f25062c     // Catch: java.lang.Throwable -> L25
            Kh.p r0 = r0.i(r1)     // Catch: java.lang.Throwable -> L25
            i7.f$a r1 = new i7.f$a     // Catch: java.lang.Throwable -> L25
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L25
            Fh.a$j r2 = Fh.a.f4432e     // Catch: java.lang.Throwable -> L25
            r0.j(r1, r2)     // Catch: java.lang.Throwable -> L25
            goto L27
        L25:
            r0 = move-exception
            goto L29
        L27:
            monitor-exit(r3)
            return
        L29:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r0
    }
}
