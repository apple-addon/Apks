package p263mc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.D f65190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f65191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f65192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f65193d;

    public A(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.D d10, y yVar) {
        this.f65193d = yVar;
        this.f65190a = d10;
        this.f65191b = view;
        this.f65192c = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f65191b.setAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f65192c.setListener(null);
        y yVar = this.f65193d;
        RecyclerView.D d10 = this.f65190a;
        yVar.c(d10);
        yVar.f65431o.remove(d10);
        yVar.u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f65193d.p(this.f65190a);
    }
}
