package com.apple.android.music.library.fragments;

import android.view.View;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC12619D implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryDetailsPageFragment f44975a;

    public ViewOnClickListenerC12619D(LibraryDetailsPageFragment libraryDetailsPageFragment) {
        this.f44975a = libraryDetailsPageFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f44975a.f45037f0.notifySortBubbleTipVisible(false);
    }
}
