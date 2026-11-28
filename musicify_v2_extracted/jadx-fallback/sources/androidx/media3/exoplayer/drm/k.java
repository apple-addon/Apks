package androidx.media3.exoplayer.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.media3.exoplayer.drm.k.a f31946a = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.media3.exoplayer.drm.k {
        @Override // androidx.media3.exoplayer.drm.k
        public final int a(p509z3.r r1) {
                r0 = this;
                z3.p r0 = r1.f86919s
                if (r0 == 0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // androidx.media3.exoplayer.drm.k
        public final androidx.media3.exoplayer.drm.f b(androidx.media3.exoplayer.drm.j.a r2, p509z3.r r3) {
                r1 = this;
                z3.p r1 = r3.f86919s
                if (r1 != 0) goto L6
                r1 = 0
                return r1
            L6:
                androidx.media3.exoplayer.drm.o r1 = new androidx.media3.exoplayer.drm.o
                androidx.media3.exoplayer.drm.f$a r2 = new androidx.media3.exoplayer.drm.f$a
                androidx.media3.exoplayer.drm.z r3 = new androidx.media3.exoplayer.drm.z
                r3.<init>()
                r0 = 6001(0x1771, float:8.409E-42)
                r2.<init>(r0, r3)
                r1.<init>(r2)
                return r1
        }

        @Override // androidx.media3.exoplayer.drm.k
        public final void d(android.os.Looper r1, J3.R0 r2) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final J3.G f31947r = null;

        static {
                J3.G r0 = new J3.G
                r1 = 4
                r0.<init>(r1)
                androidx.media3.exoplayer.drm.k.b.f31947r = r0
                return
        }

        void release();
    }

    static {
            androidx.media3.exoplayer.drm.k$a r0 = new androidx.media3.exoplayer.drm.k$a
            r0.<init>()
            androidx.media3.exoplayer.drm.k.f31946a = r0
            return
    }

    int a(p509z3.r r1);

    androidx.media3.exoplayer.drm.f b(androidx.media3.exoplayer.drm.j.a r1, p509z3.r r2);

    default androidx.media3.exoplayer.drm.k.b c(androidx.media3.exoplayer.drm.j.a r1, p509z3.r r2) {
            r0 = this;
            J3.G r0 = androidx.media3.exoplayer.drm.k.b.f31947r
            return r0
    }

    void d(android.os.Looper r1, J3.R0 r2);

    default void prepare() {
            r0 = this;
            return
    }

    default void release() {
            r0 = this;
            return
    }
}
