package androidx.mediarouter.app;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.HashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f32193a;

    public g(i iVar) {
        this.f32193a = iVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        i iVar = this.f32193a;
        iVar.f32231g0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = iVar.f32236j0;
        if (hashSet == null || hashSet.size() == 0) {
            iVar.j(true);
            return;
        }
        h hVar = new h(iVar);
        int firstVisiblePosition = iVar.f32231g0.getFirstVisiblePosition();
        boolean z10 = false;
        for (int i10 = 0; i10 < iVar.f32231g0.getChildCount(); i10++) {
            View childAt = iVar.f32231g0.getChildAt(i10);
            if (iVar.f32236j0.contains(iVar.f32233h0.getItem(firstVisiblePosition + i10))) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(iVar.f32207K0);
                alphaAnimation.setFillEnabled(true);
                alphaAnimation.setFillAfter(true);
                if (!z10) {
                    alphaAnimation.setAnimationListener(hVar);
                    z10 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(alphaAnimation);
            }
        }
    }
}
