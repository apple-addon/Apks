package O3;

import android.os.HandlerThread;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Tf.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14433a;

    public /* synthetic */ c(int i10) {
        this.f14433a = i10;
    }

    @Override // Tf.r
    public final Object get() {
        return new HandlerThread(e.s(this.f14433a, "ExoPlayer:MediaCodecAsyncAdapter:"));
    }
}
