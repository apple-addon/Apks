package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.C2963g.d f33455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.ViewPropertyAnimator f33456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.view.View f33457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.C2963g f33458d;

    public l(androidx.recyclerview.widget.C2963g r1, androidx.recyclerview.widget.C2963g.d r2, android.view.ViewPropertyAnimator r3, android.view.View r4) {
            r0 = this;
            r0.f33458d = r1
            r0.f33455a = r2
            r0.f33456b = r3
            r0.f33457c = r4
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            android.view.ViewPropertyAnimator r2 = r1.f33456b
            r0 = 0
            r2.setListener(r0)
            r2 = 1065353216(0x3f800000, float:1.0)
            android.view.View r0 = r1.f33457c
            r0.setAlpha(r2)
            r2 = 0
            r0.setTranslationX(r2)
            r0.setTranslationY(r2)
            androidx.recyclerview.widget.g$d r2 = r1.f33455a
            androidx.recyclerview.widget.RecyclerView$D r0 = r2.f33427b
            androidx.recyclerview.widget.g r1 = r1.f33458d
            r1.c(r0)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r1.f33419r
            androidx.recyclerview.widget.RecyclerView$D r2 = r2.f33427b
            r0.remove(r2)
            r1.u()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r1) {
            r0 = this;
            androidx.recyclerview.widget.g$d r1 = r0.f33455a
            androidx.recyclerview.widget.RecyclerView$D r1 = r1.f33427b
            androidx.recyclerview.widget.g r0 = r0.f33458d
            r0.getClass()
            return
    }
}
