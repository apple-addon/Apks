package mc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: mc.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20651z extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView.AbstractC9399D f67111a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewPropertyAnimator f67112b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f67113c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C20650y f67114d;

    public C20651z(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.AbstractC9399D abstractC9399D, C20650y c20650y) {
        this.f67114d = c20650y;
        this.f67111a = abstractC9399D;
        this.f67112b = viewPropertyAnimator;
        this.f67113c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f67112b.setListener(null);
        this.f67113c.setAlpha(1.0f);
        C20650y c20650y = this.f67114d;
        RecyclerView.AbstractC9399D abstractC9399D = this.f67111a;
        c20650y.m13313o(abstractC9399D);
        c20650y.f67089q.remove(abstractC9399D);
        c20650y.m27215u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f67114d.mo13317s(this.f67111a);
    }
}
