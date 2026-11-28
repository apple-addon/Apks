package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.common.BaseActivityFragment;
import com.google.android.material.card.MaterialCardView;
import p338q8.AbstractC6131tb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V1 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistFragment f39044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p252m1.A f39045b;

    public V1(PlaylistFragment playlistFragment, p252m1.A a10) {
        this.f39044a = playlistFragment;
        this.f39045b = a10;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        PlaylistFragment playlistFragment = this.f39044a;
        AbstractC6131tb abstractC6131tb = playlistFragment.f38934d;
        if (abstractC6131tb == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        MaterialCardView materialCardView = abstractC6131tb.f73564Z.f71144X;
        View view2 = playlistFragment.f38932c;
        if (view2 != null) {
            BaseActivityFragment.configureTooltipPointer$default(playlistFragment, materialCardView, view2, null, this.f39045b, 4, null);
        } else {
            kotlin.jvm.internal.l.m("collaborationToolbarTooltipViewLayout");
            throw null;
        }
    }
}
