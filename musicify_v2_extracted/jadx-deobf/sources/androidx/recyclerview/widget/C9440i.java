package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9440i extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView.AbstractC9399D f33948a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f33949b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ViewPropertyAnimator f33950c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9438g f33951d;

    public C9440i(View view, ViewPropertyAnimator viewPropertyAnimator, C9438g c9438g, RecyclerView.AbstractC9399D abstractC9399D) {
        this.f33951d = c9438g;
        this.f33948a = abstractC9399D;
        this.f33949b = view;
        this.f33950c = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f33949b.setAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f33950c.setListener(null);
        C9438g c9438g = this.f33951d;
        RecyclerView.AbstractC9399D abstractC9399D = this.f33948a;
        c9438g.m13549c(abstractC9399D);
        c9438g.f33923o.remove(abstractC9399D);
        c9438g.m13727u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f33951d.mo13314p(this.f33948a);
    }
}
