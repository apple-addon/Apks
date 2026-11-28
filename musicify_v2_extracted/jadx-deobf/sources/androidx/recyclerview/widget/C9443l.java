package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9443l extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9438g.d f33962a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewPropertyAnimator f33963b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f33964c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9438g f33965d;

    public C9443l(C9438g c9438g, C9438g.d dVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f33965d = c9438g;
        this.f33962a = dVar;
        this.f33963b = viewPropertyAnimator;
        this.f33964c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f33963b.setListener(null);
        View view = this.f33964c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        C9438g.d dVar = this.f33962a;
        RecyclerView.AbstractC9399D abstractC9399D = dVar.f33934b;
        C9438g c9438g = this.f33965d;
        c9438g.m13549c(abstractC9399D);
        c9438g.f33926r.remove(dVar.f33934b);
        c9438g.m13727u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        RecyclerView.AbstractC9399D abstractC9399D = this.f33962a.f33934b;
        this.f33965d.getClass();
    }
}
