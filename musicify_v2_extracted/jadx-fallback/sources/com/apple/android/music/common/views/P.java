package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class P implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f42413b;

    public /* synthetic */ P(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f42412a = r2
            r0.f42413b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            java.lang.Object r0 = r2.f42413b
            int r2 = r2.f42412a
            switch(r2) {
                case 0: goto L36;
                case 1: goto L2d;
                default: goto L7;
            }
        L7:
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            android.graphics.drawable.Drawable r2 = r0.getDrawable()
            boolean r0 = r2 instanceof android.graphics.drawable.AnimatedVectorDrawable
            if (r0 == 0) goto L1d
            android.graphics.drawable.AnimatedVectorDrawable r2 = (android.graphics.drawable.AnimatedVectorDrawable) r2
            boolean r0 = r2.isRunning()
            if (r0 != 0) goto L2c
            r2.start()
            goto L2c
        L1d:
            boolean r0 = r2 instanceof p451w5.d
            if (r0 == 0) goto L2c
            w5.d r2 = (p451w5.d) r2
            boolean r0 = r2.isRunning()
            if (r0 != 0) goto L2c
            r2.start()
        L2c:
            return
        L2d:
            int r2 = com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.f48885o0
            r2 = 0
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r0 = (com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment) r0
            r0.onPageContentReady(r2)
            return
        L36:
            com.apple.android.music.common.views.DancingProgressBar$a$a r0 = (com.apple.android.music.common.views.DancingProgressBar.a.C0509a) r0
            com.apple.android.music.common.views.DancingProgressBar$a r2 = r0.f42270a
            android.animation.ValueAnimator r0 = r2.f42268d
            com.apple.android.music.common.views.DancingProgressBar r1 = r2.f42269e
            int r1 = r1.f42258c
            int[] r1 = new int[]{r1, r1}
            r0.setIntValues(r1)
            android.animation.ValueAnimator r2 = r2.f42268d
            r2.end()
            return
    }
}
