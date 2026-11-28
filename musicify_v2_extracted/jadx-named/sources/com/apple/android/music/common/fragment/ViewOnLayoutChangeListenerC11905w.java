package com.apple.android.music.common.fragment;

import android.view.View;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC11905w implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f42800a;

    public ViewOnLayoutChangeListenerC11905w(boolean z10) {
        this.f42800a = z10;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        view.setTranslationY(this.f42800a ? 0.0f : view.getHeight());
    }
}
