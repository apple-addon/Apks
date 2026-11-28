package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2964h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.D f33437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f33438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f33439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2963g f33440d;

    public C2964h(View view, ViewPropertyAnimator viewPropertyAnimator, C2963g c2963g, RecyclerView.D d10) {
        this.f33440d = c2963g;
        this.f33437a = d10;
        this.f33438b = viewPropertyAnimator;
        this.f33439c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f33438b.setListener(null);
        this.f33439c.setAlpha(1.0f);
        C2963g c2963g = this.f33440d;
        RecyclerView.D d10 = this.f33437a;
        c2963g.o(d10);
        c2963g.f33418q.remove(d10);
        c2963g.u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f33440d.s(this.f33437a);
    }
}
