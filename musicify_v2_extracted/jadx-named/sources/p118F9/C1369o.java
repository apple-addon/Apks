package p118F9;

import android.content.Context;
import android.text.TextUtils;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.data.storeplatform.ContentTypeToMediaLibraryEntityType;
import com.apple.android.music.medialibrary.actions.AddToLibraryMLAction;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.utils.C15564i;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import p000A.C0001b;
import p028B6.C0254k;
import p047C3.C0532k;
import p075D9.C0826c;
import p075D9.C0839p;
import p083Dh.InterfaceC0873e;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25925k;
import p150H.C1787a;
import p230Kh.C3334o;
import p259M6.C3651d;
import p280N6.C3916d;
import p280N6.C3918f;
import p280N6.C3921i;
import p280N6.InterfaceC3919g;
import p347Qb.C4777a;
import p494Xh.C7847c;
import p603dc.C18088c;
import p712ja.C19388L0;
import p979yh.C25431a;

/* JADX INFO: renamed from: F9.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1369o {

    /* JADX INFO: renamed from: a */
    public static a f4144a;

    /* JADX INFO: renamed from: F9.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC0873e<Throwable> {
        @Override // p083Dh.InterfaceC0873e
        public final void accept(Throwable th2) throws Throwable {
            Throwable th3 = th2;
            th3.printStackTrace();
            th3.getMessage();
        }
    }

    /* JADX INFO: renamed from: F9.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    /* JADX INFO: renamed from: a */
    public static void m2304a(BaseContentItem baseContentItem, Context context) {
        if (m2322s(baseContentItem)) {
            if (context == null || baseContentItem == null || !baseContentItem.isExplicit() || C19388L0.m25697d()) {
                AddToLibraryMLAction addToLibraryMLAction = new AddToLibraryMLAction(baseContentItem);
                addToLibraryMLAction.f2835e = true;
                addToLibraryMLAction.mo1470d();
                return;
            }
            BagConfig bagConfigM3016b = C1787a.m3016b();
            if (bagConfigM3016b == null || !bagConfigM3016b.getIsExplicitAgeVerificationRequired() || !"korea".equalsIgnoreCase(bagConfigM3016b.getExplicitBadgeTreatment())) {
                C15564i c15564i = C15564i.f52666a;
                C15564i.b bVar = C15564i.b.ADD;
                c15564i.getClass();
                C15564i.m19415D(context, bVar);
                return;
            }
            if (context instanceof BaseActivity) {
                HashMap<String, String> map = new HashMap<>();
                map.put("adamId", baseContentItem.getId());
                C15504K0 c15504k0 = new C15504K0("korAgeVerificationUrl");
                c15504k0.f52523c = C13606L0.m17240o(context);
                c15504k0.f52522b = "";
                c15504k0.f52524d = map;
                ((BaseActivity) context).mo15651q0(c15504k0);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m2305b(PlaylistCollectionItem playlistCollectionItem, C0254k c0254k) {
        playlistCollectionItem.setPersistentId(c0254k.f888a);
        playlistCollectionItem.setDescription(c0254k.f889b);
        playlistCollectionItem.setInLibrary(c0254k.f898k);
        playlistCollectionItem.setLikeState(c0254k.f897j);
        playlistCollectionItem.setEditable(c0254k.f895h);
        playlistCollectionItem.setOwner(c0254k.f893f);
        playlistCollectionItem.setSmart(c0254k.f891d);
        playlistCollectionItem.setIsSmartGenius(c0254k.f890c);
        playlistCollectionItem.setParentPersistentId(c0254k.f892e);
        playlistCollectionItem.setHasCloudArtwork(c0254k.f899l);
        playlistCollectionItem.setShareable(c0254k.f896i);
        playlistCollectionItem.setSubscribed(c0254k.f894g);
    }

    /* JADX INFO: renamed from: c */
    public static C3651d m2306c(C1355a c1355a) {
        int i10 = c1355a.f4119b;
        if (i10 <= 0) {
            return null;
        }
        long j10 = c1355a.f4121d;
        if (j10 <= 0 || i10 <= 0 || i10 != 7) {
            return null;
        }
        return new C3651d(MediaLibrary.EnumC10500e.EntityTypeComposer, C3651d.b.ID_TYPE_PID, j10);
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC25927m m2307d(int i10, String str, boolean z10) {
        return !m2323t() ? AbstractC25927m.m32286e(new Throwable("MediaLibraryUtil : getBaseContentItemFromML: MediaLibrary is null")) : ((C10503a) C10503a.m15114d0()).mo15063C(m2314k(str, i10, z10, null), null).m32293h(new C1363i());
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC0873e<Throwable> m2308e() {
        if (f4144a == null) {
            f4144a = new a();
        }
        return f4144a;
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC25927m m2309f(int i10, long j10, boolean z10) {
        BagConfig bagConfigM3016b;
        if (!m2323t()) {
            return AbstractC25927m.m32287g(0);
        }
        C3651d c3651dM2314k = m2314k(String.valueOf(j10), i10, true, null);
        C3918f.a aVar = new C3918f.a();
        aVar.f13321n = true;
        aVar.f13344c = z10 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
        if (!C19388L0.m25697d() && ((bagConfigM3016b = C1787a.m3016b()) == null || !bagConfigM3016b.getIsExplicitAgeVerificationRequired())) {
            C3916d c3916d = new C3916d();
            c3916d.f13312a.setRestrictExplicitLyrics(true);
            aVar.f13346e = c3916d;
        }
        C0532k c0532k = new C0532k();
        if (i10 == 3 || i10 == 5) {
            return ((C10503a) C10503a.m15114d0()).mo15081d(c3651dM2314k, new C3918f(aVar)).m32293h(c0532k);
        }
        if (i10 != 4) {
            return AbstractC25927m.m32287g(1);
        }
        aVar.f13347f = false;
        return ((C10503a) C10503a.m15114d0()).mo15082e(c3651dM2314k, new C3918f(aVar)).m32293h(c0532k);
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC25927m m2310g(int i10, String str) {
        C3651d c3651dM2314k = m2314k(str, i10, true, null);
        if (!m2323t()) {
            return AbstractC25927m.m32286e(new Throwable("MediaLibraryUtil : getTracksFromML: MediaLibrary is null"));
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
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
                                C3918f.a aVar = new C3918f.a();
                                aVar.m5996c(InterfaceC3919g.c.MediaTypeSong);
                                aVar.f13347f = false;
                                return ((C10503a) mediaLibraryM15114d0).mo15082e(c3651dM2314k, new C3918f(aVar)).m32293h(new C1362h(0));
                            case 6:
                                break;
                            default:
                                return AbstractC25927m.m32287g(new C10530b(null));
                        }
                    }
                }
                C3918f.a aVar2 = new C3918f.a();
                aVar2.f13347f = false;
                aVar2.m5996c(InterfaceC3919g.c.MediaTypeSong);
                aVar2.m5995b(InterfaceC3919g.c.MediaTypeMusicVideo);
                aVar2.m5995b(InterfaceC3919g.c.MediaTypeTVShow);
                return ((C10503a) mediaLibraryM15114d0).mo15088k(c3651dM2314k, new C3918f(aVar2)).m32293h(new C1361g(0));
            }
            return ((C10503a) mediaLibraryM15114d0).mo15063C(c3651dM2314k, null).m32293h(new C1359e(0));
        }
        C3918f.a aVar3 = new C3918f.a();
        aVar3.f13347f = false;
        aVar3.m5996c(InterfaceC3919g.c.MediaTypeSong);
        aVar3.m5995b(InterfaceC3919g.c.MediaTypeMusicVideo);
        aVar3.m5995b(InterfaceC3919g.c.MediaTypeTVShow);
        return ((C10503a) mediaLibraryM15114d0).mo15081d(c3651dM2314k, new C3918f(aVar3)).m32293h(new C1360f());
    }

    /* JADX INFO: renamed from: h */
    public static C3651d m2311h(int i10, long j10) {
        return m2312i(i10, String.valueOf(j10));
    }

    /* JADX INFO: renamed from: i */
    public static C3651d m2312i(int i10, String str) {
        if (i10 == 0) {
            i10 = 1;
        }
        try {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    if ((str == null || str.isEmpty() || !str.contains("pl.")) && (str == null || str.isEmpty() || !str.startsWith("p."))) {
                        return new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, Long.valueOf(str).longValue());
                    }
                    return new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_STORE_CLOUD_ID, str);
                }
                if (i10 == 14) {
                    return null;
                }
                if (i10 != 27 && i10 != 30 && i10 != 36) {
                    if (i10 == 42) {
                        return null;
                    }
                    return new C3651d(m2326w(i10), C3651d.b.ID_TYPE_PID, Long.parseLong(str));
                }
            }
            return new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, C3651d.b.ID_TYPE_PID, Long.parseLong(str));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static C3651d m2313j(CollectionItemView collectionItemView) {
        return collectionItemView.getPersistentId() != 0 ? m2314k(String.valueOf(collectionItemView.getPersistentId()), collectionItemView.getContentType(), true, null) : m2314k(collectionItemView.getId(), collectionItemView.getContentType(), false, null);
    }

    /* JADX INFO: renamed from: k */
    public static C3651d m2314k(String str, int i10, boolean z10, BaseContentItem baseContentItem) {
        if (i10 == 0) {
            i10 = 1;
        }
        try {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    if (str == null) {
                        StringBuilder sb2 = new StringBuilder("Getting item info with id null ");
                        sb2.append(baseContentItem != null ? baseContentItem.getTitle() : "");
                        C18088c.m24075b(sb2.toString());
                    }
                    if (z10) {
                        return new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, Long.valueOf(str).longValue());
                    }
                    if (str != null && !str.isEmpty() && str.contains("pl.")) {
                        return new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_STORE_CLOUD_ID, str);
                    }
                    if (str != null && !str.isEmpty() && TextUtils.isDigitsOnly(str)) {
                        return new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_SAGA_ID, Long.parseLong(str));
                    }
                    try {
                        return new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, baseContentItem != null ? baseContentItem.getPersistentId() : Long.parseLong(str));
                    } catch (NumberFormatException e10) {
                        e10.getMessage();
                        return null;
                    }
                }
                if (i10 != 27 && i10 != 30 && i10 != 36) {
                    MediaLibrary.EnumC10500e enumC10500eMapContentTypeToEntityType = ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(i10);
                    if (enumC10500eMapContentTypeToEntityType != MediaLibrary.EnumC10500e.EntityTypeUnknown) {
                        return !z10 ? new C3651d(enumC10500eMapContentTypeToEntityType, C3651d.b.ID_TYPE_STORE_ID, Long.parseLong(str)) : new C3651d(enumC10500eMapContentTypeToEntityType, C3651d.b.ID_TYPE_PID, Long.parseLong(str));
                    }
                    return null;
                }
            }
            return !z10 ? new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, C3651d.b.ID_TYPE_SUBSCRIPTION_STORE_ID, Long.parseLong(str)) : new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, C3651d.b.ID_TYPE_PID, Long.parseLong(str));
        } catch (NumberFormatException unused) {
        }
    }

    /* JADX INFO: renamed from: l */
    public static C3334o m2315l(InterfaceC25925k interfaceC25925k, InterfaceC25925k interfaceC25925k2) {
        C7847c c7847c = C10503a.f38360F;
        C1370p c1370p = new C1370p(interfaceC25925k, interfaceC25925k2);
        c7847c.getClass();
        return new C3334o(c7847c, c1370p);
    }

    /* JADX INFO: renamed from: m */
    public static AbstractC25927m m2316m(int i10, String str) {
        if (!m2323t()) {
            return AbstractC25927m.m32287g(0L);
        }
        return ((C10503a) C10503a.m15114d0()).mo15063C(m2314k(str, i10, false, null), null).m32293h(new C1358d(0));
    }

    /* JADX INFO: renamed from: n */
    public static AbstractC25927m<Long> m2317n(BaseContentItem baseContentItem) {
        if (baseContentItem != null && baseContentItem.getPersistentId() != 0) {
            return AbstractC25927m.m32287g(Long.valueOf(baseContentItem.getPersistentId()));
        }
        if (!m2323t()) {
            return AbstractC25927m.m32287g(0L);
        }
        return ((C10503a) C10503a.m15114d0()).mo15063C(m2313j(baseContentItem), null).m32293h(new C1356b(0));
    }

    /* JADX INFO: renamed from: o */
    public static AbstractC25927m<AbstractC10525l> m2318o(Collection<String> collection) {
        LinkedList linkedList = new LinkedList();
        C3921i.a aVar = new C3921i.a();
        aVar.m6013b(C3921i.b.USER_CREATED_PLAYLISTS);
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            linkedList.add(C3651d.m5647b(MediaLibrary.EnumC10500e.EntityTypeContainer, it.next()));
        }
        return ((C10503a) C10503a.m15114d0()).mo15064D(linkedList, aVar.mo5990a());
    }

    /* JADX INFO: renamed from: p */
    public static AbstractC25927m m2319p(int i10, Object obj, boolean z10) {
        if (obj instanceof String) {
            return m2316m(i10, (String) obj).m32292f(new C1366l(i10, z10));
        }
        long jLongValue = ((Long) obj).longValue();
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            return AbstractC25927m.m32287g(Boolean.FALSE);
        }
        return AbstractC25927m.m32288m(m2309f(i10, jLongValue, false).m32294i(C25431a.m31570a()), m2309f(i10, jLongValue, true).m32294i(C25431a.m31570a()), new C1367m(z10));
    }

    /* JADX INFO: renamed from: q */
    public static boolean m2320q(int i10) {
        return i10 == 3 || i10 == 4 || i10 == 26 || i10 == 5;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m2321r(int i10) {
        if (i10 != 0) {
            return m2324u(i10) || i10 == 3 || i10 == 4 || i10 == 6 || i10 == 33 || i10 == 26 || i10 == 7 || i10 == 8 || i10 == 5;
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m2322s(BaseContentItem baseContentItem) {
        if (baseContentItem == null || !C0001b.m7g()) {
            return false;
        }
        C4777a.f15977a.getClass();
        return C4777a.m7054h() && m2321r(baseContentItem.getContentType());
    }

    /* JADX INFO: renamed from: t */
    public static boolean m2323t() {
        if (C10503a.m15114d0() != null) {
            return ((C10503a) C10503a.m15114d0()).isReady() || ((C10503a) C10503a.m15114d0()).f38372h == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS || ((C10503a) C10503a.m15114d0()).f38372h == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS || ((C10503a) C10503a.m15114d0()).m15124f0() || ((C10503a) C10503a.m15114d0()).mo2670E();
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m2324u(int i10) {
        return i10 == 1 || i10 == 2 || i10 == 27 || i10 == 31 || i10 == 30 || i10 == 36;
    }

    /* JADX INFO: renamed from: v */
    public static void m2325v(BaseContentItem baseContentItem, MediaLibrary.EnumC10501f enumC10501f, int i10, boolean z10) {
        if (m2322s(baseContentItem)) {
            C0839p c0839p = new C0839p(baseContentItem, enumC10501f, i10);
            c0839p.f2832i = z10;
            c0839p.mo1470d();
        }
    }

    /* JADX INFO: renamed from: w */
    public static final MediaLibrary.EnumC10500e m2326w(int i10) {
        if (i10 != 26) {
            if (i10 != 27 && i10 != 30) {
                if (i10 == 33) {
                    return MediaLibrary.EnumC10500e.EntityTypeArtist;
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
                            return MediaLibrary.EnumC10500e.EntityTypeContainer;
                        case 6:
                            return MediaLibrary.EnumC10500e.EntityTypeAlbumArtist;
                        case 7:
                            return MediaLibrary.EnumC10500e.EntityTypeComposer;
                        case 8:
                            return MediaLibrary.EnumC10500e.EntityTypeGenre;
                        default:
                            return MediaLibrary.EnumC10500e.EntityTypeContainer;
                    }
                }
            }
            return MediaLibrary.EnumC10500e.EntityTypeTrack;
        }
        return MediaLibrary.EnumC10500e.EntityTypeAlbum;
    }

    /* JADX INFO: renamed from: x */
    public static AbstractC25927m<C10530b<CollectionItemView>> m2327x(BaseContentItem baseContentItem) {
        if (!m2323t() || !m2322s(baseContentItem)) {
            return AbstractC25927m.m32287g(new C10530b(null));
        }
        C3651d c3651dM2313j = m2313j(baseContentItem);
        return c3651dM2313j == null ? AbstractC25927m.m32287g(new C10530b(null)) : ((C10503a) C10503a.m15114d0()).mo15063C(c3651dM2313j, null).m32293h(new C1357c());
    }

    /* JADX INFO: renamed from: y */
    public static void m2328y(Context context, BaseContentItem baseContentItem, String str) {
        if (m2322s(baseContentItem)) {
            Objects.toString(context);
            C0826c c0826c = new C0826c(new WeakReference(context), baseContentItem);
            c0826c.f2833c = true;
            c0826c.f46642g = str;
            c0826c.f2836f = -1;
            c0826c.mo1470d();
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m2329z(BaseContentItem baseContentItem, boolean z10) {
        MediaLibrary.EnumC10500e enumC10500e = MediaLibrary.EnumC10500e.EntityTypeUnknown;
        if (m2321r(baseContentItem.getContentType())) {
            new RemoveOfflineAvailableMLAction(baseContentItem, true, false, z10, enumC10500e, -1, -1L).mo1470d();
        }
    }
}
