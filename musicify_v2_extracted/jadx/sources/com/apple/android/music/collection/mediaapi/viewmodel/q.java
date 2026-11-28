package com.apple.android.music.collection.mediaapi.viewmodel;

import androidx.lifecycle.K;
import androidx.paging.T;
import com.apple.android.music.library2.C3657o;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.library2.LibraryRecyclerContentFragment.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39638b;

    public /* synthetic */ q(Object obj, int i10) {
        this.f39637a = i10;
        this.f39638b = obj;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        LibraryMainContentEpoxyController libraryMainContentEpoxyController;
        Object obj2 = this.f39638b;
        switch (this.f39637a) {
            case 0:
                PlaylistViewModel.liveDataObserver$lambda$11((PlaylistViewModel) obj2, (T) obj);
                break;
            default:
                Q7.e eVar = (Q7.e) obj;
                int i10 = LibraryRecyclerContentFragment.f44101d0;
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) obj2;
                libraryRecyclerContentFragment.t1(new C3657o(libraryRecyclerContentFragment, libraryRecyclerContentFragment.getLibraryViewModel().getTitlesLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getHeadersLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getRecentItemsLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getBannerProgressLiveResult().getValue(), eVar));
                if (eVar != null && (libraryMainContentEpoxyController = libraryRecyclerContentFragment.f44122y) != null) {
                    libraryMainContentEpoxyController.addModelBuildListener(libraryRecyclerContentFragment.new b());
                    break;
                }
                break;
        }
    }
}
