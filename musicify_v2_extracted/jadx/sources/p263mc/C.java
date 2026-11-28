package p263mc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y.d f65200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f65201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f65202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f65203d;

    public C(y yVar, y.d dVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f65203d = yVar;
        this.f65200a = dVar;
        this.f65201b = viewPropertyAnimator;
        this.f65202c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f65201b.setListener(null);
        View view = this.f65202c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        y.d dVar = this.f65200a;
        RecyclerView.D d10 = dVar.f65444a;
        y yVar = this.f65203d;
        yVar.c(d10);
        yVar.f65434r.remove(dVar.f65444a);
        yVar.u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        RecyclerView.D d10 = this.f65200a.f65444a;
        this.f65203d.getClass();
    }
}
