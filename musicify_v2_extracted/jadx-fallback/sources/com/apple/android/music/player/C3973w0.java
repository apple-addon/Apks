package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3973w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.player.C3973w0 f47153a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f47154b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final android.util.LruCache<java.lang.String, com.apple.android.music.player.C3973w0.a> f47155c = null;

    /* JADX INFO: renamed from: com.apple.android.music.player.w0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.Map<java.lang.String, ? extends java.lang.Object> f47156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f47157b;

        public a() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public a(boolean r2) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f47156a = r0
                r1.f47157b = r2
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L1d
            L3:
                boolean r0 = r3 instanceof com.apple.android.music.player.C3973w0.a
                if (r0 != 0) goto L8
                goto L1b
            L8:
                com.apple.android.music.player.w0$a r3 = (com.apple.android.music.player.C3973w0.a) r3
                java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r2.f47156a
                java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r3.f47156a
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L15
                goto L1b
            L15:
                boolean r2 = r2.f47157b
                boolean r3 = r3.f47157b
                if (r2 == r3) goto L1d
            L1b:
                r2 = 0
                return r2
            L1d:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r1 = this;
                java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r1.f47156a
                if (r0 != 0) goto L6
                r0 = 0
                goto La
            L6:
                int r0 = r0.hashCode()
            La:
                int r0 = r0 * 31
                boolean r1 = r1.f47157b
                int r1 = java.lang.Boolean.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r3 = this;
                java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r3.f47156a
                boolean r3 = r3.f47157b
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "EditorialVideoHolder(editorialVideo="
                r1.<init>(r2)
                r1.append(r0)
                java.lang.String r0 = ", inFlight="
                r1.append(r0)
                r1.append(r3)
                java.lang.String r3 = ")"
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                return r3
        }
    }

    static {
            com.apple.android.music.player.w0 r0 = new com.apple.android.music.player.w0
            r0.<init>()
            com.apple.android.music.player.C3973w0.f47153a = r0
            int r0 = Hj.a.f6551d
            r0 = 500(0x1f4, float:7.0E-43)
            Hj.c r1 = Hj.c.MILLISECONDS
            long r0 = Gj.C1149a.u(r0, r1)
            com.apple.android.music.player.C3973w0.f47154b = r0
            android.util.LruCache r0 = new android.util.LruCache
            r1 = 100
            r0.<init>(r1)
            com.apple.android.music.player.C3973w0.f47155c = r0
            return
    }
}
