package com.apple.android.music.mediaapi.repository;

import F6.o;
import G6.h;
import G6.j;
import N6.g;
import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.K;
import Nj.Y;
import Oh.d;
import Qj.i0;
import Qj.n0;
import Qj.o0;
import Qj.q0;
import android.util.Log;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.l;
import com.apple.android.medialibrary.results.n;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.ErrorMeta;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p020ai.r;
import p042bi.v;
import p150gi.e;
import p150gi.i;
import p242la.C5335f0;
import p308oi.p;
import p455w9.InterfaceC6589a;
import p515z9.f;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 f2\u00020\u0001:\u0001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J?\u0010\u0018\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010\u001f\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0012H\u0016¢\u0006\u0004\b'\u0010\"J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016¢\u0006\u0004\b,\u0010+J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016¢\u0006\u0004\b-\u0010+J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020.0(H\u0016¢\u0006\u0004\b/\u0010+J\u000f\u00100\u001a\u00020\u0012H\u0016¢\u0006\u0004\b0\u0010\"J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0012H\u0002¢\u0006\u0004\b6\u0010\"J\u0017\u00108\u001a\u00020\u00122\u0006\u00107\u001a\u00020.H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00122\u0006\u00107\u001a\u00020)H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00122\u0006\u00107\u001a\u00020)H\u0002¢\u0006\u0004\b<\u0010;J3\u0010:\u001a\u00020\u00122\b\u0010=\u001a\u0004\u0018\u00010)2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b:\u0010>J\u0019\u0010?\u001a\u0002032\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b?\u0010@J+\u0010A\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bA\u0010BR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010FR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010G\u001a\u0004\bH\u0010IR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010JR\u001c\u0010L\u001a\b\u0012\u0004\u0012\u00020#0K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010PR\u0014\u0010T\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010V\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010JR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020)0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020.0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010YR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020.0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010[R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020)0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010YR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010[R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020)0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010YR\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010[R\u0018\u0010b\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010PR\u0018\u0010c\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010PR\u0018\u0010d\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010PR\u0018\u0010e\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010P¨\u0006g"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "searchSessionType", "Lw9/a;", "mediaApi", "LNj/G;", "scope", "<init>", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;Lw9/a;LNj/G;)V", "", "currentSearchQueryPattern", "()Ljava/lang/String;", "searchTerm", "LN6/g;", "mediaLibraryQueryParams", "Lcom/apple/android/medialibrary/library/MediaLibrary$e;", "entityType", "", "searchLibrary", "(Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/MediaLibrary$e;)V", "", "storeQueryParams", "socialQueryParams", "searchStoreWithSocial", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "Lz9/f;", "sectionType", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;", "catalogueType", "queryParams", "searchCatalogue", "(Ljava/lang/String;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Ljava/util/Map;)V", "getRecentlySearched", "()V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "addRecentlySearched", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "clearRecentlySearched", "LQj/n0;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "searchRecentlySearchedSharedFlow", "()LQj/n0;", "searchResultsResponseSharedFlow", "searchResultsLoadMoreResponseSharedFlow", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "searchResultsHintsResponseSharedFlow", "cancelAllSearches", "", "contentType", "", "queryEntityForContentType", "(I)Z", "postRecentlySearchedValue", "response", "postHintsSearchValue", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;)V", "postSearchCatalogueResults", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V", "postSearchCatalogueLoadMoreResults", "searchResults", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;)V", "getContentTypeToLookInML", "(Ljava/lang/Integer;)Z", "searchCatalogueHints", "(Ljava/lang/String;Ljava/util/Map;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "getSearchSessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "Lw9/a;", "LNj/G;", "getScope", "()LNj/G;", "Ljava/lang/String;", "", "recentlySearchedList", "Ljava/util/List;", "LNj/r0;", "genericStoreJob", "LNj/r0;", "storeHintsJob", "libraryResultsJob", "Ls9/c;", "mediaApiSharedPreferences", "Ls9/c;", "lastSearchedTerm", "LQj/i0;", "recentlySearchedEvents", "LQj/i0;", "recentSearchedSharedFlow", "LQj/n0;", "hintsSearchEvents", "hintsSearchSharedFlow", "searchResultsEvents", "searchResultsSharedFlow", "searchResultsLoadMoreEvents", "searchResultsLoadMoreSharedFlow", "postHintsSearchJob", "postRecentlySearchedJob", "searchResultsJob", "searchResultsLoadMoreJob", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaApiSearchSessionImpl implements MediaApiSearchSession {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "MediaApiSearchSessionImpl";
    private String currentSearchQueryPattern;
    private InterfaceC1721r0 genericStoreJob;
    private final i0<MediaApiSearchHintsResponse> hintsSearchEvents;
    private final n0<MediaApiSearchHintsResponse> hintsSearchSharedFlow;
    private String lastSearchedTerm;
    private InterfaceC1721r0 libraryResultsJob;
    private final InterfaceC6589a mediaApi;
    private final p380s9.c mediaApiSharedPreferences;
    private InterfaceC1721r0 postHintsSearchJob;
    private InterfaceC1721r0 postRecentlySearchedJob;
    private final n0<MediaApiSearchResultsResponse> recentSearchedSharedFlow;
    private final i0<MediaApiSearchResultsResponse> recentlySearchedEvents;
    private List<MediaEntity> recentlySearchedList;
    private final G scope;
    private final i0<MediaApiSearchResultsResponse> searchResultsEvents;
    private InterfaceC1721r0 searchResultsJob;
    private final i0<MediaApiSearchResultsResponse> searchResultsLoadMoreEvents;
    private InterfaceC1721r0 searchResultsLoadMoreJob;
    private final n0<MediaApiSearchResultsResponse> searchResultsLoadMoreSharedFlow;
    private final n0<MediaApiSearchResultsResponse> searchResultsSharedFlow;
    private final MediaApiRepository.SearchSessionType searchSessionType;
    private InterfaceC1721r0 storeHintsJob;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion;", "", "<init>", "()V", "Lcom/apple/android/medialibrary/results/n;", "searchQueryResults", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "transformSearchResultsToMediaApi", "(Lcom/apple/android/medialibrary/results/n;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[l.a.values().length];
                try {
                    iArr[l.a.ITEMS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[l.a.ALBUMS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[l.a.PLAYLISTS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[l.a.ARTISTS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[l.a.GENRES.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[l.a.COMPOSERS.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[l.a.ENTITIES.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[l.a.COLLECTION.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v3, types: [int] */
        /* JADX WARN: Type inference failed for: r3v5 */
        /* JADX WARN: Type inference failed for: r3v6 */
        public final SearchResultsResponse transformSearchResultsToMediaApi(n searchQueryResults) {
            int i10;
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse;
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse2;
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse3;
            List<MediaEntity> data;
            List<MediaEntity> data2;
            List<MediaEntity> data3;
            List<MediaEntity> data4;
            MediaEntity[] data5;
            MediaEntity[] data6;
            n searchQueryResults2 = searchQueryResults;
            kotlin.jvm.internal.l.g(searchQueryResults2, "searchQueryResults");
            SearchResultsResponse searchResultsResponse = new SearchResultsResponse();
            SVQueryResultsNativeVector sVQueryResultsNativeVector = searchQueryResults2.f37832b;
            boolean z10 = false;
            int size = sVQueryResultsNativeVector != null ? (int) sVQueryResultsNativeVector.size() : 0;
            int i11 = 0;
            while (i11 < size) {
                l lVarA = searchQueryResults2.a(i11);
                if (lVarA != null) {
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse4 = null;
                    MediaApiResponse mediaApiResponseP = C9.G.p(lVarA, z10, null, 6);
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse5 = new SearchResultsResponse.SearchSectionResultResponse((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C5263g) null);
                    searchSectionResultResponse5.setData((mediaApiResponseP == null || (data6 = mediaApiResponseP.getData()) == null) ? null : C5335f0.d(data6));
                    String unused = MediaApiSearchSessionImpl.TAG;
                    lVarA.getItemCount();
                    if (mediaApiResponseP != null) {
                        mediaApiResponseP.getData();
                    }
                    l.a aVar = lVarA.f37825a;
                    Objects.toString(aVar);
                    Objects.toString(aVar);
                    switch (aVar == null ? -1 : WhenMappings.$EnumSwitchMapping$0[aVar.ordinal()]) {
                        case 1:
                            if (mediaApiResponseP == null || (data5 = mediaApiResponseP.getData()) == null) {
                                i10 = size;
                                searchSectionResultResponse = null;
                                searchSectionResultResponse2 = null;
                                searchSectionResultResponse3 = null;
                            } else {
                                int length = data5.length;
                                searchSectionResultResponse = null;
                                searchSectionResultResponse2 = null;
                                searchSectionResultResponse3 = null;
                                ArrayList arrayList = null;
                                ArrayList arrayList2 = null;
                                ArrayList arrayList3 = null;
                                ArrayList arrayList4 = null;
                                for (?? r10 = z10; r10 < length; r10++) {
                                    MediaEntity mediaEntity = data5[r10];
                                    int contentType = mediaEntity.getContentType();
                                    int i12 = size;
                                    if (contentType == 1) {
                                        if (searchSectionResultResponse4 == null) {
                                            searchSectionResultResponse4 = new SearchResultsResponse.SearchSectionResultResponse((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C5263g) null);
                                        }
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        searchSectionResultResponse4.setData(arrayList);
                                        arrayList.add(mediaEntity);
                                    } else if (contentType == 2) {
                                        if (searchSectionResultResponse == null) {
                                            searchSectionResultResponse = new SearchResultsResponse.SearchSectionResultResponse((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C5263g) null);
                                        }
                                        if (arrayList2 == null) {
                                            arrayList2 = new ArrayList();
                                        }
                                        searchSectionResultResponse.setData(arrayList2);
                                        arrayList2.add(mediaEntity);
                                    } else if (contentType == 27) {
                                        if (searchSectionResultResponse2 == null) {
                                            searchSectionResultResponse2 = new SearchResultsResponse.SearchSectionResultResponse((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C5263g) null);
                                        }
                                        if (arrayList3 == null) {
                                            arrayList3 = new ArrayList();
                                        }
                                        searchSectionResultResponse2.setData(arrayList3);
                                        arrayList3.add(mediaEntity);
                                    } else if (contentType == 30) {
                                        if (searchSectionResultResponse3 == null) {
                                            searchSectionResultResponse3 = new SearchResultsResponse.SearchSectionResultResponse((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C5263g) null);
                                        }
                                        if (arrayList4 == null) {
                                            arrayList4 = new ArrayList();
                                        }
                                        ArrayList arrayList5 = arrayList4;
                                        searchSectionResultResponse3.setData(arrayList5);
                                        arrayList5.add(mediaEntity);
                                        arrayList4 = arrayList5;
                                    }
                                    size = i12;
                                }
                                i10 = size;
                            }
                            if (searchSectionResultResponse4 != null && (data4 = searchSectionResultResponse4.getData()) != null && (!data4.isEmpty())) {
                                searchResultsResponse.setSong(searchSectionResultResponse4);
                            }
                            if (searchSectionResultResponse != null && (data3 = searchSectionResultResponse.getData()) != null && (!data3.isEmpty())) {
                                searchResultsResponse.setMusic_video(searchSectionResultResponse);
                            }
                            if (searchSectionResultResponse2 != null && (data2 = searchSectionResultResponse2.getData()) != null && (!data2.isEmpty())) {
                                searchResultsResponse.setEpisode(searchSectionResultResponse2);
                            }
                            if (searchSectionResultResponse3 != null && (data = searchSectionResultResponse3.getData()) != null && (!data.isEmpty())) {
                                searchResultsResponse.setTv_movies(searchSectionResultResponse3);
                            }
                            break;
                        case 2:
                            searchResultsResponse.setAlbum(searchSectionResultResponse5);
                            i10 = size;
                            break;
                        case 3:
                            searchResultsResponse.setPlaylist(searchSectionResultResponse5);
                            i10 = size;
                            break;
                        case 4:
                            searchResultsResponse.setArtist(searchSectionResultResponse5);
                            i10 = size;
                            break;
                        case 5:
                            searchResultsResponse.setGenre(searchSectionResultResponse5);
                            i10 = size;
                            break;
                        case 6:
                            searchResultsResponse.setComposer(searchSectionResultResponse5);
                            i10 = size;
                            break;
                        case 7:
                            searchResultsResponse.setTop(searchSectionResultResponse5);
                            i10 = size;
                            break;
                        case 8:
                            i10 = size;
                            break;
                        default:
                            String unused2 = MediaApiSearchSessionImpl.TAG;
                            Objects.toString(aVar);
                            i10 = size;
                            break;
                    }
                    lVarA.release();
                } else {
                    i10 = size;
                    String unused3 = MediaApiSearchSessionImpl.TAG;
                }
                i11++;
                searchQueryResults2 = searchQueryResults;
                size = i10;
                z10 = false;
            }
            return searchResultsResponse;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$getRecentlySearched$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$getRecentlySearched$1", f = "MediaApiSearchSessionImpl.kt", l = {BR.isPlaying, BR.isPlaylist}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiSearchSessionImpl.this.new AnonymousClass1(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00bc, code lost:
        
            if (r8 == r0) goto L29;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 242
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postHintsSearchValue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postHintsSearchValue$1", f = "MediaApiSearchSessionImpl.kt", l = {BR.negativeOptionDrawable}, m = "invokeSuspend")
    public static final class C38131 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaApiSearchHintsResponse $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38131(MediaApiSearchHintsResponse mediaApiSearchHintsResponse, Continuation<? super C38131> continuation) {
            super(2, continuation);
            this.$response = mediaApiSearchHintsResponse;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiSearchSessionImpl.this.new C38131(this.$response, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C38131) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                i0 i0Var = MediaApiSearchSessionImpl.this.hintsSearchEvents;
                MediaApiSearchHintsResponse mediaApiSearchHintsResponse = this.$response;
                this.label = 1;
                if (i0Var.emit(mediaApiSearchHintsResponse, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postRecentlySearchedValue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postRecentlySearchedValue$1", f = "MediaApiSearchSessionImpl.kt", l = {BR.message}, m = "invokeSuspend")
    public static final class C38141 extends i implements p<G, Continuation<? super Unit>, Object> {
        int label;

        public C38141(Continuation<? super C38141> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiSearchSessionImpl.this.new C38141(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C38141) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                MediaApiSearchResultsResponse mediaApiSearchResultsResponse = new MediaApiSearchResultsResponse();
                mediaApiSearchResultsResponse.setSearchSessionType(MediaApiRepository.SearchSessionType.RECENTLY);
                mediaApiSearchResultsResponse.setRecentlySearchedList(MediaApiSearchSessionImpl.this.recentlySearchedList);
                i0 i0Var = MediaApiSearchSessionImpl.this.recentlySearchedEvents;
                this.label = 1;
                if (i0Var.emit(mediaApiSearchResultsResponse, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1", f = "MediaApiSearchSessionImpl.kt", l = {321}, m = "invokeSuspend")
    public static final class C38151 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaApiSearchResultsResponse $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38151(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, Continuation<? super C38151> continuation) {
            super(2, continuation);
            this.$response = mediaApiSearchResultsResponse;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiSearchSessionImpl.this.new C38151(this.$response, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C38151) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                String unused = MediaApiSearchSessionImpl.TAG;
                i0 i0Var = MediaApiSearchSessionImpl.this.searchResultsLoadMoreEvents;
                MediaApiSearchResultsResponse mediaApiSearchResultsResponse = this.$response;
                this.label = 1;
                if (i0Var.emit(mediaApiSearchResultsResponse, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueResults$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueResults$1", f = "MediaApiSearchSessionImpl.kt", l = {BR.offline}, m = "invokeSuspend")
    public static final class C38161 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaApiSearchResultsResponse $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38161(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, Continuation<? super C38161> continuation) {
            super(2, continuation);
            this.$response = mediaApiSearchResultsResponse;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiSearchSessionImpl.this.new C38161(this.$response, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C38161) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                i0 i0Var = MediaApiSearchSessionImpl.this.searchResultsEvents;
                MediaApiSearchResultsResponse mediaApiSearchResultsResponse = this.$response;
                this.label = 1;
                if (i0Var.emit(mediaApiSearchResultsResponse, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogue$1", f = "MediaApiSearchSessionImpl.kt", l = {BR.initials, BR.invitee_first_name, BR.isActionDisabled, BR.isAddMusicMode}, m = "invokeSuspend")
    public static final class C38171 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaApiRepository.CATALOGUE_TYPE $catalogueType;
        final /* synthetic */ Map<String, String> $queryParams;
        final /* synthetic */ String $searchTerm;
        final /* synthetic */ f $sectionType;
        int label;
        final /* synthetic */ MediaApiSearchSessionImpl this$0;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogue$1$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[MediaApiRepository.CATALOGUE_TYPE.values().length];
                try {
                    iArr[MediaApiRepository.CATALOGUE_TYPE.STORE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MediaApiRepository.CATALOGUE_TYPE.SOCIAL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MediaApiRepository.CATALOGUE_TYPE.STATIONS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38171(MediaApiRepository.CATALOGUE_TYPE catalogue_type, MediaApiSearchSessionImpl mediaApiSearchSessionImpl, String str, Map<String, String> map, f fVar, Continuation<? super C38171> continuation) {
            super(2, continuation);
            this.$catalogueType = catalogue_type;
            this.this$0 = mediaApiSearchSessionImpl;
            this.$searchTerm = str;
            this.$queryParams = map;
            this.$sectionType = fVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C38171(this.$catalogueType, this.this$0, this.$searchTerm, this.$queryParams, this.$sectionType, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C38171) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
        
            if (r8 == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0084, code lost:
        
            if (r8 == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00ad, code lost:
        
            if (r8 == r0) goto L34;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2c
                if (r1 == r5) goto L27
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                p020ai.r.b(r8)
                goto L52
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1e:
                p020ai.r.b(r8)
                goto L87
            L22:
                p020ai.r.b(r8)
                goto Lb0
            L27:
                p020ai.r.b(r8)
                goto L9d
            L2c:
                p020ai.r.b(r8)
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r8 = r7.$catalogueType
                int[] r1 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38171.WhenMappings.$EnumSwitchMapping$0
                int r8 = r8.ordinal()
                r8 = r1[r8]
                if (r8 == r5) goto L8a
                if (r8 == r4) goto L74
                if (r8 != r3) goto L56
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r8 = r7.this$0
                w9.a r8 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getMediaApi$p(r8)
                java.lang.String r1 = r7.$searchTerm
                java.util.Map<java.lang.String, java.lang.String> r3 = r7.$queryParams
                r7.label = r2
                java.lang.Object r8 = r8.l(r7, r1, r3)
                if (r8 != r0) goto L52
                goto Laf
            L52:
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r8
            L54:
                r1 = r8
                goto Lb3
            L56:
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r8 = r7.$catalogueType
                java.util.Objects.toString(r8)
                java.lang.RuntimeException r8 = new java.lang.RuntimeException
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r7 = r7.$catalogueType
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Search Catalogue type not found or incorrect API "
                r0.<init>(r1)
                r0.append(r7)
                java.lang.String r7 = r0.toString()
                r8.<init>(r7)
                throw r8
            L74:
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r8 = r7.this$0
                w9.a r8 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getMediaApi$p(r8)
                java.lang.String r1 = r7.$searchTerm
                java.util.Map<java.lang.String, java.lang.String> r2 = r7.$queryParams
                r7.label = r3
                java.lang.Object r8 = r8.e0(r7, r1, r2)
                if (r8 != r0) goto L87
                goto Laf
            L87:
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r8
                goto L54
            L8a:
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r8 = r7.this$0
                w9.a r8 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getMediaApi$p(r8)
                java.lang.String r1 = r7.$searchTerm
                java.util.Map<java.lang.String, java.lang.String> r2 = r7.$queryParams
                r7.label = r5
                java.lang.Object r8 = r8.k0(r7, r1, r2)
                if (r8 != r0) goto L9d
                goto Laf
            L9d:
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r8
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion r1 = com.apple.android.music.mediaapi.repository.Search2Utils.INSTANCE
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r2 = r7.this$0
                Nj.G r2 = r2.getScope()
                r7.label = r4
                java.lang.Object r8 = r1.mergeStoreResultsWithLibrary(r8, r2, r7)
                if (r8 != r0) goto Lb0
            Laf:
                return r0
            Lb0:
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r8
                goto L54
            Lb3:
                if (r1 == 0) goto Lc2
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0 = r7.this$0
                z9.f r2 = r7.$sectionType
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r3 = r7.$catalogueType
                r6 = 0
                r4 = 0
                r5 = 8
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.postSearchCatalogueResults$default(r0, r1, r2, r3, r4, r5, r6)
            Lc2:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38171.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogueHints$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogueHints$1", f = "MediaApiSearchSessionImpl.kt", l = {531, 548, 555}, m = "invokeSuspend")
    public static final class C38181 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, String> $queryParams;
        final /* synthetic */ String $searchTerm;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38181(String str, Map<String, String> map, Continuation<? super C38181> continuation) {
            super(2, continuation);
            this.$searchTerm = str;
            this.$queryParams = map;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiSearchSessionImpl.this.new C38181(this.$searchTerm, this.$queryParams, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C38181) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:68:0x0165  */
        /* JADX WARN: Code duplicated, block: B:82:0x01da  */
        /* JADX WARN: Code duplicated, block: B:85:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:92:0x01f3  */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x0132, code lost:
        
            if (r3 == r1) goto L70;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x01ab, code lost:
        
            if (r3 == r1) goto L70;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v12 */
        /* JADX WARN: Type inference failed for: r9v13 */
        /* JADX WARN: Type inference failed for: r9v7 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x01ab -> B:71:0x01ae). Please report as a decompilation issue!!! */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 507
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38181.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchLibrary$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchLibrary$1", f = "MediaApiSearchSessionImpl.kt", l = {86}, m = "invokeSuspend")
    public static final class C38191 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaLibrary.e $entityType;
        final /* synthetic */ MediaApiSearchResultsResponse $mediaApiSearchResultsResponse;
        final /* synthetic */ g $mediaLibraryQueryParams;
        final /* synthetic */ String $searchTerm;
        long J$0;
        int label;
        final /* synthetic */ MediaApiSearchSessionImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38191(String str, g gVar, MediaLibrary.e eVar, MediaApiSearchResultsResponse mediaApiSearchResultsResponse, MediaApiSearchSessionImpl mediaApiSearchSessionImpl, Continuation<? super C38191> continuation) {
            super(2, continuation);
            this.$searchTerm = str;
            this.$mediaLibraryQueryParams = gVar;
            this.$entityType = eVar;
            this.$mediaApiSearchResultsResponse = mediaApiSearchResultsResponse;
            this.this$0 = mediaApiSearchSessionImpl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final n invokeSuspend$lambda$0(Throwable th2) {
            String unused = MediaApiSearchSessionImpl.TAG;
            return null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C38191(this.$searchTerm, this.$mediaLibraryQueryParams, this.$entityType, this.$mediaApiSearchResultsResponse, this.this$0, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C38191) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:41:0x0175  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            m mVarE;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                String unused = MediaApiSearchSessionImpl.TAG;
                Objects.toString(this.$mediaLibraryQueryParams);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null) {
                    String searchPattern = this.$searchTerm;
                    g params = this.$mediaLibraryQueryParams;
                    MediaLibrary.e entityType = this.$entityType;
                    com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                    if (aVar2.r()) {
                        SVMediaLibrary.SVMediaLibraryPtr library = aVar2.f37778g;
                        int i11 = o.f3942j;
                        kotlin.jvm.internal.l.g(library, "library");
                        kotlin.jvm.internal.l.g(searchPattern, "searchPattern");
                        kotlin.jvm.internal.l.g(params, "params");
                        E5.b idGenerator = aVar2.f37776e;
                        kotlin.jvm.internal.l.g(idGenerator, "idGenerator");
                        kotlin.jvm.internal.l.g(entityType, "entityType");
                        o oVar = new o(library, searchPattern, params, aVar2, ((AtomicInteger) idGenerator.f3194a).getAndIncrement(), entityType);
                        ExecutorService executorService = F6.n.f3939e;
                        Oh.o oVar2 = Wh.a.f25060a;
                        Mh.o oVarL = oVar.l(new d(executorService));
                        E6.a aVar3 = aVar2.f37775d;
                        mVarE = new Mh.g(new Mh.d(new Mh.f(oVarL, new G6.i(oVar, aVar3)), new h(oVar, aVar3)), new j(oVar, aVar3));
                    } else {
                        mVarE = m.e(new A6.b("searchForPattern error, state = " + aVar2.f37779h));
                    }
                } else {
                    mVarE = null;
                }
                a aVar4 = new a();
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                obj = p515z9.j.c(mVarE, aVar4, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            n nVar = (n) obj;
            if (nVar == null) {
                String unused2 = MediaApiSearchSessionImpl.TAG;
                MediaApiSearchResultsResponse mediaApiSearchResultsResponse = this.$mediaApiSearchResultsResponse;
                Error error = new Error((String) null, (Integer) null, (String) null, (String) null, (String) null, (ErrorMeta) null, 63, (C5263g) null);
                error.setTitle("Search For Pattern has failed");
                mediaApiSearchResultsResponse.setError(error);
                this.this$0.postSearchCatalogueResults(this.$mediaApiSearchResultsResponse);
                return Unit.f62964a;
            }
            SVQueryResultsNativeVector sVQueryResultsNativeVector = nVar.f37832b;
            if (sVQueryResultsNativeVector != null) {
                sVQueryResultsNativeVector.size();
            }
            System.currentTimeMillis();
            String unused3 = MediaApiSearchSessionImpl.TAG;
            String unused4 = this.this$0.lastSearchedTerm;
            String str = this.this$0.lastSearchedTerm;
            String str2 = nVar.f37831a;
            if (kotlin.jvm.internal.l.c(str2, str)) {
                String unused5 = MediaApiSearchSessionImpl.TAG;
                SearchResultsResponse searchResultsResponseTransformSearchResultsToMediaApi = MediaApiSearchSessionImpl.INSTANCE.transformSearchResultsToMediaApi(nVar);
                this.$mediaApiSearchResultsResponse.setSearchTerm(this.$searchTerm);
                this.$mediaApiSearchResultsResponse.setSearchSessionType(MediaApiRepository.SearchSessionType.LIBRARY);
                this.$mediaApiSearchResultsResponse.setResults(searchResultsResponseTransformSearchResultsToMediaApi);
                SVQueryResultsNativeVector sVQueryResultsNativeVector2 = nVar.f37832b;
                if (sVQueryResultsNativeVector2 != null) {
                    sVQueryResultsNativeVector2.clear();
                    nVar.f37832b.deallocate();
                    nVar.f37832b = null;
                }
                System.currentTimeMillis();
                String unused6 = MediaApiSearchSessionImpl.TAG;
                String unused7 = MediaApiSearchSessionImpl.TAG;
                InterfaceC1721r0 interfaceC1721r0 = this.this$0.libraryResultsJob;
                if (interfaceC1721r0 != null) {
                    interfaceC1721r0.isActive();
                }
                if (this.this$0.libraryResultsJob == null) {
                    K.c(Log.e(MediaApiSearchSessionImpl.TAG, "search job has ben cancelled"));
                } else {
                    InterfaceC1721r0 interfaceC1721r1 = this.this$0.libraryResultsJob;
                    Boolean boolValueOf = interfaceC1721r1 != null ? Boolean.valueOf(interfaceC1721r1.isActive()) : null;
                    kotlin.jvm.internal.l.d(boolValueOf);
                    if (boolValueOf.booleanValue()) {
                        String unused8 = MediaApiSearchSessionImpl.TAG;
                        this.this$0.postSearchCatalogueResults(this.$mediaApiSearchResultsResponse);
                        Unit unit = Unit.f62964a;
                    } else {
                        K.c(Log.e(MediaApiSearchSessionImpl.TAG, "search job has ben cancelled"));
                    }
                }
            } else {
                K.c(Log.e(MediaApiSearchSessionImpl.TAG, "Not processing old search results " + str2));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1", f = "MediaApiSearchSessionImpl.kt", l = {BR.heroBGColor, BR.heroImageUrl, BR.highlightScale}, m = "invokeSuspend")
    public static final class C38201 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $searchTerm;
        final /* synthetic */ Map<String, String> $socialQueryParams;
        final /* synthetic */ Map<String, String> $storeQueryParams;
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38201(String str, Map<String, String> map, Map<String, String> map2, Continuation<? super C38201> continuation) {
            super(2, continuation);
            this.$searchTerm = str;
            this.$storeQueryParams = map;
            this.$socialQueryParams = map2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C38201 c38201 = MediaApiSearchSessionImpl.this.new C38201(this.$searchTerm, this.$storeQueryParams, this.$socialQueryParams, continuation);
            c38201.L$0 = obj;
            return c38201;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C38201) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:53:0x010c  */
        /* JADX WARN: Code duplicated, block: B:62:0x0125  */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x0158, code lost:
        
            if (r14 == r0) goto L74;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 394
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38201.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public MediaApiSearchSessionImpl(MediaApiRepository.SearchSessionType searchSessionType, InterfaceC6589a mediaApi, G scope) {
        kotlin.jvm.internal.l.g(searchSessionType, "searchSessionType");
        kotlin.jvm.internal.l.g(mediaApi, "mediaApi");
        kotlin.jvm.internal.l.g(scope, "scope");
        this.searchSessionType = searchSessionType;
        this.mediaApi = mediaApi;
        this.scope = scope;
        this.currentSearchQueryPattern = "";
        this.recentlySearchedList = new ArrayList();
        this.mediaApiSharedPreferences = MediaApiRepositoryHolder.INSTANCE.getMediaApiSharedPreferences$SV_MediaApi_release();
        o0 o0VarB = q0.b(0, 0, null, 7);
        this.recentlySearchedEvents = o0VarB;
        this.recentSearchedSharedFlow = Q0.e(o0VarB);
        o0 o0VarB2 = q0.b(0, 0, null, 7);
        this.hintsSearchEvents = o0VarB2;
        this.hintsSearchSharedFlow = Q0.e(o0VarB2);
        o0 o0VarB3 = q0.b(0, 0, null, 7);
        this.searchResultsEvents = o0VarB3;
        this.searchResultsSharedFlow = Q0.e(o0VarB3);
        o0 o0VarB4 = q0.b(0, 0, null, 7);
        this.searchResultsLoadMoreEvents = o0VarB4;
        this.searchResultsLoadMoreSharedFlow = Q0.e(o0VarB4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getContentTypeToLookInML(Integer contentType) {
        if (contentType != null && contentType.intValue() == 6) {
            return true;
        }
        if (contentType != null && contentType.intValue() == 4) {
            return true;
        }
        if (contentType != null && contentType.intValue() == 3) {
            return true;
        }
        if (contentType != null && contentType.intValue() == 1) {
            return true;
        }
        if (contentType != null && contentType.intValue() == 27) {
            return true;
        }
        if (contentType != null && contentType.intValue() == 30) {
            return true;
        }
        return contentType != null && contentType.intValue() == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postHintsSearchValue(MediaApiSearchHintsResponse response) {
        InterfaceC1721r0 interfaceC1721r0;
        InterfaceC1721r0 interfaceC1721r1 = this.postHintsSearchJob;
        if (interfaceC1721r1 != null && interfaceC1721r1.isActive() && (interfaceC1721r0 = this.postHintsSearchJob) != null) {
            interfaceC1721r0.a(null);
        }
        this.postHintsSearchJob = C1699g.c(this.scope, null, null, new C38131(response, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postRecentlySearchedValue() {
        InterfaceC1721r0 interfaceC1721r0;
        InterfaceC1721r0 interfaceC1721r1 = this.postRecentlySearchedJob;
        if (interfaceC1721r1 != null && interfaceC1721r1.isActive() && (interfaceC1721r0 = this.postRecentlySearchedJob) != null) {
            interfaceC1721r0.a(null);
        }
        this.postRecentlySearchedJob = C1699g.c(this.scope, null, null, new C38141(null), 3);
    }

    private final void postSearchCatalogueLoadMoreResults(MediaApiSearchResultsResponse response) {
        InterfaceC1721r0 interfaceC1721r0;
        InterfaceC1721r0 interfaceC1721r1 = this.searchResultsLoadMoreJob;
        if (interfaceC1721r1 != null && interfaceC1721r1.isActive() && (interfaceC1721r0 = this.searchResultsLoadMoreJob) != null) {
            interfaceC1721r0.a(null);
        }
        this.searchResultsLoadMoreJob = C1699g.c(this.scope, null, null, new C38151(response, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postSearchCatalogueResults(MediaApiSearchResultsResponse response) {
        InterfaceC1721r0 interfaceC1721r0;
        InterfaceC1721r0 interfaceC1721r1 = this.searchResultsJob;
        if (interfaceC1721r1 != null && interfaceC1721r1.isActive() && (interfaceC1721r0 = this.searchResultsJob) != null) {
            interfaceC1721r0.a(null);
        }
        this.searchResultsJob = C1699g.c(this.scope, null, null, new C38161(response, null), 3);
    }

    public static /* synthetic */ void postSearchCatalogueResults$default(MediaApiSearchSessionImpl mediaApiSearchSessionImpl, MediaApiSearchResultsResponse mediaApiSearchResultsResponse, f fVar, MediaApiRepository.CATALOGUE_TYPE catalogue_type, MediaApiRepository.SearchSessionType searchSessionType, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            searchSessionType = MediaApiRepository.SearchSessionType.CATALOGUE;
        }
        mediaApiSearchSessionImpl.postSearchCatalogueResults(mediaApiSearchResultsResponse, fVar, catalogue_type, searchSessionType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean queryEntityForContentType(int contentType) {
        return contentType == 1 || contentType == 2 || contentType == 3 || contentType == 4 || contentType == 6 || contentType == 27 || contentType == 30;
    }

    private final void searchCatalogueHints(String searchTerm, Map<String, String> queryParams) {
        InterfaceC1721r0 interfaceC1721r0 = this.storeHintsJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        G g10 = this.scope;
        Xj.c cVar = Y.f13596a;
        this.storeHintsJob = C1699g.c(g10, Xj.b.f26480b, null, new C38181(searchTerm, queryParams, null), 2);
    }

    public static final SearchResultsResponse transformSearchResultsToMediaApi(n nVar) {
        return INSTANCE.transformSearchResultsToMediaApi(nVar);
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void addRecentlySearched(MediaEntity mediaEntity) {
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        p380s9.c cVar = this.mediaApiSharedPreferences;
        ArrayList arrayListE = cVar != null ? cVar.e() : new ArrayList();
        this.recentlySearchedList = arrayListE;
        if (arrayListE.isEmpty()) {
            this.recentlySearchedList = new ArrayList();
        }
        this.recentlySearchedList.size();
        if (!this.recentlySearchedList.isEmpty()) {
            List<MediaEntity> list = this.recentlySearchedList;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (kotlin.jvm.internal.l.c(((MediaEntity) obj).getId(), mediaEntity.getId())) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                this.recentlySearchedList.removeAll(arrayList);
            }
        }
        this.recentlySearchedList.add(0, mediaEntity);
        if (this.recentlySearchedList.size() > 20) {
            this.recentlySearchedList = v.O0(v.W(this.recentlySearchedList));
        }
        this.recentlySearchedList.size();
        p380s9.c cVar2 = this.mediaApiSharedPreferences;
        if (cVar2 != null) {
            cVar2.h(this.recentlySearchedList);
        }
        postRecentlySearchedValue();
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void cancelAllSearches() {
        InterfaceC1721r0 interfaceC1721r0;
        InterfaceC1721r0 interfaceC1721r1;
        InterfaceC1721r0 interfaceC1721r2;
        InterfaceC1721r0 interfaceC1721r3;
        InterfaceC1721r0 interfaceC1721r4 = this.genericStoreJob;
        if (interfaceC1721r4 != null) {
            interfaceC1721r4.a(null);
        }
        InterfaceC1721r0 interfaceC1721r5 = this.storeHintsJob;
        if (interfaceC1721r5 != null) {
            interfaceC1721r5.a(null);
        }
        InterfaceC1721r0 interfaceC1721r6 = this.libraryResultsJob;
        if (interfaceC1721r6 != null) {
            interfaceC1721r6.a(null);
        }
        InterfaceC1721r0 interfaceC1721r7 = this.postRecentlySearchedJob;
        if (interfaceC1721r7 != null && interfaceC1721r7.isActive() && (interfaceC1721r3 = this.postRecentlySearchedJob) != null) {
            interfaceC1721r3.a(null);
        }
        InterfaceC1721r0 interfaceC1721r8 = this.postHintsSearchJob;
        if (interfaceC1721r8 != null && interfaceC1721r8.isActive() && (interfaceC1721r2 = this.postHintsSearchJob) != null) {
            interfaceC1721r2.a(null);
        }
        InterfaceC1721r0 interfaceC1721r9 = this.searchResultsJob;
        if (interfaceC1721r9 != null && interfaceC1721r9.isActive() && (interfaceC1721r1 = this.searchResultsJob) != null) {
            interfaceC1721r1.a(null);
        }
        InterfaceC1721r0 interfaceC1721r10 = this.searchResultsLoadMoreJob;
        if (interfaceC1721r10 == null || !interfaceC1721r10.isActive() || (interfaceC1721r0 = this.searchResultsLoadMoreJob) == null) {
            return;
        }
        interfaceC1721r0.a(null);
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void clearRecentlySearched() {
        this.recentlySearchedList.clear();
        p380s9.c cVar = this.mediaApiSharedPreferences;
        if (cVar != null) {
            cVar.c();
        }
        postRecentlySearchedValue();
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    /* JADX INFO: renamed from: currentSearchQueryPattern, reason: from getter */
    public String getCurrentSearchQueryPattern() {
        return this.currentSearchQueryPattern;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void getRecentlySearched() {
        InterfaceC1721r0 interfaceC1721r0 = this.genericStoreJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        G g10 = this.scope;
        Xj.c cVar = Y.f13596a;
        this.genericStoreJob = C1699g.c(g10, Xj.b.f26480b, null, new AnonymousClass1(null), 2);
    }

    public final G getScope() {
        return this.scope;
    }

    public final MediaApiRepository.SearchSessionType getSearchSessionType() {
        return this.searchSessionType;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void searchCatalogue(String searchTerm, f sectionType, MediaApiRepository.CATALOGUE_TYPE catalogueType, Map<String, String> queryParams) {
        kotlin.jvm.internal.l.g(searchTerm, "searchTerm");
        kotlin.jvm.internal.l.g(sectionType, "sectionType");
        kotlin.jvm.internal.l.g(catalogueType, "catalogueType");
        kotlin.jvm.internal.l.g(queryParams, "queryParams");
        if (catalogueType == MediaApiRepository.CATALOGUE_TYPE.HINTS) {
            searchCatalogueHints(searchTerm, queryParams);
            return;
        }
        G g10 = this.scope;
        Xj.c cVar = Y.f13596a;
        this.genericStoreJob = C1699g.c(g10, Xj.b.f26480b, null, new C38171(catalogueType, this, searchTerm, queryParams, sectionType, null), 2);
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void searchLibrary(String searchTerm, g mediaLibraryQueryParams, MediaLibrary.e entityType) {
        kotlin.jvm.internal.l.g(searchTerm, "searchTerm");
        kotlin.jvm.internal.l.g(mediaLibraryQueryParams, "mediaLibraryQueryParams");
        kotlin.jvm.internal.l.g(entityType, "entityType");
        MediaApiSearchResultsResponse mediaApiSearchResultsResponse = new MediaApiSearchResultsResponse();
        Objects.toString(this.libraryResultsJob);
        InterfaceC1721r0 interfaceC1721r0 = this.libraryResultsJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.lastSearchedTerm = searchTerm;
        G g10 = this.scope;
        Xj.c cVar = Y.f13596a;
        this.libraryResultsJob = C1699g.c(g10, Xj.b.f26480b, null, new C38191(searchTerm, mediaLibraryQueryParams, entityType, mediaApiSearchResultsResponse, this, null), 2);
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public n0<MediaApiSearchResultsResponse> searchRecentlySearchedSharedFlow() {
        return this.recentSearchedSharedFlow;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public n0<MediaApiSearchHintsResponse> searchResultsHintsResponseSharedFlow() {
        return this.hintsSearchSharedFlow;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public n0<MediaApiSearchResultsResponse> searchResultsLoadMoreResponseSharedFlow() {
        return this.searchResultsLoadMoreSharedFlow;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public n0<MediaApiSearchResultsResponse> searchResultsResponseSharedFlow() {
        return this.searchResultsSharedFlow;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void searchStoreWithSocial(String searchTerm, Map<String, String> storeQueryParams, Map<String, String> socialQueryParams) {
        kotlin.jvm.internal.l.g(searchTerm, "searchTerm");
        kotlin.jvm.internal.l.g(storeQueryParams, "storeQueryParams");
        kotlin.jvm.internal.l.g(socialQueryParams, "socialQueryParams");
        G g10 = this.scope;
        Xj.c cVar = Y.f13596a;
        this.genericStoreJob = C1699g.c(g10, Xj.b.f26480b, null, new C38201(searchTerm, storeQueryParams, socialQueryParams, null), 2);
    }

    private final void postSearchCatalogueResults(MediaApiSearchResultsResponse searchResults, f sectionType, MediaApiRepository.CATALOGUE_TYPE catalogueType, MediaApiRepository.SearchSessionType searchSessionType) {
        if (searchResults != null) {
            searchResults.setSearchSessionType(searchSessionType);
        }
        if (searchResults != null) {
            searchResults.setSearchSessionCatalogueType(catalogueType);
        }
        if (searchResults != null) {
            searchResults.setSearchSectionType(sectionType);
        }
        if (searchResults != null) {
            postSearchCatalogueResults(searchResults);
        }
    }
}
