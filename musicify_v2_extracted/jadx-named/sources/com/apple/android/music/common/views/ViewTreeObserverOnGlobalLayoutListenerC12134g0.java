package com.apple.android.music.common.views;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.apple.android.music.common.views.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC12134g0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewTreeObserver f43793a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MaskingView f43794b;

    public ViewTreeObserverOnGlobalLayoutListenerC12134g0(ViewTreeObserver viewTreeObserver, MaskingView maskingView) {
        this.f43793a = viewTreeObserver;
        this.f43794b = maskingView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver = this.f43793a;
        boolean zIsAlive = viewTreeObserver.isAlive();
        MaskingView maskingView = this.f43794b;
        if (!zIsAlive) {
            viewTreeObserver = maskingView.getViewTreeObserver();
        }
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        } else {
            int i10 = MaskingView.f43580h;
            maskingView.getClass();
        }
        maskingView.m16166c(maskingView.m16165b(maskingView.getDrawableMask()));
    }
}
