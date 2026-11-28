package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9439h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView.AbstractC9399D f33944a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewPropertyAnimator f33945b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f33946c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9438g f33947d;

    public C9439h(View view, ViewPropertyAnimator viewPropertyAnimator, C9438g c9438g, RecyclerView.AbstractC9399D abstractC9399D) {
        this.f33947d = c9438g;
        this.f33944a = abstractC9399D;
        this.f33945b = viewPropertyAnimator;
        this.f33946c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f33945b.setListener(null);
        this.f33946c.setAlpha(1.0f);
        C9438g c9438g = this.f33947d;
        RecyclerView.AbstractC9399D abstractC9399D = this.f33944a;
        c9438g.m13313o(abstractC9399D);
        c9438g.f33925q.remove(abstractC9399D);
        c9438g.m13727u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f33947d.mo13317s(this.f33944a);
    }
}
