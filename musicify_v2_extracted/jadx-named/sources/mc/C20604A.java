package mc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: mc.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20604A extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView.AbstractC9399D f66842a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f66843b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ViewPropertyAnimator f66844c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C20650y f66845d;

    public C20604A(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.AbstractC9399D abstractC9399D, C20650y c20650y) {
        this.f66845d = c20650y;
        this.f66842a = abstractC9399D;
        this.f66843b = view;
        this.f66844c = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f66843b.setAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f66844c.setListener(null);
        C20650y c20650y = this.f66845d;
        RecyclerView.AbstractC9399D abstractC9399D = this.f66842a;
        c20650y.m13549c(abstractC9399D);
        c20650y.f67087o.remove(abstractC9399D);
        c20650y.m27215u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f66845d.mo13314p(this.f66842a);
    }
}
