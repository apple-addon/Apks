package p297O3;

import android.os.HandlerThread;
import p413Tf.InterfaceC6476r;

/* JADX INFO: renamed from: O3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4321d implements InterfaceC6476r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14617a;

    public /* synthetic */ C4321d(int i10) {
        this.f14617a = i10;
    }

    @Override // p413Tf.InterfaceC6476r
    public final Object get() {
        return new HandlerThread(C4322e.m6582s(this.f14617a, "ExoPlayer:MediaCodecQueueingThread:"));
    }
}
