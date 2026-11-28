package androidx.media3.exoplayer.drm;

import java.io.IOException;
import java.util.UUID;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface f {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f31931a;

        public a(int i10, Throwable th2) {
            super(th2);
            this.f31931a = i10;
        }
    }

    UUID a();

    H3.b b();

    void c(j.a aVar);

    void d(j.a aVar);

    boolean e(String str);

    a getError();

    int getState();

    default boolean playClearSamplesWithoutKeys() {
        return false;
    }
}
