package androidx.databinding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements android.view.Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.databinding.ViewDataBinding f30593a;

    public o(androidx.databinding.ViewDataBinding r1) {
            r0 = this;
            r0.<init>()
            r0.f30593a = r1
            return
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long r1) {
            r0 = this;
            androidx.databinding.ViewDataBinding r0 = r0.f30593a
            androidx.databinding.ViewDataBinding$e r0 = r0.f30561a
            r0.run()
            return
    }
}
