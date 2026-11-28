package com.apple.android.music.collection.mediaapi.viewmodel;

import androidx.lifecycle.InterfaceC9141K;
import androidx.paging.AbstractC9299T;
import com.apple.android.music.library2.C12865o;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.library2.LibraryRecyclerContentFragment.C12795b;
import p343Q7.C4746e;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11163q implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40815a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40816b;

    public /* synthetic */ C11163q(Object obj, int i10) {
        this.f40815a = i10;
        this.f40816b = obj;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        LibraryMainContentEpoxyController libraryMainContentEpoxyController;
        Object obj2 = this.f40816b;
        switch (this.f40815a) {
            case 0:
                PlaylistViewModel.liveDataObserver$lambda$11((PlaylistViewModel) obj2, (AbstractC9299T) obj);
                break;
            default:
                C4746e c4746e = (C4746e) obj;
                int i10 = LibraryRecyclerContentFragment.f45328d0;
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) obj2;
                libraryRecyclerContentFragment.m16043t1(new C12865o(libraryRecyclerContentFragment, libraryRecyclerContentFragment.getLibraryViewModel().getTitlesLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getHeadersLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getRecentItemsLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getBannerProgressLiveResult().getValue(), c4746e));
                if (c4746e != null && (libraryMainContentEpoxyController = libraryRecyclerContentFragment.f45350y) != null) {
                    libraryMainContentEpoxyController.addModelBuildListener(libraryRecyclerContentFragment.new C12795b());
                    break;
                }
                break;
        }
    }
}
