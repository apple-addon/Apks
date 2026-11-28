package Ua;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f22350a;

    public M(L l) {
        this.f22350a = l;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
        L l = this.f22350a;
        l.f22346k = null;
        Bitmap bitmap = l.l;
        if (bitmap != null) {
            bitmap.recycle();
        }
        l.l = null;
    }
}
