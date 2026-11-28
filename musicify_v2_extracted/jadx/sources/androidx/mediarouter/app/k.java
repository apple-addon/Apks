package androidx.mediarouter.app;

import android.view.animation.Animation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f32281a;

    public k(i iVar) {
        this.f32281a = iVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        i iVar = this.f32281a;
        OverlayListView overlayListView = iVar.f32231g0;
        for (OverlayListView.a aVar : overlayListView.f32142a) {
            if (!aVar.f32152j) {
                aVar.f32151i = overlayListView.getDrawingTime();
                aVar.f32152j = true;
            }
        }
        iVar.f32231g0.postDelayed(iVar.f32216Q0, iVar.f32206J0);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }
}
