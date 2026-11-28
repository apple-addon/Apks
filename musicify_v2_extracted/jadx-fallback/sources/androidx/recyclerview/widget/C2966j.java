package androidx.recyclerview.widget;

/* JADX INFO: renamed from: androidx.recyclerview.widget.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2966j extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.D f33445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.view.View f33447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f33448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ android.view.ViewPropertyAnimator f33449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.C2963g f33450f;

    public C2966j(androidx.recyclerview.widget.C2963g r1, androidx.recyclerview.widget.RecyclerView.D r2, int r3, android.view.View r4, int r5, android.view.ViewPropertyAnimator r6) {
            r0 = this;
            r0.f33450f = r1
            r0.f33445a = r2
            r0.f33446b = r3
            r0.f33447c = r4
            r0.f33448d = r5
            r0.f33449e = r6
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(android.animation.Animator r3) {
            r2 = this;
            int r3 = r2.f33446b
            r0 = 0
            android.view.View r1 = r2.f33447c
            if (r3 == 0) goto La
            r1.setTranslationX(r0)
        La:
            int r2 = r2.f33448d
            if (r2 == 0) goto L11
            r1.setTranslationY(r0)
        L11:
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            android.view.ViewPropertyAnimator r2 = r1.f33449e
            r0 = 0
            r2.setListener(r0)
            androidx.recyclerview.widget.g r2 = r1.f33450f
            androidx.recyclerview.widget.RecyclerView$D r1 = r1.f33445a
            r2.c(r1)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r2.f33417p
            r0.remove(r1)
            r2.u()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r1) {
            r0 = this;
            androidx.recyclerview.widget.g r1 = r0.f33450f
            androidx.recyclerview.widget.RecyclerView$D r0 = r0.f33445a
            r1.q(r0)
            return
    }
}
