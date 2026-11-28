package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC3541g0 implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.view.ViewTreeObserver f42587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.MaskingView f42588b;

    public ViewTreeObserverOnGlobalLayoutListenerC3541g0(android.view.ViewTreeObserver r1, com.apple.android.music.common.views.MaskingView r2) {
            r0 = this;
            r0.<init>()
            r0.f42587a = r1
            r0.f42588b = r2
            return
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
            r3 = this;
            android.view.ViewTreeObserver r0 = r3.f42587a
            boolean r1 = r0.isAlive()
            com.apple.android.music.common.views.MaskingView r2 = r3.f42588b
            if (r1 != 0) goto Le
            android.view.ViewTreeObserver r0 = r2.getViewTreeObserver()
        Le:
            if (r0 == 0) goto L14
            r0.removeOnGlobalLayoutListener(r3)
            goto L19
        L14:
            int r3 = com.apple.android.music.common.views.MaskingView.f42381h
            r2.getClass()
        L19:
            android.graphics.drawable.Drawable r3 = r2.getDrawableMask()
            android.graphics.Bitmap r3 = r2.b(r3)
            r2.c(r3)
            return
    }
}
