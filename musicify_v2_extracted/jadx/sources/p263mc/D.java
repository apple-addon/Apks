package p263mc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y.d f65204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f65205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f65206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f65207d;

    public D(y yVar, y.d dVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f65207d = yVar;
        this.f65204a = dVar;
        this.f65205b = viewPropertyAnimator;
        this.f65206c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f65205b.setListener(null);
        View view = this.f65206c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        y.d dVar = this.f65204a;
        RecyclerView.D d10 = dVar.f65445b;
        y yVar = this.f65207d;
        yVar.c(d10);
        yVar.f65434r.remove(dVar.f65445b);
        yVar.u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        RecyclerView.D d10 = this.f65204a.f65445b;
        this.f65207d.getClass();
    }
}
