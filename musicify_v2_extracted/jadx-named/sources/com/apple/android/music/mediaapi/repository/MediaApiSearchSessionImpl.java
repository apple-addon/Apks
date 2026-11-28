package com.apple.android.music.mediaapi.repository;

import ai.C8541r;
import android.util.Log;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import bi.C10087z;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10527n;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.CanvasShelvesGroup;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.ErrorMeta;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p000A.C0001b;
import p006A6.C0076b;
import p053C9.C0582E;
import p053C9.C0584G;
import p067D1.C0767v;
import p093E5.C1000b;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p115F6.AbstractC1304n;
import p115F6.C1305o;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3761o;
import p280N6.InterfaceC3919g;
import p292Nj.C4060K;
import p292Nj.C4068O;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4066N;
import p292Nj.InterfaceC4124r0;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p355Qj.InterfaceC4869i0;
import p355Qj.InterfaceC4879n0;
import p475Wh.C7482a;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;
import p871s9.InterfaceC23132c;
import p929w9.InterfaceC24474a;
import p993z9.C25772j;
import p993z9.EnumC25768f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 f2\u00020\u0001:\u0001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J?\u0010\u0018\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010\u001f\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0012H\u0016¢\u0006\u0004\b'\u0010\"J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016¢\u0006\u0004\b,\u0010+J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016¢\u0006\u0004\b-\u0010+J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020.0(H\u0016¢\u0006\u0004\b/\u0010+J\u000f\u00100\u001a\u00020\u0012H\u0016¢\u0006\u0004\b0\u0010\"J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0012H\u0002¢\u0006\u0004\b6\u0010\"J\u0017\u00108\u001a\u00020\u00122\u0006\u00107\u001a\u00020.H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00122\u0006\u00107\u001a\u00020)H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00122\u0006\u00107\u001a\u00020)H\u0002¢\u0006\u0004\b<\u0010;J3\u0010:\u001a\u00020\u00122\b\u0010=\u001a\u0004\u0018\u00010)2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b:\u0010>J\u0019\u0010?\u001a\u0002032\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b?\u0010@J+\u0010A\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bA\u0010BR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010FR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010G\u001a\u0004\bH\u0010IR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010JR\u001c\u0010L\u001a\b\u0012\u0004\u0012\u00020#0K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010PR\u0014\u0010T\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010V\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010JR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020)0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020.0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010YR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020.0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010[R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020)0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010YR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010[R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020)0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010YR\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010[R\u0018\u0010b\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010PR\u0018\u0010c\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010PR\u0018\u0010d\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010PR\u0018\u0010e\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010P¨\u0006g"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "searchSessionType", "Lw9/a;", "mediaApi", "LNj/G;", "scope", "<init>", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;Lw9/a;LNj/G;)V", "", "currentSearchQueryPattern", "()Ljava/lang/String;", "searchTerm", "LN6/g;", "mediaLibraryQueryParams", "Lcom/apple/android/medialibrary/library/MediaLibrary$e;", "entityType", "", "searchLibrary", "(Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/MediaLibrary$e;)V", "", "storeQueryParams", "socialQueryParams", "searchStoreWithSocial", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "Lz9/f;", "sectionType", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;", "catalogueType", "queryParams", "searchCatalogue", "(Ljava/lang/String;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Ljava/util/Map;)V", "getRecentlySearched", "()V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "addRecentlySearched", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "clearRecentlySearched", "LQj/n0;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "searchRecentlySearchedSharedFlow", "()LQj/n0;", "searchResultsResponseSharedFlow", "searchResultsLoadMoreResponseSharedFlow", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "searchResultsHintsResponseSharedFlow", "cancelAllSearches", "", "contentType", "", "queryEntityForContentType", "(I)Z", "postRecentlySearchedValue", "response", "postHintsSearchValue", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;)V", "postSearchCatalogueResults", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V", "postSearchCatalogueLoadMoreResults", "searchResults", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;)V", "getContentTypeToLookInML", "(Ljava/lang/Integer;)Z", "searchCatalogueHints", "(Ljava/lang/String;Ljava/util/Map;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "getSearchSessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "Lw9/a;", "LNj/G;", "getScope", "()LNj/G;", "Ljava/lang/String;", "", "recentlySearchedList", "Ljava/util/List;", "LNj/r0;", "genericStoreJob", "LNj/r0;", "storeHintsJob", "libraryResultsJob", "Ls9/c;", "mediaApiSharedPreferences", "Ls9/c;", "lastSearchedTerm", "LQj/i0;", "recentlySearchedEvents", "LQj/i0;", "recentSearchedSharedFlow", "LQj/n0;", "hintsSearchEvents", "hintsSearchSharedFlow", "searchResultsEvents", "searchResultsSharedFlow", "searchResultsLoadMoreEvents", "searchResultsLoadMoreSharedFlow", "postHintsSearchJob", "postRecentlySearchedJob", "searchResultsJob", "searchResultsLoadMoreJob", "Companion", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaApiSearchSessionImpl implements MediaApiSearchSession {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "MediaApiSearchSessionImpl";
    private String currentSearchQueryPattern;
    private InterfaceC4124r0 genericStoreJob;
    private final InterfaceC4869i0<MediaApiSearchHintsResponse> hintsSearchEvents;
    private final InterfaceC4879n0<MediaApiSearchHintsResponse> hintsSearchSharedFlow;
    private String lastSearchedTerm;
    private InterfaceC4124r0 libraryResultsJob;
    private final InterfaceC24474a mediaApi;
    private final InterfaceC23132c mediaApiSharedPreferences;
    private InterfaceC4124r0 postHintsSearchJob;
    private InterfaceC4124r0 postRecentlySearchedJob;
    private final InterfaceC4879n0<MediaApiSearchResultsResponse> recentSearchedSharedFlow;
    private final InterfaceC4869i0<MediaApiSearchResultsResponse> recentlySearchedEvents;
    private List<MediaEntity> recentlySearchedList;
    private final InterfaceC4052G scope;
    private final InterfaceC4869i0<MediaApiSearchResultsResponse> searchResultsEvents;
    private InterfaceC4124r0 searchResultsJob;
    private final InterfaceC4869i0<MediaApiSearchResultsResponse> searchResultsLoadMoreEvents;
    private InterfaceC4124r0 searchResultsLoadMoreJob;
    private final InterfaceC4879n0<MediaApiSearchResultsResponse> searchResultsLoadMoreSharedFlow;
    private final InterfaceC4879n0<MediaApiSearchResultsResponse> searchResultsSharedFlow;
    private final MediaApiRepository.SearchSessionType searchSessionType;
    private InterfaceC4124r0 storeHintsJob;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion;", "", "<init>", "()V", "Lcom/apple/android/medialibrary/results/n;", "searchQueryResults", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "transformSearchResultsToMediaApi", "(Lcom/apple/android/medialibrary/results/n;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AbstractC10525l.a.values().length];
                try {
                    iArr[AbstractC10525l.a.ITEMS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AbstractC10525l.a.ALBUMS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AbstractC10525l.a.PLAYLISTS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AbstractC10525l.a.ARTISTS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AbstractC10525l.a.GENRES.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AbstractC10525l.a.COMPOSERS.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[AbstractC10525l.a.ENTITIES.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[AbstractC10525l.a.COLLECTION.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v3, types: [int] */
        /* JADX WARN: Type inference failed for: r3v5 */
        /* JADX WARN: Type inference failed for: r3v6 */
        public final SearchResultsResponse transformSearchResultsToMediaApi(C10527n searchQueryResults) {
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
            C10527n searchQueryResults2 = searchQueryResults;
            C19981l.m26525g(searchQueryResults2, "searchQueryResults");
            SearchResultsResponse searchResultsResponse = new SearchResultsResponse();
            SVQueryResultsNativeVector sVQueryResultsNativeVector = searchQueryResults2.f38427b;
            boolean z10 = false;
            int size = sVQueryResultsNativeVector != null ? (int) sVQueryResultsNativeVector.size() : 0;
            int i11 = 0;
            while (i11 < size) {
                AbstractC10525l abstractC10525lM15171a = searchQueryResults2.m15171a(i11);
                if (abstractC10525lM15171a != null) {
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse4 = null;
                    MediaApiResponse mediaApiResponseM1158p = C0584G.m1158p(abstractC10525lM15171a, z10, null, 6);
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse5 = new SearchResultsResponse.SearchSectionResultResponse((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C19976g) null);
                    searchSectionResultResponse5.setData((mediaApiResponseM1158p == null || (data6 = mediaApiResponseM1158p.getData()) == null) ? null : C20236f0.m26722d(data6));
                    String unused = MediaApiSearchSessionImpl.TAG;
                    abstractC10525lM15171a.getItemCount();
                    if (mediaApiResponseM1158p != null) {
                        mediaApiResponseM1158p.getData();
                    }
                    AbstractC10525l.a aVar = abstractC10525lM15171a.f38420a;
                    Objects.toString(aVar);
                    Objects.toString(aVar);
                    switch (aVar == null ? -1 : WhenMappings.$EnumSwitchMapping$0[aVar.ordinal()]) {
                        case 1:
                            if (mediaApiResponseM1158p == null || (data5 = mediaApiResponseM1158p.getData()) == null) {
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
                                            searchSectionResultResponse4 = new SearchResultsResponse.SearchSectionResultResponse((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C19976g) null);
                                        }
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        searchSectionResultResponse4.setData(arrayList);
                                        arrayList.add(mediaEntity);
                                    } else if (contentType == 2) {
                                        if (searchSectionResultResponse == null) {
                                            searchSectionResultResponse = new SearchResultsResponse.SearchSectionResultResponse((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C19976g) null);
                                        }
                                        if (arrayList2 == null) {
                                            arrayList2 = new ArrayList();
                                        }
                                        searchSectionResultResponse.setData(arrayList2);
                                        arrayList2.add(mediaEntity);
                                    } else if (contentType == 27) {
                                        if (searchSectionResultResponse2 == null) {
                                            searchSectionResultResponse2 = new SearchResultsResponse.SearchSectionResultResponse((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C19976g) null);
                                        }
                                        if (arrayList3 == null) {
                                            arrayList3 = new ArrayList();
                                        }
                                        searchSectionResultResponse2.setData(arrayList3);
                                        arrayList3.add(mediaEntity);
                                    } else if (contentType == 30) {
                                        if (searchSectionResultResponse3 == null) {
                                            searchSectionResultResponse3 = new SearchResultsResponse.SearchSectionResultResponse((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C19976g) null);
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
                    abstractC10525lM15171a.release();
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

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$getRecentlySearched$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$getRecentlySearched$1", m24904f = "MediaApiSearchSessionImpl.kt", m24905l = {C13449BR.isPlaying, C13449BR.isPlaylist}, m24906m = "invokeSuspend")
    public static final class C132681 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        int label;

        public C132681(Continuation<? super C132681> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiSearchSessionImpl.this.new C132681(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132681) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00bc, code lost:
        
            if (r8 == r0) goto L29;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                String unused = MediaApiSearchSessionImpl.TAG;
                MediaApiSearchSessionImpl.this.recentlySearchedList.size();
                if (mediaApiResponse != null) {
                    mediaApiResponse.getData();
                }
                MediaApiSearchSessionImpl.this.recentlySearchedList = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? new ArrayList() : C10075n.m14382p0(data);
                MediaApiSearchSessionImpl.this.postRecentlySearchedValue();
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            MediaApiSearchSessionImpl mediaApiSearchSessionImpl = MediaApiSearchSessionImpl.this;
            InterfaceC23132c interfaceC23132c = mediaApiSearchSessionImpl.mediaApiSharedPreferences;
            mediaApiSearchSessionImpl.recentlySearchedList = interfaceC23132c != null ? interfaceC23132c.mo27151e() : new ArrayList();
            String unused2 = MediaApiSearchSessionImpl.TAG;
            MediaApiSearchSessionImpl.this.recentlySearchedList.size();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            List<MediaEntity> list = MediaApiSearchSessionImpl.this.recentlySearchedList;
            MediaApiSearchSessionImpl mediaApiSearchSessionImpl2 = MediaApiSearchSessionImpl.this;
            for (MediaEntity mediaEntity : list) {
                if (mediaApiSearchSessionImpl2.queryEntityForContentType(mediaEntity.getContentType())) {
                    linkedHashSet.add(mediaEntity);
                }
            }
            Search2Utils.Companion companion = Search2Utils.INSTANCE;
            ArrayList arrayListM14428O0 = C10083v.m14428O0(linkedHashSet);
            InterfaceC4052G scope = MediaApiSearchSessionImpl.this.getScope();
            this.label = 1;
            obj = companion.queryEntitiesInLibrary(arrayListM14428O0, scope, this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
            MediaApiResponse mediaApiResponse2 = (MediaApiResponse) obj;
            List list2 = MediaApiSearchSessionImpl.this.recentlySearchedList;
            Set setM14383q0 = C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2)});
            this.label = 2;
            MediaApiResponse mediaApiResponse3 = new MediaApiResponse();
            mediaApiResponse3.setData(list2 != null ? (MediaEntity[]) list2.toArray(new MediaEntity[0]) : null);
            obj = C0582E.m1137r(mediaApiResponse2, mediaApiResponse3, setM14383q0, C10087z.f36821a, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postHintsSearchValue$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postHintsSearchValue$1", m24904f = "MediaApiSearchSessionImpl.kt", m24905l = {C13449BR.negativeOptionDrawable}, m24906m = "invokeSuspend")
    public static final class C132691 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaApiSearchHintsResponse $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C132691(MediaApiSearchHintsResponse mediaApiSearchHintsResponse, Continuation<? super C132691> continuation) {
            super(2, continuation);
            this.$response = mediaApiSearchHintsResponse;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiSearchSessionImpl.this.new C132691(this.$response, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132691) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4869i0 interfaceC4869i0 = MediaApiSearchSessionImpl.this.hintsSearchEvents;
                MediaApiSearchHintsResponse mediaApiSearchHintsResponse = this.$response;
                this.label = 1;
                if (interfaceC4869i0.emit(mediaApiSearchHintsResponse, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postRecentlySearchedValue$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postRecentlySearchedValue$1", m24904f = "MediaApiSearchSessionImpl.kt", m24905l = {C13449BR.message}, m24906m = "invokeSuspend")
    public static final class C132701 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        int label;

        public C132701(Continuation<? super C132701> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiSearchSessionImpl.this.new C132701(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132701) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                MediaApiSearchResultsResponse mediaApiSearchResultsResponse = new MediaApiSearchResultsResponse();
                mediaApiSearchResultsResponse.setSearchSessionType(MediaApiRepository.SearchSessionType.RECENTLY);
                mediaApiSearchResultsResponse.setRecentlySearchedList(MediaApiSearchSessionImpl.this.recentlySearchedList);
                InterfaceC4869i0 interfaceC4869i0 = MediaApiSearchSessionImpl.this.recentlySearchedEvents;
                this.label = 1;
                if (interfaceC4869i0.emit(mediaApiSearchResultsResponse, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1", m24904f = "MediaApiSearchSessionImpl.kt", m24905l = {321}, m24906m = "invokeSuspend")
    public static final class C132711 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaApiSearchResultsResponse $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C132711(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, Continuation<? super C132711> continuation) {
            super(2, continuation);
            this.$response = mediaApiSearchResultsResponse;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiSearchSessionImpl.this.new C132711(this.$response, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132711) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String unused = MediaApiSearchSessionImpl.TAG;
                InterfaceC4869i0 interfaceC4869i0 = MediaApiSearchSessionImpl.this.searchResultsLoadMoreEvents;
                MediaApiSearchResultsResponse mediaApiSearchResultsResponse = this.$response;
                this.label = 1;
                if (interfaceC4869i0.emit(mediaApiSearchResultsResponse, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueResults$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueResults$1", m24904f = "MediaApiSearchSessionImpl.kt", m24905l = {C13449BR.offline}, m24906m = "invokeSuspend")
    public static final class C132721 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaApiSearchResultsResponse $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C132721(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, Continuation<? super C132721> continuation) {
            super(2, continuation);
            this.$response = mediaApiSearchResultsResponse;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiSearchSessionImpl.this.new C132721(this.$response, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132721) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4869i0 interfaceC4869i0 = MediaApiSearchSessionImpl.this.searchResultsEvents;
                MediaApiSearchResultsResponse mediaApiSearchResultsResponse = this.$response;
                this.label = 1;
                if (interfaceC4869i0.emit(mediaApiSearchResultsResponse, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogue$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogue$1", m24904f = "MediaApiSearchSessionImpl.kt", m24905l = {C13449BR.initials, C13449BR.invitee_first_name, C13449BR.isActionDisabled, C13449BR.isAddMusicMode}, m24906m = "invokeSuspend")
    public static final class C132731 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaApiRepository.CATALOGUE_TYPE $catalogueType;
        final /* synthetic */ Map<String, String> $queryParams;
        final /* synthetic */ String $searchTerm;
        final /* synthetic */ EnumC25768f $sectionType;
        int label;
        final /* synthetic */ MediaApiSearchSessionImpl this$0;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogue$1$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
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
        public C132731(MediaApiRepository.CATALOGUE_TYPE catalogue_type, MediaApiSearchSessionImpl mediaApiSearchSessionImpl, String str, Map<String, String> map, EnumC25768f enumC25768f, Continuation<? super C132731> continuation) {
            super(2, continuation);
            this.$catalogueType = catalogue_type;
            this.this$0 = mediaApiSearchSessionImpl;
            this.$searchTerm = str;
            this.$queryParams = map;
            this.$sectionType = enumC25768f;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C132731(this.$catalogueType, this.this$0, this.$searchTerm, this.$queryParams, this.$sectionType, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132731) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            MediaApiSearchResultsResponse mediaApiSearchResultsResponse;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                int i11 = WhenMappings.$EnumSwitchMapping$0[this.$catalogueType.ordinal()];
                if (i11 == 1) {
                    InterfaceC24474a interfaceC24474a = this.this$0.mediaApi;
                    String str = this.$searchTerm;
                    Map<String, String> map = this.$queryParams;
                    this.label = 1;
                    obj = interfaceC24474a.mo30619k0(this, str, map);
                    if (obj != enumC18475a) {
                        Search2Utils.Companion companion = Search2Utils.INSTANCE;
                        InterfaceC4052G scope = this.this$0.getScope();
                        this.label = 2;
                        obj = companion.mergeStoreResultsWithLibrary((MediaApiSearchResultsResponse) obj, scope, this);
                    }
                } else if (i11 == 2) {
                    InterfaceC24474a interfaceC24474a2 = this.this$0.mediaApi;
                    String str2 = this.$searchTerm;
                    Map<String, String> map2 = this.$queryParams;
                    this.label = 3;
                    obj = interfaceC24474a2.mo30607e0(this, str2, map2);
                } else {
                    if (i11 != 3) {
                        String unused = MediaApiSearchSessionImpl.TAG;
                        Objects.toString(this.$catalogueType);
                        throw new RuntimeException("Search Catalogue type not found or incorrect API " + this.$catalogueType);
                    }
                    InterfaceC24474a interfaceC24474a3 = this.this$0.mediaApi;
                    String str3 = this.$searchTerm;
                    Map<String, String> map3 = this.$queryParams;
                    this.label = 4;
                    obj = interfaceC24474a3.mo30620l(this, str3, map3);
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                Search2Utils.Companion companion2 = Search2Utils.INSTANCE;
                InterfaceC4052G scope2 = this.this$0.getScope();
                this.label = 2;
                obj = companion2.mergeStoreResultsWithLibrary((MediaApiSearchResultsResponse) obj, scope2, this);
            } else if (i10 == 2) {
                C8541r.m11034b(obj);
            } else if (i10 == 3) {
                C8541r.m11034b(obj);
                mediaApiSearchResultsResponse = (MediaApiSearchResultsResponse) obj;
            } else {
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                mediaApiSearchResultsResponse = (MediaApiSearchResultsResponse) obj;
            }
            mediaApiSearchResultsResponse = (MediaApiSearchResultsResponse) obj;
            MediaApiSearchResultsResponse mediaApiSearchResultsResponse2 = mediaApiSearchResultsResponse;
            if (mediaApiSearchResultsResponse2 != null) {
                MediaApiSearchSessionImpl.postSearchCatalogueResults$default(this.this$0, mediaApiSearchResultsResponse2, this.$sectionType, this.$catalogueType, null, 8, null);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogueHints$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogueHints$1", m24904f = "MediaApiSearchSessionImpl.kt", m24905l = {531, 548, 555}, m24906m = "invokeSuspend")
    public static final class C132741 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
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
        public C132741(String str, Map<String, String> map, Continuation<? super C132741> continuation) {
            super(2, continuation);
            this.$searchTerm = str;
            this.$queryParams = map;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiSearchSessionImpl.this.new C132741(this.$searchTerm, this.$queryParams, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132741) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objMo30612h;
            MediaApiSearchHintsResponse mediaApiSearchHintsResponse;
            List<Search2Hint> suggestions;
            HashMap map;
            HashMap map2;
            List<Search2Hint> list;
            Object objQueryEntitiesInLibrary;
            ResultsHintsResponse results;
            List<Search2Hint> listM14428O0;
            HashMap map3;
            int length;
            HashMap map4;
            List<Search2Hint> list2;
            MediaApiSearchHintsResponse mediaApiSearchHintsResponse2;
            Object[] objArr;
            List<Search2Hint> list3;
            int i10;
            List<Search2Hint> list4;
            ResultsHintsResponse results2;
            Integer num;
            int i11;
            Object objM1123d;
            ?? r10;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i12 = this.label;
            int i13 = 1;
            int i14 = 2;
            if (i12 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a interfaceC24474a = MediaApiSearchSessionImpl.this.mediaApi;
                String str = this.$searchTerm;
                Map<String, String> map5 = this.$queryParams;
                this.label = 1;
                objMo30612h = interfaceC24474a.mo30612h(this, str, map5);
                if (objMo30612h != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i12 == 1) {
                C8541r.m11034b(obj);
                objMo30612h = obj;
            } else {
                if (i12 == 2) {
                    map2 = (HashMap) this.L$3;
                    map = (HashMap) this.L$2;
                    suggestions = (List) this.L$1;
                    mediaApiSearchHintsResponse = (MediaApiSearchHintsResponse) this.L$0;
                    C8541r.m11034b(obj);
                    objQueryEntitiesInLibrary = obj;
                    list = null;
                    MediaApiResponse mediaApiResponse = (MediaApiResponse) objQueryEntitiesInLibrary;
                    Object[] data = mediaApiResponse != null ? mediaApiResponse.getData() : list;
                    listM14428O0 = suggestions != null ? C10083v.m14428O0(suggestions) : list;
                    String unused = MediaApiSearchSessionImpl.TAG;
                    if (data != 0) {
                        new Integer(data.length);
                    }
                    if (data != 0) {
                        map3 = map2;
                        length = data.length;
                        map4 = map;
                        list2 = suggestions;
                        mediaApiSearchHintsResponse2 = mediaApiSearchHintsResponse;
                        objArr = data;
                        list3 = listM14428O0;
                        i10 = 0;
                        if (i10 >= length) {
                            CanvasShelvesGroup canvasShelvesGroup = objArr[i10];
                            num = (Integer) map3.get(canvasShelvesGroup.getId());
                            MediaEntity mediaEntity = (MediaEntity) map4.get(canvasShelvesGroup.getId());
                            i11 = i13;
                            Set setM14383q0 = C10075n.m14383q0(new Integer[]{new Integer(i13), new Integer(i14)});
                            this.L$0 = mediaApiSearchHintsResponse2;
                            this.L$1 = list2;
                            this.L$2 = map4;
                            this.L$3 = map3;
                            this.L$4 = list3;
                            this.L$5 = objArr;
                            this.L$6 = num;
                            this.I$0 = i10;
                            this.I$1 = length;
                            this.label = 3;
                            objM1123d = C0582E.m1123d(mediaEntity, canvasShelvesGroup, setM14383q0, C10087z.f36821a, this);
                            r10 = objArr;
                        } else {
                            listM14428O0 = list3;
                            mediaApiSearchHintsResponse = mediaApiSearchHintsResponse2;
                            list4 = listM14428O0;
                            if (list4 != null && !list4.isEmpty() && (results2 = mediaApiSearchHintsResponse.getResults()) != null) {
                                results2.setSuggestions(listM14428O0);
                            }
                        }
                    } else {
                        list4 = listM14428O0;
                        if (list4 != null) {
                            results2.setSuggestions(listM14428O0);
                        }
                    }
                    if (mediaApiSearchHintsResponse != null) {
                        MediaApiSearchSessionImpl.this.postHintsSearchValue(mediaApiSearchHintsResponse);
                    }
                    return Unit.f64582a;
                }
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                length = this.I$1;
                i10 = this.I$0;
                num = (Integer) this.L$6;
                MediaEntity[] mediaEntityArr = (MediaEntity[]) this.L$5;
                list3 = (List) this.L$4;
                map3 = (HashMap) this.L$3;
                map4 = (HashMap) this.L$2;
                list2 = (List) this.L$1;
                mediaApiSearchHintsResponse2 = (MediaApiSearchHintsResponse) this.L$0;
                C8541r.m11034b(obj);
                objM1123d = obj;
                i11 = 1;
                list = null;
                r10 = mediaEntityArr;
            }
            MediaEntity mediaEntity2 = (MediaEntity) objM1123d;
            if (num != null) {
                Search2Hint search2Hint = list2 != null ? list2.get(num.intValue()) : list;
                if (search2Hint != null) {
                    if (mediaEntity2 != null) {
                        search2Hint.setContent(mediaEntity2);
                    }
                    if (list3 != null) {
                        list3.set(num.intValue(), search2Hint);
                    }
                }
            }
            i10++;
            i13 = i11;
            i14 = 2;
            objArr = r10;
            if (i10 >= length) {
                listM14428O0 = list3;
                mediaApiSearchHintsResponse = mediaApiSearchHintsResponse2;
                list4 = listM14428O0;
                if (list4 != null) {
                    results2.setSuggestions(listM14428O0);
                }
                if (mediaApiSearchHintsResponse != null) {
                    MediaApiSearchSessionImpl.this.postHintsSearchValue(mediaApiSearchHintsResponse);
                }
                return Unit.f64582a;
            }
            CanvasShelvesGroup canvasShelvesGroup2 = objArr[i10];
            num = (Integer) map3.get(canvasShelvesGroup2.getId());
            MediaEntity mediaEntity3 = (MediaEntity) map4.get(canvasShelvesGroup2.getId());
            i11 = i13;
            Set setM14383q1 = C10075n.m14383q0(new Integer[]{new Integer(i13), new Integer(i14)});
            this.L$0 = mediaApiSearchHintsResponse2;
            this.L$1 = list2;
            this.L$2 = map4;
            this.L$3 = map3;
            this.L$4 = list3;
            this.L$5 = objArr;
            this.L$6 = num;
            this.I$0 = i10;
            this.I$1 = length;
            this.label = 3;
            objM1123d = C0582E.m1123d(mediaEntity3, canvasShelvesGroup2, setM14383q1, C10087z.f36821a, this);
            r10 = objArr;
            mediaApiSearchHintsResponse = (MediaApiSearchHintsResponse) objMo30612h;
            suggestions = (mediaApiSearchHintsResponse == null || (results = mediaApiSearchHintsResponse.getResults()) == null) ? null : results.getSuggestions();
            map = new HashMap();
            map2 = new HashMap();
            if (suggestions != null) {
                MediaApiSearchSessionImpl mediaApiSearchSessionImpl = MediaApiSearchSessionImpl.this;
                int i15 = 0;
                for (Object obj2 : suggestions) {
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    Search2Hint search2Hint2 = (Search2Hint) obj2;
                    MediaEntity content = search2Hint2.getContent();
                    String id2 = content != null ? content.getId() : null;
                    MediaEntity content2 = search2Hint2.getContent();
                    boolean contentTypeToLookInML = mediaApiSearchSessionImpl.getContentTypeToLookInML(content2 != null ? new Integer(content2.getContentType()) : null);
                    if (id2 != null && id2.length() != 0 && contentTypeToLookInML) {
                        map.put(id2, search2Hint2.getContent());
                        map2.put(id2, new Integer(i15));
                    }
                    i15 = i16;
                }
            }
            list = null;
            Collection collectionValues = map.values();
            if (collectionValues != null && !collectionValues.isEmpty()) {
                Search2Utils.Companion companion = Search2Utils.INSTANCE;
                Collection collectionValues2 = map.values();
                C19981l.m26524f(collectionValues2, "<get-values>(...)");
                List<? extends MediaEntity> listM14426M0 = C10083v.m14426M0(collectionValues2);
                InterfaceC4052G scope = MediaApiSearchSessionImpl.this.getScope();
                this.L$0 = mediaApiSearchHintsResponse;
                this.L$1 = suggestions;
                this.L$2 = map;
                this.L$3 = map2;
                this.label = 2;
                objQueryEntitiesInLibrary = companion.queryEntitiesInLibrary(listM14426M0, scope, this);
            }
            if (mediaApiSearchHintsResponse != null) {
                MediaApiSearchSessionImpl.this.postHintsSearchValue(mediaApiSearchHintsResponse);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchLibrary$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchLibrary$1", m24904f = "MediaApiSearchSessionImpl.kt", m24905l = {86}, m24906m = "invokeSuspend")
    public static final class C132751 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaLibrary.EnumC10500e $entityType;
        final /* synthetic */ MediaApiSearchResultsResponse $mediaApiSearchResultsResponse;
        final /* synthetic */ InterfaceC3919g $mediaLibraryQueryParams;
        final /* synthetic */ String $searchTerm;
        long J$0;
        int label;
        final /* synthetic */ MediaApiSearchSessionImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C132751(String str, InterfaceC3919g interfaceC3919g, MediaLibrary.EnumC10500e enumC10500e, MediaApiSearchResultsResponse mediaApiSearchResultsResponse, MediaApiSearchSessionImpl mediaApiSearchSessionImpl, Continuation<? super C132751> continuation) {
            super(2, continuation);
            this.$searchTerm = str;
            this.$mediaLibraryQueryParams = interfaceC3919g;
            this.$entityType = enumC10500e;
            this.$mediaApiSearchResultsResponse = mediaApiSearchResultsResponse;
            this.this$0 = mediaApiSearchSessionImpl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C10527n invokeSuspend$lambda$0(Throwable th2) {
            String unused = MediaApiSearchSessionImpl.TAG;
            return null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C132751(this.$searchTerm, this.$mediaLibraryQueryParams, this.$entityType, this.$mediaApiSearchResultsResponse, this.this$0, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132751) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:41:0x0175  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            AbstractC25927m abstractC25927mM32286e;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                String unused = MediaApiSearchSessionImpl.TAG;
                Objects.toString(this.$mediaLibraryQueryParams);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null) {
                    String searchPattern = this.$searchTerm;
                    InterfaceC3919g params = this.$mediaLibraryQueryParams;
                    MediaLibrary.EnumC10500e entityType = this.$entityType;
                    C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                    if (c10503a.mo15094r()) {
                        SVMediaLibrary.SVMediaLibraryPtr library = c10503a.f38371g;
                        int i11 = C1305o.f3955j;
                        C19981l.m26525g(library, "library");
                        C19981l.m26525g(searchPattern, "searchPattern");
                        C19981l.m26525g(params, "params");
                        C1000b idGenerator = c10503a.f38369e;
                        C19981l.m26525g(idGenerator, "idGenerator");
                        C19981l.m26525g(entityType, "entityType");
                        C1305o c1305o = new C1305o(library, searchPattern, params, c10503a, ((AtomicInteger) idGenerator.f3199a).getAndIncrement(), entityType);
                        ExecutorService executorService = AbstractC1304n.f3952e;
                        C4518o c4518o = C7482a.f25397a;
                        C3761o c3761oM32296l = c1305o.m32296l(new C4507d(executorService));
                        C1002a c1002a = c10503a.f38368d;
                        abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c1305o, c1002a)), new C1569h(c1305o, c1002a)), new C1571j(c1305o, c1002a));
                    } else {
                        abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("searchForPattern error, state = " + c10503a.f38372h));
                    }
                } else {
                    abstractC25927mM32286e = null;
                }
                C13308a c13308a = new C13308a();
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                obj = C25772j.m32195c(abstractC25927mM32286e, c13308a, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C10527n c10527n = (C10527n) obj;
            if (c10527n == null) {
                String unused2 = MediaApiSearchSessionImpl.TAG;
                MediaApiSearchResultsResponse mediaApiSearchResultsResponse = this.$mediaApiSearchResultsResponse;
                Error error = new Error((String) null, (Integer) null, (String) null, (String) null, (String) null, (ErrorMeta) null, 63, (C19976g) null);
                error.setTitle("Search For Pattern has failed");
                mediaApiSearchResultsResponse.setError(error);
                this.this$0.postSearchCatalogueResults(this.$mediaApiSearchResultsResponse);
                return Unit.f64582a;
            }
            SVQueryResultsNativeVector sVQueryResultsNativeVector = c10527n.f38427b;
            if (sVQueryResultsNativeVector != null) {
                sVQueryResultsNativeVector.size();
            }
            System.currentTimeMillis();
            String unused3 = MediaApiSearchSessionImpl.TAG;
            String unused4 = this.this$0.lastSearchedTerm;
            String str = this.this$0.lastSearchedTerm;
            String str2 = c10527n.f38426a;
            if (C19981l.m26521c(str2, str)) {
                String unused5 = MediaApiSearchSessionImpl.TAG;
                SearchResultsResponse searchResultsResponseTransformSearchResultsToMediaApi = MediaApiSearchSessionImpl.INSTANCE.transformSearchResultsToMediaApi(c10527n);
                this.$mediaApiSearchResultsResponse.setSearchTerm(this.$searchTerm);
                this.$mediaApiSearchResultsResponse.setSearchSessionType(MediaApiRepository.SearchSessionType.LIBRARY);
                this.$mediaApiSearchResultsResponse.setResults(searchResultsResponseTransformSearchResultsToMediaApi);
                SVQueryResultsNativeVector sVQueryResultsNativeVector2 = c10527n.f38427b;
                if (sVQueryResultsNativeVector2 != null) {
                    sVQueryResultsNativeVector2.clear();
                    c10527n.f38427b.deallocate();
                    c10527n.f38427b = null;
                }
                System.currentTimeMillis();
                String unused6 = MediaApiSearchSessionImpl.TAG;
                String unused7 = MediaApiSearchSessionImpl.TAG;
                InterfaceC4124r0 interfaceC4124r0 = this.this$0.libraryResultsJob;
                if (interfaceC4124r0 != null) {
                    interfaceC4124r0.isActive();
                }
                if (this.this$0.libraryResultsJob == null) {
                    C4060K.m6151c(Log.e(MediaApiSearchSessionImpl.TAG, "search job has ben cancelled"));
                } else {
                    InterfaceC4124r0 interfaceC4124r1 = this.this$0.libraryResultsJob;
                    Boolean boolValueOf = interfaceC4124r1 != null ? Boolean.valueOf(interfaceC4124r1.isActive()) : null;
                    C19981l.m26522d(boolValueOf);
                    if (boolValueOf.booleanValue()) {
                        String unused8 = MediaApiSearchSessionImpl.TAG;
                        this.this$0.postSearchCatalogueResults(this.$mediaApiSearchResultsResponse);
                        Unit unit = Unit.f64582a;
                    } else {
                        C4060K.m6151c(Log.e(MediaApiSearchSessionImpl.TAG, "search job has ben cancelled"));
                    }
                }
            } else {
                C4060K.m6151c(Log.e(MediaApiSearchSessionImpl.TAG, "Not processing old search results " + str2));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1", m24904f = "MediaApiSearchSessionImpl.kt", m24905l = {C13449BR.heroBGColor, C13449BR.heroImageUrl, C13449BR.highlightScale}, m24906m = "invokeSuspend")
    public static final class C132761 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $searchTerm;
        final /* synthetic */ Map<String, String> $socialQueryParams;
        final /* synthetic */ Map<String, String> $storeQueryParams;
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C132761(String str, Map<String, String> map, Map<String, String> map2, Continuation<? super C132761> continuation) {
            super(2, continuation);
            this.$searchTerm = str;
            this.$storeQueryParams = map;
            this.$socialQueryParams = map2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C132761 c132761 = MediaApiSearchSessionImpl.this.new C132761(this.$searchTerm, this.$storeQueryParams, this.$socialQueryParams, continuation);
            c132761.L$0 = obj;
            return c132761;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132761) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:53:0x010c  */
        /* JADX WARN: Code duplicated, block: B:62:0x0125  */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x0158, code lost:
        
            if (r14 == r0) goto L74;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            long jCurrentTimeMillis;
            InterfaceC4066N interfaceC4066N;
            MediaApiSearchResultsResponse mediaApiSearchResultsResponse;
            MediaApiSearchResultsResponse mediaApiSearchResultsResponse2;
            SearchResultsResponse results;
            SearchResultsResponse results2;
            SearchResultsResponse results3;
            SearchResultsResponse.SearchSectionResultResponse profile;
            SearchResultsResponse results4;
            InterfaceC23132c interfaceC23132c;
            SearchResultsResponse results5;
            SearchResultsResponse.SearchSectionResultResponse top;
            SearchResultsResponse results6;
            SearchResultsResponse results7;
            SearchResultsResponse.SearchSectionResultResponse playlist;
            List<MediaEntity> data;
            SearchResultsResponse results8;
            SearchResultsResponse.SearchSectionResultResponse profile2;
            List<MediaEntity> data2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            SearchResultsResponse.SearchSectionResultResponse playlist2 = null;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.L$0;
                String unused = MediaApiSearchSessionImpl.TAG;
                C0767v.m1394e().m26791a().isLoggedIn();
                InterfaceC23132c interfaceC23132c2 = MediaApiSearchSessionImpl.this.mediaApiSharedPreferences;
                if (interfaceC23132c2 != null) {
                    interfaceC23132c2.mo27150d();
                }
                Thread.currentThread().getName();
                jCurrentTimeMillis = System.currentTimeMillis();
                C4068O c4068oM6219a = C4101g.m6219a(interfaceC4052G, null, null, new C13278x5225a9a0(MediaApiSearchSessionImpl.this, this.$searchTerm, this.$storeQueryParams, null), 3);
                C4068O c4068oM6219a2 = C4101g.m6219a(interfaceC4052G, null, null, new C13277xc66a94ba(MediaApiSearchSessionImpl.this, this.$searchTerm, this.$socialQueryParams, null), 3);
                this.L$0 = c4068oM6219a2;
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                Object objM6278O = c4068oM6219a.m6278O(this);
                if (objM6278O != enumC18475a) {
                    interfaceC4066N = c4068oM6219a2;
                    obj = objM6278O;
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                jCurrentTimeMillis = this.J$0;
                interfaceC4066N = (InterfaceC4066N) this.L$0;
                C8541r.m11034b(obj);
            } else if (i10 == 2) {
                jCurrentTimeMillis = this.J$0;
                mediaApiSearchResultsResponse = (MediaApiSearchResultsResponse) this.L$0;
                C8541r.m11034b(obj);
                mediaApiSearchResultsResponse2 = (MediaApiSearchResultsResponse) obj;
                String unused2 = MediaApiSearchSessionImpl.TAG;
                if (mediaApiSearchResultsResponse2 != null && (results8 = mediaApiSearchResultsResponse2.getResults()) != null && (profile2 = results8.getProfile()) != null && (data2 = profile2.getData()) != null) {
                    new Integer(data2.size());
                }
                if (mediaApiSearchResultsResponse2 != null && (results7 = mediaApiSearchResultsResponse2.getResults()) != null && (playlist = results7.getPlaylist()) != null && (data = playlist.getData()) != null) {
                    new Integer(data.size());
                }
                if (C0001b.m7g() && (interfaceC23132c = MediaApiSearchSessionImpl.this.mediaApiSharedPreferences) != null && interfaceC23132c.mo27150d() && mediaApiSearchResultsResponse != null && (results5 = mediaApiSearchResultsResponse.getResults()) != null) {
                    if (mediaApiSearchResultsResponse2 != null || (results6 = mediaApiSearchResultsResponse2.getResults()) == null) {
                        top = null;
                    } else {
                        top = results6.getTop();
                    }
                    results5.setShared_top(top);
                }
                if (mediaApiSearchResultsResponse != null && (results3 = mediaApiSearchResultsResponse.getResults()) != null) {
                    if (mediaApiSearchResultsResponse2 != null || (results4 = mediaApiSearchResultsResponse2.getResults()) == null) {
                        profile = null;
                    } else {
                        profile = results4.getProfile();
                    }
                    results3.setProfile(profile);
                }
                if (mediaApiSearchResultsResponse != null && (results = mediaApiSearchResultsResponse.getResults()) != null) {
                    if (mediaApiSearchResultsResponse2 != null && (results2 = mediaApiSearchResultsResponse2.getResults()) != null) {
                        playlist2 = results2.getPlaylist();
                    }
                    results.setShared_playlist(playlist2);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Search2Utils.Companion companion = Search2Utils.INSTANCE;
                InterfaceC4052G scope = MediaApiSearchSessionImpl.this.getScope();
                this.L$0 = mediaApiSearchResultsResponse;
                this.J$0 = jCurrentTimeMillis;
                this.J$1 = jCurrentTimeMillis2;
                this.label = 3;
                obj = companion.mergeStoreResultsWithLibrary(mediaApiSearchResultsResponse, scope, this);
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                MediaApiSearchResultsResponse mediaApiSearchResultsResponse3 = (MediaApiSearchResultsResponse) this.L$0;
                C8541r.m11034b(obj);
                mediaApiSearchResultsResponse = mediaApiSearchResultsResponse3;
            }
            MediaApiSearchResultsResponse mediaApiSearchResultsResponse4 = (MediaApiSearchResultsResponse) obj;
            String unused3 = MediaApiSearchSessionImpl.TAG;
            System.currentTimeMillis();
            String unused4 = MediaApiSearchSessionImpl.TAG;
            System.currentTimeMillis();
            if (mediaApiSearchResultsResponse4 != null) {
                MediaApiSearchSessionImpl.postSearchCatalogueResults$default(MediaApiSearchSessionImpl.this, mediaApiSearchResultsResponse4, EnumC25768f.NONE, MediaApiRepository.CATALOGUE_TYPE.STORE, null, 8, null);
            } else {
                MediaApiSearchSessionImpl.postSearchCatalogueResults$default(MediaApiSearchSessionImpl.this, mediaApiSearchResultsResponse, EnumC25768f.NONE, MediaApiRepository.CATALOGUE_TYPE.STORE, null, 8, null);
            }
            return Unit.f64582a;
            MediaApiSearchResultsResponse mediaApiSearchResultsResponse5 = (MediaApiSearchResultsResponse) obj;
            this.L$0 = mediaApiSearchResultsResponse5;
            this.J$0 = jCurrentTimeMillis;
            this.label = 2;
            Object objMo6171l = interfaceC4066N.mo6171l(this);
            if (objMo6171l != enumC18475a) {
                mediaApiSearchResultsResponse = mediaApiSearchResultsResponse5;
                obj = objMo6171l;
                mediaApiSearchResultsResponse2 = (MediaApiSearchResultsResponse) obj;
                String unused5 = MediaApiSearchSessionImpl.TAG;
                if (mediaApiSearchResultsResponse2 != null) {
                    new Integer(data2.size());
                }
                if (mediaApiSearchResultsResponse2 != null) {
                    new Integer(data.size());
                }
                if (C0001b.m7g()) {
                    if (mediaApiSearchResultsResponse2 != null) {
                        top = null;
                    } else {
                        top = null;
                    }
                    results5.setShared_top(top);
                }
                if (mediaApiSearchResultsResponse != null) {
                    if (mediaApiSearchResultsResponse2 != null) {
                        profile = null;
                    } else {
                        profile = null;
                    }
                    results3.setProfile(profile);
                }
                if (mediaApiSearchResultsResponse != null) {
                    if (mediaApiSearchResultsResponse2 != null) {
                        playlist2 = results2.getPlaylist();
                    }
                    results.setShared_playlist(playlist2);
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                Search2Utils.Companion companion2 = Search2Utils.INSTANCE;
                InterfaceC4052G scope2 = MediaApiSearchSessionImpl.this.getScope();
                this.L$0 = mediaApiSearchResultsResponse;
                this.J$0 = jCurrentTimeMillis;
                this.J$1 = jCurrentTimeMillis3;
                this.label = 3;
                obj = companion2.mergeStoreResultsWithLibrary(mediaApiSearchResultsResponse, scope2, this);
            }
            return enumC18475a;
        }
    }

    public MediaApiSearchSessionImpl(MediaApiRepository.SearchSessionType searchSessionType, InterfaceC24474a mediaApi, InterfaceC4052G scope) {
        C19981l.m26525g(searchSessionType, "searchSessionType");
        C19981l.m26525g(mediaApi, "mediaApi");
        C19981l.m26525g(scope, "scope");
        this.searchSessionType = searchSessionType;
        this.mediaApi = mediaApi;
        this.scope = scope;
        this.currentSearchQueryPattern = "";
        this.recentlySearchedList = new ArrayList();
        this.mediaApiSharedPreferences = MediaApiRepositoryHolder.INSTANCE.getMediaApiSharedPreferences$SV_MediaApi_release();
        C4881o0 c4881o0M7125b = C4885q0.m7125b(0, 0, null, 7);
        this.recentlySearchedEvents = c4881o0M7125b;
        this.recentSearchedSharedFlow = C12947Q0.m16675e(c4881o0M7125b);
        C4881o0 c4881o0M7125b2 = C4885q0.m7125b(0, 0, null, 7);
        this.hintsSearchEvents = c4881o0M7125b2;
        this.hintsSearchSharedFlow = C12947Q0.m16675e(c4881o0M7125b2);
        C4881o0 c4881o0M7125b3 = C4885q0.m7125b(0, 0, null, 7);
        this.searchResultsEvents = c4881o0M7125b3;
        this.searchResultsSharedFlow = C12947Q0.m16675e(c4881o0M7125b3);
        C4881o0 c4881o0M7125b4 = C4885q0.m7125b(0, 0, null, 7);
        this.searchResultsLoadMoreEvents = c4881o0M7125b4;
        this.searchResultsLoadMoreSharedFlow = C12947Q0.m16675e(c4881o0M7125b4);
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
        InterfaceC4124r0 interfaceC4124r0;
        InterfaceC4124r0 interfaceC4124r1 = this.postHintsSearchJob;
        if (interfaceC4124r1 != null && interfaceC4124r1.isActive() && (interfaceC4124r0 = this.postHintsSearchJob) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.postHintsSearchJob = C4101g.m6221c(this.scope, null, null, new C132691(response, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postRecentlySearchedValue() {
        InterfaceC4124r0 interfaceC4124r0;
        InterfaceC4124r0 interfaceC4124r1 = this.postRecentlySearchedJob;
        if (interfaceC4124r1 != null && interfaceC4124r1.isActive() && (interfaceC4124r0 = this.postRecentlySearchedJob) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.postRecentlySearchedJob = C4101g.m6221c(this.scope, null, null, new C132701(null), 3);
    }

    private final void postSearchCatalogueLoadMoreResults(MediaApiSearchResultsResponse response) {
        InterfaceC4124r0 interfaceC4124r0;
        InterfaceC4124r0 interfaceC4124r1 = this.searchResultsLoadMoreJob;
        if (interfaceC4124r1 != null && interfaceC4124r1.isActive() && (interfaceC4124r0 = this.searchResultsLoadMoreJob) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.searchResultsLoadMoreJob = C4101g.m6221c(this.scope, null, null, new C132711(response, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postSearchCatalogueResults(MediaApiSearchResultsResponse response) {
        InterfaceC4124r0 interfaceC4124r0;
        InterfaceC4124r0 interfaceC4124r1 = this.searchResultsJob;
        if (interfaceC4124r1 != null && interfaceC4124r1.isActive() && (interfaceC4124r0 = this.searchResultsJob) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.searchResultsJob = C4101g.m6221c(this.scope, null, null, new C132721(response, null), 3);
    }

    public static /* synthetic */ void postSearchCatalogueResults$default(MediaApiSearchSessionImpl mediaApiSearchSessionImpl, MediaApiSearchResultsResponse mediaApiSearchResultsResponse, EnumC25768f enumC25768f, MediaApiRepository.CATALOGUE_TYPE catalogue_type, MediaApiRepository.SearchSessionType searchSessionType, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            searchSessionType = MediaApiRepository.SearchSessionType.CATALOGUE;
        }
        mediaApiSearchSessionImpl.postSearchCatalogueResults(mediaApiSearchResultsResponse, enumC25768f, catalogue_type, searchSessionType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean queryEntityForContentType(int contentType) {
        return contentType == 1 || contentType == 2 || contentType == 3 || contentType == 4 || contentType == 6 || contentType == 27 || contentType == 30;
    }

    private final void searchCatalogueHints(String searchTerm, Map<String, String> queryParams) {
        InterfaceC4124r0 interfaceC4124r0 = this.storeHintsJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        InterfaceC4052G interfaceC4052G = this.scope;
        C7858c c7858c = C4087Y.f13770a;
        this.storeHintsJob = C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new C132741(searchTerm, queryParams, null), 2);
    }

    public static final SearchResultsResponse transformSearchResultsToMediaApi(C10527n c10527n) {
        return INSTANCE.transformSearchResultsToMediaApi(c10527n);
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void addRecentlySearched(MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        InterfaceC23132c interfaceC23132c = this.mediaApiSharedPreferences;
        ArrayList arrayListMo27151e = interfaceC23132c != null ? interfaceC23132c.mo27151e() : new ArrayList();
        this.recentlySearchedList = arrayListMo27151e;
        if (arrayListMo27151e.isEmpty()) {
            this.recentlySearchedList = new ArrayList();
        }
        this.recentlySearchedList.size();
        if (!this.recentlySearchedList.isEmpty()) {
            List<MediaEntity> list = this.recentlySearchedList;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (C19981l.m26521c(((MediaEntity) obj).getId(), mediaEntity.getId())) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                this.recentlySearchedList.removeAll(arrayList);
            }
        }
        this.recentlySearchedList.add(0, mediaEntity);
        if (this.recentlySearchedList.size() > 20) {
            this.recentlySearchedList = C10083v.m14428O0(C10083v.m14441W(this.recentlySearchedList));
        }
        this.recentlySearchedList.size();
        InterfaceC23132c interfaceC23132c2 = this.mediaApiSharedPreferences;
        if (interfaceC23132c2 != null) {
            interfaceC23132c2.mo27154h(this.recentlySearchedList);
        }
        postRecentlySearchedValue();
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void cancelAllSearches() {
        InterfaceC4124r0 interfaceC4124r0;
        InterfaceC4124r0 interfaceC4124r1;
        InterfaceC4124r0 interfaceC4124r2;
        InterfaceC4124r0 interfaceC4124r3;
        InterfaceC4124r0 interfaceC4124r4 = this.genericStoreJob;
        if (interfaceC4124r4 != null) {
            interfaceC4124r4.mo6132a(null);
        }
        InterfaceC4124r0 interfaceC4124r5 = this.storeHintsJob;
        if (interfaceC4124r5 != null) {
            interfaceC4124r5.mo6132a(null);
        }
        InterfaceC4124r0 interfaceC4124r6 = this.libraryResultsJob;
        if (interfaceC4124r6 != null) {
            interfaceC4124r6.mo6132a(null);
        }
        InterfaceC4124r0 interfaceC4124r7 = this.postRecentlySearchedJob;
        if (interfaceC4124r7 != null && interfaceC4124r7.isActive() && (interfaceC4124r3 = this.postRecentlySearchedJob) != null) {
            interfaceC4124r3.mo6132a(null);
        }
        InterfaceC4124r0 interfaceC4124r8 = this.postHintsSearchJob;
        if (interfaceC4124r8 != null && interfaceC4124r8.isActive() && (interfaceC4124r2 = this.postHintsSearchJob) != null) {
            interfaceC4124r2.mo6132a(null);
        }
        InterfaceC4124r0 interfaceC4124r9 = this.searchResultsJob;
        if (interfaceC4124r9 != null && interfaceC4124r9.isActive() && (interfaceC4124r1 = this.searchResultsJob) != null) {
            interfaceC4124r1.mo6132a(null);
        }
        InterfaceC4124r0 interfaceC4124r10 = this.searchResultsLoadMoreJob;
        if (interfaceC4124r10 == null || !interfaceC4124r10.isActive() || (interfaceC4124r0 = this.searchResultsLoadMoreJob) == null) {
            return;
        }
        interfaceC4124r0.mo6132a(null);
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void clearRecentlySearched() {
        this.recentlySearchedList.clear();
        InterfaceC23132c interfaceC23132c = this.mediaApiSharedPreferences;
        if (interfaceC23132c != null) {
            interfaceC23132c.mo27149c();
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
        InterfaceC4124r0 interfaceC4124r0 = this.genericStoreJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        InterfaceC4052G interfaceC4052G = this.scope;
        C7858c c7858c = C4087Y.f13770a;
        this.genericStoreJob = C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new C132681(null), 2);
    }

    public final InterfaceC4052G getScope() {
        return this.scope;
    }

    public final MediaApiRepository.SearchSessionType getSearchSessionType() {
        return this.searchSessionType;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void searchCatalogue(String searchTerm, EnumC25768f sectionType, MediaApiRepository.CATALOGUE_TYPE catalogueType, Map<String, String> queryParams) {
        C19981l.m26525g(searchTerm, "searchTerm");
        C19981l.m26525g(sectionType, "sectionType");
        C19981l.m26525g(catalogueType, "catalogueType");
        C19981l.m26525g(queryParams, "queryParams");
        if (catalogueType == MediaApiRepository.CATALOGUE_TYPE.HINTS) {
            searchCatalogueHints(searchTerm, queryParams);
            return;
        }
        InterfaceC4052G interfaceC4052G = this.scope;
        C7858c c7858c = C4087Y.f13770a;
        this.genericStoreJob = C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new C132731(catalogueType, this, searchTerm, queryParams, sectionType, null), 2);
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void searchLibrary(String searchTerm, InterfaceC3919g mediaLibraryQueryParams, MediaLibrary.EnumC10500e entityType) {
        C19981l.m26525g(searchTerm, "searchTerm");
        C19981l.m26525g(mediaLibraryQueryParams, "mediaLibraryQueryParams");
        C19981l.m26525g(entityType, "entityType");
        MediaApiSearchResultsResponse mediaApiSearchResultsResponse = new MediaApiSearchResultsResponse();
        Objects.toString(this.libraryResultsJob);
        InterfaceC4124r0 interfaceC4124r0 = this.libraryResultsJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.lastSearchedTerm = searchTerm;
        InterfaceC4052G interfaceC4052G = this.scope;
        C7858c c7858c = C4087Y.f13770a;
        this.libraryResultsJob = C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new C132751(searchTerm, mediaLibraryQueryParams, entityType, mediaApiSearchResultsResponse, this, null), 2);
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public InterfaceC4879n0<MediaApiSearchResultsResponse> searchRecentlySearchedSharedFlow() {
        return this.recentSearchedSharedFlow;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public InterfaceC4879n0<MediaApiSearchHintsResponse> searchResultsHintsResponseSharedFlow() {
        return this.hintsSearchSharedFlow;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public InterfaceC4879n0<MediaApiSearchResultsResponse> searchResultsLoadMoreResponseSharedFlow() {
        return this.searchResultsLoadMoreSharedFlow;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public InterfaceC4879n0<MediaApiSearchResultsResponse> searchResultsResponseSharedFlow() {
        return this.searchResultsSharedFlow;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void searchStoreWithSocial(String searchTerm, Map<String, String> storeQueryParams, Map<String, String> socialQueryParams) {
        C19981l.m26525g(searchTerm, "searchTerm");
        C19981l.m26525g(storeQueryParams, "storeQueryParams");
        C19981l.m26525g(socialQueryParams, "socialQueryParams");
        InterfaceC4052G interfaceC4052G = this.scope;
        C7858c c7858c = C4087Y.f13770a;
        this.genericStoreJob = C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new C132761(searchTerm, storeQueryParams, socialQueryParams, null), 2);
    }

    private final void postSearchCatalogueResults(MediaApiSearchResultsResponse searchResults, EnumC25768f sectionType, MediaApiRepository.CATALOGUE_TYPE catalogueType, MediaApiRepository.SearchSessionType searchSessionType) {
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
