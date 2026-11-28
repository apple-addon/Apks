package p263mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mc.y.d f65204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.ViewPropertyAnimator f65205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.view.View f65206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p263mc.y f65207d;

    public D(p263mc.y r1, mc.y.d r2, android.view.ViewPropertyAnimator r3, android.view.View r4) {
            r0 = this;
            r0.f65207d = r1
            r0.f65204a = r2
            r0.f65205b = r3
            r0.f65206c = r4
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            android.view.ViewPropertyAnimator r2 = r1.f65205b
            r0 = 0
            r2.setListener(r0)
            r2 = 1065353216(0x3f800000, float:1.0)
            android.view.View r0 = r1.f65206c
            r0.setAlpha(r2)
            r2 = 0
            r0.setTranslationX(r2)
            r0.setTranslationY(r2)
            mc.y$d r2 = r1.f65204a
            androidx.recyclerview.widget.RecyclerView$D r0 = r2.f65445b
            mc.y r1 = r1.f65207d
            r1.c(r0)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r1.f65434r
            androidx.recyclerview.widget.RecyclerView$D r2 = r2.f65445b
            r0.remove(r2)
            r1.u()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r1) {
            r0 = this;
            mc.y$d r1 = r0.f65204a
            androidx.recyclerview.widget.RecyclerView$D r1 = r1.f65445b
            mc.y r0 = r0.f65207d
            r0.getClass()
            return
    }
}
