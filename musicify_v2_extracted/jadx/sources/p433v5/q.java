package p433v5;

import F.C1093a;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1093a f77367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f77368b;

    public q(p pVar, C1093a c1093a) {
        this.f77368b = pVar;
        this.f77367a = c1093a;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f77367a.remove(animator);
        this.f77368b.f77334L.remove(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f77368b.f77334L.add(animator);
    }
}
