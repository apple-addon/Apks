package com.apple.android.music.library.fragments;

import android.view.View;
import com.google.android.material.card.MaterialCardView;
import p338q8.AbstractC6111s8;
import p338q8.T0;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC3630m implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryDetailsPageFragment f44024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p252m1.A f44025b;

    public ViewOnLayoutChangeListenerC3630m(LibraryDetailsPageFragment libraryDetailsPageFragment, p252m1.A a10) {
        this.f44024a = libraryDetailsPageFragment;
        this.f44025b = a10;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        T0 t9;
        MaterialCardView materialCardView;
        view.removeOnLayoutChangeListener(this);
        LibraryDetailsPageFragment libraryDetailsPageFragment = this.f44024a;
        AbstractC6111s8 abstractC6111s8 = libraryDetailsPageFragment.f43820o0;
        if (abstractC6111s8 != null && (t9 = abstractC6111s8.f73446g0) != null && (materialCardView = t9.f71144X) != null) {
            libraryDetailsPageFragment.configureTooltipPointer(materialCardView, libraryDetailsPageFragment.f43815j0, null, this.f44025b);
        }
        p202ja.Y.w();
    }
}
