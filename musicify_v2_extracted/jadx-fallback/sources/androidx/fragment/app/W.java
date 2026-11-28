package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W implements android.transition.Transition.TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3.RunnableC0987e f31015a;

    public W(C3.RunnableC0987e r1) {
            r0 = this;
            r0.<init>()
            r0.f31015a = r1
            return
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(android.transition.Transition r1) {
            r0 = this;
            return
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(android.transition.Transition r1) {
            r0 = this;
            C3.e r0 = r0.f31015a
            r0.run()
            return
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(android.transition.Transition r1) {
            r0 = this;
            return
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(android.transition.Transition r1) {
            r0 = this;
            return
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(android.transition.Transition r1) {
            r0 = this;
            return
    }
}
