package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22656tb;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.O1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC10864O1 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistFragment f40002a;

    public ViewOnLayoutChangeListenerC10864O1(PlaylistFragment playlistFragment) {
        this.f40002a = playlistFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        PlaylistFragment playlistFragment = this.f40002a;
        AbstractC22656tb abstractC22656tb = playlistFragment.f40106d;
        if (abstractC22656tb == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        int height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i18 = height + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        abstractC22656tb.f75273a0.setMinimumHeight(Integer.valueOf(i18 + (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0)).intValue());
        PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
        AbstractC22656tb abstractC22656tb2 = playlistFragment.f40106d;
        if (abstractC22656tb2 != null) {
            abstractC22656tb2.f75273a0.getMinimumHeight();
        } else {
            C19981l.m26531m("mBinding");
            throw null;
        }
    }
}
