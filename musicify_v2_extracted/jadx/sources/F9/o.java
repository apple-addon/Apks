package F9;

import C3.C0993k;
import H.C1151a;
import android.content.Context;
import android.text.TextUtils;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.data.storeplatform.ContentTypeToMediaLibraryEntityType;
import com.apple.android.music.medialibrary.actions.AddToLibraryMLAction;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.K0;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import p202ja.L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f4129a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.e<Throwable> {
        @Override // Dh.e
        public final void accept(Throwable th2) throws Throwable {
            Throwable th3 = th2;
            th3.printStackTrace();
            th3.getMessage();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    public static void a(BaseContentItem baseContentItem, Context context) {
        if (s(baseContentItem)) {
            if (context == null || baseContentItem == null || !baseContentItem.isExplicit() || L0.d()) {
                AddToLibraryMLAction addToLibraryMLAction = new AddToLibraryMLAction(baseContentItem);
                addToLibraryMLAction.f2833e = true;
                addToLibraryMLAction.d();
                return;
            }
            BagConfig bagConfigB = C1151a.b();
            if (bagConfigB == null || !bagConfigB.getIsExplicitAgeVerificationRequired() || !"korea".equalsIgnoreCase(bagConfigB.getExplicitBadgeTreatment())) {
                C4153i c4153i = C4153i.f51285a;
                C4153i.b bVar = C4153i.b.ADD;
                c4153i.getClass();
                C4153i.D(context, bVar);
                return;
            }
            if (context instanceof BaseActivity) {
                HashMap<String, String> map = new HashMap<>();
                map.put("adamId", baseContentItem.getId());
                K0 k10 = new K0("korAgeVerificationUrl");
                k10.f51143c = com.apple.android.music.player.L0.o(context);
                k10.f51142b = "";
                k10.f51144d = map;
                ((BaseActivity) context).q0(k10);
            }
        }
    }

    public static void b(PlaylistCollectionItem playlistCollectionItem, B6.k kVar) {
        playlistCollectionItem.setPersistentId(kVar.f907a);
        playlistCollectionItem.setDescription(kVar.f908b);
        playlistCollectionItem.setInLibrary(kVar.f917k);
        playlistCollectionItem.setLikeState(kVar.f916j);
        playlistCollectionItem.setEditable(kVar.f914h);
        playlistCollectionItem.setOwner(kVar.f912f);
        playlistCollectionItem.setSmart(kVar.f910d);
        playlistCollectionItem.setIsSmartGenius(kVar.f909c);
        playlistCollectionItem.setParentPersistentId(kVar.f911e);
        playlistCollectionItem.setHasCloudArtwork(kVar.l);
        playlistCollectionItem.setShareable(kVar.f915i);
        playlistCollectionItem.setSubscribed(kVar.f913g);
    }

    public static M6.d c(F9.a aVar) {
        int i10 = aVar.f4104b;
        if (i10 <= 0) {
            return null;
        }
        long j10 = aVar.f4106d;
        if (j10 <= 0 || i10 <= 0 || i10 != 7) {
            return null;
        }
        return new M6.d(MediaLibrary.e.EntityTypeComposer, M6.d.b.ID_TYPE_PID, j10);
    }

    public static p522zh.m d(int i10, String str, boolean z10) {
        return !t() ? p522zh.m.e(new Throwable("MediaLibraryUtil : getBaseContentItemFromML: MediaLibrary is null")) : ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).C(k(str, i10, z10, null), null).h(new i());
    }

    public static Dh.e<Throwable> e() {
        if (f4129a == null) {
            f4129a = new a();
        }
        return f4129a;
    }

    public static p522zh.m f(int i10, long j10, boolean z10) {
        BagConfig bagConfigB;
        if (!t()) {
            return p522zh.m.g(0);
        }
        M6.d dVarK = k(String.valueOf(j10), i10, true, null);
        N6.f.a aVar = new N6.f.a();
        aVar.f13156n = true;
        aVar.f13178c = z10 ? N6.g.a.Downloaded : N6.g.a.None;
        if (!L0.d() && ((bagConfigB = C1151a.b()) == null || !bagConfigB.getIsExplicitAgeVerificationRequired())) {
            N6.d dVar = new N6.d();
            dVar.f13147a.setRestrictExplicitLyrics(true);
            aVar.f13180e = dVar;
        }
        C0993k c0993k = new C0993k();
        if (i10 == 3 || i10 == 5) {
            return ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).d(dVarK, new N6.f(aVar)).h(c0993k);
        }
        if (i10 != 4) {
            return p522zh.m.g(1);
        }
        aVar.f13181f = false;
        return ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).e(dVarK, new N6.f(aVar)).h(c0993k);
    }

    public static p522zh.m g(int i10, String str) {
        M6.d dVarK = k(str, i10, true, null);
        if (!t()) {
            return p522zh.m.e(new Throwable("MediaLibraryUtil : getTracksFromML: MediaLibrary is null"));
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (i10 != 26) {
            if (i10 != 27 && i10 != 30) {
                if (i10 != 33) {
                    if (i10 != 36) {
                        switch (i10) {
                            case 1:
                            case 2:
                                break;
                            case 3:
                            case 5:
                                break;
                            case 4:
                                N6.f.a aVar = new N6.f.a();
                                aVar.c(N6.g.c.MediaTypeSong);
                                aVar.f13181f = false;
                                return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).e(dVarK, new N6.f(aVar)).h(new h(0));
                            case 6:
                                break;
                            default:
                                return p522zh.m.g(new com.apple.android.mediaservices.utils.b(null));
                        }
                    }
                }
                N6.f.a aVar2 = new N6.f.a();
                aVar2.f13181f = false;
                aVar2.c(N6.g.c.MediaTypeSong);
                aVar2.b(N6.g.c.MediaTypeMusicVideo);
                aVar2.b(N6.g.c.MediaTypeTVShow);
                return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).k(dVarK, new N6.f(aVar2)).h(new g(0));
            }
            return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).C(dVarK, null).h(new e(0));
        }
        N6.f.a aVar3 = new N6.f.a();
        aVar3.f13181f = false;
        aVar3.c(N6.g.c.MediaTypeSong);
        aVar3.b(N6.g.c.MediaTypeMusicVideo);
        aVar3.b(N6.g.c.MediaTypeTVShow);
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).d(dVarK, new N6.f(aVar3)).h(new f());
    }

    public static M6.d h(int i10, long j10) {
        return i(i10, String.valueOf(j10));
    }

    public static M6.d i(int i10, String str) {
        if (i10 == 0) {
            i10 = 1;
        }
        try {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    if ((str == null || str.isEmpty() || !str.contains("pl.")) && (str == null || str.isEmpty() || !str.startsWith("p."))) {
                        return new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_PID, Long.valueOf(str).longValue());
                    }
                    return new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_STORE_CLOUD_ID, str);
                }
                if (i10 == 14) {
                    return null;
                }
                if (i10 != 27 && i10 != 30 && i10 != 36) {
                    if (i10 == 42) {
                        return null;
                    }
                    return new M6.d(w(i10), M6.d.b.ID_TYPE_PID, Long.parseLong(str));
                }
            }
            return new M6.d(MediaLibrary.e.EntityTypeTrack, M6.d.b.ID_TYPE_PID, Long.parseLong(str));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static M6.d j(CollectionItemView collectionItemView) {
        return collectionItemView.getPersistentId() != 0 ? k(String.valueOf(collectionItemView.getPersistentId()), collectionItemView.getContentType(), true, null) : k(collectionItemView.getId(), collectionItemView.getContentType(), false, null);
    }

    public static M6.d k(String str, int i10, boolean z10, BaseContentItem baseContentItem) {
        if (i10 == 0) {
            i10 = 1;
        }
        try {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    if (str == null) {
                        StringBuilder sb2 = new StringBuilder("Getting item info with id null ");
                        sb2.append(baseContentItem != null ? baseContentItem.getTitle() : "");
                        p080dc.c.b(sb2.toString());
                    }
                    if (z10) {
                        return new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_PID, Long.valueOf(str).longValue());
                    }
                    if (str != null && !str.isEmpty() && str.contains("pl.")) {
                        return new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_STORE_CLOUD_ID, str);
                    }
                    if (str != null && !str.isEmpty() && TextUtils.isDigitsOnly(str)) {
                        return new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_SAGA_ID, Long.parseLong(str));
                    }
                    try {
                        return new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_PID, baseContentItem != null ? baseContentItem.getPersistentId() : Long.parseLong(str));
                    } catch (NumberFormatException e10) {
                        e10.getMessage();
                        return null;
                    }
                }
                if (i10 != 27 && i10 != 30 && i10 != 36) {
                    MediaLibrary.e eVarMapContentTypeToEntityType = ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(i10);
                    if (eVarMapContentTypeToEntityType != MediaLibrary.e.EntityTypeUnknown) {
                        return !z10 ? new M6.d(eVarMapContentTypeToEntityType, M6.d.b.ID_TYPE_STORE_ID, Long.parseLong(str)) : new M6.d(eVarMapContentTypeToEntityType, M6.d.b.ID_TYPE_PID, Long.parseLong(str));
                    }
                    return null;
                }
            }
            return !z10 ? new M6.d(MediaLibrary.e.EntityTypeTrack, M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID, Long.parseLong(str)) : new M6.d(MediaLibrary.e.EntityTypeTrack, M6.d.b.ID_TYPE_PID, Long.parseLong(str));
        } catch (NumberFormatException unused) {
        }
    }

    public static Kh.o l(p522zh.k kVar, p522zh.k kVar2) {
        Xh.c cVar = com.apple.android.medialibrary.library.a.f37767F;
        p pVar = new p(kVar, kVar2);
        cVar.getClass();
        return new Kh.o(cVar, pVar);
    }

    public static p522zh.m m(int i10, String str) {
        if (!t()) {
            return p522zh.m.g(0L);
        }
        return ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).C(k(str, i10, false, null), null).h(new d(0));
    }

    public static p522zh.m<Long> n(BaseContentItem baseContentItem) {
        if (baseContentItem != null && baseContentItem.getPersistentId() != 0) {
            return p522zh.m.g(Long.valueOf(baseContentItem.getPersistentId()));
        }
        if (!t()) {
            return p522zh.m.g(0L);
        }
        return ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).C(j(baseContentItem), null).h(new F9.b(0));
    }

    public static p522zh.m<com.apple.android.medialibrary.results.l> o(Collection<String> collection) {
        LinkedList linkedList = new LinkedList();
        N6.i.a aVar = new N6.i.a();
        aVar.b(N6.i.b.USER_CREATED_PLAYLISTS);
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            linkedList.add(M6.d.b(MediaLibrary.e.EntityTypeContainer, it.next()));
        }
        return ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).D(linkedList, aVar.a());
    }

    public static p522zh.m p(int i10, Object obj, boolean z10) {
        if (obj instanceof String) {
            return m(i10, (String) obj).f(new l(i10, z10));
        }
        long jLongValue = ((Long) obj).longValue();
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            return p522zh.m.g(Boolean.FALSE);
        }
        return p522zh.m.m(f(i10, jLongValue, false).i(p502yh.a.a()), f(i10, jLongValue, true).i(p502yh.a.a()), new m(z10));
    }

    public static boolean q(int i10) {
        return i10 == 3 || i10 == 4 || i10 == 26 || i10 == 5;
    }

    public static boolean r(int i10) {
        if (i10 != 0) {
            return u(i10) || i10 == 3 || i10 == 4 || i10 == 6 || i10 == 33 || i10 == 26 || i10 == 7 || i10 == 8 || i10 == 5;
        }
        return false;
    }

    public static boolean s(BaseContentItem baseContentItem) {
        if (baseContentItem == null || !A.b.g()) {
            return false;
        }
        Qb.a.f15781a.getClass();
        return Qb.a.h() && r(baseContentItem.getContentType());
    }

    public static boolean t() {
        if (com.apple.android.medialibrary.library.a.d0() != null) {
            return ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady() || ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37779h == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS || ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37779h == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS || ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f0() || ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).E();
        }
        return false;
    }

    public static boolean u(int i10) {
        return i10 == 1 || i10 == 2 || i10 == 27 || i10 == 31 || i10 == 30 || i10 == 36;
    }

    public static void v(BaseContentItem baseContentItem, MediaLibrary.f fVar, int i10, boolean z10) {
        if (s(baseContentItem)) {
            D9.p pVar = new D9.p(baseContentItem, fVar, i10);
            pVar.f2830i = z10;
            pVar.d();
        }
    }

    public static final MediaLibrary.e w(int i10) {
        if (i10 != 26) {
            if (i10 != 27 && i10 != 30) {
                if (i10 == 33) {
                    return MediaLibrary.e.EntityTypeArtist;
                }
                if (i10 != 36) {
                    switch (i10) {
                        case 1:
                        case 2:
                            break;
                        case 3:
                        case 5:
                            break;
                        case 4:
                            return MediaLibrary.e.EntityTypeContainer;
                        case 6:
                            return MediaLibrary.e.EntityTypeAlbumArtist;
                        case 7:
                            return MediaLibrary.e.EntityTypeComposer;
                        case 8:
                            return MediaLibrary.e.EntityTypeGenre;
                        default:
                            return MediaLibrary.e.EntityTypeContainer;
                    }
                }
            }
            return MediaLibrary.e.EntityTypeTrack;
        }
        return MediaLibrary.e.EntityTypeAlbum;
    }

    public static p522zh.m<com.apple.android.mediaservices.utils.b<CollectionItemView>> x(BaseContentItem baseContentItem) {
        if (!t() || !s(baseContentItem)) {
            return p522zh.m.g(new com.apple.android.mediaservices.utils.b(null));
        }
        M6.d dVarJ = j(baseContentItem);
        return dVarJ == null ? p522zh.m.g(new com.apple.android.mediaservices.utils.b(null)) : ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).C(dVarJ, null).h(new c());
    }

    public static void y(Context context, BaseContentItem baseContentItem, String str) {
        if (s(baseContentItem)) {
            Objects.toString(context);
            D9.c cVar = new D9.c(new WeakReference(context), baseContentItem);
            cVar.f2831c = true;
            cVar.f45401g = str;
            cVar.f2834f = -1;
            cVar.d();
        }
    }

    public static void z(BaseContentItem baseContentItem, boolean z10) {
        MediaLibrary.e eVar = MediaLibrary.e.EntityTypeUnknown;
        if (r(baseContentItem.getContentType())) {
            new RemoveOfflineAvailableMLAction(baseContentItem, true, false, z10, eVar, -1, -1L).d();
        }
    }
}
