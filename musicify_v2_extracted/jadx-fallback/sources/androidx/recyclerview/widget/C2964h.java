package androidx.recyclerview.widget;

/* JADX INFO: renamed from: androidx.recyclerview.widget.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2964h extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.D f33437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.ViewPropertyAnimator f33438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.view.View f33439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.C2963g f33440d;

    public C2964h(android.view.View r1, android.view.ViewPropertyAnimator r2, androidx.recyclerview.widget.C2963g r3, androidx.recyclerview.widget.RecyclerView.D r4) {
            r0 = this;
            r0.f33440d = r3
            r0.f33437a = r4
            r0.f33438b = r2
            r0.f33439c = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            android.view.ViewPropertyAnimator r2 = r1.f33438b
            r0 = 0
            r2.setListener(r0)
            android.view.View r2 = r1.f33439c
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.setAlpha(r0)
            androidx.recyclerview.widget.g r2 = r1.f33440d
            androidx.recyclerview.widget.RecyclerView$D r1 = r1.f33437a
            r2.o(r1)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r2.f33418q
            r0.remove(r1)
            r2.u()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r1) {
            r0 = this;
            androidx.recyclerview.widget.g r1 = r0.f33440d
            androidx.recyclerview.widget.RecyclerView$D r0 = r0.f33437a
            r1.s(r0)
            return
    }
}
