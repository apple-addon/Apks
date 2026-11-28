package p263mc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.D f65194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f65195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f65196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f65197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f65198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f65199f;

    public B(y yVar, RecyclerView.D d10, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
        this.f65199f = yVar;
        this.f65194a = d10;
        this.f65195b = i10;
        this.f65196c = view;
        this.f65197d = i11;
        this.f65198e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i10 = this.f65195b;
        View view = this.f65196c;
        if (i10 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f65197d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f65198e.setListener(null);
        y yVar = this.f65199f;
        RecyclerView.D d10 = this.f65194a;
        yVar.c(d10);
        yVar.f65432p.remove(d10);
        yVar.u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f65199f.q(this.f65194a);
    }
}
