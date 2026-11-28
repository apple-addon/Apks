package O3;

import android.os.HandlerThread;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Tf.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14434a;

    public /* synthetic */ d(int i10) {
        this.f14434a = i10;
    }

    @Override // Tf.r
    public final Object get() {
        return new HandlerThread(e.s(this.f14434a, "ExoPlayer:MediaCodecQueueingThread:"));
    }
}
