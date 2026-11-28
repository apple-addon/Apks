package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p020ai.InterfaceC2824d
public abstract class e0<T> extends androidx.paging.AbstractC2935h<java.lang.Integer, T> {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<T> {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public abstract void a(int r1, java.util.List r2);

        public abstract void b(int r1, java.util.List r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32716b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32717c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f32718d;

        public b(int r1, int r2, int r3, boolean r4) {
                r0 = this;
                r0.<init>()
                r0.f32715a = r1
                r0.f32716b = r2
                r0.f32717c = r3
                r0.f32718d = r4
                if (r1 < 0) goto L32
                if (r2 < 0) goto L22
                if (r3 < 0) goto L12
                return
            L12:
                java.lang.String r0 = "invalid page size: "
                java.lang.String r0 = F9.c.a(r3, r0)
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = r0.toString()
                r1.<init>(r0)
                throw r1
            L22:
                java.lang.String r0 = "invalid load size: "
                java.lang.String r0 = F9.c.a(r2, r0)
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = r0.toString()
                r1.<init>(r0)
                throw r1
            L32:
                java.lang.String r0 = "invalid start position: "
                java.lang.String r0 = F9.c.a(r1, r0)
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = r0.toString()
                r1.<init>(r0)
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<T> {
        public c() {
                r0 = this;
                r0.<init>()
                return
        }

        public abstract void a(java.util.List<? extends T> r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32720b;

        public d(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f32719a = r1
                r0.f32720b = r2
                return
        }
    }

    public e0() {
            r1 = this;
            androidx.paging.h$d r0 = androidx.paging.AbstractC2935h.d.POSITIONAL
            r1.<init>(r0)
            return
    }

    @Override // androidx.paging.AbstractC2935h
    public final java.lang.Integer b(java.lang.Object r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot get key by item in positionalDataSource"
            r0.<init>(r1)
            throw r0
    }

    @Override // androidx.paging.AbstractC2935h
    public final java.lang.Object e(androidx.paging.AbstractC2935h.e r7, p150gi.c r8) {
            r6 = this;
            r0 = 2
            T4.D r1 = r7.f32753a
            T4.D r2 = T4.D.REFRESH
            r3 = 1
            K r4 = r7.f32754b
            int r5 = r7.f32757e
            if (r1 != r2) goto L52
            r1 = 0
            boolean r2 = r7.f32756d
            int r7 = r7.f32755c
            if (r4 == 0) goto L32
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r2 == 0) goto L2b
            int r7 = r7 / r5
            int r7 = java.lang.Math.max(r7, r0)
            int r7 = r7 * r5
            int r0 = r7 / 2
            int r4 = r4 - r0
            int r4 = r4 / r5
            int r4 = r4 * r5
            int r1 = java.lang.Math.max(r1, r4)
            goto L32
        L2b:
            int r0 = r7 / 2
            int r4 = r4 - r0
            int r1 = java.lang.Math.max(r1, r4)
        L32:
            androidx.paging.e0$b r0 = new androidx.paging.e0$b
            r0.<init>(r1, r7, r5, r2)
            Nj.l r7 = new Nj.l
            kotlin.coroutines.Continuation r8 = com.apple.android.music.library3.W.c(r8)
            r7.<init>(r3, r8)
            r7.s()
            androidx.paging.f0 r8 = new androidx.paging.f0
            r8.<init>(r6, r7, r0)
            r6.g(r0, r8)
            java.lang.Object r6 = r7.r()
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            return r6
        L52:
            kotlin.jvm.internal.l.d(r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r0 = r4.intValue()
            T4.D r1 = T4.D.PREPEND
            T4.D r7 = r7.f32753a
            if (r7 != r1) goto L66
            int r5 = java.lang.Math.min(r5, r0)
            int r0 = r0 - r5
        L66:
            androidx.paging.e0$d r7 = new androidx.paging.e0$d
            r7.<init>(r0, r5)
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r8 = com.apple.android.music.library3.W.c(r8)
            r0.<init>(r3, r8)
            r0.s()
            androidx.paging.g0 r8 = new androidx.paging.g0
            r8.<init>(r7, r6, r0)
            r6.h(r7, r8)
            java.lang.Object r6 = r0.r()
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            return r6
    }

    public abstract void g(androidx.paging.e0.b r1, androidx.paging.e0.a<T> r2);

    public abstract void h(androidx.paging.e0.d r1, androidx.paging.e0.c<T> r2);
}
