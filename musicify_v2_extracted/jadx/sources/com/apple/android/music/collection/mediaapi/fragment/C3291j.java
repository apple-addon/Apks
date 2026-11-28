package com.apple.android.music.collection.mediaapi.fragment;

import Nj.C1699g;
import androidx.lifecycle.C2925x;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse;
import com.apple.android.music.utils.ExtensionsKt;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3291j implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39191b;

    public /* synthetic */ C3291j(Object obj, int i10) {
        this.f39190a = i10;
        this.f39191b = obj;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        N6.l.b bVar;
        N6.l.b bVar2;
        Long persistentId;
        Object obj2 = this.f39191b;
        switch (this.f39190a) {
            case 0:
                ((Boolean) obj).getClass();
                AlbumFragment albumFragment = (AlbumFragment) obj2;
                if (albumFragment.f38621M) {
                    p258m7.f colorScheme = albumFragment.w1().getColorScheme();
                    if (colorScheme == null) {
                        int i10 = p258m7.f.f65148k;
                        colorScheme = m7.f.a.d();
                    }
                    albumFragment.u1(colorScheme, false);
                    AlbumPageController albumPageController = albumFragment.f38637h;
                    if (albumPageController == null) {
                        kotlin.jvm.internal.l.m("albumPageController");
                        throw null;
                    }
                    albumPageController.clearCachedHeader();
                    AlbumPageController albumPageController2 = albumFragment.f38637h;
                    if (albumPageController2 != null) {
                        albumPageController2.setData(albumFragment.w1().getData(), albumFragment.w1().getSelectedItemIds());
                        return;
                    } else {
                        kotlin.jvm.internal.l.m("albumPageController");
                        throw null;
                    }
                }
                return;
            case 1:
                PlaylistViewModel.registerPlaylistSearchListener$lambda$34((PlaylistViewModel) obj2, (MediaApiSearchResultsResponse) obj);
                return;
            default:
                if (((Integer) obj).intValue() == 0) {
                    com.apple.android.music.common.actionsheet.M m10 = (com.apple.android.music.common.actionsheet.M) obj2;
                    Integer sortSelection = m10.e1().getSortSelection();
                    MediaEntity container = m10.e1().getContainer();
                    if (sortSelection == null || container == null) {
                        ExtensionsKt.w(m10);
                        return;
                    }
                    int iIntValue = sortSelection.intValue();
                    Integer sortDescriptor = m10.e1().getSortDescriptor();
                    if (sortDescriptor != null && iIntValue == sortDescriptor.intValue()) {
                        Integer sortOrdering = m10.e1().getSortOrdering();
                        N6.l.b bVar3 = N6.l.b.ASCENDING_ORDER;
                        int iOrdinal = bVar3.ordinal();
                        if (sortOrdering != null && sortOrdering.intValue() == iOrdinal) {
                            bVar = N6.l.b.DESCENDING_ORDER;
                        } else {
                            bVar2 = bVar3;
                        }
                        persistentId = container.getPersistentId();
                        if ((persistentId != null && persistentId.longValue() == 0) || container.getPersistentId() == null) {
                            return;
                        }
                        MediaLibrary.e eVar = MediaLibrary.e.EntityTypeContainer;
                        M6.d.b bVar4 = M6.d.b.ID_TYPE_PID;
                        Long persistentId2 = container.getPersistentId();
                        M6.d dVar = new M6.d(eVar, bVar4, persistentId2 != null ? persistentId2.longValue() : 0L);
                        androidx.lifecycle.C viewLifecycleOwner = m10.getViewLifecycleOwner();
                        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        C2925x c2925xG = E.a.g(viewLifecycleOwner);
                        Xj.c cVar = Nj.Y.f13596a;
                        C1699g.c(c2925xG, Xj.b.f26480b.plus(new com.apple.android.music.common.actionsheet.N(Nj.D.a.f13561a)), null, new com.apple.android.music.common.actionsheet.O(dVar, iIntValue, bVar2, m10, null), 2).G(new C9.k(m10, 9));
                        return;
                    }
                    bVar = N6.l.b.ASCENDING_ORDER;
                    bVar2 = bVar;
                    persistentId = container.getPersistentId();
                    if (persistentId != null) {
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
