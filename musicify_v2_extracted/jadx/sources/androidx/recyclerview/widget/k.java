package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2963g.d f33451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f33452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f33453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2963g f33454d;

    public k(C2963g c2963g, C2963g.d dVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f33454d = c2963g;
        this.f33451a = dVar;
        this.f33452b = viewPropertyAnimator;
        this.f33453c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f33452b.setListener(null);
        View view = this.f33453c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        C2963g.d dVar = this.f33451a;
        RecyclerView.D d10 = dVar.f33426a;
        C2963g c2963g = this.f33454d;
        c2963g.c(d10);
        c2963g.f33419r.remove(dVar.f33426a);
        c2963g.u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        RecyclerView.D d10 = this.f33451a.f33426a;
        this.f33454d.getClass();
    }
}
