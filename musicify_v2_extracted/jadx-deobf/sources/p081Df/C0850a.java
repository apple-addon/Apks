package p081Df;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.snackbar.BaseTransientBottomBar;

/* JADX INFO: renamed from: Df.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0850a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2857a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseTransientBottomBar f2858b;

    public C0850a(BaseTransientBottomBar baseTransientBottomBar, int i10) {
        this.f2858b = baseTransientBottomBar;
        this.f2857a = i10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f2858b.m22484e(this.f2857a);
    }
}
