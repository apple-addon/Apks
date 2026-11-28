package p429Ua;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Ua.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6688M extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6687L f22637a;

    public C6688M(C6687L c6687l) {
        this.f22637a = c6687l;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        C19981l.m26525g(animation, "animation");
        C6687L c6687l = this.f22637a;
        c6687l.f22632k = null;
        Bitmap bitmap = c6687l.f22633l;
        if (bitmap != null) {
            bitmap.recycle();
        }
        c6687l.f22633l = null;
    }
}
