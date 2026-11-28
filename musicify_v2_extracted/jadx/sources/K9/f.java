package K9;

import C3.J;
import C9.C1012e;
import Fj.t;
import Gj.r;
import H.C1151a;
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
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.BagConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.l;
import p042bi.A;
import p042bi.n;
import p042bi.o;
import p042bi.v;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f10716a = new f();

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
    public static p298o8.a.C0786a a(int i10, MediaEntity mediaEntity, CollectionItemView collectionItemView, List list, List list2, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, ArrayList arrayList) {
        String str;
        String id2;
        Long lR;
        String string;
        String string2 = UUID.randomUUID().toString();
        l.f(string2, "toString(...)");
        String string3 = UUID.randomUUID().toString();
        l.f(string3, "toString(...)");
        String id3 = mediaEntity.getId();
        if (id3 == null && (id3 = mediaEntity.getId()) == null && (id3 = mediaEntity.getUniversalCloudLibraryId()) == null) {
            Long persistentId = mediaEntity.getPersistentId();
            id3 = persistentId != null ? persistentId.toString() : null;
            if (id3 == null) {
                Long l = (Long) v.e0(i10, list);
                Long l10 = (Long) v.e0(i10, list2);
                if ((l != null && l.longValue() == 0) || l.c(l, l10)) {
                    if (collectionItemView != null && (id2 = collectionItemView.getId()) != null && (lR = Gj.v.r(id2)) != null) {
                        if (lR.longValue() <= 0) {
                            lR = null;
                        }
                        if (lR != null && (string = lR.toString()) != null) {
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
        Long lI = r.i(mediaEntity.getPersistentId());
        if (lI == null) {
            lI = r.i((Long) v.e0(i10, list2));
        }
        Long l11 = lI;
        g gVar = new g(string2, string3, str, l11, mediaEntity);
        linkedHashMap.put(str, gVar);
        if (l11 == null) {
            arrayList.add(mediaEntity);
        } else {
            linkedHashMap2.put(str, l11);
        }
        return new p298o8.a.C0786a(string2, string3, gVar, o8.f.c.f67086a, null);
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
    public static h b(final MediaApiResponse mediaApiResponse, Ee.f fVar, final boolean z10) {
        MediaEntity[] data;
        MediaEntity mediaEntity;
        String cloudVersionHash;
        final LinkedHashMap linkedHashMap;
        final ArrayList arrayList;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        long[] jArrB;
        ?? M10;
        BagConfig bagConfigB = C1151a.b();
        Integer numValueOf = bagConfigB != null ? Integer.valueOf(bagConfigB.getPlaylistEditRevisionStackMaxSize()) : null;
        int iIntValue = (numValueOf == null || numValueOf.intValue() <= 0) ? BR.negativeOptionDrawable : numValueOf.intValue();
        if (iIntValue <= 0) {
            throw new IllegalArgumentException("maxUndoDepth must be positive");
        }
        p298o8.i iVar = new p298o8.i(new p298o8.e(new LinkedHashMap(), new LinkedHashMap(), new ArrayList(), new ArrayList(), iIntValue));
        if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null || (mediaEntity = (MediaEntity) n.W(0, data)) == null) {
            return new h(null, iVar, null, 61);
        }
        String id2 = mediaEntity.getId();
        String universalCloudLibraryId = (id2 == null || id2.length() == 0) ? mediaEntity.getUniversalCloudLibraryId() : mediaEntity.getId();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (universalCloudLibraryId != null) {
            linkedHashMap2.put(universalCloudLibraryId, mediaApiResponse);
        }
        boolean z11 = mediaEntity instanceof Playlist;
        if (!z11 && !(mediaEntity instanceof Album)) {
            if (fVar != null) {
                Ee.f.b(fVar, "Cannot get any item from this container " + mediaEntity, null, 14);
            }
            return new h(universalCloudLibraryId, iVar, linkedHashMap2, 28);
        }
        final LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        p064ci.c cVar = new p064ci.c();
        String universalCloudLibraryId2 = mediaEntity.getUniversalCloudLibraryId();
        cVar.put("playlist_id_key", universalCloudLibraryId2 == null ? "" : universalCloudLibraryId2);
        String title = mediaEntity.getTitle();
        if (title == null) {
            title = "";
        }
        cVar.put("playlist_name_key", title);
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        if (playlistLibraryAttributes == null || (cloudVersionHash = playlistLibraryAttributes.getCloudVersionHash()) == null) {
            cloudVersionHash = "";
        }
        cVar.put("playlist_version_hash_key", cloudVersionHash);
        o8.a.f fVar2 = new o8.a.f(cVar.b());
        boolean z12 = mediaEntity instanceof LibraryPlaylist;
        ?? arrayList3 = x.f36258a;
        if (z12) {
            com.apple.android.medialibrary.results.l svQueryResults = mediaApiResponse.getSvQueryResults();
            if (svQueryResults != null && !svQueryResults.h()) {
                long[] jArrB2 = svQueryResults.b();
                ?? L5 = jArrB2 != null ? n.l0(jArrB2) : arrayList3;
                long[] jArrI = svQueryResults.i();
                ?? L10 = arrayList3;
                if (jArrI != null) {
                    L10 = n.l0(jArrI);
                }
                ?? r17 = L10;
                arrayList3 = new ArrayList();
                int i10 = 0;
                for (Object obj : (Iterable) L5) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        o.z();
                        throw null;
                    }
                    ((Number) obj).longValue();
                    ArrayList arrayList4 = arrayList2;
                    CollectionItemView itemAtIndex = svQueryResults.getItemAtIndex(i10);
                    LinkedHashMap linkedHashMap5 = linkedHashMap4;
                    MediaEntity mediaEntityI = C1012e.i(itemAtIndex);
                    f10716a.getClass();
                    LinkedHashMap linkedHashMap6 = linkedHashMap3;
                    p298o8.a.C0786a c0786aA = a(i10, mediaEntityI, itemAtIndex, L5, r17, linkedHashMap6, linkedHashMap5, arrayList4);
                    linkedHashMap3 = linkedHashMap6;
                    if (c0786aA != null) {
                        arrayList3.add(c0786aA);
                    }
                    i10 = i11;
                    linkedHashMap4 = linkedHashMap5;
                    arrayList2 = arrayList4;
                }
            }
            linkedHashMap = linkedHashMap4;
            arrayList = arrayList2;
            M10 = arrayList3;
        } else {
            linkedHashMap = linkedHashMap4;
            arrayList = arrayList2;
            if (z11) {
                relationships = mediaEntity.getRelationships();
                if (relationships != null) {
                }
                return new h(universalCloudLibraryId, null, linkedHashMap2, 30);
            }
            M10 = arrayList3;
            if (mediaEntity instanceof Album) {
                relationships = mediaEntity.getRelationships();
                if (relationships != null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
                    return new h(universalCloudLibraryId, null, linkedHashMap2, 30);
                }
                if (entities.length == 0) {
                    return new h(universalCloudLibraryId, iVar, linkedHashMap2, 28);
                }
                com.apple.android.medialibrary.results.l svQueryResults2 = mediaApiResponse.getSvQueryResults();
                final ?? L11 = (svQueryResults2 == null || (jArrB = svQueryResults2.b()) == null) ? arrayList3 : n.l0(jArrB);
                com.apple.android.medialibrary.results.l svQueryResults3 = mediaApiResponse.getSvQueryResults();
                ?? L12 = arrayList3;
                if (svQueryResults3 != null) {
                    long[] jArrI2 = svQueryResults3.i();
                    L12 = arrayList3;
                    if (jArrI2 != null) {
                        L12 = n.l0(jArrI2);
                    }
                }
                final ?? r10 = L12;
                M10 = t.M(t.I(t.C(new Fj.h(n.L(entities)), new p308oi.l() { // from class: K9.d
                    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        boolean z13;
                        A a10 = (A) obj2;
                        l.g(a10, "<destruct>");
                        LibraryAttributes libraryAttributes2 = ((MediaEntity) a10.f36209b).getLibraryAttributes();
                        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes2 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes2 : null;
                        Integer endPointType = itemLibraryAttributes != null ? itemLibraryAttributes.getEndPointType() : null;
                        f.f10716a.getClass();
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
                }), new p308oi.l() { // from class: K9.e
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        A a10 = (A) obj2;
                        l.g(a10, "<destruct>");
                        MediaEntity mediaEntity2 = (MediaEntity) a10.f36209b;
                        com.apple.android.medialibrary.results.l svQueryResults4 = mediaApiResponse.getSvQueryResults();
                        int i12 = a10.f36208a;
                        CollectionItemView itemAtIndex2 = svQueryResults4 != null ? svQueryResults4.getItemAtIndex(i12) : null;
                        f fVar3 = f.f10716a;
                        List list = L11;
                        List list2 = r10;
                        LinkedHashMap linkedHashMap7 = linkedHashMap3;
                        LinkedHashMap linkedHashMap8 = linkedHashMap;
                        ArrayList arrayList5 = arrayList;
                        fVar3.getClass();
                        return f.a(i12, mediaEntity2, itemAtIndex2, list, list2, linkedHashMap7, linkedHashMap8, arrayList5);
                    }
                }));
            } else if (fVar != null) {
                Ee.f.b(fVar, "Cannot get any item from this container " + mediaEntity, null, 14);
                M10 = arrayList3;
            }
        }
        p064ci.b bVarI = Bd.c.i();
        bVarI.add(fVar2);
        bVarI.addAll((Collection) M10);
        iVar.e(new p298o8.h(J.b(System.nanoTime(), "Rev"), Bd.c.d(bVarI)));
        return new h(universalCloudLibraryId, iVar, linkedHashMap3, linkedHashMap, arrayList, linkedHashMap2);
    }
}
