package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2966j extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.D f33445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f33447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f33448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f33449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C2963g f33450f;

    public C2966j(C2963g c2963g, RecyclerView.D d10, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
        this.f33450f = c2963g;
        this.f33445a = d10;
        this.f33446b = i10;
        this.f33447c = view;
        this.f33448d = i11;
        this.f33449e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i10 = this.f33446b;
        View view = this.f33447c;
        if (i10 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f33448d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f33449e.setListener(null);
        C2963g c2963g = this.f33450f;
        RecyclerView.D d10 = this.f33445a;
        c2963g.c(d10);
        c2963g.f33417p.remove(d10);
        c2963g.u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f33450f.q(this.f33445a);
    }
}
