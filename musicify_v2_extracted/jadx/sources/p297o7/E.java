package p297o7;

import F9.a;
import F9.o;
import J3.B;
import N8.c;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment;
import com.apple.android.music.collection.mediaapi.fragment.F;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.actionsheet.J;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.r;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.metrics.b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.L0;
import com.apple.android.music.utils.f1;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.l;
import p144gc.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class E extends C3492t0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(Context ctx) {
        super(ctx, null);
        l.g(ctx, "ctx");
    }

    public static a G0(Bundle bundle) {
        boolean z10 = bundle != null ? bundle.getBoolean("intent_key_library_downloaded_music") : false;
        boolean z11 = (bundle != null ? bundle.getInt("launchMode", 0) : 0) == 1;
        a aVar = bundle != null ? (a) bundle.getParcelable("intent_key_filter_by_entity") : null;
        int i10 = aVar != null ? aVar.f4104b : 0;
        long j10 = aVar != null ? aVar.f4106d : 0L;
        a.b bVar = new a.b();
        bVar.f4110a = z10;
        bVar.f4114e = z11;
        if (i10 > 0 && j10 > 0) {
            bVar.f4111b = i10;
            bVar.f4113d = j10;
        }
        return new a(bVar);
    }

    public final void F0(CollectionItemView collectionItemView, boolean z10) {
        if (collectionItemView == null) {
            return;
        }
        d dVarD = d.d();
        BaseActivity baseActivityK = K();
        dVarD.getClass();
        if (d.f(baseActivityK)) {
            if (z10) {
                b.r(K(), collectionItemView);
            }
            o.a((BaseContentItem) collectionItemView, K());
        } else {
            d dVarD2 = d.d();
            BaseActivity baseActivityK2 = K();
            dVarD2.getClass();
            d.i(baseActivityK2);
        }
    }

    public final void H0(CollectionItemView collectionItemView, boolean z10) {
        if (collectionItemView == null) {
            return;
        }
        if (z10) {
            b.z(K(), collectionItemView, b.ACTION_CONTEXT_BUTTON);
        }
        BaseActivity baseActivityK = K();
        l.f(baseActivityK, "getContext(...)");
        com.apple.android.music.download.controller.a.d(baseActivityK, (BaseContentItem) collectionItemView, false, 28);
    }

    public final void I0(MediaEntity entity, Bundle bundle) {
        boolean zJ;
        l.g(entity, "entity");
        entity.getId();
        entity.getType();
        entity.getPersistentId();
        bundle.getInt("launch_mode", 0);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (!(mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady() : false)) {
            r.u0(K());
            return;
        }
        entity.getId();
        entity.getType();
        entity.getPersistentId();
        bundle.getInt("launch_mode", 0);
        if (entity instanceof Playlist) {
            com.apple.android.music.download.controller.a.f43025a.getClass();
            zJ = com.apple.android.music.download.controller.a.o((Playlist) entity);
        } else {
            int i10 = bundle.getInt("launch_mode", 0);
            com.apple.android.music.download.controller.a.f43025a.getClass();
            zJ = com.apple.android.music.download.controller.a.j(entity, i10);
        }
        entity.getId();
        entity.getType();
        entity.getPersistentId();
        if (zJ) {
            t(null, entity.toCollectionItemView(bundle));
            return;
        }
        LibraryAttributes libraryAttributes = entity.getLibraryAttributes();
        boolean inMyLibrary = libraryAttributes != null ? libraryAttributes.getInMyLibrary() : false;
        entity.getId();
        entity.getType();
        entity.getPersistentId();
        if (inMyLibrary) {
            H0(entity.toCollectionItemView(null, false), true);
        } else {
            F0(entity.toCollectionItemView(null), true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:36:0x0108  */
    public final void J0(MediaEntity item, View view, Bundle bundle) {
        String str;
        String str2;
        l.g(item, "item");
        boolean z10 = item instanceof Playlist;
        if (view.getId() == R.id.button_play || view.getId() == R.id.button_play_uber || view.getId() == R.id.button_play_knockout) {
            CollectionItemView collectionItemView = item.toCollectionItemView(bundle);
            a aVarG0 = G0(bundle);
            BaseActivity baseActivityK = K();
            l.f(baseActivityK, "getContext(...)");
            L0.N(collectionItemView, aVarG0, baseActivityK, z10, null);
            if (z10) {
                BaseActivity baseActivityK2 = K();
                b bVar = b.INSTANCE;
                HashMap map = new HashMap();
                int contentType = item.getContentType();
                c.Companion.getClass();
                map.put("kind", c.C0128c.a(contentType));
                map.put("playType", "all");
                ArrayList arrayList = new ArrayList();
                arrayList.add(b.o(item));
                String id2 = item.getId();
                if (z10) {
                    Playlist playlist = (Playlist) item;
                    if (!playlist.isFavoritePlaylist() || playlist.isPublic()) {
                        str = id2;
                    } else {
                        str = "FavoriteSongs";
                    }
                } else {
                    str = id2;
                }
                b.u(baseActivityK2, ClickEvent.ClickTargetType.playlistDetail, ClickEvent.ClickActionType.PLAY, str, null, arrayList, map, null, b.ACTION_CONTEXT_BUTTON);
                return;
            }
            return;
        }
        if (view.getId() == R.id.button_shuffle || view.getId() == R.id.button_shuffle_uber || view.getId() == R.id.button_shuffle_knockout) {
            CollectionItemView collectionItemView2 = item.toCollectionItemView(bundle);
            a aVarG1 = G0(bundle);
            BaseActivity baseActivityK3 = K();
            l.f(baseActivityK3, "getContext(...)");
            L0.K(collectionItemView2, aVarG1, baseActivityK3, z10, null);
            if (z10) {
                BaseActivity baseActivityK4 = K();
                b bVar2 = b.INSTANCE;
                HashMap map2 = new HashMap();
                int contentType2 = item.getContentType();
                c.Companion.getClass();
                map2.put("kind", c.C0128c.a(contentType2));
                map2.put("playType", "ShuffleAll");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(b.o(item));
                String id3 = item.getId();
                if (z10) {
                    Playlist playlist2 = (Playlist) item;
                    if (!playlist2.isFavoritePlaylist() || playlist2.isPublic()) {
                        str2 = id3;
                    } else {
                        str2 = "FavoriteSongs";
                    }
                } else {
                    str2 = id3;
                }
                b.u(baseActivityK4, ClickEvent.ClickTargetType.playlistDetail, ClickEvent.ClickActionType.PLAY, str2, null, arrayList2, map2, null, b.ACTION_CONTEXT_BUTTON);
            }
        }
    }

    public final void K0(MediaEntity mediaEntity, Bundle bundle) {
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        if (!(libraryAttributes != null ? libraryAttributes.getInMyLibrary() : false)) {
            BaseActivity baseActivityK = K();
            CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(bundle);
            b bVar = b.INSTANCE;
            b.u(baseActivityK, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ADD, collectionItemView.getId(), null, null, B.b("addTo", "Library"), null, "swipeMenu");
            F0(mediaEntity.toCollectionItemView(bundle), false);
            return;
        }
        Long persistentId = mediaEntity.getPersistentId();
        if ((persistentId != null ? persistentId.longValue() : 0L) == 0) {
            mediaEntity.getTitle();
            mediaEntity.getId();
        } else {
            b.O(K(), mediaEntity.toCollectionItemView(bundle));
            H0(mediaEntity.toCollectionItemView(bundle), false);
        }
    }

    public final void L0(MediaEntity container, MediaEntity item, View view, int i10, Bundle bundle) {
        l.g(container, "container");
        l.g(item, "item");
        l.g(view, "view");
        int contentType = item.getContentType();
        if (contentType != 1 && contentType != 2 && contentType != 36) {
            j(item, view, i10, bundle);
            return;
        }
        CollectionItemView collectionItemView = container.toCollectionItemView(bundle);
        CollectionItemView collectionItemView2 = item.toCollectionItemView(bundle);
        a aVarG0 = G0(bundle);
        BaseActivity baseActivityK = K();
        l.f(baseActivityK, "getContext(...)");
        L0.f45981a.getClass();
        L0.r(i10, aVarG0, baseActivityK, collectionItemView, collectionItemView2, null, false, false, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    public final boolean M0(MediaEntity container, MediaEntity item, View view, int i10, Bundle bundle) {
        boolean z10;
        l.g(container, "container");
        l.g(item, "item");
        l.g(view, "view");
        J.a aVar = new J.a();
        Long persistentId = container.getPersistentId();
        aVar.f40805a = persistentId != null ? persistentId.longValue() : -1L;
        aVar.f40806b = container.getId();
        CollectionItemView collectionItemView = container.toCollectionItemView(null);
        if (collectionItemView instanceof com.apple.android.music.model.Playlist) {
            com.apple.android.music.model.Playlist playlist = (com.apple.android.music.model.Playlist) collectionItemView;
            if (playlist.isSmart() || playlist.isFolder() || playlist.isSmartGenius() || !((playlist.isOwner() || playlist.isCollaborative()) && playlist.isEditable())) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        aVar.f40808d = z10;
        aVar.f40807c = container instanceof Playlist ? ((Playlist) container).isFavoritePlaylist() : false;
        aVar.f40809e = i10;
        J jA = aVar.a();
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (item.getLibraryAttributes() instanceof ItemLibraryAttributes) {
            LibraryAttributes libraryAttributes = item.getLibraryAttributes();
            l.e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
            bundle.putString(MediaEntity.KEY_ARTIST_ID, ((ItemLibraryAttributes) libraryAttributes).getArtistId());
        }
        return b0(item.toCollectionItemView(bundle, false), i10, jA);
    }

    public final void N0(String str, String str2) {
        if (f1.j(K())) {
            int i10 = com.apple.android.music.collection.mediaapi.fragment.E.f38718a;
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            Bundle bundle = new Bundle();
            F.f38723s.getClass();
            bundle.putString(F.a.f38725b, str2);
            bundle.putString(F.a.f38726c, str);
            com.apple.android.music.collection.mediaapi.fragment.E e10 = new com.apple.android.music.collection.mediaapi.fragment.E();
            e10.setArguments(bundle);
            e10.show(K().M(), "notes_dialog");
            return;
        }
        int i11 = CollectionNotesBottomSheetFragment.f38708b;
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        Bundle bundle2 = new Bundle();
        F.f38723s.getClass();
        bundle2.putString(F.a.f38726c, str);
        bundle2.putString(F.a.f38725b, str2);
        CollectionNotesBottomSheetFragment collectionNotesBottomSheetFragment = new CollectionNotesBottomSheetFragment();
        collectionNotesBottomSheetFragment.setArguments(bundle2);
        collectionNotesBottomSheetFragment.show(K().M(), "notes_dialog");
    }

    @Override // com.apple.android.music.common.r
    public final boolean Q() {
        return true;
    }
}
