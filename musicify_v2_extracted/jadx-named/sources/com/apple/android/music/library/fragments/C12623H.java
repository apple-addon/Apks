package com.apple.android.music.library.fragments;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12623H implements SwipeRefreshLayout.InterfaceC9513f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryFragment f44990a;

    public C12623H(LibraryFragment libraryFragment) {
        this.f44990a = libraryFragment;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.InterfaceC9513f
    /* JADX INFO: renamed from: a */
    public final void mo2680a() {
        this.f44990a.f45089j0.refresh();
    }
}
