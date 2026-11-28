package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2965i extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.D f33441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f33442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f33443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2963g f33444d;

    public C2965i(View view, ViewPropertyAnimator viewPropertyAnimator, C2963g c2963g, RecyclerView.D d10) {
        this.f33444d = c2963g;
        this.f33441a = d10;
        this.f33442b = view;
        this.f33443c = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f33442b.setAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f33443c.setListener(null);
        C2963g c2963g = this.f33444d;
        RecyclerView.D d10 = this.f33441a;
        c2963g.c(d10);
        c2963g.f33416o.remove(d10);
        c2963g.u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f33444d.p(this.f33441a);
    }
}
