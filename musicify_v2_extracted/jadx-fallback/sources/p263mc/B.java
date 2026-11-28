package p263mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.D f65194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f65195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.view.View f65196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f65197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ android.view.ViewPropertyAnimator f65198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p263mc.y f65199f;

    public B(p263mc.y r1, androidx.recyclerview.widget.RecyclerView.D r2, int r3, android.view.View r4, int r5, android.view.ViewPropertyAnimator r6) {
            r0 = this;
            r0.f65199f = r1
            r0.f65194a = r2
            r0.f65195b = r3
            r0.f65196c = r4
            r0.f65197d = r5
            r0.f65198e = r6
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(android.animation.Animator r3) {
            r2 = this;
            int r3 = r2.f65195b
            r0 = 0
            android.view.View r1 = r2.f65196c
            if (r3 == 0) goto La
            r1.setTranslationX(r0)
        La:
            int r2 = r2.f65197d
            if (r2 == 0) goto L11
            r1.setTranslationY(r0)
        L11:
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            android.view.ViewPropertyAnimator r2 = r1.f65198e
            r0 = 0
            r2.setListener(r0)
            mc.y r2 = r1.f65199f
            androidx.recyclerview.widget.RecyclerView$D r1 = r1.f65194a
            r2.c(r1)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r2.f65432p
            r0.remove(r1)
            r2.u()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r1) {
            r0 = this;
            mc.y r1 = r0.f65199f
            androidx.recyclerview.widget.RecyclerView$D r0 = r0.f65194a
            r1.q(r0)
            return
    }
}
