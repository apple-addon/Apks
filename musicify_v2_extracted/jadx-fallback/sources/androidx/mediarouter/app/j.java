package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.HashMap f32278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.HashMap f32279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.mediarouter.app.i f32280c;

    public j(androidx.mediarouter.app.i r1, java.util.HashMap r2, java.util.HashMap r3) {
            r0 = this;
            r0.<init>()
            r0.f32280c = r1
            r0.f32278a = r2
            r0.f32279b = r3
            return
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
            r17 = this;
            r0 = r17
            androidx.mediarouter.app.i r1 = r0.f32280c
            androidx.mediarouter.app.OverlayListView r2 = r1.f32231g0
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
            r2.removeGlobalOnLayoutListener(r0)
            java.util.HashSet r2 = r1.f32236j0
            if (r2 == 0) goto L121
            java.util.HashSet r3 = r1.f32238k0
            if (r3 != 0) goto L17
            goto L121
        L17:
            int r2 = r2.size()
            java.util.HashSet r3 = r1.f32238k0
            int r3 = r3.size()
            int r2 = r2 - r3
            androidx.mediarouter.app.k r3 = new androidx.mediarouter.app.k
            r3.<init>(r1)
            androidx.mediarouter.app.OverlayListView r4 = r1.f32231g0
            int r4 = r4.getFirstVisiblePosition()
            r5 = 0
            r6 = r5
        L2f:
            androidx.mediarouter.app.OverlayListView r7 = r1.f32231g0
            int r7 = r7.getChildCount()
            java.util.HashMap r8 = r0.f32278a
            java.util.HashMap r9 = r0.f32279b
            r10 = 0
            if (r5 >= r7) goto Lb8
            androidx.mediarouter.app.OverlayListView r7 = r1.f32231g0
            android.view.View r7 = r7.getChildAt(r5)
            int r11 = r4 + r5
            androidx.mediarouter.app.i$m r12 = r1.f32233h0
            java.lang.Object r11 = r12.getItem(r11)
            N4.m$g r11 = (N4.m.g) r11
            java.lang.Object r12 = r8.get(r11)
            android.graphics.Rect r12 = (android.graphics.Rect) r12
            int r13 = r7.getTop()
            if (r12 == 0) goto L5b
            int r12 = r12.top
            goto L5f
        L5b:
            int r12 = r1.f32244q0
            int r12 = r12 * r2
            int r12 = r12 + r13
        L5f:
            android.view.animation.AnimationSet r14 = new android.view.animation.AnimationSet
            r15 = 1
            r14.<init>(r15)
            java.util.HashSet r15 = r1.f32236j0
            if (r15 == 0) goto L81
            boolean r15 = r15.contains(r11)
            if (r15 == 0) goto L81
            android.view.animation.AlphaAnimation r12 = new android.view.animation.AlphaAnimation
            r12.<init>(r10, r10)
            int r15 = r1.f32207K0
            r16 = r11
            long r10 = (long) r15
            r12.setDuration(r10)
            r14.addAnimation(r12)
            r12 = r13
            goto L83
        L81:
            r16 = r11
        L83:
            android.view.animation.TranslateAnimation r10 = new android.view.animation.TranslateAnimation
            int r12 = r12 - r13
            float r11 = (float) r12
            r12 = 0
            r10.<init>(r12, r12, r11, r12)
            int r11 = r1.f32206J0
            long r11 = (long) r11
            r10.setDuration(r11)
            r14.addAnimation(r10)
            r10 = 1
            r14.setFillAfter(r10)
            r14.setFillEnabled(r10)
            android.view.animation.Interpolator r11 = r1.f32211M0
            r14.setInterpolator(r11)
            if (r6 != 0) goto La6
            r14.setAnimationListener(r3)
            r6 = r10
        La6:
            r7.clearAnimation()
            r7.startAnimation(r14)
            r11 = r16
            r8.remove(r11)
            r9.remove(r11)
            int r5 = r5 + 1
            goto L2f
        Lb8:
            java.util.Set r0 = r9.entrySet()
            java.util.Iterator r0 = r0.iterator()
        Lc0:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L121
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            N4.m$g r4 = (N4.m.g) r4
            java.lang.Object r3 = r3.getValue()
            android.graphics.drawable.BitmapDrawable r3 = (android.graphics.drawable.BitmapDrawable) r3
            java.lang.Object r5 = r8.get(r4)
            android.graphics.Rect r5 = (android.graphics.Rect) r5
            java.util.HashSet r6 = r1.f32238k0
            boolean r6 = r6.contains(r4)
            if (r6 == 0) goto Lf8
            androidx.mediarouter.app.OverlayListView$a r4 = new androidx.mediarouter.app.OverlayListView$a
            r4.<init>(r3, r5)
            r12 = 0
            r4.f32150h = r12
            int r3 = r1.f32209L0
            long r5 = (long) r3
            r4.f32147e = r5
            android.view.animation.Interpolator r3 = r1.f32211M0
            r4.f32146d = r3
            goto L119
        Lf8:
            r12 = 0
            int r6 = r1.f32244q0
            int r6 = r6 * r2
            androidx.mediarouter.app.OverlayListView$a r7 = new androidx.mediarouter.app.OverlayListView$a
            r7.<init>(r3, r5)
            r7.f32149g = r6
            int r3 = r1.f32206J0
            long r5 = (long) r3
            r7.f32147e = r5
            android.view.animation.Interpolator r3 = r1.f32211M0
            r7.f32146d = r3
            androidx.mediarouter.app.f r3 = new androidx.mediarouter.app.f
            r3.<init>(r1, r4)
            r7.l = r3
            java.util.HashSet r3 = r1.f32239l0
            r3.add(r4)
            r4 = r7
        L119:
            androidx.mediarouter.app.OverlayListView r3 = r1.f32231g0
            java.util.ArrayList r3 = r3.f32142a
            r3.add(r4)
            goto Lc0
        L121:
            return
    }
}
