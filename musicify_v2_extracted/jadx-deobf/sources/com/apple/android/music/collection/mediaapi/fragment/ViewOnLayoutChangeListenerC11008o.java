package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.common.BaseActivityFragment;
import com.google.android.material.card.MaterialCardView;
import kotlin.jvm.internal.C19981l;
import p757m1.InterfaceC20458A;
import p829q8.AbstractC22577p0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC11008o implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlbumFragment f40407a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC20458A f40408b;

    public ViewOnLayoutChangeListenerC11008o(AlbumFragment albumFragment, InterfaceC20458A interfaceC20458A) {
        this.f40407a = albumFragment;
        this.f40408b = interfaceC20458A;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        AlbumFragment albumFragment = this.f40407a;
        AbstractC22577p0 abstractC22577p0 = albumFragment.f39803e;
        if (abstractC22577p0 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        MaterialCardView materialCardView = abstractC22577p0.f74875b0.f72852X;
        View view2 = albumFragment.f39811y;
        if (view2 != null) {
            BaseActivityFragment.configureTooltipPointer$default(albumFragment, materialCardView, view2, null, this.f40408b, 4, null);
        } else {
            C19981l.m26531m("classicalPrestoTooltipViewLayout");
            throw null;
        }
    }
}
