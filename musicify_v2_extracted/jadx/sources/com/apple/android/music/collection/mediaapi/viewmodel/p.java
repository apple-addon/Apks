package com.apple.android.music.collection.mediaapi.viewmodel;

import androidx.lifecycle.K;
import com.apple.android.music.library2.C3657o;
import com.apple.android.music.library2.I;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39636b;

    public /* synthetic */ p(Object obj, int i10) {
        this.f39635a = i10;
        this.f39636b = obj;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        Object obj2 = this.f39636b;
        switch (this.f39635a) {
            case 0:
                PlaylistViewModel.registerPlaylistSearchPageListener$lambda$31((PlaylistViewModel) obj2, (A9.a) obj);
                break;
            default:
                I titles = (I) obj;
                int i10 = LibraryRecyclerContentFragment.f44101d0;
                kotlin.jvm.internal.l.g(titles, "titles");
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) obj2;
                libraryRecyclerContentFragment.t1(new C3657o(libraryRecyclerContentFragment, titles, libraryRecyclerContentFragment.getLibraryViewModel().getHeadersLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getRecentItemsLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getBannerProgressLiveResult().getValue(), libraryRecyclerContentFragment.y1().getActionBannerLiveResult().getValue()));
                break;
        }
    }
}
