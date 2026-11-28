package com.apple.android.music.collection.mediaapi.viewmodel;

import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.library2.C12783I;
import com.apple.android.music.library2.C12865o;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import kotlin.jvm.internal.C19981l;
import p009A9.C0093a;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11162p implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40813a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40814b;

    public /* synthetic */ C11162p(Object obj, int i10) {
        this.f40813a = i10;
        this.f40814b = obj;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        Object obj2 = this.f40814b;
        switch (this.f40813a) {
            case 0:
                PlaylistViewModel.registerPlaylistSearchPageListener$lambda$31((PlaylistViewModel) obj2, (C0093a) obj);
                break;
            default:
                C12783I titles = (C12783I) obj;
                int i10 = LibraryRecyclerContentFragment.f45328d0;
                C19981l.m26525g(titles, "titles");
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) obj2;
                libraryRecyclerContentFragment.m16043t1(new C12865o(libraryRecyclerContentFragment, titles, libraryRecyclerContentFragment.getLibraryViewModel().getHeadersLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getRecentItemsLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getBannerProgressLiveResult().getValue(), libraryRecyclerContentFragment.m16630y1().getActionBannerLiveResult().getValue()));
                break;
        }
    }
}
