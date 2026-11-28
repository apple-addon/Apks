package p910v5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import p108F.C1199a;

/* JADX INFO: renamed from: v5.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23660q extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1199a f79124a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC23659p f79125b;

    public C23660q(AbstractC23659p abstractC23659p, C1199a c1199a) {
        this.f79125b = abstractC23659p;
        this.f79124a = c1199a;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f79124a.remove(animator);
        this.f79125b.f79090L.remove(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f79125b.f79090L.add(animator);
    }
}
