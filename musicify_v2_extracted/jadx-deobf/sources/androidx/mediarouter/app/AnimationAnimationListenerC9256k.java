package androidx.mediarouter.app;

import android.view.animation.Animation;

/* JADX INFO: renamed from: androidx.mediarouter.app.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class AnimationAnimationListenerC9256k implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC9254i f32768a;

    public AnimationAnimationListenerC9256k(DialogC9254i dialogC9254i) {
        this.f32768a = dialogC9254i;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        DialogC9254i dialogC9254i = this.f32768a;
        OverlayListView overlayListView = dialogC9254i.f32717g0;
        for (OverlayListView.C9245a c9245a : overlayListView.f32626a) {
            if (!c9245a.f32636j) {
                c9245a.f32635i = overlayListView.getDrawingTime();
                c9245a.f32636j = true;
            }
        }
        dialogC9254i.f32717g0.postDelayed(dialogC9254i.f32702Q0, dialogC9254i.f32692J0);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }
}
