package p053C9;

import bi.C10055G;
import bi.C10056H;
import bi.C10060L;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10517d;
import com.apple.android.music.collection.mediaapi.fragment.C11003m0;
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
import fk.C18538a0;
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
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p047C3.C0496J;
import p104Eg.C1097b;
import p122Fd.C1417d;
import p149Gj.C1708A;
import p149Gj.C1731v;
import p259M6.C3651d;
import p569bk.InterfaceC10091c;
import p815p9.C21534a;
import p815p9.C21535b;
import p950x9.C25000a2;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: C9.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0584G {

    /* JADX INFO: renamed from: C9.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1985a;

        static {
            int[] iArr = new int[MediaLibrary.EnumC10500e.values().length];
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeAlbum.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeContainer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeGenre.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeComposer.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeAlbumArtist.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeArtist.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeTrack.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f1985a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m1143a(MediaEntity mediaEntity) {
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

    /* JADX INFO: renamed from: b */
    public static final MediaApiResponse m1144b(List<C21534a> list) {
        String str;
        System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        MediaApiResponse mediaApiResponse = null;
        long j10 = 0;
        if (list != null) {
            long jMax = 0;
            for (C21534a c21534a : list) {
                if (c21534a == null || (str = c21534a.f69850e) == null) {
                    if (c21534a != null && c21534a.f69846a == null) {
                        C19981l.m26531m("id");
                        throw null;
                    }
                    if (c21534a != null) {
                        c21534a.m28225a();
                    }
                } else {
                    MediaEntity mediaEntity = (MediaEntity) m1153k(str, C19965G.f64588a.mo26494b(MediaEntity.class));
                    c21534a.f69850e = null;
                    Long l = c21534a.f69849d;
                    jMax = Math.max(jMax, l != null ? l.longValue() : 0L);
                    if (mediaEntity != null) {
                        arrayList.add(mediaEntity);
                    }
                    if (c21534a.f69846a == null) {
                        C19981l.m26531m("id");
                        throw null;
                    }
                    c21534a.m28225a();
                    m1147e();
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

    /* JADX INFO: renamed from: c */
    public static final MediaApiResponse m1145c(C10517d c10517d, MediaApiPage mediaApiPage) {
        MediaEntity mediaEntityM1173i = C0589e.m1173i(c10517d.f38413f);
        long j10 = c10517d.f38415h * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        if (mediaEntityM1173i instanceof LibraryPlaylist) {
            Attributes attributes = mediaEntityM1173i.getAttributes();
            int i10 = c10517d.f38416j;
            if (attributes != null) {
                attributes.setPlaylistItemsDownloadedCount(Integer.valueOf(i10));
            }
            LibraryAttributes libraryAttributes = mediaEntityM1173i.getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
            if (playlistLibraryAttributes != null && playlistLibraryAttributes.getIsSmart()) {
                int itemCount = playlistLibraryAttributes.getItemCount();
                mediaEntityM1173i.getId();
                playlistLibraryAttributes.getIsDownloaded();
                if (itemCount > 0) {
                    playlistLibraryAttributes.setDownloaded(i10 == itemCount);
                }
            }
        }
        if (mediaEntityM1173i instanceof LibraryAlbum) {
            LibraryAttributes libraryAttributes2 = mediaEntityM1173i.getLibraryAttributes();
            AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
            if (albumLibraryAttributes != null) {
                albumLibraryAttributes.setLibraryDurationInMillis(j10);
            }
        } else {
            Attributes attributes2 = mediaEntityM1173i.getAttributes();
            if (attributes2 != null) {
                attributes2.setDurationInMillis(Long.valueOf(j10));
            }
        }
        MediaEntity[] mediaEntityArrM1159q = m1159q(c10517d, mediaApiPage);
        if (mediaEntityArrM1159q.length != 0) {
            LinkedHashMap linkedHashMapM1150h = m1150h(mediaEntityArrM1159q, null);
            String type = mediaEntityArrM1159q[0].getType();
            if (type == null || type.equals(Type.SONGS.getType()) || type.equals(Type.MUSIC_VIDEOS.getType())) {
                type = "tracks";
            }
            mediaEntityM1173i.setRelationships(C10055G.m14318o(new Pair(type, new Relationship((String) null, (String) null, (String) null, (String) null, (String) null, mediaEntityArrM1159q, linkedHashMapM1150h, mediaApiPage, (Meta) null, (Attributes) null, 799, (C19976g) null))));
            m1143a(mediaEntityM1173i);
        }
        MediaApiResponse mediaApiResponse = new MediaApiResponse();
        mediaApiResponse.setData(new MediaEntity[]{mediaEntityM1173i});
        mediaApiResponse.getData();
        return mediaApiResponse;
    }

    /* JADX INFO: renamed from: d */
    public static final long m1146d(MediaEntity mediaEntity) {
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

    /* JADX INFO: renamed from: e */
    public static final long m1147e() {
        return System.currentTimeMillis() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
    }

    /* JADX INFO: renamed from: f */
    public static final String m1148f() {
        long jConvert = TimeUnit.HOURS.convert(Calendar.getInstance().getTimeZone().getRawOffset(), TimeUnit.MILLISECONDS);
        return jConvert >= 0 ? C0496J.m865b(jConvert, "+") : String.valueOf(jConvert);
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m1149g(MediaEntity mediaEntity) {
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
    /* JADX INFO: renamed from: h */
    public static final LinkedHashMap m1150h(MediaEntity[] mediaEntityArr, C11003m0 c11003m0) {
        ?? M14379m0;
        String id2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (mediaEntityArr != null && mediaEntityArr.length != 0) {
            if (c11003m0 != null) {
                M14379m0 = new ArrayList();
                for (MediaEntity mediaEntity : mediaEntityArr) {
                    if (((Boolean) c11003m0.invoke(mediaEntity)).booleanValue()) {
                        M14379m0.add(mediaEntity);
                    }
                }
            } else {
                M14379m0 = C10075n.m14379m0(mediaEntityArr);
            }
            int size = ((Collection) M14379m0).size();
            for (int i10 = 0; i10 < size; i10++) {
                MediaEntity mediaEntity2 = (MediaEntity) M14379m0.get(i10);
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
                        linkedHashMap.put(id2, C10060L.m14337t(Integer.valueOf(i10)));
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
                            Iterator it = C10075n.m14356P(formerIds).iterator();
                            while (it.hasNext()) {
                                linkedHashMap.put((String) it.next(), C10060L.m14337t(Integer.valueOf(i10)));
                            }
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m1151i(String str) {
        return str == null || str.length() == 0 || str == null || C1708A.m2860Q(str) || C19981l.m26521c(str, "0");
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m1152j(MediaEntity entity) {
        C19981l.m26525g(entity, "entity");
        return (entity instanceof LibraryAlbum) || (entity instanceof LibraryPlaylist);
    }

    /* JADX INFO: renamed from: k */
    public static final <T> T m1153k(String jsonString, InterfaceC23815d<T> classOfT) {
        C19981l.m26525g(jsonString, "jsonString");
        C19981l.m26525g(classOfT, "classOfT");
        try {
            if (jsonString.length() == 0) {
                return null;
            }
            Charset UTF_8 = StandardCharsets.UTF_8;
            C19981l.m26524f(UTF_8, "UTF_8");
            byte[] bytes = jsonString.getBytes(UTF_8);
            C19981l.m26524f(bytes, "getBytes(...)");
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            C19981l.m26525g(classOfT, "<this>");
            InterfaceC10091c interfaceC10091cM1807g = C1097b.m1807g(classOfT);
            if (interfaceC10091cM1807g == null) {
                C18538a0.m24720c(classOfT);
                throw null;
            }
            T t9 = (T) C1417d.m2440e(C25000a2.f85223a, interfaceC10091cM1807g, byteArrayInputStream);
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

    /* JADX INFO: renamed from: l */
    public static final Map<String, String> m1154l() {
        return C10056H.m14324s(new Pair("omit[resource]", "autos"), new Pair("relate[playlists]", "curator"));
    }

    /* JADX INFO: renamed from: m */
    public static final void m1155m(SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse) {
        List<MediaEntity> data;
        Map<String, Integer> map = C10086y.f36820a;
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
                            Iterator it = C10075n.m14356P(formerIds).iterator();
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

    /* JADX INFO: renamed from: n */
    public static final void m1156n(MediaApiResponse mediaApiResponse) {
        C19981l.m26525g(mediaApiResponse, "mediaApiResponse");
        mediaApiResponse.setIdsToIndex(m1150h(mediaApiResponse.getData(), null));
    }

    /* JADX INFO: renamed from: o */
    public static final MediaApiResponse m1157o(AbstractC10525l queryResults, boolean z10, MediaApiPage mediaApiPage) {
        C19981l.m26525g(queryResults, "queryResults");
        try {
            if (queryResults instanceof C10517d) {
                MediaApiResponse mediaApiResponseM1145c = m1145c((C10517d) queryResults, mediaApiPage);
                if (z10) {
                    mediaApiResponseM1145c.setSvQueryResults(queryResults);
                }
                return mediaApiResponseM1145c;
            }
            MediaApiResponse mediaApiResponse = new MediaApiResponse();
            mediaApiResponse.setData(m1159q(queryResults, mediaApiPage));
            if (z10) {
                mediaApiResponse.setSvQueryResults(queryResults);
            }
            return mediaApiResponse;
        } catch (Exception e10) {
            e10.toString();
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ MediaApiResponse m1158p(AbstractC10525l abstractC10525l, boolean z10, MediaApiPage mediaApiPage, int i10) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            mediaApiPage = null;
        }
        return m1157o(abstractC10525l, z10, mediaApiPage);
    }

    /* JADX INFO: renamed from: q */
    public static final MediaEntity[] m1159q(AbstractC10525l queryResults, MediaApiPage mediaApiPage) {
        C19981l.m26525g(queryResults, "queryResults");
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
            mediaEntityArr[i11] = C0589e.m1173i(queryResults.getItemAtIndex(i11 + offset));
        }
        return mediaEntityArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v7, types: [T, java.lang.Object] */
    /* JADX INFO: renamed from: r */
    public static final MediaApiResponse m1160r(List<C21535b> list) {
        MediaEntity mediaEntity;
        Title title;
        String str;
        ArrayList arrayList = new ArrayList();
        long j10 = 0;
        if (list != null) {
            long jMax = 0;
            for (C21535b c21535b : list) {
                if (c21535b != null) {
                    C19964F c19964f = new C19964F();
                    try {
                        String str2 = c21535b.f69861i;
                        if (str2 != null) {
                            ?? M1153k = m1153k(str2, C19965G.f64588a.mo26494b(MediaEntity.class));
                            MediaEntity mediaEntity2 = (MediaEntity) M1153k;
                            Recommendation recommendation = mediaEntity2 instanceof Recommendation ? (Recommendation) mediaEntity2 : null;
                            if (recommendation != null) {
                                recommendation.setExpiration(((Recommendation) mediaEntity2).getExpiration());
                            }
                            c19964f.f64587a = M1153k;
                        }
                        T t9 = c19964f.f64587a;
                        if (t9 != 0 && (str = c21535b.f69860h) != null) {
                            Recommendation recommendation2 = t9 instanceof Recommendation ? (Recommendation) t9 : null;
                            if (recommendation2 != null) {
                                recommendation2.setParentMeta((Meta) m1153k(str, C19965G.f64588a.mo26494b(Meta.class)));
                            }
                        }
                    } catch (IOException e10) {
                        e10.toString();
                    }
                    mediaEntity = (MediaEntity) c19964f.f64587a;
                } else {
                    mediaEntity = null;
                }
                if (c21535b != null) {
                    c21535b.f69861i = null;
                }
                if (mediaEntity != null) {
                    Long l = c21535b.f69859g;
                    jMax = Math.max(jMax, l != null ? l.longValue() : 0L);
                    arrayList.add(mediaEntity);
                    if (c21535b.f69853a == null) {
                        C19981l.m26531m("id");
                        throw null;
                    }
                    Attributes attributes = mediaEntity.getAttributes();
                    if (attributes != null && (title = attributes.getTitle()) != null) {
                        title.getStringForDisplay();
                    }
                    m1147e();
                    m1147e();
                } else {
                    if (c21535b != null && c21535b.f69853a == null) {
                        C19981l.m26531m("id");
                        throw null;
                    }
                    if (c21535b != null && c21535b.f69854b == null) {
                        C19981l.m26531m("type");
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

    /* JADX INFO: renamed from: s */
    public static ArrayList m1161s(MediaApiResponse mediaApiResponse) {
        ArrayList arrayList = new ArrayList();
        if ((mediaApiResponse != null ? mediaApiResponse.getData() : null) != null) {
            MediaEntity[] data = mediaApiResponse.getData();
            C19981l.m26522d(data);
            for (MediaEntity mediaEntity : data) {
                if (mediaEntity.getId() == null || mediaEntity.getType() == null) {
                    mediaEntity.toString();
                } else {
                    C21534a c21534a = new C21534a();
                    String id2 = mediaEntity.getId();
                    C19981l.m26522d(id2);
                    c21534a.f69846a = id2;
                    String type = mediaEntity.getType();
                    C19981l.m26522d(type);
                    c21534a.f69847b = type;
                    Long expiration = mediaApiResponse.getExpiration();
                    c21534a.f69849d = Long.valueOf(m1147e() + (expiration != null ? expiration.longValue() : 60L));
                    String strM31161d = C25000a2.m31161d(mediaEntity);
                    c21534a.f69850e = strM31161d;
                    c21534a.f69851f = Integer.valueOf(strM31161d.length());
                    c21534a.f69848c = 0;
                    arrayList.add(c21534a);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: t */
    public static final C3651d m1162t(MediaEntity mediaEntity) {
        MediaLibrary.EnumC10500e enumC10500e;
        if (mediaEntity == null) {
            return null;
        }
        String type = mediaEntity.getType();
        if (type == null) {
            type = "";
        }
        if (type.equals(Type.SONGS.getType()) || type.equals(Type.LIBRARY_SONGS.getType()) || type.equals(Type.MUSIC_VIDEOS.getType()) || type.equals(Type.MOVIES.getType())) {
            enumC10500e = MediaLibrary.EnumC10500e.EntityTypeTrack;
        } else if (type.equals(Type.ALBUMS.getType()) || type.equals(Type.LIBRARY_ALBUM.getType())) {
            enumC10500e = MediaLibrary.EnumC10500e.EntityTypeAlbum;
        } else if (type.equals(Type.PLAYLISTS.getType()) || type.equals(Type.LIBRARY_PLAYLISTS.getType())) {
            enumC10500e = MediaLibrary.EnumC10500e.EntityTypeContainer;
        } else if (type.equals(Type.ARTISTS.getType())) {
            enumC10500e = MediaLibrary.EnumC10500e.EntityTypeAlbumArtist;
        } else if (type.equals(Type.GENRES.getType())) {
            enumC10500e = MediaLibrary.EnumC10500e.EntityTypeGenre;
        } else {
            enumC10500e = type.equals(Type.TVSHOWS.getType()) ? MediaLibrary.EnumC10500e.EntityTypeArtist : MediaLibrary.EnumC10500e.EntityTypeUnknown;
        }
        if (enumC10500e == MediaLibrary.EnumC10500e.EntityTypeUnknown) {
            return null;
        }
        Long persistentId = mediaEntity.getPersistentId();
        if (persistentId != null && persistentId.longValue() != 0) {
            Objects.toString(enumC10500e);
            return new C3651d(enumC10500e, C3651d.b.ID_TYPE_PID, persistentId.longValue());
        }
        String id2 = mediaEntity.getId();
        if (id2 != null && id2.length() != 0) {
            boolean z10 = C1731v.m2968r(id2) == null;
            if ((mediaEntity instanceof LibraryAlbum) || ((mediaEntity instanceof Album) && z10)) {
                Objects.toString(enumC10500e);
                return new C3651d(enumC10500e, C3651d.b.ID_TYPE_STORE_CLOUD_ID, id2);
            }
            if (mediaEntity instanceof LibraryPlaylist) {
                Objects.toString(enumC10500e);
                return new C3651d(enumC10500e, C3651d.b.ID_TYPE_UNIVERSAL_CLOUD_ID, id2);
            }
        }
        String id3 = mediaEntity.getId();
        if (id3 != null && id3.length() != 0) {
            MediaLibrary.EnumC10500e enumC10500e2 = MediaLibrary.EnumC10500e.EntityTypeContainer;
            if (enumC10500e == enumC10500e2) {
                Objects.toString(enumC10500e);
                return new C3651d(enumC10500e2, C3651d.b.ID_TYPE_STORE_CLOUD_ID, id3);
            }
            Objects.toString(enumC10500e);
            C3651d.b bVar = C3651d.b.ID_TYPE_SUBSCRIPTION_STORE_ID;
            if (enumC10500e == MediaLibrary.EnumC10500e.EntityTypeAlbumArtist || enumC10500e == MediaLibrary.EnumC10500e.EntityTypeArtist) {
                bVar = C3651d.b.ID_TYPE_STORE_ID;
            }
            Long lM2968r = C1731v.m2968r(id3);
            return lM2968r != null ? new C3651d(enumC10500e, bVar, lM2968r.longValue()) : new C3651d(enumC10500e, bVar, id3);
        }
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        String cloudId = libraryAttributes != null ? libraryAttributes.getCloudId() : null;
        if (cloudId != null && cloudId.length() > 0) {
            Objects.toString(enumC10500e);
            return new C3651d(enumC10500e, C3651d.b.ID_TYPE_STORE_CLOUD_ID, Long.parseLong(cloudId));
        }
        LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
        String universalCloudId = libraryAttributes2 != null ? libraryAttributes2.getUniversalCloudId() : null;
        if (universalCloudId == null || universalCloudId.length() <= 0) {
            Objects.toString(enumC10500e);
            return null;
        }
        Objects.toString(enumC10500e);
        return C3651d.m5647b(enumC10500e, universalCloudId);
    }

    /* JADX INFO: renamed from: u */
    public static final ArrayList m1163u(MediaEntity mediaEntity) {
        String[] formerIds;
        MediaEntity mediaEntityCreateEntity;
        if (mediaEntity == null) {
            return null;
        }
        ArrayList arrayListM14392v = C10076o.m14392v(m1162t(mediaEntity));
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
                C3651d c3651dM1162t = m1162t(mediaEntityCreateEntity);
                if (c3651dM1162t != null) {
                    arrayListM14392v.add(c3651dM1162t);
                }
            }
        }
        Meta meta2 = mediaEntity.getMeta();
        String redeliveryId = meta2 != null ? meta2.getRedeliveryId() : null;
        if (redeliveryId != null && redeliveryId.length() != 0) {
            MediaEntityFactory.Companion companion2 = MediaEntityFactory.INSTANCE;
            String type2 = mediaEntity.getType();
            C3651d c3651dM1162t2 = m1162t(companion2.createEntity(type2 != null ? type2 : "", redeliveryId));
            if (c3651dM1162t2 != null) {
                arrayListM14392v.add(c3651dM1162t2);
            }
        }
        return arrayListM14392v;
    }

    /* JADX INFO: renamed from: v */
    public static final ArrayList m1164v(MediaEntity[] mediaEntityArr) {
        ArrayList arrayList = new ArrayList();
        if (mediaEntityArr != null) {
            for (MediaEntity mediaEntity : mediaEntityArr) {
                if (mediaEntity.getLibraryAttributes() == null) {
                    ArrayList arrayListM1163u = m1163u(mediaEntity);
                    ArrayList arrayListM14428O0 = arrayListM1163u != null ? C10083v.m14428O0(arrayListM1163u) : null;
                    mediaEntity.getTitle();
                    mediaEntity.getId();
                    if (arrayListM14428O0 != null) {
                        arrayListM14428O0.size();
                    }
                    Objects.toString(arrayListM14428O0);
                    if (arrayListM14428O0 != null && !arrayListM14428O0.isEmpty()) {
                        arrayList.addAll(arrayListM14428O0);
                    }
                }
            }
        }
        return arrayList;
    }
}
