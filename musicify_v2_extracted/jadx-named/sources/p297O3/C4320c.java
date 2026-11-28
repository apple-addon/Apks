package p297O3;

import android.os.HandlerThread;
import p413Tf.InterfaceC6476r;

/* JADX INFO: renamed from: O3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4320c implements InterfaceC6476r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14616a;

    public /* synthetic */ C4320c(int i10) {
        this.f14616a = i10;
    }

    @Override // p413Tf.InterfaceC6476r
    public final Object get() {
        return new HandlerThread(C4322e.m6582s(this.f14616a, "ExoPlayer:MediaCodecAsyncAdapter:"));
    }
}
