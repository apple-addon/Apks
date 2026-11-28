package androidx.recyclerview.widget;

/* JADX INFO: renamed from: androidx.recyclerview.widget.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2965i extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.D f33441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.View f33442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.view.ViewPropertyAnimator f33443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.C2963g f33444d;

    public C2965i(android.view.View r1, android.view.ViewPropertyAnimator r2, androidx.recyclerview.widget.C2963g r3, androidx.recyclerview.widget.RecyclerView.D r4) {
            r0 = this;
            r0.f33444d = r3
            r0.f33441a = r4
            r0.f33442b = r1
            r0.f33443c = r2
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(android.animation.Animator r1) {
            r0 = this;
            android.view.View r0 = r0.f33442b
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.setAlpha(r1)
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            android.view.ViewPropertyAnimator r2 = r1.f33443c
            r0 = 0
            r2.setListener(r0)
            androidx.recyclerview.widget.g r2 = r1.f33444d
            androidx.recyclerview.widget.RecyclerView$D r1 = r1.f33441a
            r2.c(r1)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r2.f33416o
            r0.remove(r1)
            r2.u()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r1) {
            r0 = this;
            androidx.recyclerview.widget.g r1 = r0.f33444d
            androidx.recyclerview.widget.RecyclerView$D r0 = r0.f33441a
            r1.p(r0)
            return
    }
}
