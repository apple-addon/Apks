package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.view.View f41232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.View[] f41233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.activity.TopNavigationActivity f41234c;

    public O(com.apple.android.music.common.activity.TopNavigationActivity r1, android.view.View r2, android.view.View[] r3) {
            r0 = this;
            r0.<init>()
            r0.f41234c = r1
            r0.f41232a = r2
            r0.f41233b = r3
            return
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
            r6 = this;
            android.view.View r0 = r6.f41232a
            android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
            com.apple.android.music.common.activity.TopNavigationActivity r2 = r6.f41234c
            com.apple.android.music.common.activity.O r3 = r2.f41300Z0
            r1.removeOnGlobalLayoutListener(r3)
            android.content.res.Resources r1 = r2.getResources()
            r2 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r1 = r1.getBoolean(r2)
            r2 = 2
            int[] r2 = new int[r2]
            r0.getLocationOnScreen(r2)
            r0 = 0
            r3 = r2[r0]
            if (r1 == 0) goto L2c
            android.util.DisplayMetrics r3 = com.apple.android.music.utils.f1.g()
            int r3 = r3.widthPixels
            r2 = r2[r0]
            int r3 = r3 - r2
        L2c:
            android.view.View[] r6 = r6.f41233b
            int r2 = r6.length
        L2f:
            if (r0 >= r2) goto L69
            r4 = r6[r0]
            r5 = 2131363942(0x7f0a0866, float:1.8347707E38)
            android.view.View r4 = r4.findViewById(r5)
            if (r4 == 0) goto L66
            if (r1 == 0) goto L51
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            int r5 = r5.rightMargin
            if (r5 == r3) goto L51
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            r5.rightMargin = r3
            goto L63
        L51:
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            int r5 = r5.leftMargin
            if (r5 == r3) goto L63
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            r5.leftMargin = r3
        L63:
            r4.requestLayout()
        L66:
            int r0 = r0 + 1
            goto L2f
        L69:
            return
    }
}
