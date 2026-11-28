package mc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: mc.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20605B extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView.AbstractC9399D f66846a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f66847b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f66848c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f66849d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ViewPropertyAnimator f66850e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C20650y f66851f;

    public C20605B(C20650y c20650y, RecyclerView.AbstractC9399D abstractC9399D, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
        this.f66851f = c20650y;
        this.f66846a = abstractC9399D;
        this.f66847b = i10;
        this.f66848c = view;
        this.f66849d = i11;
        this.f66850e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i10 = this.f66847b;
        View view = this.f66848c;
        if (i10 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f66849d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f66850e.setListener(null);
        C20650y c20650y = this.f66851f;
        RecyclerView.AbstractC9399D abstractC9399D = this.f66846a;
        c20650y.m13549c(abstractC9399D);
        c20650y.f67088p.remove(abstractC9399D);
        c20650y.m27215u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f66851f.mo13315q(this.f66846a);
    }
}
