package androidx.fragment.app;

import android.transition.Transition;
import p047C3.RunnableC0520e;

/* JADX INFO: renamed from: androidx.fragment.app.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9004W implements Transition.TransitionListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC0520e f31476a;

    public C9004W(RunnableC0520e runnableC0520e) {
        this.f31476a = runnableC0520e;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        this.f31476a.run();
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
    }
}
