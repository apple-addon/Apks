package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.common.BaseActivityFragment;
import com.google.android.material.card.MaterialCardView;
import p338q8.AbstractC6053p0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC3306o implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlbumFragment f39229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p252m1.A f39230b;

    public ViewOnLayoutChangeListenerC3306o(AlbumFragment albumFragment, p252m1.A a10) {
        this.f39229a = albumFragment;
        this.f39230b = a10;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        AlbumFragment albumFragment = this.f39229a;
        AbstractC6053p0 abstractC6053p0 = albumFragment.f38634e;
        if (abstractC6053p0 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        MaterialCardView materialCardView = abstractC6053p0.f73167b0.f71144X;
        View view2 = albumFragment.f38641y;
        if (view2 != null) {
            BaseActivityFragment.configureTooltipPointer$default(albumFragment, materialCardView, view2, null, this.f39230b, 4, null);
        } else {
            kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
            throw null;
        }
    }
}
