package p792o7;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10811E;
import com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment;
import com.apple.android.music.collection.mediaapi.fragment.InterfaceC10814F;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.actionsheet.C11625J;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.utils.C15557f1;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.C19981l;
import p118F9.C1355a;
import p118F9.C1369o;
import p195J3.C2446B;
import p282N8.C3931c;
import p658gc.C18715d;

/* JADX INFO: renamed from: o7.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C21062E extends C11950t0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21062E(Context ctx) {
        super(ctx, null);
        C19981l.m26525g(ctx, "ctx");
    }

    /* JADX INFO: renamed from: G0 */
    public static C1355a m27826G0(Bundle bundle) {
        boolean z10 = bundle != null ? bundle.getBoolean("intent_key_library_downloaded_music") : false;
        boolean z11 = (bundle != null ? bundle.getInt("launchMode", 0) : 0) == 1;
        C1355a c1355a = bundle != null ? (C1355a) bundle.getParcelable("intent_key_filter_by_entity") : null;
        int i10 = c1355a != null ? c1355a.f4119b : 0;
        long j10 = c1355a != null ? c1355a.f4121d : 0L;
        C1355a.b bVar = new C1355a.b();
        bVar.f4125a = z10;
        bVar.f4129e = z11;
        if (i10 > 0 && j10 > 0) {
            bVar.f4126b = i10;
            bVar.f4128d = j10;
        }
        return new C1355a(bVar);
    }

    /* JADX INFO: renamed from: F0 */
    public final void m27827F0(CollectionItemView collectionItemView, boolean z10) {
        if (collectionItemView == null) {
            return;
        }
        C18715d c18715dM24829d = C18715d.m24829d();
        BaseActivity baseActivityM16067K = m16067K();
        c18715dM24829d.getClass();
        if (C18715d.m24831f(baseActivityM16067K)) {
            if (z10) {
                EnumC13331b.m16919r(m16067K(), collectionItemView);
            }
            C1369o.m2304a((BaseContentItem) collectionItemView, m16067K());
        } else {
            C18715d c18715dM24829d2 = C18715d.m24829d();
            BaseActivity baseActivityM16067K2 = m16067K();
            c18715dM24829d2.getClass();
            C18715d.m24834i(baseActivityM16067K2);
        }
    }

    /* JADX INFO: renamed from: H0 */
    public final void m27828H0(CollectionItemView collectionItemView, boolean z10) {
        if (collectionItemView == null) {
            return;
        }
        if (z10) {
            EnumC13331b.m16927z(m16067K(), collectionItemView, EnumC13331b.ACTION_CONTEXT_BUTTON);
        }
        BaseActivity baseActivityM16067K = m16067K();
        C19981l.m26524f(baseActivityM16067K, "getContext(...)");
        C12357a.m16308d(baseActivityM16067K, (BaseContentItem) collectionItemView, false, 28);
    }

    /* JADX INFO: renamed from: I0 */
    public final void m27829I0(MediaEntity entity, Bundle bundle) {
        boolean zM16314j;
        C19981l.m26525g(entity, "entity");
        entity.getId();
        entity.getType();
        entity.getPersistentId();
        bundle.getInt("launch_mode", 0);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (!(mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).isReady() : false)) {
            C11931r.m16059u0(m16067K());
            return;
        }
        entity.getId();
        entity.getType();
        entity.getPersistentId();
        bundle.getInt("launch_mode", 0);
        if (entity instanceof Playlist) {
            C12357a.f44236a.getClass();
            zM16314j = C12357a.m16319o((Playlist) entity);
        } else {
            int i10 = bundle.getInt("launch_mode", 0);
            C12357a.f44236a.getClass();
            zM16314j = C12357a.m16314j(entity, i10);
        }
        entity.getId();
        entity.getType();
        entity.getPersistentId();
        if (zM16314j) {
            mo15847t(null, entity.toCollectionItemView(bundle));
            return;
        }
        LibraryAttributes libraryAttributes = entity.getLibraryAttributes();
        boolean inMyLibrary = libraryAttributes != null ? libraryAttributes.getInMyLibrary() : false;
        entity.getId();
        entity.getType();
        entity.getPersistentId();
        if (inMyLibrary) {
            m27828H0(entity.toCollectionItemView(null, false), true);
        } else {
            m27827F0(entity.toCollectionItemView(null), true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:36:0x0108  */
    /* JADX INFO: renamed from: J0 */
    public final void m27830J0(MediaEntity item, View view, Bundle bundle) {
        String str;
        String str2;
        C19981l.m26525g(item, "item");
        boolean z10 = item instanceof Playlist;
        if (view.getId() == R.id.button_play || view.getId() == R.id.button_play_uber || view.getId() == R.id.button_play_knockout) {
            CollectionItemView collectionItemView = item.toCollectionItemView(bundle);
            C1355a c1355aM27826G0 = m27826G0(bundle);
            BaseActivity baseActivityM16067K = m16067K();
            C19981l.m26524f(baseActivityM16067K, "getContext(...)");
            C13606L0.m17219N(collectionItemView, c1355aM27826G0, baseActivityM16067K, z10, null);
            if (z10) {
                BaseActivity baseActivityM16067K2 = m16067K();
                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                HashMap map = new HashMap();
                int contentType = item.getContentType();
                C3931c.Companion.getClass();
                map.put("kind", C3931c.c.m6024a(contentType));
                map.put("playType", "all");
                ArrayList arrayList = new ArrayList();
                arrayList.add(EnumC13331b.m16916o(item));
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
                EnumC13331b.m16922u(baseActivityM16067K2, ClickEvent.ClickTargetType.playlistDetail, ClickEvent.ClickActionType.PLAY, str, null, arrayList, map, null, EnumC13331b.ACTION_CONTEXT_BUTTON);
                return;
            }
            return;
        }
        if (view.getId() == R.id.button_shuffle || view.getId() == R.id.button_shuffle_uber || view.getId() == R.id.button_shuffle_knockout) {
            CollectionItemView collectionItemView2 = item.toCollectionItemView(bundle);
            C1355a c1355aM27826G1 = m27826G0(bundle);
            BaseActivity baseActivityM16067K3 = m16067K();
            C19981l.m26524f(baseActivityM16067K3, "getContext(...)");
            C13606L0.m17216K(collectionItemView2, c1355aM27826G1, baseActivityM16067K3, z10, null);
            if (z10) {
                BaseActivity baseActivityM16067K4 = m16067K();
                EnumC13331b enumC13331b2 = EnumC13331b.INSTANCE;
                HashMap map2 = new HashMap();
                int contentType2 = item.getContentType();
                C3931c.Companion.getClass();
                map2.put("kind", C3931c.c.m6024a(contentType2));
                map2.put("playType", "ShuffleAll");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(EnumC13331b.m16916o(item));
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
                EnumC13331b.m16922u(baseActivityM16067K4, ClickEvent.ClickTargetType.playlistDetail, ClickEvent.ClickActionType.PLAY, str2, null, arrayList2, map2, null, EnumC13331b.ACTION_CONTEXT_BUTTON);
            }
        }
    }

    /* JADX INFO: renamed from: K0 */
    public final void m27831K0(MediaEntity mediaEntity, Bundle bundle) {
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        if (!(libraryAttributes != null ? libraryAttributes.getInMyLibrary() : false)) {
            BaseActivity baseActivityM16067K = m16067K();
            CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(bundle);
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            EnumC13331b.m16922u(baseActivityM16067K, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ADD, collectionItemView.getId(), null, null, C2446B.m3848b("addTo", "Library"), null, "swipeMenu");
            m27827F0(mediaEntity.toCollectionItemView(bundle), false);
            return;
        }
        Long persistentId = mediaEntity.getPersistentId();
        if ((persistentId != null ? persistentId.longValue() : 0L) == 0) {
            mediaEntity.getTitle();
            mediaEntity.getId();
        } else {
            EnumC13331b.m16908O(m16067K(), mediaEntity.toCollectionItemView(bundle));
            m27828H0(mediaEntity.toCollectionItemView(bundle), false);
        }
    }

    /* JADX INFO: renamed from: L0 */
    public final void m27832L0(MediaEntity container, MediaEntity item, View view, int i10, Bundle bundle) {
        C19981l.m26525g(container, "container");
        C19981l.m26525g(item, "item");
        C19981l.m26525g(view, "view");
        int contentType = item.getContentType();
        if (contentType != 1 && contentType != 2 && contentType != 36) {
            mo2719j(item, view, i10, bundle);
            return;
        }
        CollectionItemView collectionItemView = container.toCollectionItemView(bundle);
        CollectionItemView collectionItemView2 = item.toCollectionItemView(bundle);
        C1355a c1355aM27826G0 = m27826G0(bundle);
        BaseActivity baseActivityM16067K = m16067K();
        C19981l.m26524f(baseActivityM16067K, "getContext(...)");
        C13606L0.f47246a.getClass();
        C13606L0.m17243r(i10, c1355aM27826G0, baseActivityM16067K, collectionItemView, collectionItemView2, null, false, false, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX INFO: renamed from: M0 */
    public final boolean m27833M0(MediaEntity container, MediaEntity item, View view, int i10, Bundle bundle) {
        boolean z10;
        C19981l.m26525g(container, "container");
        C19981l.m26525g(item, "item");
        C19981l.m26525g(view, "view");
        C11625J.a aVar = new C11625J.a();
        Long persistentId = container.getPersistentId();
        aVar.f41995a = persistentId != null ? persistentId.longValue() : -1L;
        aVar.f41996b = container.getId();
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
        aVar.f41998d = z10;
        aVar.f41997c = container instanceof Playlist ? ((Playlist) container).isFavoritePlaylist() : false;
        aVar.f41999e = i10;
        C11625J c11625jM15895a = aVar.m15895a();
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (item.getLibraryAttributes() instanceof ItemLibraryAttributes) {
            LibraryAttributes libraryAttributes = item.getLibraryAttributes();
            C19981l.m26523e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
            bundle.putString(MediaEntity.KEY_ARTIST_ID, ((ItemLibraryAttributes) libraryAttributes).getArtistId());
        }
        return m16078b0(item.toCollectionItemView(bundle, false), i10, c11625jM15895a);
    }

    /* JADX INFO: renamed from: N0 */
    public final void m27834N0(String str, String str2) {
        if (C15557f1.m19406j(m16067K())) {
            int i10 = C10811E.f39889a;
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            Bundle bundle = new Bundle();
            InterfaceC10814F.f39894s.getClass();
            bundle.putString(InterfaceC10814F.a.f39896b, str2);
            bundle.putString(InterfaceC10814F.a.f39897c, str);
            C10811E c10811e = new C10811E();
            c10811e.setArguments(bundle);
            c10811e.show(m16067K().m12337M(), "notes_dialog");
            return;
        }
        int i11 = CollectionNotesBottomSheetFragment.f39879b;
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        Bundle bundle2 = new Bundle();
        InterfaceC10814F.f39894s.getClass();
        bundle2.putString(InterfaceC10814F.a.f39897c, str);
        bundle2.putString(InterfaceC10814F.a.f39896b, str2);
        CollectionNotesBottomSheetFragment collectionNotesBottomSheetFragment = new CollectionNotesBottomSheetFragment();
        collectionNotesBottomSheetFragment.setArguments(bundle2);
        collectionNotesBottomSheetFragment.show(m16067K().m12337M(), "notes_dialog");
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: Q */
    public final boolean mo16070Q() {
        return true;
    }
}
