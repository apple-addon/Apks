package androidx.media3.exoplayer.drm;

import java.io.IOException;
import java.util.UUID;
import p154H3.InterfaceC1886b;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9207f {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends IOException {

        /* JADX INFO: renamed from: a */
        public final int f32407a;

        public a(int i10, Throwable th2) {
            super(th2);
            this.f32407a = i10;
        }
    }

    /* JADX INFO: renamed from: a */
    UUID mo12959a();

    /* JADX INFO: renamed from: b */
    InterfaceC1886b mo12960b();

    /* JADX INFO: renamed from: c */
    void mo12961c(InterfaceC9211j.a aVar);

    /* JADX INFO: renamed from: d */
    void mo12962d(InterfaceC9211j.a aVar);

    /* JADX INFO: renamed from: e */
    boolean mo12963e(String str);

    a getError();

    int getState();

    default boolean playClearSamplesWithoutKeys() {
        return false;
    }
}
