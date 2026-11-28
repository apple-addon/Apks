package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2963g.d f33455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f33456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f33457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2963g f33458d;

    public l(C2963g c2963g, C2963g.d dVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f33458d = c2963g;
        this.f33455a = dVar;
        this.f33456b = viewPropertyAnimator;
        this.f33457c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f33456b.setListener(null);
        View view = this.f33457c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        C2963g.d dVar = this.f33455a;
        RecyclerView.D d10 = dVar.f33427b;
        C2963g c2963g = this.f33458d;
        c2963g.c(d10);
        c2963g.f33419r.remove(dVar.f33427b);
        c2963g.u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        RecyclerView.D d10 = this.f33455a.f33427b;
        this.f33458d.getClass();
    }
}
