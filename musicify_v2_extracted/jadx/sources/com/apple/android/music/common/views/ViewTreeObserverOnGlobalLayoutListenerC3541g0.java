package com.apple.android.music.common.views;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.apple.android.music.common.views.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC3541g0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver f42587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaskingView f42588b;

    public ViewTreeObserverOnGlobalLayoutListenerC3541g0(ViewTreeObserver viewTreeObserver, MaskingView maskingView) {
        this.f42587a = viewTreeObserver;
        this.f42588b = maskingView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver = this.f42587a;
        boolean zIsAlive = viewTreeObserver.isAlive();
        MaskingView maskingView = this.f42588b;
        if (!zIsAlive) {
            viewTreeObserver = maskingView.getViewTreeObserver();
        }
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        } else {
            int i10 = MaskingView.f42381h;
            maskingView.getClass();
        }
        maskingView.c(maskingView.b(maskingView.getDrawableMask()));
    }
}
