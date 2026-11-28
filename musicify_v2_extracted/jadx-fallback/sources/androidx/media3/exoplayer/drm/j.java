package androidx.media3.exoplayer.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface j {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f31941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final R3.InterfaceC1871v.b f31942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.concurrent.CopyOnWriteArrayList<androidx.media3.exoplayer.drm.j.a.C0376a> f31943c;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0376a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public android.os.Handler f31944a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public androidx.media3.exoplayer.drm.j f31945b;
        }

        public a() {
                r3 = this;
                java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
                r0.<init>()
                r1 = 0
                r2 = 0
                r3.<init>(r0, r1, r2)
                return
        }

        public a(java.util.concurrent.CopyOnWriteArrayList<androidx.media3.exoplayer.drm.j.a.C0376a> r1, int r2, R3.InterfaceC1871v.b r3) {
                r0 = this;
                r0.<init>()
                r0.f31943c = r1
                r0.f31941a = r2
                r0.f31942b = r3
                return
        }

        public final void a(androidx.media3.exoplayer.drm.v r5) {
                r4 = this;
                java.util.concurrent.CopyOnWriteArrayList<androidx.media3.exoplayer.drm.j$a$a> r0 = r4.f31943c
                java.util.Iterator r0 = r0.iterator()
            L6:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L1f
                java.lang.Object r1 = r0.next()
                androidx.media3.exoplayer.drm.j$a$a r1 = (androidx.media3.exoplayer.drm.j.a.C0376a) r1
                androidx.media3.exoplayer.drm.j r2 = r1.f31945b
                androidx.media3.exoplayer.drm.h r3 = new androidx.media3.exoplayer.drm.h
                r3.<init>(r4, r2, r5)
                android.os.Handler r1 = r1.f31944a
                C3.d0.S(r1, r3)
                goto L6
            L1f:
                return
        }

        public final void b() {
                r5 = this;
                java.util.concurrent.CopyOnWriteArrayList<androidx.media3.exoplayer.drm.j$a$a> r0 = r5.f31943c
                java.util.Iterator r0 = r0.iterator()
            L6:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L20
                java.lang.Object r1 = r0.next()
                androidx.media3.exoplayer.drm.j$a$a r1 = (androidx.media3.exoplayer.drm.j.a.C0376a) r1
                androidx.media3.exoplayer.drm.j r2 = r1.f31945b
                Cg.d r3 = new Cg.d
                r4 = 3
                r3.<init>(r5, r4, r2)
                android.os.Handler r1 = r1.f31944a
                C3.d0.S(r1, r3)
                goto L6
            L20:
                return
        }

        public final void c(int r5) {
                r4 = this;
                java.util.concurrent.CopyOnWriteArrayList<androidx.media3.exoplayer.drm.j$a$a> r0 = r4.f31943c
                java.util.Iterator r0 = r0.iterator()
            L6:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L1f
                java.lang.Object r1 = r0.next()
                androidx.media3.exoplayer.drm.j$a$a r1 = (androidx.media3.exoplayer.drm.j.a.C0376a) r1
                androidx.media3.exoplayer.drm.j r2 = r1.f31945b
                androidx.media3.exoplayer.drm.i r3 = new androidx.media3.exoplayer.drm.i
                r3.<init>(r4, r2, r5)
                android.os.Handler r1 = r1.f31944a
                C3.d0.S(r1, r3)
                goto L6
            L1f:
                return
        }

        public final void d(java.lang.Exception r5) {
                r4 = this;
                java.util.concurrent.CopyOnWriteArrayList<androidx.media3.exoplayer.drm.j$a$a> r0 = r4.f31943c
                java.util.Iterator r0 = r0.iterator()
            L6:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L1f
                java.lang.Object r1 = r0.next()
                androidx.media3.exoplayer.drm.j$a$a r1 = (androidx.media3.exoplayer.drm.j.a.C0376a) r1
                androidx.media3.exoplayer.drm.j r2 = r1.f31945b
                androidx.media3.exoplayer.drm.g r3 = new androidx.media3.exoplayer.drm.g
                r3.<init>(r4, r2, r5)
                android.os.Handler r1 = r1.f31944a
                C3.d0.S(r1, r3)
                goto L6
            L1f:
                return
        }

        public final void e() {
                r5 = this;
                java.util.concurrent.CopyOnWriteArrayList<androidx.media3.exoplayer.drm.j$a$a> r0 = r5.f31943c
                java.util.Iterator r0 = r0.iterator()
            L6:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L20
                java.lang.Object r1 = r0.next()
                androidx.media3.exoplayer.drm.j$a$a r1 = (androidx.media3.exoplayer.drm.j.a.C0376a) r1
                androidx.media3.exoplayer.drm.j r2 = r1.f31945b
                X3.B r3 = new X3.B
                r4 = 1
                r3.<init>(r5, r4, r2)
                android.os.Handler r1 = r1.f31944a
                C3.d0.S(r1, r3)
                goto L6
            L20:
                return
        }
    }

    @java.lang.Deprecated
    default void onDrmKeysLoaded(int r1, R3.InterfaceC1871v.b r2) {
            r0 = this;
            return
    }

    default void onDrmKeysLoaded(int r1, R3.InterfaceC1871v.b r2, androidx.media3.exoplayer.drm.v r3) {
            r0 = this;
            return
    }

    default void onDrmKeysRestored(int r1, R3.InterfaceC1871v.b r2) {
            r0 = this;
            return
    }

    default void onDrmSessionAcquired(int r1, R3.InterfaceC1871v.b r2, int r3) {
            r0 = this;
            return
    }

    default void onDrmSessionManagerError(int r1, R3.InterfaceC1871v.b r2, java.lang.Exception r3) {
            r0 = this;
            return
    }

    default void onDrmSessionReleased(int r1, R3.InterfaceC1871v.b r2) {
            r0 = this;
            return
    }
}
