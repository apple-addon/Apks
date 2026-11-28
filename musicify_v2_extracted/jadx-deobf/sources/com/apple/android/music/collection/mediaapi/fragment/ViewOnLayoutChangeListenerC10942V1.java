package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.common.BaseActivityFragment;
import com.google.android.material.card.MaterialCardView;
import kotlin.jvm.internal.C19981l;
import p757m1.InterfaceC20458A;
import p829q8.AbstractC22656tb;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.V1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC10942V1 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistFragment f40220a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC20458A f40221b;

    public ViewOnLayoutChangeListenerC10942V1(PlaylistFragment playlistFragment, InterfaceC20458A interfaceC20458A) {
        this.f40220a = playlistFragment;
        this.f40221b = interfaceC20458A;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        PlaylistFragment playlistFragment = this.f40220a;
        AbstractC22656tb abstractC22656tb = playlistFragment.f40106d;
        if (abstractC22656tb == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        MaterialCardView materialCardView = abstractC22656tb.f75272Z.f72852X;
        View view2 = playlistFragment.f40104c;
        if (view2 != null) {
            BaseActivityFragment.configureTooltipPointer$default(playlistFragment, materialCardView, view2, null, this.f40221b, 4, null);
        } else {
            C19981l.m26531m("collaborationToolbarTooltipViewLayout");
            throw null;
        }
    }
}
