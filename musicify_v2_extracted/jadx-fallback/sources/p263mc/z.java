package p263mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class z extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.D f65455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.ViewPropertyAnimator f65456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.view.View f65457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p263mc.y f65458d;

    public z(android.view.View r1, android.view.ViewPropertyAnimator r2, androidx.recyclerview.widget.RecyclerView.D r3, p263mc.y r4) {
            r0 = this;
            r0.f65458d = r4
            r0.f65455a = r3
            r0.f65456b = r2
            r0.f65457c = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            android.view.ViewPropertyAnimator r2 = r1.f65456b
            r0 = 0
            r2.setListener(r0)
            android.view.View r2 = r1.f65457c
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.setAlpha(r0)
            mc.y r2 = r1.f65458d
            androidx.recyclerview.widget.RecyclerView$D r1 = r1.f65455a
            r2.o(r1)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r2.f65433q
            r0.remove(r1)
            r2.u()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r1) {
            r0 = this;
            mc.y r1 = r0.f65458d
            androidx.recyclerview.widget.RecyclerView$D r0 = r0.f65455a
            r1.s(r0)
            return
    }
}
