package com.apple.android.music.search.fragments.activityfragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p338q8.B4 f48859a;

    public c(p338q8.B4 r1) {
            r0 = this;
            r0.<init>()
            r0.f48859a = r1
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r0 = this;
            r1.removeOnLayoutChangeListener(r0)
            q8.B4 r0 = r0.f48859a
            eightbitlab.com.blurview.BlurView r0 = r0.f69601a0
            java.lang.String r2 = "floatingSearchBarBlur"
            kotlin.jvm.internal.l.f(r0, r2)
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            if (r2 == 0) goto L26
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r3 = r1.getPaddingStart()
            r2.setMarginStart(r3)
            int r1 = r1.getPaddingEnd()
            r2.setMarginEnd(r1)
            r0.setLayoutParams(r2)
            return
        L26:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r0.<init>(r1)
            throw r0
    }
}
