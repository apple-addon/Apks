package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import android.view.ViewGroup;
import p338q8.AbstractC6131tb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O1 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistFragment f38831a;

    public O1(PlaylistFragment playlistFragment) {
        this.f38831a = playlistFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        PlaylistFragment playlistFragment = this.f38831a;
        AbstractC6131tb abstractC6131tb = playlistFragment.f38934d;
        if (abstractC6131tb == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        int height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i18 = height + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        abstractC6131tb.f73565a0.setMinimumHeight(Integer.valueOf(i18 + (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0)).intValue());
        PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
        AbstractC6131tb abstractC6131tb2 = playlistFragment.f38934d;
        if (abstractC6131tb2 != null) {
            abstractC6131tb2.f73565a0.getMinimumHeight();
        } else {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
    }
}
