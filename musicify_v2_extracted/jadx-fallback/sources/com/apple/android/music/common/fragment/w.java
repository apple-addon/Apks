package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class w implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f41607a;

    public w(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f41607a = r1
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r0 = this;
            r1.removeOnLayoutChangeListener(r0)
            boolean r0 = r0.f41607a
            if (r0 == 0) goto L9
            r0 = 0
            goto Le
        L9:
            int r0 = r1.getHeight()
            float r0 = (float) r0
        Le:
            r1.setTranslationY(r0)
            return
    }
}
