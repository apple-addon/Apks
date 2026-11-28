package mc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: mc.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20607D extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20650y.d f66856a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewPropertyAnimator f66857b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f66858c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C20650y f66859d;

    public C20607D(C20650y c20650y, C20650y.d dVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f66859d = c20650y;
        this.f66856a = dVar;
        this.f66857b = viewPropertyAnimator;
        this.f66858c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f66857b.setListener(null);
        View view = this.f66858c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        C20650y.d dVar = this.f66856a;
        RecyclerView.AbstractC9399D abstractC9399D = dVar.f67101b;
        C20650y c20650y = this.f66859d;
        c20650y.m13549c(abstractC9399D);
        c20650y.f67090r.remove(dVar.f67101b);
        c20650y.m27215u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        RecyclerView.AbstractC9399D abstractC9399D = this.f66856a.f67101b;
        this.f66859d.getClass();
    }
}
