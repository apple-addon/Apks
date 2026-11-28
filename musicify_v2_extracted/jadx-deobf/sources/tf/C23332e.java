package tf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: tf.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23332e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23333f f78008a;

    public C23332e(C23333f c23333f) {
        this.f78008a = c23333f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C23333f c23333f = this.f78008a;
        c23333f.f77996b.setTranslationY(0.0f);
        c23333f.m29638b(0.0f);
    }
}
