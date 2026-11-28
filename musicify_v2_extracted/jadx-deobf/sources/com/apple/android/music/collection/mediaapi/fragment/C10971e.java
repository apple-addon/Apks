package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8537n;
import androidx.lifecycle.InterfaceC9141K;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC21959F4;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10971e implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40299a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivityFragment f40300b;

    public /* synthetic */ C10971e(BaseActivityFragment baseActivityFragment, int i10) {
        this.f40299a = i10;
        this.f40300b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        BaseActivityFragment baseActivityFragment = this.f40300b;
        switch (this.f40299a) {
            case 0:
                AddMusicPickerSheetFragment.onCreate$lambda$7((AddMusicPickerSheetFragment) baseActivityFragment, (List) obj);
                return;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                PlaylistFragment playlistFragment = (PlaylistFragment) baseActivityFragment;
                PlaylistPageController playlistPageController = playlistFragment.f40112g;
                if (playlistPageController == null) {
                    C19981l.m26531m("playlistPageController");
                    throw null;
                }
                playlistPageController.setLoadingMoreSearchResults(zBooleanValue);
                PlaylistPageController playlistPageController2 = playlistFragment.f40112g;
                if (playlistPageController2 != null) {
                    playlistPageController2.requestModelBuild();
                    return;
                } else {
                    C19981l.m26531m("playlistPageController");
                    throw null;
                }
            case 2:
                int i10 = LibraryDetailsPageFragment.f45021w0;
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) baseActivityFragment;
                libraryDetailsPageFragment.getClass();
                if (((Boolean) obj).booleanValue() && libraryDetailsPageFragment.f45036e0.isArtistDetailPage()) {
                    libraryDetailsPageFragment.f45046o0.f75156i0.setEnabled(false);
                    libraryDetailsPageFragment.f45046o0.f75146Y.setEnabled(false);
                    return;
                }
                return;
            default:
                LibraryState newState = (LibraryState) obj;
                int i11 = LibraryRecyclerContentFragment.f45328d0;
                C19981l.m26525g(newState, "newState");
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) baseActivityFragment;
                switch (LibraryRecyclerContentFragment.C12794a.f45351a[newState.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        libraryRecyclerContentFragment.m16583l(false);
                        AbstractC21959F4 abstractC21959F4 = libraryRecyclerContentFragment.f45349x;
                        if (abstractC21959F4 == null) {
                            C19981l.m26531m("binding");
                            throw null;
                        }
                        SwipeRefreshLayout swipeRefreshLayout = abstractC21959F4.f71623a0;
                        if (swipeRefreshLayout.f34378c && newState == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                            libraryRecyclerContentFragment.m16631z1();
                        }
                        swipeRefreshLayout.setEnabled(newState == LibraryState.NORMAL);
                        return;
                    case 4:
                    case 5:
                    case 6:
                        AbstractC21959F4 abstractC21959F5 = libraryRecyclerContentFragment.f45349x;
                        if (abstractC21959F5 == null) {
                            C19981l.m26531m("binding");
                            throw null;
                        }
                        SwipeRefreshLayout swipeRefreshLayout2 = abstractC21959F5.f71623a0;
                        if (swipeRefreshLayout2.f34378c) {
                            libraryRecyclerContentFragment.m16631z1();
                        }
                        swipeRefreshLayout2.setEnabled(false);
                        return;
                    default:
                        throw new C8537n();
                }
        }
    }
}
