package com.apple.android.music.library.fragments;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryDetailsPageFragment f43749a;

    public D(LibraryDetailsPageFragment libraryDetailsPageFragment) {
        this.f43749a = libraryDetailsPageFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f43749a.f43811f0.notifySortBubbleTipVisible(false);
    }
}
