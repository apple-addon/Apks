package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2940m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.paging.C2940m.b f32813a;

    /* JADX INFO: renamed from: androidx.paging.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.paging.o0 f32814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Qj.o0 f32815b;

        public a() {
                r4 = this;
                r4.<init>()
                Pj.a r0 = Pj.a.DROP_OLDEST
                r1 = 1
                r2 = 0
                r3 = 2
                Qj.o0 r0 = Qj.q0.b(r1, r2, r0, r3)
                r4.f32815b = r0
                return
        }
    }

    /* JADX INFO: renamed from: androidx.paging.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.paging.C2940m.a f32816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.paging.C2940m.a f32817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.paging.o0.a f32818c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.concurrent.locks.ReentrantLock f32819d;

        public b(androidx.paging.C2940m r1) {
                r0 = this;
                r0.<init>()
                androidx.paging.m$a r1 = new androidx.paging.m$a
                r1.<init>()
                r0.f32816a = r1
                androidx.paging.m$a r1 = new androidx.paging.m$a
                r1.<init>()
                r0.f32817b = r1
                java.util.concurrent.locks.ReentrantLock r1 = new java.util.concurrent.locks.ReentrantLock
                r1.<init>()
                r0.f32819d = r1
                return
        }

        public final void a(androidx.paging.o0.a r2, p308oi.p<? super androidx.paging.C2940m.a, ? super androidx.paging.C2940m.a, kotlin.Unit> r3) {
                r1 = this;
                java.util.concurrent.locks.ReentrantLock r0 = r1.f32819d
                r0.lock()     // Catch: java.lang.Throwable -> La
                if (r2 == 0) goto Lc
                r1.f32818c = r2     // Catch: java.lang.Throwable -> La
                goto Lc
            La:
                r1 = move-exception
                goto L19
            Lc:
                androidx.paging.m$a r2 = r1.f32816a     // Catch: java.lang.Throwable -> La
                androidx.paging.m$a r1 = r1.f32817b     // Catch: java.lang.Throwable -> La
                r3.invoke(r2, r1)     // Catch: java.lang.Throwable -> La
                kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> La
                r0.unlock()
                return
            L19:
                r0.unlock()
                throw r1
        }
    }

    /* JADX INFO: renamed from: androidx.paging.m$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32820a = null;

        static {
                T4.D[] r0 = T4.D.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                T4.D r1 = T4.D.PREPEND     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                T4.D r1 = T4.D.APPEND     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.paging.C2940m.c.f32820a = r0
                return
        }
    }

    public C2940m() {
            r1 = this;
            r1.<init>()
            androidx.paging.m$b r0 = new androidx.paging.m$b
            r0.<init>(r1)
            r1.f32813a = r0
            return
    }
}
