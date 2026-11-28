package com.apple.android.music.library.fragments;

import android.view.View;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B implements p308oi.l<View, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryDetailsPageFragment.g f43747a;

    public B(LibraryDetailsPageFragment.g gVar) {
        this.f43747a = gVar;
    }

    @Override // p308oi.l
    public final Unit invoke(View view) {
        LibraryDetailsPageFragment.g gVar = this.f43747a;
        LibraryDetailsPageFragment libraryDetailsPageFragment = LibraryDetailsPageFragment.this;
        libraryDetailsPageFragment.configureTooltipPointer(libraryDetailsPageFragment.f43820o0.f73446g0.f71144X, libraryDetailsPageFragment.f43815j0, gVar.f43834a);
        p202ja.Y.w();
        return Unit.f62964a;
    }
}
