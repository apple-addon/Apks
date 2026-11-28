package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.mediarouter.app.i f32193a;

    public g(androidx.mediarouter.app.i r1) {
            r0 = this;
            r0.<init>()
            r0.f32193a = r1
            return
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
            r9 = this;
            androidx.mediarouter.app.i r0 = r9.f32193a
            androidx.mediarouter.app.OverlayListView r1 = r0.f32231g0
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            r1.removeGlobalOnLayoutListener(r9)
            java.util.HashSet r9 = r0.f32236j0
            r1 = 1
            if (r9 == 0) goto L67
            int r9 = r9.size()
            if (r9 == 0) goto L67
            androidx.mediarouter.app.h r9 = new androidx.mediarouter.app.h
            r9.<init>(r0)
            androidx.mediarouter.app.OverlayListView r2 = r0.f32231g0
            int r2 = r2.getFirstVisiblePosition()
            r3 = 0
            r4 = r3
        L23:
            androidx.mediarouter.app.OverlayListView r5 = r0.f32231g0
            int r5 = r5.getChildCount()
            if (r3 >= r5) goto L66
            androidx.mediarouter.app.OverlayListView r5 = r0.f32231g0
            android.view.View r5 = r5.getChildAt(r3)
            int r6 = r2 + r3
            androidx.mediarouter.app.i$m r7 = r0.f32233h0
            java.lang.Object r6 = r7.getItem(r6)
            N4.m$g r6 = (N4.m.g) r6
            java.util.HashSet r7 = r0.f32236j0
            boolean r6 = r7.contains(r6)
            if (r6 == 0) goto L63
            android.view.animation.AlphaAnimation r6 = new android.view.animation.AlphaAnimation
            r7 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            r6.<init>(r7, r8)
            int r7 = r0.f32207K0
            long r7 = (long) r7
            r6.setDuration(r7)
            r6.setFillEnabled(r1)
            r6.setFillAfter(r1)
            if (r4 != 0) goto L5d
            r6.setAnimationListener(r9)
            r4 = r1
        L5d:
            r5.clearAnimation()
            r5.startAnimation(r6)
        L63:
            int r3 = r3 + 1
            goto L23
        L66:
            return
        L67:
            r0.j(r1)
            return
    }
}
