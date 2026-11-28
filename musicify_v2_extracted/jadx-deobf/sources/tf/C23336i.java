package tf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: tf.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23336i extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f78019a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f78020b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23337j f78021c;

    public C23336i(C23337j c23337j, boolean z10, int i10) {
        this.f78021c = c23337j;
        this.f78019a = z10;
        this.f78020b = i10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C23337j c23337j = this.f78021c;
        c23337j.f77996b.setTranslationX(0.0f);
        c23337j.m29643c(0.0f, this.f78020b, this.f78019a);
    }
}
