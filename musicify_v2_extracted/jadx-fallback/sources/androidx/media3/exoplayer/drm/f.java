package androidx.media3.exoplayer.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface f {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends java.io.IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f31931a;

        public a(int r1, java.lang.Throwable r2) {
                r0 = this;
                r0.<init>(r2)
                r0.f31931a = r1
                return
        }
    }

    java.util.UUID a();

    H3.b b();

    void c(androidx.media3.exoplayer.drm.j.a r1);

    void d(androidx.media3.exoplayer.drm.j.a r1);

    boolean e(java.lang.String r1);

    androidx.media3.exoplayer.drm.f.a getError();

    int getState();

    default boolean playClearSamplesWithoutKeys() {
            r0 = this;
            r0 = 0
            return r0
    }
}
