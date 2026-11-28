package com.apple.android.music.mediaapi.repository;

import ai.C8541r;
import android.util.Log;
import bi.C10056H;
import bi.C10083v;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Vector;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p017Ah.InterfaceC0136b;
import p053C9.C0584G;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0876h;
import p1000zh.AbstractC25927m;
import p105Eh.EnumC1101b;
import p167Hh.C1976i;
import p230Kh.C3329j;
import p259M6.C3651d;
import p280N6.C3921i;
import p292Nj.C4060K;
import p292Nj.C4130u0;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p679hi.InterfaceC18961a;
import p911v6.C23670a;
import p929w9.InterfaceC24474a;
import p993z9.C25772j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0003\u001c\u001d\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0082@¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0004\b\u000e\u0010\rJ.\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0004\b\u000f\u0010\rJ\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0097@¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;", "Lw9/a;", "mediaApi", "<init>", "(Lw9/a;)V", "Lcom/apple/android/music/mediaapi/repository/RecommendationType;", "recommendationType", "", "", "queryParams", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryRecommendationModules", "(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryRecommendationsByType", "refreshRecommendationsByType", "queryRecommendationByTypeFromCache", "(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;", "queryTopCharts", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "reset", "()V", "Lw9/a;", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;", "recentlyPlayedCache", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;", "Companion", "RecentlyPlayedCache", "CacheState", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WidgetRecommendationsRepositoryImpl implements WidgetRecommendationsRepository {
    private static final String TAG = "WidgetRecommendationsRepositoryImpl";
    private final InterfaceC24474a mediaApi;
    private final RecentlyPlayedCache recentlyPlayedCache;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;", "", "<init>", "(Ljava/lang/String;I)V", "INVALID", "REFRESH_IN_PROGRESS", "VALID", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum CacheState {
        INVALID,
        REFRESH_IN_PROGRESS,
        VALID;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<CacheState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 42\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u0013\u001a\u00020\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J2\u0010\u0019\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00100\u000fH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b#\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\b¢\u0006\u0004\b&\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010/R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;", "", "Lw9/a;", "mediaApi", "<init>", "(Lw9/a;)V", "", "ignoreCache", "", "queryRecentlyPlayed", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "response", "appendLibraryAttributesForLibraryItems", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "LM6/d;", "entityToItemInfoMap", "queryAndAppendArtworkUrls", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "itemInfos", "", "cloudIdToEntityMap", "queryAndAppendLibraryAttributes", "(Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitForMediaLibrary", "()V", "waitForMediaLibraryInitialization", "entity", "getCloudIdFromEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "getData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshAndGetData", "getDataFromCache", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "invalidate", "Lw9/a;", "data", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;", "cacheState", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;", "LAh/b;", "libraryCreationDisposable", "LAh/b;", "libraryStateDisposable", "LZj/a;", "queryMutex", "LZj/a;", "Companion", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class RecentlyPlayedCache {
        private volatile CacheState cacheState;
        private MediaApiResponse data;
        private InterfaceC0136b libraryCreationDisposable;
        private InterfaceC0136b libraryStateDisposable;
        private final InterfaceC24474a mediaApi;
        private final InterfaceC8346a queryMutex;
        private static final String TAG = RecentlyPlayedCache.class.getSimpleName();
        private static final Map<String, String> QUERY_PARAMS = C10056H.m14324s(new Pair("limit", "20"), new Pair("types", "albums,playlists,library-albums,library-playlists,stations"));

        public RecentlyPlayedCache(InterfaceC24474a mediaApi) {
            C19981l.m26525g(mediaApi, "mediaApi");
            this.mediaApi = mediaApi;
            this.cacheState = CacheState.INVALID;
            this.queryMutex = C8349d.m10877a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:27:0x0076  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00cc, code lost:
        
            if (r12.queryAndAppendLibraryAttributes(r6, r2, r0) == r1) goto L49;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object appendLibraryAttributesForLibraryItems(MediaApiResponse mediaApiResponse, Continuation<? super Unit> continuation) {
            C13296x7117cbc4 c13296x7117cbc4;
            Map<String, MediaEntity> linkedHashMap;
            List<? extends C3651d> arrayList;
            Map<String, MediaEntity> map;
            RecentlyPlayedCache recentlyPlayedCache;
            List<? extends C3651d> list;
            MediaEntity[] data;
            String cloudIdFromEntity;
            C3651d c3651dM5647b;
            if (continuation instanceof C13296x7117cbc4) {
                c13296x7117cbc4 = (C13296x7117cbc4) continuation;
                int i10 = c13296x7117cbc4.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c13296x7117cbc4.label = i10 - Integer.MIN_VALUE;
                } else {
                    c13296x7117cbc4 = new C13296x7117cbc4(this, continuation);
                }
            } else {
                c13296x7117cbc4 = new C13296x7117cbc4(this, continuation);
            }
            Object obj = c13296x7117cbc4.result;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c13296x7117cbc4.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    list = (List) c13296x7117cbc4.L$2;
                    map = (Map) c13296x7117cbc4.L$1;
                    recentlyPlayedCache = (RecentlyPlayedCache) c13296x7117cbc4.L$0;
                    C8541r.m11034b(obj);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap = new LinkedHashMap<>();
            arrayList = new ArrayList<>();
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                for (MediaEntity mediaEntity : data) {
                    if (mediaEntity instanceof LibraryAlbum) {
                        String cloudIdFromEntity2 = getCloudIdFromEntity(mediaEntity);
                        if (cloudIdFromEntity2 != null) {
                            c3651dM5647b = C3651d.m5647b(MediaLibrary.EnumC10500e.EntityTypeAlbum, cloudIdFromEntity2);
                        } else {
                            c3651dM5647b = null;
                        }
                    } else if (!(mediaEntity instanceof LibraryPlaylist) || (cloudIdFromEntity = getCloudIdFromEntity(mediaEntity)) == null) {
                        c3651dM5647b = null;
                    } else {
                        linkedHashMap.put(cloudIdFromEntity, mediaEntity);
                        c3651dM5647b = C3651d.m5647b(MediaLibrary.EnumC10500e.EntityTypeContainer, cloudIdFromEntity);
                        arrayList.add(c3651dM5647b);
                    }
                    if (c3651dM5647b != null) {
                        linkedHashMap2.put(mediaEntity, c3651dM5647b);
                    }
                }
            }
            if (!linkedHashMap2.isEmpty()) {
                c13296x7117cbc4.L$0 = this;
                c13296x7117cbc4.L$1 = linkedHashMap;
                c13296x7117cbc4.L$2 = arrayList;
                c13296x7117cbc4.label = 1;
                if (queryAndAppendArtworkUrls(linkedHashMap2, c13296x7117cbc4) != enumC18475a) {
                    map = linkedHashMap;
                    recentlyPlayedCache = this;
                    list = arrayList;
                }
            } else {
                if (!linkedHashMap.isEmpty() || arrayList.isEmpty()) {
                    return Unit.f64582a;
                }
                c13296x7117cbc4.L$0 = null;
                c13296x7117cbc4.L$1 = null;
                c13296x7117cbc4.L$2 = null;
                c13296x7117cbc4.label = 2;
            }
            return enumC18475a;
            arrayList = list;
            this = recentlyPlayedCache;
            linkedHashMap = map;
            if (linkedHashMap.isEmpty()) {
            }
            return Unit.f64582a;
        }

        private final String getCloudIdFromEntity(MediaEntity entity) {
            String universalCloudLibraryId = entity.getUniversalCloudLibraryId();
            String id2 = entity.getId();
            if (universalCloudLibraryId != null && universalCloudLibraryId.length() != 0) {
                return universalCloudLibraryId;
            }
            if (id2 == null || id2.length() == 0) {
                return null;
            }
            return id2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0015  */
        public final Object queryAndAppendArtworkUrls(Map<MediaEntity, C3651d> map, Continuation<? super Unit> continuation) {
            C13298x3eb45d5b c13298x3eb45d5b;
            Map<MediaEntity, C3651d> map2;
            if (continuation instanceof C13298x3eb45d5b) {
                c13298x3eb45d5b = (C13298x3eb45d5b) continuation;
                int i10 = c13298x3eb45d5b.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c13298x3eb45d5b.label = i10 - Integer.MIN_VALUE;
                } else {
                    c13298x3eb45d5b = new C13298x3eb45d5b(this, continuation);
                }
            } else {
                c13298x3eb45d5b = new C13298x3eb45d5b(this, continuation);
            }
            Object objM32195c = c13298x3eb45d5b.result;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c13298x3eb45d5b.label;
            if (i11 == 0) {
                C8541r.m11034b(objM32195c);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null) {
                    C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                    if (c10503a.mo15094r()) {
                        AbstractC25927m<C23670a> abstractC25927mMo15093q = c10503a.mo15093q(C10083v.m14426M0(map.values()));
                        C13310c c13310c = new C13310c();
                        c13298x3eb45d5b.L$0 = map;
                        c13298x3eb45d5b.label = 1;
                        objM32195c = C25772j.m32195c(abstractC25927mMo15093q, c13310c, c13298x3eb45d5b);
                        if (objM32195c == enumC18475a) {
                            return enumC18475a;
                        }
                        map2 = map;
                    }
                }
                return Unit.f64582a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map2 = (Map) c13298x3eb45d5b.L$0;
            C8541r.m11034b(objM32195c);
            C23670a c23670a = (C23670a) objM32195c;
            if (c23670a == null) {
                return Unit.f64582a;
            }
            for (Map.Entry<MediaEntity, C3651d> entry : map2.entrySet()) {
                Vector<C23670a.a> vectorM30043a = c23670a.m30043a(entry.getValue());
                if (vectorM30043a == null || vectorM30043a.isEmpty()) {
                    C4060K.m6151c(Log.w(TAG, entry.getKey().getTitle() + " doesn't have artworkInfo in ML"));
                } else {
                    Attributes attributes = entry.getKey().getAttributes();
                    Artwork artwork = attributes != null ? attributes.getArtwork() : null;
                    Attributes attributes2 = entry.getKey().getAttributes();
                    if (attributes2 != null) {
                        attributes2.setArtwork(new Artwork(artwork != null ? artwork.getWidth() : null, artwork != null ? artwork.getHeight() : null, vectorM30043a.get(0).f79153b, artwork != null ? artwork.getBgColor() : null, artwork != null ? artwork.getTextColor1() : null, artwork != null ? artwork.getTextColor2() : null, artwork != null ? artwork.getTextColor3() : null, artwork != null ? artwork.getTextColor4() : null, artwork != null ? artwork.getImageTraits() : null, artwork != null ? artwork.getTextGradient() : null, artwork != null ? artwork.getGradient() : null, (Artwork) null, (Artwork) null, (Boolean) null, (String[]) null, 30720, (C19976g) null));
                    }
                }
            }
            return Unit.f64582a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C23670a queryAndAppendArtworkUrls$lambda$4(Throwable it) {
            C19981l.m26525g(it, "it");
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object queryAndAppendLibraryAttributes(List<? extends C3651d> list, Map<String, MediaEntity> map, Continuation<? super Unit> continuation) {
            C13299x5f8dcfd5 c13299x5f8dcfd5;
            MediaEntity[] data;
            MediaEntity mediaEntity;
            if (continuation instanceof C13299x5f8dcfd5) {
                c13299x5f8dcfd5 = (C13299x5f8dcfd5) continuation;
                int i10 = c13299x5f8dcfd5.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c13299x5f8dcfd5.label = i10 - Integer.MIN_VALUE;
                } else {
                    c13299x5f8dcfd5 = new C13299x5f8dcfd5(this, continuation);
                }
            } else {
                c13299x5f8dcfd5 = new C13299x5f8dcfd5(this, continuation);
            }
            Object objM32194b = c13299x5f8dcfd5.result;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c13299x5f8dcfd5.label;
            try {
                if (i11 == 0) {
                    C8541r.m11034b(objM32194b);
                    MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                    if (mediaLibraryM15114d0 != null) {
                        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                        if (c10503a.mo15094r()) {
                            AbstractC25927m<AbstractC10525l> abstractC25927mMo15064D = c10503a.mo15064D(list, new C3921i.a().mo5990a());
                            c13299x5f8dcfd5.L$0 = map;
                            c13299x5f8dcfd5.label = 1;
                            objM32194b = C25772j.m32194b(abstractC25927mMo15064D, c13299x5f8dcfd5);
                            if (objM32194b == enumC18475a) {
                                return enumC18475a;
                            }
                        }
                    }
                    return Unit.f64582a;
                }
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = (Map) c13299x5f8dcfd5.L$0;
                C8541r.m11034b(objM32194b);
                AbstractC10525l abstractC10525l = (AbstractC10525l) objM32194b;
                C19981l.m26522d(abstractC10525l);
                try {
                    MediaApiResponse mediaApiResponseM1158p = C0584G.m1158p(abstractC10525l, false, null, 6);
                    if (mediaApiResponseM1158p != null && (data = mediaApiResponseM1158p.getData()) != null) {
                        for (MediaEntity mediaEntity2 : data) {
                            LibraryAttributes libraryAttributes = mediaEntity2.getLibraryAttributes();
                            String universalCloudId = libraryAttributes != null ? libraryAttributes.getUniversalCloudId() : null;
                            if (universalCloudId != null && (mediaEntity = map.get(universalCloudId)) != null) {
                                mediaEntity.setLibraryAttributes(mediaEntity2.getLibraryAttributes());
                            }
                        }
                    }
                    return Unit.f64582a;
                } finally {
                    abstractC10525l.release();
                }
            } catch (Exception unused) {
                C4130u0.m6265i(c13299x5f8dcfd5.getContext());
                return Unit.f64582a;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:36:0x009f  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14 */
        /* JADX WARN: Type inference failed for: r2v16 */
        /* JADX WARN: Type inference failed for: r2v2, types: [com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache] */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Type inference failed for: r6v17 */
        /* JADX WARN: Type inference failed for: r6v18 */
        /* JADX WARN: Type inference failed for: r6v19 */
        /* JADX WARN: Type inference failed for: r6v2 */
        /* JADX WARN: Type inference failed for: r6v20 */
        /* JADX WARN: Type inference failed for: r6v21 */
        /* JADX WARN: Type inference failed for: r6v22 */
        /* JADX WARN: Type inference failed for: r6v3, types: [com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache] */
        /* JADX WARN: Type inference failed for: r7v0, types: [boolean] */
        public final Object queryRecentlyPlayed(boolean z10, Continuation<? super Unit> continuation) {
            C13300x4615ad4f c13300x4615ad4f;
            ?? r10;
            ?? r11;
            ?? r12;
            ?? r13;
            CacheState cacheState;
            RecentlyPlayedCache recentlyPlayedCache;
            RecentlyPlayedCache recentlyPlayedCache2;
            ?? r14;
            if (continuation instanceof C13300x4615ad4f) {
                c13300x4615ad4f = (C13300x4615ad4f) continuation;
                int i10 = c13300x4615ad4f.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c13300x4615ad4f.label = i10 - Integer.MIN_VALUE;
                } else {
                    c13300x4615ad4f = new C13300x4615ad4f(this, continuation);
                }
            } else {
                c13300x4615ad4f = new C13300x4615ad4f(this, continuation);
            }
            Object objMo30561B = c13300x4615ad4f.result;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c13300x4615ad4f.label;
            MediaApiResponse mediaApiResponse = null;
            try {
                if (i11 != 0) {
                    if (i11 == 1) {
                        RecentlyPlayedCache recentlyPlayedCache3 = (RecentlyPlayedCache) c13300x4615ad4f.L$2;
                        RecentlyPlayedCache recentlyPlayedCache4 = (RecentlyPlayedCache) c13300x4615ad4f.L$1;
                        RecentlyPlayedCache recentlyPlayedCache5 = (RecentlyPlayedCache) c13300x4615ad4f.L$0;
                        C8541r.m11034b(objMo30561B);
                        recentlyPlayedCache = recentlyPlayedCache5;
                        r14 = recentlyPlayedCache3;
                        recentlyPlayedCache2 = recentlyPlayedCache4;
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        RecentlyPlayedCache recentlyPlayedCache6 = (RecentlyPlayedCache) c13300x4615ad4f.L$3;
                        MediaApiResponse mediaApiResponse2 = (MediaApiResponse) c13300x4615ad4f.L$1;
                        RecentlyPlayedCache recentlyPlayedCache7 = (RecentlyPlayedCache) c13300x4615ad4f.L$0;
                        C8541r.m11034b(objMo30561B);
                        mediaApiResponse = mediaApiResponse2;
                        r13 = recentlyPlayedCache7;
                        r12 = recentlyPlayedCache6;
                    }
                    r12.data = mediaApiResponse;
                    if (r13.data == null) {
                        cacheState = CacheState.INVALID;
                    } else {
                        cacheState = CacheState.VALID;
                    }
                    r13.cacheState = cacheState;
                    Objects.toString(r13.cacheState);
                    return Unit.f64582a;
                }
                C8541r.m11034b(objMo30561B);
                Objects.toString(this.cacheState);
                waitForMediaLibrary();
                this.cacheState = CacheState.REFRESH_IN_PROGRESS;
                try {
                    InterfaceC24474a interfaceC24474a = this.mediaApi;
                    Map<String, String> map = QUERY_PARAMS;
                    c13300x4615ad4f.L$0 = this;
                    c13300x4615ad4f.L$1 = this;
                    c13300x4615ad4f.L$2 = this;
                    c13300x4615ad4f.label = 1;
                    objMo30561B = interfaceC24474a.mo30561B(map, z10, c13300x4615ad4f);
                    if (objMo30561B != enumC18475a) {
                        RecentlyPlayedCache recentlyPlayedCache8 = this;
                        recentlyPlayedCache = recentlyPlayedCache8;
                        this = this;
                        recentlyPlayedCache2 = recentlyPlayedCache8;
                    }
                    return enumC18475a;
                } catch (Exception unused) {
                    r11 = this;
                    this = this;
                    C4130u0.m6265i(c13300x4615ad4f.getContext());
                    r13 = r11;
                    r12 = r10;
                }
                MediaApiResponse mediaApiResponse3 = (MediaApiResponse) objMo30561B;
                r13 = recentlyPlayedCache;
                r12 = r14;
                if (mediaApiResponse3 != null) {
                    c13300x4615ad4f.L$0 = recentlyPlayedCache;
                    c13300x4615ad4f.L$1 = mediaApiResponse3;
                    c13300x4615ad4f.L$2 = recentlyPlayedCache2;
                    c13300x4615ad4f.L$3 = r14;
                    c13300x4615ad4f.label = 2;
                    if (recentlyPlayedCache.appendLibraryAttributesForLibraryItems(mediaApiResponse3, c13300x4615ad4f) != enumC18475a) {
                        mediaApiResponse = mediaApiResponse3;
                        r13 = recentlyPlayedCache;
                        r12 = r14;
                    }
                    return enumC18475a;
                }
            } catch (Exception unused2) {
                r10 = z10;
                r11 = i11;
            }
            r12.data = mediaApiResponse;
            if (r13.data == null) {
                cacheState = CacheState.INVALID;
            } else {
                cacheState = CacheState.VALID;
            }
            r13.cacheState = cacheState;
            Objects.toString(r13.cacheState);
            return Unit.f64582a;
        }

        private final void waitForMediaLibrary() {
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).mo15094r()) {
                C3329j c3329jM32276f = C10503a.f38360F.m32276f(new InterfaceC0876h() { // from class: com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$1
                    @Override // p083Dh.InterfaceC0876h
                    public final boolean test(Boolean bool) {
                        C19981l.m26522d(bool);
                        return bool.booleanValue();
                    }
                });
                TimeUnit timeUnit = TimeUnit.SECONDS;
                C1976i c1976iM32279j = c3329jM32276f.m32283o(10L).m32279j(new InterfaceC0873e() { // from class: com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$2
                    @Override // p083Dh.InterfaceC0873e
                    public /* bridge */ /* synthetic */ void accept(Object obj) {
                        accept(((Boolean) obj).booleanValue());
                    }

                    public final void accept(boolean z10) {
                        if (!z10) {
                            String unused = WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.TAG;
                        } else {
                            String unused2 = WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.TAG;
                            this.this$0.waitForMediaLibraryInitialization();
                        }
                    }
                }, new InterfaceC0873e() { // from class: com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$3
                    @Override // p083Dh.InterfaceC0873e
                    public final void accept(Throwable th2) {
                        String unused = WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.TAG;
                        Objects.toString(th2);
                    }
                });
                this.libraryCreationDisposable = c1976iM32279j;
                EnumC1101b.m1809a(c1976iM32279j);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void waitForMediaLibraryInitialization() {
            final MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            C19981l.m26522d(mediaLibraryM15114d0);
            C3329j c3329jM32276f = ((C10503a) mediaLibraryM15114d0).f38380p.m32276f(new InterfaceC0876h() { // from class: com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$1
                @Override // p083Dh.InterfaceC0876h
                public final boolean test(MediaLibrary.MediaLibraryState it) {
                    C19981l.m26525g(it, "it");
                    return mediaLibraryM15114d0.mo15094r() || mediaLibraryM15114d0.isReady();
                }
            });
            TimeUnit timeUnit = TimeUnit.SECONDS;
            C1976i c1976iM32279j = c3329jM32276f.m32283o(10L).m32279j(new InterfaceC0873e() { // from class: com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$2
                @Override // p083Dh.InterfaceC0873e
                public final void accept(MediaLibrary.MediaLibraryState libraryState) {
                    C19981l.m26525g(libraryState, "libraryState");
                    if (mediaLibraryM15114d0.mo15094r()) {
                        String unused = WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.TAG;
                        libraryState.toString();
                    } else {
                        String unused2 = WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.TAG;
                        libraryState.toString();
                    }
                }
            }, new InterfaceC0873e() { // from class: com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$3
                @Override // p083Dh.InterfaceC0873e
                public final void accept(Throwable th2) {
                    String unused = WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.TAG;
                    Objects.toString(th2);
                }
            });
            this.libraryStateDisposable = c1976iM32279j;
            EnumC1101b.m1809a(c1976iM32279j);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object getData(Continuation<? super MediaApiResponse> continuation) throws Throwable {
            C13297x471d1fac c13297x471d1fac;
            InterfaceC8346a interfaceC8346a;
            RecentlyPlayedCache recentlyPlayedCache;
            InterfaceC8346a interfaceC8346a2;
            Throwable th2;
            if (continuation instanceof C13297x471d1fac) {
                c13297x471d1fac = (C13297x471d1fac) continuation;
                int i10 = c13297x471d1fac.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c13297x471d1fac.label = i10 - Integer.MIN_VALUE;
                } else {
                    c13297x471d1fac = new C13297x471d1fac(this, continuation);
                }
            } else {
                c13297x471d1fac = new C13297x471d1fac(this, continuation);
            }
            Object obj = c13297x471d1fac.result;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c13297x471d1fac.label;
            try {
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    interfaceC8346a = this.queryMutex;
                    c13297x471d1fac.L$0 = this;
                    c13297x471d1fac.L$1 = interfaceC8346a;
                    c13297x471d1fac.label = 1;
                    if (interfaceC8346a.mo10873a(c13297x471d1fac) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i11 == 1) {
                    InterfaceC8346a interfaceC8346a3 = (InterfaceC8346a) c13297x471d1fac.L$1;
                    RecentlyPlayedCache recentlyPlayedCache2 = (RecentlyPlayedCache) c13297x471d1fac.L$0;
                    C8541r.m11034b(obj);
                    interfaceC8346a = interfaceC8346a3;
                    this = recentlyPlayedCache2;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC8346a2 = (InterfaceC8346a) c13297x471d1fac.L$1;
                    recentlyPlayedCache = (RecentlyPlayedCache) c13297x471d1fac.L$0;
                    try {
                        C8541r.m11034b(obj);
                    } catch (Throwable th3) {
                        th2 = th3;
                        interfaceC8346a2.mo10874b(null);
                        throw th2;
                    }
                }
                interfaceC8346a = interfaceC8346a2;
                this = recentlyPlayedCache;
                MediaApiResponse mediaApiResponse = this.data;
                interfaceC8346a.mo10874b(null);
                return mediaApiResponse;
                String str = TAG;
                this.cacheState.name();
                if (this.cacheState != CacheState.VALID) {
                    c13297x471d1fac.L$0 = this;
                    c13297x471d1fac.L$1 = interfaceC8346a;
                    c13297x471d1fac.label = 2;
                    if (this.queryRecentlyPlayed(false, c13297x471d1fac) != enumC18475a) {
                        recentlyPlayedCache = this;
                        interfaceC8346a2 = interfaceC8346a;
                        interfaceC8346a = interfaceC8346a2;
                        this = recentlyPlayedCache;
                    }
                    return enumC18475a;
                }
                C4060K.m6151c(Log.i(str, "getData(), data is valid. returning"));
                MediaApiResponse mediaApiResponse2 = this.data;
                interfaceC8346a.mo10874b(null);
                return mediaApiResponse2;
            } catch (Throwable th4) {
                InterfaceC8346a interfaceC8346a4 = interfaceC8346a;
                th2 = th4;
                interfaceC8346a2 = interfaceC8346a4;
                interfaceC8346a2.mo10874b(null);
                throw th2;
            }
        }

        /* JADX INFO: renamed from: getDataFromCache, reason: from getter */
        public final MediaApiResponse getData() {
            return this.data;
        }

        public final void invalidate() {
            this.data = null;
            this.cacheState = CacheState.INVALID;
            InterfaceC0136b interfaceC0136b = this.libraryStateDisposable;
            if (interfaceC0136b != null) {
                interfaceC0136b.dispose();
            }
            InterfaceC0136b interfaceC0136b2 = this.libraryCreationDisposable;
            if (interfaceC0136b2 != null) {
                interfaceC0136b2.dispose();
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object refreshAndGetData(Continuation<? super MediaApiResponse> continuation) throws Throwable {
            C13301xd596eb50 c13301xd596eb50;
            InterfaceC8346a interfaceC8346a;
            Throwable th2;
            InterfaceC8346a interfaceC8346a2;
            RecentlyPlayedCache recentlyPlayedCache;
            if (continuation instanceof C13301xd596eb50) {
                c13301xd596eb50 = (C13301xd596eb50) continuation;
                int i10 = c13301xd596eb50.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c13301xd596eb50.label = i10 - Integer.MIN_VALUE;
                } else {
                    c13301xd596eb50 = new C13301xd596eb50(this, continuation);
                }
            } else {
                c13301xd596eb50 = new C13301xd596eb50(this, continuation);
            }
            Object obj = c13301xd596eb50.result;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c13301xd596eb50.label;
            try {
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    interfaceC8346a = this.queryMutex;
                    c13301xd596eb50.L$0 = this;
                    c13301xd596eb50.L$1 = interfaceC8346a;
                    c13301xd596eb50.label = 1;
                    if (interfaceC8346a.mo10873a(c13301xd596eb50) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC8346a2 = (InterfaceC8346a) c13301xd596eb50.L$1;
                    recentlyPlayedCache = (RecentlyPlayedCache) c13301xd596eb50.L$0;
                    try {
                        C8541r.m11034b(obj);
                        MediaApiResponse mediaApiResponse = recentlyPlayedCache.data;
                        interfaceC8346a2.mo10874b(null);
                        return mediaApiResponse;
                    } catch (Throwable th3) {
                        th2 = th3;
                        interfaceC8346a2.mo10874b(null);
                        throw th2;
                    }
                }
                InterfaceC8346a interfaceC8346a3 = (InterfaceC8346a) c13301xd596eb50.L$1;
                RecentlyPlayedCache recentlyPlayedCache2 = (RecentlyPlayedCache) c13301xd596eb50.L$0;
                C8541r.m11034b(obj);
                interfaceC8346a = interfaceC8346a3;
                this = recentlyPlayedCache2;
                this.cacheState.name();
                c13301xd596eb50.L$0 = this;
                c13301xd596eb50.L$1 = interfaceC8346a;
                c13301xd596eb50.label = 2;
                if (this.queryRecentlyPlayed(true, c13301xd596eb50) != enumC18475a) {
                    recentlyPlayedCache = this;
                    interfaceC8346a2 = interfaceC8346a;
                    MediaApiResponse mediaApiResponse2 = recentlyPlayedCache.data;
                    interfaceC8346a2.mo10874b(null);
                    return mediaApiResponse2;
                }
                return enumC18475a;
            } catch (Throwable th4) {
                InterfaceC8346a interfaceC8346a4 = interfaceC8346a;
                th2 = th4;
                interfaceC8346a2 = interfaceC8346a4;
                interfaceC8346a2.mo10874b(null);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommendationType.values().length];
            try {
                iArr[RecommendationType.RECENTLY_PLAYED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public WidgetRecommendationsRepositoryImpl(InterfaceC24474a mediaApi) {
        C19981l.m26525g(mediaApi, "mediaApi");
        this.mediaApi = mediaApi;
        this.recentlyPlayedCache = new RecentlyPlayedCache(mediaApi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object queryRecommendationModules(RecommendationType recommendationType, Map<String, String> map, Continuation<? super MediaApiResponse> continuation) {
        InterfaceC24474a interfaceC24474a = this.mediaApi;
        LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(map);
        linkedHashMapM14321B.put("modules", recommendationType.getModuleName());
        linkedHashMapM14321B.put("platform", "android");
        linkedHashMapM14321B.put("timezone", C0584G.m1148f());
        return interfaceC24474a.mo30590S(linkedHashMapM14321B, continuation);
    }

    @Override // com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository
    public Object queryRecommendationByTypeFromCache(RecommendationType recommendationType, Continuation<? super MediaApiResponse> continuation) {
        if (WhenMappings.$EnumSwitchMapping$0[recommendationType.ordinal()] == 1) {
            return this.recentlyPlayedCache.getData();
        }
        return null;
    }

    @Override // com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository
    public Object queryRecommendationsByType(RecommendationType recommendationType, Map<String, String> map, Continuation<? super MediaApiResponse> continuation) {
        recommendationType.getModuleName();
        return WhenMappings.$EnumSwitchMapping$0[recommendationType.ordinal()] == 1 ? this.recentlyPlayedCache.getData(continuation) : queryRecommendationModules(recommendationType, map, continuation);
    }

    @Override // com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository
    public Object queryTopCharts(Map<String, String> map, Continuation<? super MediaApiTopChartsResponse> continuation) {
        return this.mediaApi.mo30569F(map, continuation);
    }

    @Override // com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository
    public Object refreshRecommendationsByType(RecommendationType recommendationType, Map<String, String> map, Continuation<? super MediaApiResponse> continuation) {
        recommendationType.getModuleName();
        return WhenMappings.$EnumSwitchMapping$0[recommendationType.ordinal()] == 1 ? this.recentlyPlayedCache.refreshAndGetData(continuation) : queryRecommendationModules(recommendationType, map, continuation);
    }

    @Override // com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository
    public void reset() {
        this.recentlyPlayedCache.invalidate();
    }
}
