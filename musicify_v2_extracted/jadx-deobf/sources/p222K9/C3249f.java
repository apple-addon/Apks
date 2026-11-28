package p222K9;

import bi.C10049A;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import ci.C10359b;
import ci.C10360c;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.BagConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p047C3.C0496J;
import p053C9.C0589e;
import p102Ee.C1074f;
import p128Fj.C1459h;
import p128Fj.C1471t;
import p149Gj.C1727r;
import p149Gj.C1731v;
import p150H.C1787a;
import p793o8.AbstractC21129a;
import p793o8.AbstractC21134f;
import p793o8.C21133e;
import p793o8.C21136h;
import p793o8.C21137i;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: K9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3249f {

    /* JADX INFO: renamed from: a */
    public static final C3249f f10838a = new C3249f();

    /* JADX WARN: Code duplicated, block: B:23:0x005f A[PHI: r0
      0x005f: PHI (r0v3 java.lang.String) = 
      (r0v2 java.lang.String)
      (r0v4 java.lang.String)
      (r0v5 java.lang.String)
      (r0v8 java.lang.String)
      (r0v11 java.lang.String)
      (r0v12 java.lang.String)
     binds: [B:3:0x001d, B:5:0x0023, B:7:0x0029, B:12:0x0037, B:22:0x005b, B:40:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX INFO: renamed from: a */
    public static AbstractC21129a.a m5100a(int i10, MediaEntity mediaEntity, CollectionItemView collectionItemView, List list, List list2, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, ArrayList arrayList) {
        String str;
        String id2;
        Long lM2968r;
        String string;
        String string2 = UUID.randomUUID().toString();
        C19981l.m26524f(string2, "toString(...)");
        String string3 = UUID.randomUUID().toString();
        C19981l.m26524f(string3, "toString(...)");
        String id3 = mediaEntity.getId();
        if (id3 == null && (id3 = mediaEntity.getId()) == null && (id3 = mediaEntity.getUniversalCloudLibraryId()) == null) {
            Long persistentId = mediaEntity.getPersistentId();
            id3 = persistentId != null ? persistentId.toString() : null;
            if (id3 == null) {
                Long l = (Long) C10083v.m14449e0(i10, list);
                Long l10 = (Long) C10083v.m14449e0(i10, list2);
                if ((l != null && l.longValue() == 0) || C19981l.m26521c(l, l10)) {
                    if (collectionItemView != null && (id2 = collectionItemView.getId()) != null && (lM2968r = C1731v.m2968r(id2)) != null) {
                        if (lM2968r.longValue() <= 0) {
                            lM2968r = null;
                        }
                        if (lM2968r != null && (string = lM2968r.toString()) != null) {
                            str = string;
                        }
                    }
                    if (l10 != null) {
                        id3 = l10.toString();
                        str = id3;
                    } else {
                        str = null;
                    }
                } else if (l10 != null) {
                    id3 = l10.toString();
                    str = id3;
                } else {
                    str = null;
                }
            } else {
                str = id3;
            }
        } else {
            str = id3;
        }
        if (str == null) {
            return null;
        }
        Long lM2959i = C1727r.m2959i(mediaEntity.getPersistentId());
        if (lM2959i == null) {
            lM2959i = C1727r.m2959i((Long) C10083v.m14449e0(i10, list2));
        }
        Long l11 = lM2959i;
        C3250g c3250g = new C3250g(string2, string3, str, l11, mediaEntity);
        linkedHashMap.put(str, c3250g);
        if (l11 == null) {
            arrayList.add(mediaEntity);
        } else {
            linkedHashMap2.put(str, l11);
        }
        return new AbstractC21129a.a(string2, string3, c3250g, AbstractC21134f.c.f68760a, null);
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0193  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v6, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX INFO: renamed from: b */
    public static C3251h m5101b(final MediaApiResponse mediaApiResponse, C1074f c1074f, final boolean z10) {
        MediaEntity[] data;
        MediaEntity mediaEntity;
        String cloudVersionHash;
        final LinkedHashMap linkedHashMap;
        final ArrayList arrayList;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        long[] jArrM15160b;
        ?? M2521M;
        BagConfig bagConfigM3016b = C1787a.m3016b();
        Integer numValueOf = bagConfigM3016b != null ? Integer.valueOf(bagConfigM3016b.getPlaylistEditRevisionStackMaxSize()) : null;
        int iIntValue = (numValueOf == null || numValueOf.intValue() <= 0) ? C13449BR.negativeOptionDrawable : numValueOf.intValue();
        if (iIntValue <= 0) {
            throw new IllegalArgumentException("maxUndoDepth must be positive");
        }
        C21137i c21137i = new C21137i(new C21133e(new LinkedHashMap(), new LinkedHashMap(), new ArrayList(), new ArrayList(), iIntValue));
        if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null || (mediaEntity = (MediaEntity) C10075n.m14363W(0, data)) == null) {
            return new C3251h(null, c21137i, null, 61);
        }
        String id2 = mediaEntity.getId();
        String universalCloudLibraryId = (id2 == null || id2.length() == 0) ? mediaEntity.getUniversalCloudLibraryId() : mediaEntity.getId();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (universalCloudLibraryId != null) {
            linkedHashMap2.put(universalCloudLibraryId, mediaApiResponse);
        }
        boolean z11 = mediaEntity instanceof Playlist;
        if (!z11 && !(mediaEntity instanceof Album)) {
            if (c1074f != null) {
                C1074f.m1792b(c1074f, "Cannot get any item from this container " + mediaEntity, null, 14);
            }
            return new C3251h(universalCloudLibraryId, c21137i, linkedHashMap2, 28);
        }
        final LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        C10360c c10360c = new C10360c();
        String universalCloudLibraryId2 = mediaEntity.getUniversalCloudLibraryId();
        c10360c.put("playlist_id_key", universalCloudLibraryId2 == null ? "" : universalCloudLibraryId2);
        String title = mediaEntity.getTitle();
        if (title == null) {
            title = "";
        }
        c10360c.put("playlist_name_key", title);
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        if (playlistLibraryAttributes == null || (cloudVersionHash = playlistLibraryAttributes.getCloudVersionHash()) == null) {
            cloudVersionHash = "";
        }
        c10360c.put("playlist_version_hash_key", cloudVersionHash);
        AbstractC21129a.f fVar = new AbstractC21129a.f(c10360c.m14842b());
        boolean z12 = mediaEntity instanceof LibraryPlaylist;
        ?? arrayList3 = C10085x.f36819a;
        if (z12) {
            AbstractC10525l svQueryResults = mediaApiResponse.getSvQueryResults();
            if (svQueryResults != null && !svQueryResults.m15162h()) {
                long[] jArrM15160b2 = svQueryResults.m15160b();
                ?? M14378l0 = jArrM15160b2 != null ? C10075n.m14378l0(jArrM15160b2) : arrayList3;
                long[] jArrM15163i = svQueryResults.m15163i();
                ?? M14378l1 = arrayList3;
                if (jArrM15163i != null) {
                    M14378l1 = C10075n.m14378l0(jArrM15163i);
                }
                ?? r17 = M14378l1;
                arrayList3 = new ArrayList();
                int i10 = 0;
                for (Object obj : (Iterable) M14378l0) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    ((Number) obj).longValue();
                    ArrayList arrayList4 = arrayList2;
                    CollectionItemView itemAtIndex = svQueryResults.getItemAtIndex(i10);
                    LinkedHashMap linkedHashMap5 = linkedHashMap4;
                    MediaEntity mediaEntityM1173i = C0589e.m1173i(itemAtIndex);
                    f10838a.getClass();
                    LinkedHashMap linkedHashMap6 = linkedHashMap3;
                    AbstractC21129a.a aVarM5100a = m5100a(i10, mediaEntityM1173i, itemAtIndex, M14378l0, r17, linkedHashMap6, linkedHashMap5, arrayList4);
                    linkedHashMap3 = linkedHashMap6;
                    if (aVarM5100a != null) {
                        arrayList3.add(aVarM5100a);
                    }
                    i10 = i11;
                    linkedHashMap4 = linkedHashMap5;
                    arrayList2 = arrayList4;
                }
            }
            linkedHashMap = linkedHashMap4;
            arrayList = arrayList2;
            M2521M = arrayList3;
        } else {
            linkedHashMap = linkedHashMap4;
            arrayList = arrayList2;
            if (z11) {
                relationships = mediaEntity.getRelationships();
                if (relationships != null) {
                }
                return new C3251h(universalCloudLibraryId, null, linkedHashMap2, 30);
            }
            M2521M = arrayList3;
            if (mediaEntity instanceof Album) {
                relationships = mediaEntity.getRelationships();
                if (relationships != null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
                    return new C3251h(universalCloudLibraryId, null, linkedHashMap2, 30);
                }
                if (entities.length == 0) {
                    return new C3251h(universalCloudLibraryId, c21137i, linkedHashMap2, 28);
                }
                AbstractC10525l svQueryResults2 = mediaApiResponse.getSvQueryResults();
                final ?? M14378l2 = (svQueryResults2 == null || (jArrM15160b = svQueryResults2.m15160b()) == null) ? arrayList3 : C10075n.m14378l0(jArrM15160b);
                AbstractC10525l svQueryResults3 = mediaApiResponse.getSvQueryResults();
                ?? M14378l3 = arrayList3;
                if (svQueryResults3 != null) {
                    long[] jArrM15163i2 = svQueryResults3.m15163i();
                    M14378l3 = arrayList3;
                    if (jArrM15163i2 != null) {
                        M14378l3 = C10075n.m14378l0(jArrM15163i2);
                    }
                }
                final ?? r10 = M14378l3;
                M2521M = C1471t.m2521M(C1471t.m2517I(C1471t.m2511C(new C1459h(C10075n.m14352L(entities)), new InterfaceC21233l() { // from class: K9.d
                    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        boolean z13;
                        C10049A c10049a = (C10049A) obj2;
                        C19981l.m26525g(c10049a, "<destruct>");
                        LibraryAttributes libraryAttributes2 = ((MediaEntity) c10049a.f36770b).getLibraryAttributes();
                        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes2 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes2 : null;
                        Integer endPointType = itemLibraryAttributes != null ? itemLibraryAttributes.getEndPointType() : null;
                        C3249f.f10838a.getClass();
                        if (z10) {
                            z13 = true;
                            if ((endPointType == null || endPointType.intValue() != 2) && (endPointType == null || endPointType.intValue() != 1)) {
                                z13 = false;
                            }
                        } else {
                            z13 = false;
                        }
                        return Boolean.valueOf(z13);
                    }
                }), new InterfaceC21233l() { // from class: K9.e
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        C10049A c10049a = (C10049A) obj2;
                        C19981l.m26525g(c10049a, "<destruct>");
                        MediaEntity mediaEntity2 = (MediaEntity) c10049a.f36770b;
                        AbstractC10525l svQueryResults4 = mediaApiResponse.getSvQueryResults();
                        int i12 = c10049a.f36769a;
                        CollectionItemView itemAtIndex2 = svQueryResults4 != null ? svQueryResults4.getItemAtIndex(i12) : null;
                        C3249f c3249f = C3249f.f10838a;
                        List list = M14378l2;
                        List list2 = r10;
                        LinkedHashMap linkedHashMap7 = linkedHashMap3;
                        LinkedHashMap linkedHashMap8 = linkedHashMap;
                        ArrayList arrayList5 = arrayList;
                        c3249f.getClass();
                        return C3249f.m5100a(i12, mediaEntity2, itemAtIndex2, list, list2, linkedHashMap7, linkedHashMap8, arrayList5);
                    }
                }));
            } else if (c1074f != null) {
                C1074f.m1792b(c1074f, "Cannot get any item from this container " + mediaEntity, null, 14);
                M2521M = arrayList3;
            }
        }
        C10359b c10359bM565i = C0354c.m565i();
        c10359bM565i.add(fVar);
        c10359bM565i.addAll((Collection) M2521M);
        c21137i.mo27840e(new C21136h(C0496J.m865b(System.nanoTime(), "Rev"), C0354c.m560d(c10359bM565i)));
        return new C3251h(universalCloudLibraryId, c21137i, linkedHashMap3, linkedHashMap, arrayList, linkedHashMap2);
    }
}
