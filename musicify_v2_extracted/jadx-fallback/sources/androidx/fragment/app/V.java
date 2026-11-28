package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V implements android.transition.Transition.TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f31010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f31011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f31012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f31013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.U f31014e;

    public V(androidx.fragment.app.U r1, java.lang.Object r2, java.util.ArrayList r3, java.lang.Object r4, java.util.ArrayList r5) {
            r0 = this;
            r0.<init>()
            r0.f31014e = r1
            r0.f31010a = r2
            r0.f31011b = r3
            r0.f31012c = r4
            r0.f31013d = r5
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
            r1.removeListener(r0)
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
    public final void onTransitionStart(android.transition.Transition r4) {
            r3 = this;
            r4 = 0
            androidx.fragment.app.U r0 = r3.f31014e
            java.lang.Object r1 = r3.f31010a
            if (r1 == 0) goto Lc
            java.util.ArrayList r2 = r3.f31011b
            r0.t(r1, r2, r4)
        Lc:
            java.lang.Object r1 = r3.f31012c
            if (r1 == 0) goto L15
            java.util.ArrayList r3 = r3.f31013d
            r0.t(r1, r3, r4)
        L15:
            return
    }
}
