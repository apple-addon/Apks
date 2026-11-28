package C9;

import C3.J;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.fragment.C3301m0;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MediaEntityFactory;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.mediaapi.repository.MediaApiPage;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import fk.C4956a0;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.C5263g;
import p042bi.H;
import p042bi.L;
import p474x9.a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1988a;

        static {
            int[] iArr = new int[MediaLibrary.e.values().length];
            try {
                iArr[MediaLibrary.e.EntityTypeAlbum.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaLibrary.e.EntityTypeContainer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaLibrary.e.EntityTypeGenre.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MediaLibrary.e.EntityTypeComposer.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MediaLibrary.e.EntityTypeAlbumArtist.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MediaLibrary.e.EntityTypeArtist.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MediaLibrary.e.EntityTypeTrack.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f1988a = iArr;
        }
    }

    public static final void a(MediaEntity mediaEntity) {
        Attributes attributes;
        Relationship relationship;
        MediaEntity[] entities;
        Attributes attributes2;
        Integer audioTraits;
        int i10 = 0;
        Integer.toHexString(0);
        Map<String, Relationship> relationships = mediaEntity.getRelationships();
        if (relationships != null && (relationship = relationships.get("tracks")) != null && (entities = relationship.getEntities()) != null) {
            int length = entities.length;
            int i11 = 0;
            while (i10 < length) {
                MediaEntity mediaEntity2 = entities[i10];
                if (mediaEntity2.isAvailable() && (attributes2 = mediaEntity2.getAttributes()) != null && (audioTraits = attributes2.getAudioTraits()) != null) {
                    int iIntValue = audioTraits.intValue();
                    Integer.toHexString(iIntValue);
                    Integer.toHexString(i11);
                    i11 |= iIntValue;
                }
                i10++;
            }
            i10 = i11;
        }
        Integer.toHexString(i10);
        if (i10 == Integer.MAX_VALUE || (attributes = mediaEntity.getAttributes()) == null) {
            return;
        }
        attributes.setAudioTraits(Integer.valueOf(i10));
    }

    public static final MediaApiResponse b(List<p319p9.a> list) {
        String str;
        System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        MediaApiResponse mediaApiResponse = null;
        long j10 = 0;
        if (list != null) {
            long jMax = 0;
            for (p319p9.a aVar : list) {
                if (aVar == null || (str = aVar.f68163e) == null) {
                    if (aVar != null && aVar.f68159a == null) {
                        kotlin.jvm.internal.l.m("id");
                        throw null;
                    }
                    if (aVar != null) {
                        aVar.a();
                    }
                } else {
                    MediaEntity mediaEntity = (MediaEntity) k(str, kotlin.jvm.internal.G.f62970a.b(MediaEntity.class));
                    aVar.f68163e = null;
                    Long l = aVar.f68162d;
                    jMax = Math.max(jMax, l != null ? l.longValue() : 0L);
                    if (mediaEntity != null) {
                        arrayList.add(mediaEntity);
                    }
                    if (aVar.f68159a == null) {
                        kotlin.jvm.internal.l.m("id");
                        throw null;
                    }
                    aVar.a();
                    e();
                }
            }
            j10 = jMax;
        }
        if (!arrayList.isEmpty()) {
            mediaApiResponse = new MediaApiResponse();
            mediaApiResponse.setData((MediaEntity[]) arrayList.toArray(new MediaEntity[0]));
            mediaApiResponse.setExpiration(Long.valueOf(j10));
            mediaApiResponse.setFromCache(Boolean.TRUE);
        }
        System.currentTimeMillis();
        return mediaApiResponse;
    }

    public static final MediaApiResponse c(com.apple.android.medialibrary.results.d dVar, MediaApiPage mediaApiPage) {
        MediaEntity mediaEntityI = C1012e.i(dVar.f37818f);
        long j10 = dVar.f37820h * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        if (mediaEntityI instanceof LibraryPlaylist) {
            Attributes attributes = mediaEntityI.getAttributes();
            int i10 = dVar.f37821j;
            if (attributes != null) {
                attributes.setPlaylistItemsDownloadedCount(Integer.valueOf(i10));
            }
            LibraryAttributes libraryAttributes = mediaEntityI.getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
            if (playlistLibraryAttributes != null && playlistLibraryAttributes.getIsSmart()) {
                int itemCount = playlistLibraryAttributes.getItemCount();
                mediaEntityI.getId();
                playlistLibraryAttributes.getIsDownloaded();
                if (itemCount > 0) {
                    playlistLibraryAttributes.setDownloaded(i10 == itemCount);
                }
            }
        }
        if (mediaEntityI instanceof LibraryAlbum) {
            LibraryAttributes libraryAttributes2 = mediaEntityI.getLibraryAttributes();
            AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
            if (albumLibraryAttributes != null) {
                albumLibraryAttributes.setLibraryDurationInMillis(j10);
            }
        } else {
            Attributes attributes2 = mediaEntityI.getAttributes();
            if (attributes2 != null) {
                attributes2.setDurationInMillis(Long.valueOf(j10));
            }
        }
        MediaEntity[] mediaEntityArrQ = q(dVar, mediaApiPage);
        if (mediaEntityArrQ.length != 0) {
            LinkedHashMap linkedHashMapH = h(mediaEntityArrQ, null);
            String type = mediaEntityArrQ[0].getType();
            if (type == null || type.equals(Type.SONGS.getType()) || type.equals(Type.MUSIC_VIDEOS.getType())) {
                type = "tracks";
            }
            mediaEntityI.setRelationships(p042bi.G.o(new Pair(type, new Relationship((String) null, (String) null, (String) null, (String) null, (String) null, mediaEntityArrQ, linkedHashMapH, mediaApiPage, (Meta) null, (Attributes) null, 799, (C5263g) null))));
            a(mediaEntityI);
        }
        MediaApiResponse mediaApiResponse = new MediaApiResponse();
        mediaApiResponse.setData(new MediaEntity[]{mediaEntityI});
        mediaApiResponse.getData();
        return mediaApiResponse;
    }

    public static final long d(MediaEntity mediaEntity) {
        Relationship relationship;
        MediaEntity[] entities;
        Long durationInMillis;
        Map<String, Relationship> relationships = mediaEntity.getRelationships();
        if (relationships == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
            return 0L;
        }
        int length = entities.length;
        int i10 = 0;
        long jLongValue = 0;
        int i11 = 0;
        while (i10 < length) {
            MediaEntity mediaEntity2 = entities[i10];
            int i12 = i11 + 1;
            Attributes attributes = mediaEntity2.getAttributes();
            jLongValue += (attributes == null || (durationInMillis = attributes.getDurationInMillis()) == null) ? 0L : durationInMillis.longValue();
            Attributes attributes2 = mediaEntity2.getAttributes();
            if (attributes2 != null) {
                attributes2.setPositionInCatalogPlaylist(Integer.valueOf(i11));
            }
            i10++;
            i11 = i12;
        }
        return jLongValue;
    }

    public static final long e() {
        return System.currentTimeMillis() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
    }

    public static final String f() {
        long jConvert = TimeUnit.HOURS.convert(Calendar.getInstance().getTimeZone().getRawOffset(), TimeUnit.MILLISECONDS);
        return jConvert >= 0 ? J.b(jConvert, "+") : String.valueOf(jConvert);
    }

    public static final boolean g(MediaEntity mediaEntity) {
        Relationship relationship;
        MediaEntity[] entities;
        Map<AssetTokenFlavor, String> extendedAssetUrls;
        Map<AssetTokenFlavor, String> extendedAssetUrls2;
        Map<String, Relationship> relationships = mediaEntity.getRelationships();
        if (relationships != null && (relationship = relationships.get("tracks")) != null && (entities = relationship.getEntities()) != null) {
            for (MediaEntity mediaEntity2 : entities) {
                Attributes attributes = mediaEntity2.getAttributes();
                if (attributes != null && (extendedAssetUrls2 = attributes.getExtendedAssetUrls()) != null) {
                    for (Map.Entry<AssetTokenFlavor, String> entry : extendedAssetUrls2.entrySet()) {
                        AssetTokenFlavor key = entry.getKey();
                        entry.getValue();
                        Objects.toString(key);
                    }
                }
                Attributes attributes2 = mediaEntity2.getAttributes();
                if (attributes2 != null && (extendedAssetUrls = attributes2.getExtendedAssetUrls()) != null && (!extendedAssetUrls.isEmpty())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v1 */
    public static final LinkedHashMap h(MediaEntity[] mediaEntityArr, C3301m0 c3301m0) {
        ?? M10;
        String id2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (mediaEntityArr != null && mediaEntityArr.length != 0) {
            if (c3301m0 != null) {
                M10 = new ArrayList();
                for (MediaEntity mediaEntity : mediaEntityArr) {
                    if (((Boolean) c3301m0.invoke(mediaEntity)).booleanValue()) {
                        M10.add(mediaEntity);
                    }
                }
            } else {
                M10 = p042bi.n.m0(mediaEntityArr);
            }
            int size = ((Collection) M10).size();
            for (int i10 = 0; i10 < size; i10++) {
                MediaEntity mediaEntity2 = (MediaEntity) M10.get(i10);
                if (mediaEntity2 instanceof LibraryAlbum) {
                    id2 = ((LibraryAlbum) mediaEntity2).getId();
                    if (id2 == null) {
                        id2 = mediaEntity2.getId();
                    }
                } else {
                    id2 = mediaEntity2.getId();
                }
                if (id2 != null && id2.length() != 0) {
                    Set set = (Set) linkedHashMap.get(id2);
                    if (set != null) {
                        set.add(Integer.valueOf(i10));
                    } else {
                        linkedHashMap.put(id2, L.t(Integer.valueOf(i10)));
                    }
                }
                Meta meta = mediaEntity2.getMeta();
                String[] formerIds = meta != null ? meta.getFormerIds() : null;
                if (formerIds != null) {
                    for (String str : formerIds) {
                        Set set2 = (Set) linkedHashMap.get(str);
                        if (set2 != null) {
                            set2.add(Integer.valueOf(i10));
                        } else {
                            Iterator it = p042bi.n.P(formerIds).iterator();
                            while (it.hasNext()) {
                                linkedHashMap.put((String) it.next(), L.t(Integer.valueOf(i10)));
                            }
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static final boolean i(String str) {
        return str == null || str.length() == 0 || str == null || Gj.A.Q(str) || kotlin.jvm.internal.l.c(str, "0");
    }

    public static final boolean j(MediaEntity entity) {
        kotlin.jvm.internal.l.g(entity, "entity");
        return (entity instanceof LibraryAlbum) || (entity instanceof LibraryPlaylist);
    }

    public static final <T> T k(String jsonString, p445vi.d<T> classOfT) {
        kotlin.jvm.internal.l.g(jsonString, "jsonString");
        kotlin.jvm.internal.l.g(classOfT, "classOfT");
        try {
            if (jsonString.length() == 0) {
                return null;
            }
            Charset UTF_8 = StandardCharsets.UTF_8;
            kotlin.jvm.internal.l.f(UTF_8, "UTF_8");
            byte[] bytes = jsonString.getBytes(UTF_8);
            kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            kotlin.jvm.internal.l.g(classOfT, "<this>");
            p044bk.c cVarG = Eg.b.g(classOfT);
            if (cVarG == null) {
                C4956a0.c(classOfT);
                throw null;
            }
            T t9 = (T) Fd.d.e(a2.f83369a, cVarG, byteArrayInputStream);
            byteArrayInputStream.close();
            return t9;
        } catch (IOException e10) {
            e10.toString();
            return null;
        } catch (Exception e11) {
            e11.toString();
            return null;
        }
    }

    public static final Map<String, String> l() {
        return H.s(new Pair("omit[resource]", "autos"), new Pair("relate[playlists]", "curator"));
    }

    public static final void m(SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse) {
        List<MediaEntity> data;
        Map<String, Integer> map = p042bi.y.f36259a;
        List<MediaEntity> data2 = searchSectionResultResponse != null ? searchSectionResultResponse.getData() : null;
        if (data2 != null && !data2.isEmpty()) {
            MediaEntity[] mediaEntityArr = (searchSectionResultResponse == null || (data = searchSectionResultResponse.getData()) == null) ? null : (MediaEntity[]) data.toArray(new MediaEntity[0]);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (mediaEntityArr != null && mediaEntityArr.length != 0) {
                int length = mediaEntityArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    MediaEntity mediaEntity = mediaEntityArr[i10];
                    String id2 = mediaEntity.getId();
                    if (id2 != null && id2.length() != 0) {
                        linkedHashMap.put(id2, Integer.valueOf(i10));
                    }
                    Meta meta = mediaEntity.getMeta();
                    String[] formerIds = meta != null ? meta.getFormerIds() : null;
                    if (formerIds != null) {
                        for (String str : formerIds) {
                            Iterator it = p042bi.n.P(formerIds).iterator();
                            while (it.hasNext()) {
                                linkedHashMap.put((String) it.next(), Integer.valueOf(i10));
                            }
                        }
                    }
                }
            }
            map = linkedHashMap;
        }
        if (searchSectionResultResponse != null) {
            searchSectionResultResponse.setIdsToIndex(map);
        }
    }

    public static final void n(MediaApiResponse mediaApiResponse) {
        kotlin.jvm.internal.l.g(mediaApiResponse, "mediaApiResponse");
        mediaApiResponse.setIdsToIndex(h(mediaApiResponse.getData(), null));
    }

    public static final MediaApiResponse o(com.apple.android.medialibrary.results.l queryResults, boolean z10, MediaApiPage mediaApiPage) {
        kotlin.jvm.internal.l.g(queryResults, "queryResults");
        try {
            if (queryResults instanceof com.apple.android.medialibrary.results.d) {
                MediaApiResponse mediaApiResponseC = c((com.apple.android.medialibrary.results.d) queryResults, mediaApiPage);
                if (z10) {
                    mediaApiResponseC.setSvQueryResults(queryResults);
                }
                return mediaApiResponseC;
            }
            MediaApiResponse mediaApiResponse = new MediaApiResponse();
            mediaApiResponse.setData(q(queryResults, mediaApiPage));
            if (z10) {
                mediaApiResponse.setSvQueryResults(queryResults);
            }
            return mediaApiResponse;
        } catch (Exception e10) {
            e10.toString();
            return null;
        }
    }

    public static /* synthetic */ MediaApiResponse p(com.apple.android.medialibrary.results.l lVar, boolean z10, MediaApiPage mediaApiPage, int i10) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            mediaApiPage = null;
        }
        return o(lVar, z10, mediaApiPage);
    }

    public static final MediaEntity[] q(com.apple.android.medialibrary.results.l queryResults, MediaApiPage mediaApiPage) {
        kotlin.jvm.internal.l.g(queryResults, "queryResults");
        int itemCount = queryResults.getItemCount();
        int offset = mediaApiPage != null ? mediaApiPage.getOffset() : 0;
        int limit = mediaApiPage != null ? mediaApiPage.getLimit() : 100;
        if (offset >= itemCount) {
            return new MediaEntity[0];
        }
        int i10 = itemCount - offset;
        if (i10 < limit) {
            limit = i10;
        }
        MediaEntity[] mediaEntityArr = new MediaEntity[limit];
        for (int i11 = 0; i11 < limit; i11++) {
            mediaEntityArr[i11] = C1012e.i(queryResults.getItemAtIndex(i11 + offset));
        }
        return mediaEntityArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v7, types: [T, java.lang.Object] */
    public static final MediaApiResponse r(List<p319p9.b> list) {
        MediaEntity mediaEntity;
        Title title;
        String str;
        ArrayList arrayList = new ArrayList();
        long j10 = 0;
        if (list != null) {
            long jMax = 0;
            for (p319p9.b bVar : list) {
                if (bVar != null) {
                    kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
                    try {
                        String str2 = bVar.f68174i;
                        if (str2 != null) {
                            ?? K10 = k(str2, kotlin.jvm.internal.G.f62970a.b(MediaEntity.class));
                            MediaEntity mediaEntity2 = (MediaEntity) K10;
                            Recommendation recommendation = mediaEntity2 instanceof Recommendation ? (Recommendation) mediaEntity2 : null;
                            if (recommendation != null) {
                                recommendation.setExpiration(((Recommendation) mediaEntity2).getExpiration());
                            }
                            f10.f62969a = K10;
                        }
                        T t9 = f10.f62969a;
                        if (t9 != 0 && (str = bVar.f68173h) != null) {
                            Recommendation recommendation2 = t9 instanceof Recommendation ? (Recommendation) t9 : null;
                            if (recommendation2 != null) {
                                recommendation2.setParentMeta((Meta) k(str, kotlin.jvm.internal.G.f62970a.b(Meta.class)));
                            }
                        }
                    } catch (IOException e10) {
                        e10.toString();
                    }
                    mediaEntity = (MediaEntity) f10.f62969a;
                } else {
                    mediaEntity = null;
                }
                if (bVar != null) {
                    bVar.f68174i = null;
                }
                if (mediaEntity != null) {
                    Long l = bVar.f68172g;
                    jMax = Math.max(jMax, l != null ? l.longValue() : 0L);
                    arrayList.add(mediaEntity);
                    if (bVar.f68166a == null) {
                        kotlin.jvm.internal.l.m("id");
                        throw null;
                    }
                    Attributes attributes = mediaEntity.getAttributes();
                    if (attributes != null && (title = attributes.getTitle()) != null) {
                        title.getStringForDisplay();
                    }
                    e();
                    e();
                } else {
                    if (bVar != null && bVar.f68166a == null) {
                        kotlin.jvm.internal.l.m("id");
                        throw null;
                    }
                    if (bVar != null && bVar.f68167b == null) {
                        kotlin.jvm.internal.l.m("type");
                        throw null;
                    }
                }
            }
            j10 = jMax;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        MediaApiResponse mediaApiResponse = new MediaApiResponse();
        mediaApiResponse.setData((MediaEntity[]) arrayList.toArray(new MediaEntity[0]));
        mediaApiResponse.setExpiration(Long.valueOf(j10));
        mediaApiResponse.setFromCache(Boolean.TRUE);
        Object obj = arrayList.get(0);
        Recommendation recommendation3 = obj instanceof Recommendation ? (Recommendation) obj : null;
        mediaApiResponse.setMeta(recommendation3 != null ? recommendation3.getParentMeta() : null);
        return mediaApiResponse;
    }

    public static ArrayList s(MediaApiResponse mediaApiResponse) {
        ArrayList arrayList = new ArrayList();
        if ((mediaApiResponse != null ? mediaApiResponse.getData() : null) != null) {
            MediaEntity[] data = mediaApiResponse.getData();
            kotlin.jvm.internal.l.d(data);
            for (MediaEntity mediaEntity : data) {
                if (mediaEntity.getId() == null || mediaEntity.getType() == null) {
                    mediaEntity.toString();
                } else {
                    p319p9.a aVar = new p319p9.a();
                    String id2 = mediaEntity.getId();
                    kotlin.jvm.internal.l.d(id2);
                    aVar.f68159a = id2;
                    String type = mediaEntity.getType();
                    kotlin.jvm.internal.l.d(type);
                    aVar.f68160b = type;
                    Long expiration = mediaApiResponse.getExpiration();
                    aVar.f68162d = Long.valueOf(e() + (expiration != null ? expiration.longValue() : 60L));
                    String strD = a2.d(mediaEntity);
                    aVar.f68163e = strD;
                    aVar.f68164f = Integer.valueOf(strD.length());
                    aVar.f68161c = 0;
                    arrayList.add(aVar);
                }
            }
        }
        return arrayList;
    }

    public static final M6.d t(MediaEntity mediaEntity) {
        MediaLibrary.e eVar;
        if (mediaEntity == null) {
            return null;
        }
        String type = mediaEntity.getType();
        if (type == null) {
            type = "";
        }
        if (type.equals(Type.SONGS.getType()) || type.equals(Type.LIBRARY_SONGS.getType()) || type.equals(Type.MUSIC_VIDEOS.getType()) || type.equals(Type.MOVIES.getType())) {
            eVar = MediaLibrary.e.EntityTypeTrack;
        } else if (type.equals(Type.ALBUMS.getType()) || type.equals(Type.LIBRARY_ALBUM.getType())) {
            eVar = MediaLibrary.e.EntityTypeAlbum;
        } else if (type.equals(Type.PLAYLISTS.getType()) || type.equals(Type.LIBRARY_PLAYLISTS.getType())) {
            eVar = MediaLibrary.e.EntityTypeContainer;
        } else if (type.equals(Type.ARTISTS.getType())) {
            eVar = MediaLibrary.e.EntityTypeAlbumArtist;
        } else if (type.equals(Type.GENRES.getType())) {
            eVar = MediaLibrary.e.EntityTypeGenre;
        } else {
            eVar = type.equals(Type.TVSHOWS.getType()) ? MediaLibrary.e.EntityTypeArtist : MediaLibrary.e.EntityTypeUnknown;
        }
        if (eVar == MediaLibrary.e.EntityTypeUnknown) {
            return null;
        }
        Long persistentId = mediaEntity.getPersistentId();
        if (persistentId != null && persistentId.longValue() != 0) {
            Objects.toString(eVar);
            return new M6.d(eVar, M6.d.b.ID_TYPE_PID, persistentId.longValue());
        }
        String id2 = mediaEntity.getId();
        if (id2 != null && id2.length() != 0) {
            boolean z10 = Gj.v.r(id2) == null;
            if ((mediaEntity instanceof LibraryAlbum) || ((mediaEntity instanceof Album) && z10)) {
                Objects.toString(eVar);
                return new M6.d(eVar, M6.d.b.ID_TYPE_STORE_CLOUD_ID, id2);
            }
            if (mediaEntity instanceof LibraryPlaylist) {
                Objects.toString(eVar);
                return new M6.d(eVar, M6.d.b.ID_TYPE_UNIVERSAL_CLOUD_ID, id2);
            }
        }
        String id3 = mediaEntity.getId();
        if (id3 != null && id3.length() != 0) {
            MediaLibrary.e eVar2 = MediaLibrary.e.EntityTypeContainer;
            if (eVar == eVar2) {
                Objects.toString(eVar);
                return new M6.d(eVar2, M6.d.b.ID_TYPE_STORE_CLOUD_ID, id3);
            }
            Objects.toString(eVar);
            M6.d.b bVar = M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID;
            if (eVar == MediaLibrary.e.EntityTypeAlbumArtist || eVar == MediaLibrary.e.EntityTypeArtist) {
                bVar = M6.d.b.ID_TYPE_STORE_ID;
            }
            Long lR = Gj.v.r(id3);
            return lR != null ? new M6.d(eVar, bVar, lR.longValue()) : new M6.d(eVar, bVar, id3);
        }
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        String cloudId = libraryAttributes != null ? libraryAttributes.getCloudId() : null;
        if (cloudId != null && cloudId.length() > 0) {
            Objects.toString(eVar);
            return new M6.d(eVar, M6.d.b.ID_TYPE_STORE_CLOUD_ID, Long.parseLong(cloudId));
        }
        LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
        String universalCloudId = libraryAttributes2 != null ? libraryAttributes2.getUniversalCloudId() : null;
        if (universalCloudId == null || universalCloudId.length() <= 0) {
            Objects.toString(eVar);
            return null;
        }
        Objects.toString(eVar);
        return M6.d.b(eVar, universalCloudId);
    }

    public static final ArrayList u(MediaEntity mediaEntity) {
        String[] formerIds;
        MediaEntity mediaEntityCreateEntity;
        if (mediaEntity == null) {
            return null;
        }
        ArrayList arrayListV = p042bi.o.v(t(mediaEntity));
        Meta meta = mediaEntity.getMeta();
        if (meta != null && (formerIds = meta.getFormerIds()) != null) {
            for (String str : formerIds) {
                if (str != null) {
                    MediaEntityFactory.Companion companion = MediaEntityFactory.INSTANCE;
                    String type = mediaEntity.getType();
                    if (type == null) {
                        type = "";
                    }
                    mediaEntityCreateEntity = companion.createEntity(type, str);
                } else {
                    mediaEntityCreateEntity = null;
                }
                M6.d dVarT = t(mediaEntityCreateEntity);
                if (dVarT != null) {
                    arrayListV.add(dVarT);
                }
            }
        }
        Meta meta2 = mediaEntity.getMeta();
        String redeliveryId = meta2 != null ? meta2.getRedeliveryId() : null;
        if (redeliveryId != null && redeliveryId.length() != 0) {
            MediaEntityFactory.Companion companion2 = MediaEntityFactory.INSTANCE;
            String type2 = mediaEntity.getType();
            M6.d dVarT2 = t(companion2.createEntity(type2 != null ? type2 : "", redeliveryId));
            if (dVarT2 != null) {
                arrayListV.add(dVarT2);
            }
        }
        return arrayListV;
    }

    public static final ArrayList v(MediaEntity[] mediaEntityArr) {
        ArrayList arrayList = new ArrayList();
        if (mediaEntityArr != null) {
            for (MediaEntity mediaEntity : mediaEntityArr) {
                if (mediaEntity.getLibraryAttributes() == null) {
                    ArrayList arrayListU = u(mediaEntity);
                    ArrayList arrayListO0 = arrayListU != null ? p042bi.v.O0(arrayListU) : null;
                    mediaEntity.getTitle();
                    mediaEntity.getId();
                    if (arrayListO0 != null) {
                        arrayListO0.size();
                    }
                    Objects.toString(arrayListO0);
                    if (arrayListO0 != null && !arrayListO0.isEmpty()) {
                        arrayList.addAll(arrayListO0);
                    }
                }
            }
        }
        return arrayList;
    }
}
