package androidx.databinding;

import android.view.Choreographer;

/* JADX INFO: renamed from: androidx.databinding.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC8888o implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewDataBinding f31047a;

    public ChoreographerFrameCallbackC8888o(ViewDataBinding viewDataBinding) {
        this.f31047a = viewDataBinding;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        this.f31047a.f31014a.run();
    }
}
