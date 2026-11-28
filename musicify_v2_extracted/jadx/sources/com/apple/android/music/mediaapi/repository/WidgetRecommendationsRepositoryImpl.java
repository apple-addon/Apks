package com.apple.android.music.mediaapi.repository;

import C9.G;
import Dh.e;
import Dh.h;
import N6.i;
import Nj.C1727u0;
import Nj.K;
import Zj.d;
import android.util.Log;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.google.android.gms.internal.measurement.C4609h0;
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
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.H;
import p042bi.v;
import p455w9.InterfaceC6589a;
import p515z9.j;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0003\u001c\u001d\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0082@¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0004\b\u000e\u0010\rJ.\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0004\b\u000f\u0010\rJ\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0097@¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;", "Lw9/a;", "mediaApi", "<init>", "(Lw9/a;)V", "Lcom/apple/android/music/mediaapi/repository/RecommendationType;", "recommendationType", "", "", "queryParams", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryRecommendationModules", "(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryRecommendationsByType", "refreshRecommendationsByType", "queryRecommendationByTypeFromCache", "(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;", "queryTopCharts", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "reset", "()V", "Lw9/a;", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;", "recentlyPlayedCache", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;", "Companion", "RecentlyPlayedCache", "CacheState", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WidgetRecommendationsRepositoryImpl implements WidgetRecommendationsRepository {
    private static final String TAG = "WidgetRecommendationsRepositoryImpl";
    private final InterfaceC6589a mediaApi;
    private final RecentlyPlayedCache recentlyPlayedCache;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;", "", "<init>", "(Ljava/lang/String;I)V", "INVALID", "REFRESH_IN_PROGRESS", "VALID", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum CacheState {
        INVALID,
        REFRESH_IN_PROGRESS,
        VALID;

        private static final /* synthetic */ p169hi.a $ENTRIES = C4609h0.e(values());

        public static p169hi.a<CacheState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 42\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u0013\u001a\u00020\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J2\u0010\u0019\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00100\u000fH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b#\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\b¢\u0006\u0004\b&\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010/R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;", "", "Lw9/a;", "mediaApi", "<init>", "(Lw9/a;)V", "", "ignoreCache", "", "queryRecentlyPlayed", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "response", "appendLibraryAttributesForLibraryItems", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "LM6/d;", "entityToItemInfoMap", "queryAndAppendArtworkUrls", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "itemInfos", "", "cloudIdToEntityMap", "queryAndAppendLibraryAttributes", "(Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitForMediaLibrary", "()V", "waitForMediaLibraryInitialization", "entity", "getCloudIdFromEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "getData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshAndGetData", "getDataFromCache", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "invalidate", "Lw9/a;", "data", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;", "cacheState", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;", "LAh/b;", "libraryCreationDisposable", "LAh/b;", "libraryStateDisposable", "LZj/a;", "queryMutex", "LZj/a;", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RecentlyPlayedCache {
        private volatile CacheState cacheState;
        private MediaApiResponse data;
        private Ah.b libraryCreationDisposable;
        private Ah.b libraryStateDisposable;
        private final InterfaceC6589a mediaApi;
        private final Zj.a queryMutex;
        private static final String TAG = RecentlyPlayedCache.class.getSimpleName();
        private static final Map<String, String> QUERY_PARAMS = H.s(new Pair("limit", "20"), new Pair("types", "albums,playlists,library-albums,library-playlists,stations"));

        public RecentlyPlayedCache(InterfaceC6589a mediaApi) {
            l.g(mediaApi, "mediaApi");
            this.mediaApi = mediaApi;
            this.cacheState = CacheState.INVALID;
            this.queryMutex = d.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:27:0x0076  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00cc, code lost:
        
            if (r12.queryAndAppendLibraryAttributes(r6, r2, r0) == r1) goto L49;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object appendLibraryAttributesForLibraryItems(com.apple.android.music.mediaapi.repository.MediaApiResponse r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
            /*
                Method dump skipped, instruction units count: 213
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.appendLibraryAttributesForLibraryItems(com.apple.android.music.mediaapi.repository.MediaApiResponse, kotlin.coroutines.Continuation):java.lang.Object");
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
        public final Object queryAndAppendArtworkUrls(Map<MediaEntity, M6.d> map, Continuation<? super Unit> continuation) {
            WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1 widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1;
            Map<MediaEntity, M6.d> map2;
            if (continuation instanceof WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1) {
                widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1 = (WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1) continuation;
                int i10 = widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1 = new WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1(this, continuation);
                }
            } else {
                widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1 = new WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1(this, continuation);
            }
            Object objC = widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1.result;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1.label;
            if (i11 == 0) {
                r.b(objC);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null) {
                    com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                    if (aVar2.r()) {
                        m<p434v6.a> mVarQ = aVar2.q(v.M0(map.values()));
                        c cVar = new c();
                        widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1.L$0 = map;
                        widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1.label = 1;
                        objC = j.c(mVarQ, cVar, widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1);
                        if (objC == aVar) {
                            return aVar;
                        }
                        map2 = map;
                    }
                }
                return Unit.f62964a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map2 = (Map) widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1.L$0;
            r.b(objC);
            p434v6.a aVar3 = (p434v6.a) objC;
            if (aVar3 == null) {
                return Unit.f62964a;
            }
            for (Map.Entry<MediaEntity, M6.d> entry : map2.entrySet()) {
                Vector<p434v6.a.C0853a> vectorA = aVar3.a(entry.getValue());
                if (vectorA == null || vectorA.isEmpty()) {
                    K.c(Log.w(TAG, entry.getKey().getTitle() + " doesn't have artworkInfo in ML"));
                } else {
                    Attributes attributes = entry.getKey().getAttributes();
                    Artwork artwork = attributes != null ? attributes.getArtwork() : null;
                    Attributes attributes2 = entry.getKey().getAttributes();
                    if (attributes2 != null) {
                        attributes2.setArtwork(new Artwork(artwork != null ? artwork.getWidth() : null, artwork != null ? artwork.getHeight() : null, vectorA.get(0).f77396b, artwork != null ? artwork.getBgColor() : null, artwork != null ? artwork.getTextColor1() : null, artwork != null ? artwork.getTextColor2() : null, artwork != null ? artwork.getTextColor3() : null, artwork != null ? artwork.getTextColor4() : null, artwork != null ? artwork.getImageTraits() : null, artwork != null ? artwork.getTextGradient() : null, artwork != null ? artwork.getGradient() : null, (Artwork) null, (Artwork) null, (Boolean) null, (String[]) null, 30720, (C5263g) null));
                    }
                }
            }
            return Unit.f62964a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p434v6.a queryAndAppendArtworkUrls$lambda$4(Throwable it) {
            l.g(it, "it");
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object queryAndAppendLibraryAttributes(List<? extends M6.d> list, Map<String, MediaEntity> map, Continuation<? super Unit> continuation) {
            WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1 widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1;
            MediaEntity[] data;
            MediaEntity mediaEntity;
            if (continuation instanceof WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1) {
                widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1 = (WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1) continuation;
                int i10 = widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1 = new WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1(this, continuation);
                }
            } else {
                widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1 = new WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1(this, continuation);
            }
            Object objB = widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1.result;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1.label;
            try {
                if (i11 == 0) {
                    r.b(objB);
                    MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                    if (mediaLibraryD0 != null) {
                        com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                        if (aVar2.r()) {
                            m<com.apple.android.medialibrary.results.l> mVarD = aVar2.D(list, new i.a().a());
                            widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1.L$0 = map;
                            widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1.label = 1;
                            objB = j.b(mVarD, widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1);
                            if (objB == aVar) {
                                return aVar;
                            }
                        }
                    }
                    return Unit.f62964a;
                }
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = (Map) widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1.L$0;
                r.b(objB);
                com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objB;
                l.d(lVar);
                try {
                    MediaApiResponse mediaApiResponseP = G.p(lVar, false, null, 6);
                    if (mediaApiResponseP != null && (data = mediaApiResponseP.getData()) != null) {
                        for (MediaEntity mediaEntity2 : data) {
                            LibraryAttributes libraryAttributes = mediaEntity2.getLibraryAttributes();
                            String universalCloudId = libraryAttributes != null ? libraryAttributes.getUniversalCloudId() : null;
                            if (universalCloudId != null && (mediaEntity = map.get(universalCloudId)) != null) {
                                mediaEntity.setLibraryAttributes(mediaEntity2.getLibraryAttributes());
                            }
                        }
                    }
                    return Unit.f62964a;
                } finally {
                    lVar.release();
                }
            } catch (Exception unused) {
                C1727u0.i(widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1.getContext());
                return Unit.f62964a;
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
            WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1 widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;
            ?? r10;
            ?? r11;
            ?? r12;
            ?? r13;
            CacheState cacheState;
            RecentlyPlayedCache recentlyPlayedCache;
            RecentlyPlayedCache recentlyPlayedCache2;
            ?? r14;
            if (continuation instanceof WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1) {
                widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1 = (WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1) continuation;
                int i10 = widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1 = new WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1(this, continuation);
                }
            } else {
                widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1 = new WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1(this, continuation);
            }
            Object objB = widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.result;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.label;
            MediaApiResponse mediaApiResponse = null;
            try {
                if (i11 != 0) {
                    if (i11 == 1) {
                        RecentlyPlayedCache recentlyPlayedCache3 = (RecentlyPlayedCache) widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.L$2;
                        RecentlyPlayedCache recentlyPlayedCache4 = (RecentlyPlayedCache) widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.L$1;
                        RecentlyPlayedCache recentlyPlayedCache5 = (RecentlyPlayedCache) widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.L$0;
                        r.b(objB);
                        recentlyPlayedCache = recentlyPlayedCache5;
                        r14 = recentlyPlayedCache3;
                        recentlyPlayedCache2 = recentlyPlayedCache4;
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        RecentlyPlayedCache recentlyPlayedCache6 = (RecentlyPlayedCache) widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.L$3;
                        MediaApiResponse mediaApiResponse2 = (MediaApiResponse) widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.L$1;
                        RecentlyPlayedCache recentlyPlayedCache7 = (RecentlyPlayedCache) widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.L$0;
                        r.b(objB);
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
                    return Unit.f62964a;
                }
                r.b(objB);
                Objects.toString(this.cacheState);
                waitForMediaLibrary();
                this.cacheState = CacheState.REFRESH_IN_PROGRESS;
                try {
                    InterfaceC6589a interfaceC6589a = this.mediaApi;
                    Map<String, String> map = QUERY_PARAMS;
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.L$0 = this;
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.L$1 = this;
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.L$2 = this;
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.label = 1;
                    objB = interfaceC6589a.B(map, z10, widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1);
                    if (objB != aVar) {
                        RecentlyPlayedCache recentlyPlayedCache8 = this;
                        recentlyPlayedCache = recentlyPlayedCache8;
                        this = this;
                        recentlyPlayedCache2 = recentlyPlayedCache8;
                    }
                    return aVar;
                } catch (Exception unused) {
                    r11 = this;
                    this = this;
                    C1727u0.i(widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.getContext());
                    r13 = r11;
                    r12 = r10;
                }
                MediaApiResponse mediaApiResponse3 = (MediaApiResponse) objB;
                r13 = recentlyPlayedCache;
                r12 = r14;
                if (mediaApiResponse3 != null) {
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.L$0 = recentlyPlayedCache;
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.L$1 = mediaApiResponse3;
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.L$2 = recentlyPlayedCache2;
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.L$3 = r14;
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1.label = 2;
                    if (recentlyPlayedCache.appendLibraryAttributesForLibraryItems(mediaApiResponse3, widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1) != aVar) {
                        mediaApiResponse = mediaApiResponse3;
                        r13 = recentlyPlayedCache;
                        r12 = r14;
                    }
                    return aVar;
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
            return Unit.f62964a;
        }

        private final void waitForMediaLibrary() {
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).r()) {
                Kh.j jVarF = com.apple.android.medialibrary.library.a.f37767F.f(new h() { // from class: com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$1
                    @Override // Dh.h
                    public final boolean test(Boolean bool) {
                        l.d(bool);
                        return bool.booleanValue();
                    }
                });
                TimeUnit timeUnit = TimeUnit.SECONDS;
                Hh.i iVarJ = jVarF.o(10L).j(new e() { // from class: com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$2
                    @Override // Dh.e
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
                }, new e() { // from class: com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$3
                    @Override // Dh.e
                    public final void accept(Throwable th2) {
                        String unused = WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.TAG;
                        Objects.toString(th2);
                    }
                });
                this.libraryCreationDisposable = iVarJ;
                Eh.b.a(iVarJ);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void waitForMediaLibraryInitialization() {
            final MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            l.d(mediaLibraryD0);
            Kh.j jVarF = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37786p.f(new h() { // from class: com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$1
                @Override // Dh.h
                public final boolean test(MediaLibrary.MediaLibraryState it) {
                    l.g(it, "it");
                    return mediaLibraryD0.r() || mediaLibraryD0.isReady();
                }
            });
            TimeUnit timeUnit = TimeUnit.SECONDS;
            Hh.i iVarJ = jVarF.o(10L).j(new e() { // from class: com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$2
                @Override // Dh.e
                public final void accept(MediaLibrary.MediaLibraryState libraryState) {
                    l.g(libraryState, "libraryState");
                    if (mediaLibraryD0.r()) {
                        String unused = WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.TAG;
                        libraryState.toString();
                    } else {
                        String unused2 = WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.TAG;
                        libraryState.toString();
                    }
                }
            }, new e() { // from class: com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$3
                @Override // Dh.e
                public final void accept(Throwable th2) {
                    String unused = WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.TAG;
                    Objects.toString(th2);
                }
            });
            this.libraryStateDisposable = iVarJ;
            Eh.b.a(iVarJ);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object getData(Continuation<? super MediaApiResponse> continuation) throws Throwable {
            WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1 widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;
            Zj.a aVar;
            RecentlyPlayedCache recentlyPlayedCache;
            Zj.a aVar2;
            Throwable th2;
            if (continuation instanceof WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1) {
                widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1 = (WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1) continuation;
                int i10 = widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1 = new WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1(this, continuation);
                }
            } else {
                widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1 = new WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1(this, continuation);
            }
            Object obj = widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1.result;
            p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1.label;
            try {
                if (i11 == 0) {
                    r.b(obj);
                    aVar = this.queryMutex;
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1.L$0 = this;
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1.L$1 = aVar;
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1.label = 1;
                    if (aVar.a(widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1) != aVar3) {
                    }
                    return aVar3;
                }
                if (i11 == 1) {
                    Zj.a aVar4 = (Zj.a) widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1.L$1;
                    RecentlyPlayedCache recentlyPlayedCache2 = (RecentlyPlayedCache) widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1.L$0;
                    r.b(obj);
                    aVar = aVar4;
                    this = recentlyPlayedCache2;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (Zj.a) widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1.L$1;
                    recentlyPlayedCache = (RecentlyPlayedCache) widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1.L$0;
                    try {
                        r.b(obj);
                    } catch (Throwable th3) {
                        th2 = th3;
                        aVar2.b(null);
                        throw th2;
                    }
                }
                aVar = aVar2;
                this = recentlyPlayedCache;
                MediaApiResponse mediaApiResponse = this.data;
                aVar.b(null);
                return mediaApiResponse;
                String str = TAG;
                this.cacheState.name();
                if (this.cacheState != CacheState.VALID) {
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1.L$0 = this;
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1.L$1 = aVar;
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1.label = 2;
                    if (this.queryRecentlyPlayed(false, widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1) != aVar3) {
                        recentlyPlayedCache = this;
                        aVar2 = aVar;
                        aVar = aVar2;
                        this = recentlyPlayedCache;
                    }
                    return aVar3;
                }
                K.c(Log.i(str, "getData(), data is valid. returning"));
                MediaApiResponse mediaApiResponse2 = this.data;
                aVar.b(null);
                return mediaApiResponse2;
            } catch (Throwable th4) {
                Zj.a aVar5 = aVar;
                th2 = th4;
                aVar2 = aVar5;
                aVar2.b(null);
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
            Ah.b bVar = this.libraryStateDisposable;
            if (bVar != null) {
                bVar.dispose();
            }
            Ah.b bVar2 = this.libraryCreationDisposable;
            if (bVar2 != null) {
                bVar2.dispose();
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object refreshAndGetData(Continuation<? super MediaApiResponse> continuation) throws Throwable {
            WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1 widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;
            Zj.a aVar;
            Throwable th2;
            Zj.a aVar2;
            RecentlyPlayedCache recentlyPlayedCache;
            if (continuation instanceof WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1) {
                widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1 = (WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1) continuation;
                int i10 = widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1 = new WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1(this, continuation);
                }
            } else {
                widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1 = new WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1(this, continuation);
            }
            Object obj = widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1.result;
            p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1.label;
            try {
                if (i11 == 0) {
                    r.b(obj);
                    aVar = this.queryMutex;
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1.L$0 = this;
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1.L$1 = aVar;
                    widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1.label = 1;
                    if (aVar.a(widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1) != aVar3) {
                    }
                    return aVar3;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (Zj.a) widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1.L$1;
                    recentlyPlayedCache = (RecentlyPlayedCache) widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1.L$0;
                    try {
                        r.b(obj);
                        MediaApiResponse mediaApiResponse = recentlyPlayedCache.data;
                        aVar2.b(null);
                        return mediaApiResponse;
                    } catch (Throwable th3) {
                        th2 = th3;
                        aVar2.b(null);
                        throw th2;
                    }
                }
                Zj.a aVar4 = (Zj.a) widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1.L$1;
                RecentlyPlayedCache recentlyPlayedCache2 = (RecentlyPlayedCache) widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1.L$0;
                r.b(obj);
                aVar = aVar4;
                this = recentlyPlayedCache2;
                this.cacheState.name();
                widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1.L$0 = this;
                widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1.L$1 = aVar;
                widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1.label = 2;
                if (this.queryRecentlyPlayed(true, widgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1) != aVar3) {
                    recentlyPlayedCache = this;
                    aVar2 = aVar;
                    MediaApiResponse mediaApiResponse2 = recentlyPlayedCache.data;
                    aVar2.b(null);
                    return mediaApiResponse2;
                }
                return aVar3;
            } catch (Throwable th4) {
                Zj.a aVar5 = aVar;
                th2 = th4;
                aVar2 = aVar5;
                aVar2.b(null);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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

    public WidgetRecommendationsRepositoryImpl(InterfaceC6589a mediaApi) {
        l.g(mediaApi, "mediaApi");
        this.mediaApi = mediaApi;
        this.recentlyPlayedCache = new RecentlyPlayedCache(mediaApi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object queryRecommendationModules(RecommendationType recommendationType, Map<String, String> map, Continuation<? super MediaApiResponse> continuation) {
        InterfaceC6589a interfaceC6589a = this.mediaApi;
        LinkedHashMap linkedHashMapB = H.B(map);
        linkedHashMapB.put("modules", recommendationType.getModuleName());
        linkedHashMapB.put("platform", "android");
        linkedHashMapB.put("timezone", G.f());
        return interfaceC6589a.S(linkedHashMapB, continuation);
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
        return this.mediaApi.F(map, continuation);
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
