package com.apple.android.music.collection.mediaapi.fragment;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import java.util.List;
import p338q8.F4;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3276e implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivityFragment f39123b;

    public /* synthetic */ C3276e(BaseActivityFragment baseActivityFragment, int i10) {
        this.f39122a = i10;
        this.f39123b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        BaseActivityFragment baseActivityFragment = this.f39123b;
        switch (this.f39122a) {
            case 0:
                AddMusicPickerSheetFragment.onCreate$lambda$7((AddMusicPickerSheetFragment) baseActivityFragment, (List) obj);
                return;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                PlaylistFragment playlistFragment = (PlaylistFragment) baseActivityFragment;
                PlaylistPageController playlistPageController = playlistFragment.f38940g;
                if (playlistPageController == null) {
                    kotlin.jvm.internal.l.m("playlistPageController");
                    throw null;
                }
                playlistPageController.setLoadingMoreSearchResults(zBooleanValue);
                PlaylistPageController playlistPageController2 = playlistFragment.f38940g;
                if (playlistPageController2 != null) {
                    playlistPageController2.requestModelBuild();
                    return;
                } else {
                    kotlin.jvm.internal.l.m("playlistPageController");
                    throw null;
                }
            case 2:
                int i10 = LibraryDetailsPageFragment.f43795w0;
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) baseActivityFragment;
                libraryDetailsPageFragment.getClass();
                if (((Boolean) obj).booleanValue() && libraryDetailsPageFragment.f43810e0.isArtistDetailPage()) {
                    libraryDetailsPageFragment.f43820o0.f73448i0.setEnabled(false);
                    libraryDetailsPageFragment.f43820o0.f73438Y.setEnabled(false);
                    return;
                }
                return;
            default:
                LibraryState newState = (LibraryState) obj;
                int i11 = LibraryRecyclerContentFragment.f44101d0;
                kotlin.jvm.internal.l.g(newState, "newState");
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) baseActivityFragment;
                switch (LibraryRecyclerContentFragment.a.f44123a[newState.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        libraryRecyclerContentFragment.l(false);
                        F4 f10 = libraryRecyclerContentFragment.f44121x;
                        if (f10 == null) {
                            kotlin.jvm.internal.l.m("binding");
                            throw null;
                        }
                        SwipeRefreshLayout swipeRefreshLayout = f10.f69915a0;
                        if (swipeRefreshLayout.f33862c && newState == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                            libraryRecyclerContentFragment.z1();
                        }
                        swipeRefreshLayout.setEnabled(newState == LibraryState.NORMAL);
                        return;
                    case 4:
                    case 5:
                    case 6:
                        F4 f11 = libraryRecyclerContentFragment.f44121x;
                        if (f11 == null) {
                            kotlin.jvm.internal.l.m("binding");
                            throw null;
                        }
                        SwipeRefreshLayout swipeRefreshLayout2 = f11.f69915a0;
                        if (swipeRefreshLayout2.f33862c) {
                            libraryRecyclerContentFragment.z1();
                        }
                        swipeRefreshLayout2.setEnabled(false);
                        return;
                    default:
                        throw new p020ai.n();
                }
        }
    }
}
