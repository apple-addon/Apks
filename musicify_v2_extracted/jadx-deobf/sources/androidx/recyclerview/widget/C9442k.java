package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9442k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9438g.d f33958a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewPropertyAnimator f33959b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f33960c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9438g f33961d;

    public C9442k(C9438g c9438g, C9438g.d dVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f33961d = c9438g;
        this.f33958a = dVar;
        this.f33959b = viewPropertyAnimator;
        this.f33960c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f33959b.setListener(null);
        View view = this.f33960c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        C9438g.d dVar = this.f33958a;
        RecyclerView.AbstractC9399D abstractC9399D = dVar.f33933a;
        C9438g c9438g = this.f33961d;
        c9438g.m13549c(abstractC9399D);
        c9438g.f33926r.remove(dVar.f33933a);
        c9438g.m13727u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        RecyclerView.AbstractC9399D abstractC9399D = this.f33958a.f33933a;
        this.f33961d.getClass();
    }
}
