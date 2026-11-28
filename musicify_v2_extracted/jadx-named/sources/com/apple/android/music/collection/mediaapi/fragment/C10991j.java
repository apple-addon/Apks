package com.apple.android.music.collection.mediaapi.fragment;

import androidx.lifecycle.C9190x;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel;
import com.apple.android.music.common.actionsheet.C11628M;
import com.apple.android.music.common.actionsheet.C11629N;
import com.apple.android.music.common.actionsheet.C11630O;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.jvm.internal.C19981l;
import p053C9.C0595k;
import p087E.C0911a;
import p259M6.C3651d;
import p280N6.C3924l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p763m7.C20587f;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10991j implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40368a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40369b;

    public /* synthetic */ C10991j(Object obj, int i10) {
        this.f40368a = i10;
        this.f40369b = obj;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        C3924l.b bVar;
        C3924l.b bVar2;
        Long persistentId;
        Object obj2 = this.f40369b;
        switch (this.f40368a) {
            case 0:
                ((Boolean) obj).getClass();
                AlbumFragment albumFragment = (AlbumFragment) obj2;
                if (albumFragment.f39790M) {
                    C20587f colorScheme = albumFragment.m15451w1().getColorScheme();
                    if (colorScheme == null) {
                        int i10 = C20587f.f66800k;
                        colorScheme = C20587f.a.m27135d();
                    }
                    albumFragment.m15449u1(colorScheme, false);
                    AlbumPageController albumPageController = albumFragment.f39806h;
                    if (albumPageController == null) {
                        C19981l.m26531m("albumPageController");
                        throw null;
                    }
                    albumPageController.clearCachedHeader();
                    AlbumPageController albumPageController2 = albumFragment.f39806h;
                    if (albumPageController2 != null) {
                        albumPageController2.setData(albumFragment.m15451w1().getData(), albumFragment.m15451w1().getSelectedItemIds());
                        return;
                    } else {
                        C19981l.m26531m("albumPageController");
                        throw null;
                    }
                }
                return;
            case 1:
                PlaylistViewModel.registerPlaylistSearchListener$lambda$34((PlaylistViewModel) obj2, (MediaApiSearchResultsResponse) obj);
                return;
            default:
                if (((Integer) obj).intValue() == 0) {
                    C11628M c11628m = (C11628M) obj2;
                    Integer sortSelection = c11628m.m15896e1().getSortSelection();
                    MediaEntity container = c11628m.m15896e1().getContainer();
                    if (sortSelection == null || container == null) {
                        ExtensionsKt.m19317w(c11628m);
                        return;
                    }
                    int iIntValue = sortSelection.intValue();
                    Integer sortDescriptor = c11628m.m15896e1().getSortDescriptor();
                    if (sortDescriptor != null && iIntValue == sortDescriptor.intValue()) {
                        Integer sortOrdering = c11628m.m15896e1().getSortOrdering();
                        C3924l.b bVar3 = C3924l.b.ASCENDING_ORDER;
                        int iOrdinal = bVar3.ordinal();
                        if (sortOrdering != null && sortOrdering.intValue() == iOrdinal) {
                            bVar = C3924l.b.DESCENDING_ORDER;
                        } else {
                            bVar2 = bVar3;
                        }
                        persistentId = container.getPersistentId();
                        if ((persistentId != null && persistentId.longValue() == 0) || container.getPersistentId() == null) {
                            return;
                        }
                        MediaLibrary.EnumC10500e enumC10500e = MediaLibrary.EnumC10500e.EntityTypeContainer;
                        C3651d.b bVar4 = C3651d.b.ID_TYPE_PID;
                        Long persistentId2 = container.getPersistentId();
                        C3651d c3651d = new C3651d(enumC10500e, bVar4, persistentId2 != null ? persistentId2.longValue() : 0L);
                        InterfaceC9131C viewLifecycleOwner = c11628m.getViewLifecycleOwner();
                        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        C9190x c9190xM1575g = C0911a.m1575g(viewLifecycleOwner);
                        C7858c c7858c = C4087Y.f13770a;
                        C4101g.m6221c(c9190xM1575g, ExecutorC7857b.f26834b.plus(new C11629N(InterfaceC4046D.a.f13735a)), null, new C11630O(c3651d, iIntValue, bVar2, c11628m, null), 2).mo6129G(new C0595k(c11628m, 9));
                        return;
                    }
                    bVar = C3924l.b.ASCENDING_ORDER;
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
