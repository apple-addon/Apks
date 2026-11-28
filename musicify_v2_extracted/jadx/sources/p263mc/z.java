package p263mc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class z extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.D f65455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f65456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f65457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f65458d;

    public z(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.D d10, y yVar) {
        this.f65458d = yVar;
        this.f65455a = d10;
        this.f65456b = viewPropertyAnimator;
        this.f65457c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f65456b.setListener(null);
        this.f65457c.setAlpha(1.0f);
        y yVar = this.f65458d;
        RecyclerView.D d10 = this.f65455a;
        yVar.o(d10);
        yVar.f65433q.remove(d10);
        yVar.u();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f65458d.s(this.f65455a);
    }
}
