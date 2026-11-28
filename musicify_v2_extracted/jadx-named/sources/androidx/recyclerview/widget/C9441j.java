package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9441j extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView.AbstractC9399D f33952a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f33953b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f33954c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f33955d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ViewPropertyAnimator f33956e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9438g f33957f;

    public C9441j(C9438g c9438g, RecyclerView.AbstractC9399D abstractC9399D, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
        this.f33957f = c9438g;
        this.f33952a = abstractC9399D;
        this.f33953b = i10;
        this.f33954c = view;
        this.f33955d = i11;
        this.f33956e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i10 = this.f33953b;
        View view = this.f33954c;
        if (i10 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f33955d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f33956e.setListener(null);
        C9438g c9438g = this.f33957f;
        RecyclerView.AbstractC9399D abstractC9399D = this.f33952a;
        c9438g.m13549c(abstractC9399D);
        c9438g.f33924p.remove(abstractC9399D);
        c9438g.m13727u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f33957f.mo13315q(this.f33952a);
    }
}
