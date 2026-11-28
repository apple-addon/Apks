package com.apple.android.music.library.fragments;

import android.view.View;
import com.google.android.material.card.MaterialCardView;
import p712ja.C19412Y;
import p757m1.InterfaceC20458A;
import p829q8.AbstractC22192T0;
import p829q8.AbstractC22636s8;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC12756m implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryDetailsPageFragment f45250a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC20458A f45251b;

    public ViewOnLayoutChangeListenerC12756m(LibraryDetailsPageFragment libraryDetailsPageFragment, InterfaceC20458A interfaceC20458A) {
        this.f45250a = libraryDetailsPageFragment;
        this.f45251b = interfaceC20458A;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        AbstractC22192T0 abstractC22192T0;
        MaterialCardView materialCardView;
        view.removeOnLayoutChangeListener(this);
        LibraryDetailsPageFragment libraryDetailsPageFragment = this.f45250a;
        AbstractC22636s8 abstractC22636s8 = libraryDetailsPageFragment.f45046o0;
        if (abstractC22636s8 != null && (abstractC22192T0 = abstractC22636s8.f75154g0) != null && (materialCardView = abstractC22192T0.f72852X) != null) {
            libraryDetailsPageFragment.configureTooltipPointer(materialCardView, libraryDetailsPageFragment.f45041j0, null, this.f45251b);
        }
        C19412Y.m25753w();
    }
}
