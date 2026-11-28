package com.apple.android.music.mediaapi.repository;

import ai.C8541r;
import bi.C10075n;
import bi.C10083v;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import fi.EnumC18475a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p053C9.C0582E;
import p053C9.C0584G;
import p053C9.C0589e;
import p259M6.C3651d;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4066N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/Search2Utils;", "", "<init>", "()V", "Companion", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Search2Utils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "Search2Utils";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ4\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00110\u00142\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J?\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001c0\u00112\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00110\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ$\u0010!\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b!\u0010\"J*\u0010$\u001a\u0004\u0018\u00010\u00042\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b$\u0010%R\u001c\u0010(\u001a\n '*\u0004\u0018\u00010&0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;", "", "<init>", "()V", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "libraryResponse", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "searchResultsResponse", "", "", "mergeStrategy", "mergeSearchResponses", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "searchSection", "parseSearchSection", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entities", "", "Lcom/apple/android/medialibrary/library/MediaLibrary$e;", "LM6/d;", "createEntityTypeBuckets", "(Ljava/util/List;)Ljava/util/Map;", "entityTypeToItemInfo", "LNj/G;", "scope", "LNj/N;", "createDeferredQueriesPerType", "(Ljava/util/Map;LNj/G;)Ljava/util/List;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "searchResults", "mergeStoreResultsWithLibrary", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mediaEntityList", "queryEntitiesInLibrary", "(Ljava/util/List;LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        private final List<InterfaceC4066N<MediaApiResponse>> createDeferredQueriesPerType(Map<MediaLibrary.EnumC10500e, ? extends List<? extends C3651d>> entityTypeToItemInfo, InterfaceC4052G scope) {
            ArrayList arrayList = new ArrayList();
            Iterator<Map.Entry<MediaLibrary.EnumC10500e, ? extends List<? extends C3651d>>> it = entityTypeToItemInfo.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(C0589e.m1168d(scope, it.next().getValue()));
            }
            return arrayList;
        }

        private final Map<MediaLibrary.EnumC10500e, List<C3651d>> createEntityTypeBuckets(List<? extends MediaEntity> entities) {
            MediaLibrary.EnumC10500e enumC10500eM5648c;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<T> it = entities.iterator();
            while (it.hasNext()) {
                C3651d c3651dM1162t = C0584G.m1162t((MediaEntity) it.next());
                if (c3651dM1162t != null && (enumC10500eM5648c = c3651dM1162t.m5648c()) != MediaLibrary.EnumC10500e.EntityTypeUnknown) {
                    if (!linkedHashMap.containsKey(enumC10500eM5648c)) {
                        linkedHashMap.put(enumC10500eM5648c, new ArrayList());
                    }
                    List list = (List) linkedHashMap.get(enumC10500eM5648c);
                    if (list != null) {
                        list.add(c3651dM1162t);
                    }
                }
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:37:0x0150  */
        /* JADX WARN: Code duplicated, block: B:41:0x0177  */
        /* JADX WARN: Code duplicated, block: B:45:0x0199  */
        /* JADX WARN: Code duplicated, block: B:49:0x01ba  */
        /* JADX WARN: Code duplicated, block: B:53:0x01db  */
        /* JADX WARN: Code duplicated, block: B:57:0x01fc  */
        /* JADX WARN: Code duplicated, block: B:61:0x021e  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object mergeSearchResponses(MediaApiResponse mediaApiResponse, SearchResultsResponse searchResultsResponse, Set<Integer> set, Continuation<? super SearchResultsResponse> continuation) {
            Search2Utils$Companion$mergeSearchResponses$1 search2Utils$Companion$mergeSearchResponses$1;
            Object obj;
            Set<Integer> set2;
            SearchResultsResponse searchResultsResponse2;
            Object searchSection;
            Companion companion;
            SearchResultsResponse searchResultsResponse3;
            MediaApiResponse mediaApiResponse2;
            Set<Integer> set3;
            SearchResultsResponse searchResultsResponse4;
            SearchResultsResponse searchResultsResponse5;
            SearchResultsResponse searchResultsResponse6;
            SearchResultsResponse searchResultsResponse7;
            SearchResultsResponse searchResultsResponse8;
            SearchResultsResponse searchResultsResponse9;
            SearchResultsResponse searchResultsResponse10;
            SearchResultsResponse searchResultsResponse11;
            if (continuation instanceof Search2Utils$Companion$mergeSearchResponses$1) {
                search2Utils$Companion$mergeSearchResponses$1 = (Search2Utils$Companion$mergeSearchResponses$1) continuation;
                int i10 = search2Utils$Companion$mergeSearchResponses$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    search2Utils$Companion$mergeSearchResponses$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    search2Utils$Companion$mergeSearchResponses$1 = new Search2Utils$Companion$mergeSearchResponses$1(this, continuation);
                }
            } else {
                search2Utils$Companion$mergeSearchResponses$1 = new Search2Utils$Companion$mergeSearchResponses$1(this, continuation);
            }
            Object searchSection2 = search2Utils$Companion$mergeSearchResponses$1.result;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            switch (search2Utils$Companion$mergeSearchResponses$1.label) {
                case 0:
                    C8541r.m11034b(searchSection2);
                    if (mediaApiResponse == null) {
                        return searchResultsResponse;
                    }
                    if (searchResultsResponse == null) {
                        return null;
                    }
                    if (mediaApiResponse.getIdsToIndex() == null) {
                        C0584G.m1156n(mediaApiResponse);
                        String unused = Search2Utils.TAG;
                        Map<String, Set<Integer>> idsToIndex = mediaApiResponse.getIdsToIndex();
                        if (idsToIndex != null) {
                            new Integer(idsToIndex.size());
                        }
                    }
                    String unused2 = Search2Utils.TAG;
                    SearchResultsResponse.SearchSectionResultResponse music_video = searchResultsResponse.getMusic_video();
                    search2Utils$Companion$mergeSearchResponses$1.L$0 = this;
                    search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse;
                    search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse;
                    search2Utils$Companion$mergeSearchResponses$1.L$3 = set;
                    search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse;
                    search2Utils$Companion$mergeSearchResponses$1.label = 1;
                    Object searchSection3 = parseSearchSection(music_video, mediaApiResponse, set, search2Utils$Companion$mergeSearchResponses$1);
                    if (searchSection3 != enumC18475a) {
                        obj = searchSection3;
                        set2 = set;
                        searchResultsResponse2 = searchResultsResponse;
                        searchResultsResponse.setMusic_video((SearchResultsResponse.SearchSectionResultResponse) obj);
                        String unused3 = Search2Utils.TAG;
                        SearchResultsResponse.SearchSectionResultResponse top = searchResultsResponse2.getTop();
                        search2Utils$Companion$mergeSearchResponses$1.L$0 = this;
                        search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse;
                        search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse2;
                        search2Utils$Companion$mergeSearchResponses$1.L$3 = set2;
                        search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse2;
                        search2Utils$Companion$mergeSearchResponses$1.label = 2;
                        searchSection = this.parseSearchSection(top, mediaApiResponse, set2, search2Utils$Companion$mergeSearchResponses$1);
                        if (searchSection != enumC18475a) {
                            companion = this;
                            searchResultsResponse3 = searchResultsResponse2;
                            mediaApiResponse2 = mediaApiResponse;
                            set3 = set2;
                            searchSection2 = searchSection;
                            searchResultsResponse4 = searchResultsResponse3;
                            searchResultsResponse3.setTop((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                            String unused4 = Search2Utils.TAG;
                            SearchResultsResponse.SearchSectionResultResponse tv_movies = searchResultsResponse4.getTv_movies();
                            search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                            search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                            search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                            search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                            search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                            search2Utils$Companion$mergeSearchResponses$1.label = 3;
                            searchSection2 = companion.parseSearchSection(tv_movies, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                            if (searchSection2 != enumC18475a) {
                                searchResultsResponse5 = searchResultsResponse4;
                                searchResultsResponse5.setTv_movies((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                String unused5 = Search2Utils.TAG;
                                SearchResultsResponse.SearchSectionResultResponse episode = searchResultsResponse4.getEpisode();
                                search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                                search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                                search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                                search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                                search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                                search2Utils$Companion$mergeSearchResponses$1.label = 4;
                                searchSection2 = companion.parseSearchSection(episode, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                                if (searchSection2 != enumC18475a) {
                                    searchResultsResponse6 = searchResultsResponse4;
                                    searchResultsResponse6.setEpisode((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                    String unused6 = Search2Utils.TAG;
                                    SearchResultsResponse.SearchSectionResultResponse song = searchResultsResponse4.getSong();
                                    search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                                    search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                                    search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                                    search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                                    search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                                    search2Utils$Companion$mergeSearchResponses$1.label = 5;
                                    searchSection2 = companion.parseSearchSection(song, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                                    if (searchSection2 != enumC18475a) {
                                        searchResultsResponse7 = searchResultsResponse4;
                                        searchResultsResponse7.setSong((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                        String unused7 = Search2Utils.TAG;
                                        SearchResultsResponse.SearchSectionResultResponse playlist = searchResultsResponse4.getPlaylist();
                                        search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                                        search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                                        search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                                        search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                                        search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                                        search2Utils$Companion$mergeSearchResponses$1.label = 6;
                                        searchSection2 = companion.parseSearchSection(playlist, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                                        if (searchSection2 != enumC18475a) {
                                            searchResultsResponse8 = searchResultsResponse4;
                                            searchResultsResponse8.setPlaylist((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                            String unused8 = Search2Utils.TAG;
                                            SearchResultsResponse.SearchSectionResultResponse album = searchResultsResponse4.getAlbum();
                                            search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                                            search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                                            search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                                            search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                                            search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                                            search2Utils$Companion$mergeSearchResponses$1.label = 7;
                                            searchSection2 = companion.parseSearchSection(album, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                                            if (searchSection2 != enumC18475a) {
                                                searchResultsResponse9 = searchResultsResponse4;
                                                searchResultsResponse9.setAlbum((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                                String unused9 = Search2Utils.TAG;
                                                SearchResultsResponse.SearchSectionResultResponse artist = searchResultsResponse4.getArtist();
                                                search2Utils$Companion$mergeSearchResponses$1.L$0 = searchResultsResponse4;
                                                search2Utils$Companion$mergeSearchResponses$1.L$1 = searchResultsResponse4;
                                                search2Utils$Companion$mergeSearchResponses$1.L$2 = null;
                                                search2Utils$Companion$mergeSearchResponses$1.L$3 = null;
                                                search2Utils$Companion$mergeSearchResponses$1.L$4 = null;
                                                search2Utils$Companion$mergeSearchResponses$1.label = 8;
                                                searchSection2 = companion.parseSearchSection(artist, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                                                if (searchSection2 != enumC18475a) {
                                                    searchResultsResponse10 = searchResultsResponse4;
                                                    searchResultsResponse11 = searchResultsResponse10;
                                                    searchResultsResponse10.setArtist((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                                    return searchResultsResponse11;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return enumC18475a;
                case 1:
                    searchResultsResponse = (SearchResultsResponse) search2Utils$Companion$mergeSearchResponses$1.L$4;
                    Set<Integer> set4 = (Set) search2Utils$Companion$mergeSearchResponses$1.L$3;
                    SearchResultsResponse searchResultsResponse12 = (SearchResultsResponse) search2Utils$Companion$mergeSearchResponses$1.L$2;
                    mediaApiResponse = (MediaApiResponse) search2Utils$Companion$mergeSearchResponses$1.L$1;
                    Companion companion2 = (Companion) search2Utils$Companion$mergeSearchResponses$1.L$0;
                    C8541r.m11034b(searchSection2);
                    searchResultsResponse2 = searchResultsResponse12;
                    this = companion2;
                    obj = searchSection2;
                    set2 = set4;
                    searchResultsResponse.setMusic_video((SearchResultsResponse.SearchSectionResultResponse) obj);
                    String unused10 = Search2Utils.TAG;
                    SearchResultsResponse.SearchSectionResultResponse top2 = searchResultsResponse2.getTop();
                    search2Utils$Companion$mergeSearchResponses$1.L$0 = this;
                    search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse;
                    search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse2;
                    search2Utils$Companion$mergeSearchResponses$1.L$3 = set2;
                    search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse2;
                    search2Utils$Companion$mergeSearchResponses$1.label = 2;
                    searchSection = this.parseSearchSection(top2, mediaApiResponse, set2, search2Utils$Companion$mergeSearchResponses$1);
                    if (searchSection != enumC18475a) {
                        companion = this;
                        searchResultsResponse3 = searchResultsResponse2;
                        mediaApiResponse2 = mediaApiResponse;
                        set3 = set2;
                        searchSection2 = searchSection;
                        searchResultsResponse4 = searchResultsResponse3;
                        searchResultsResponse3.setTop((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                        String unused11 = Search2Utils.TAG;
                        SearchResultsResponse.SearchSectionResultResponse tv_movies2 = searchResultsResponse4.getTv_movies();
                        search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                        search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                        search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                        search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                        search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                        search2Utils$Companion$mergeSearchResponses$1.label = 3;
                        searchSection2 = companion.parseSearchSection(tv_movies2, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                        if (searchSection2 != enumC18475a) {
                            searchResultsResponse5 = searchResultsResponse4;
                            searchResultsResponse5.setTv_movies((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                            String unused12 = Search2Utils.TAG;
                            SearchResultsResponse.SearchSectionResultResponse episode2 = searchResultsResponse4.getEpisode();
                            search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                            search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                            search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                            search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                            search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                            search2Utils$Companion$mergeSearchResponses$1.label = 4;
                            searchSection2 = companion.parseSearchSection(episode2, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                            if (searchSection2 != enumC18475a) {
                                searchResultsResponse6 = searchResultsResponse4;
                                searchResultsResponse6.setEpisode((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                String unused13 = Search2Utils.TAG;
                                SearchResultsResponse.SearchSectionResultResponse song2 = searchResultsResponse4.getSong();
                                search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                                search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                                search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                                search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                                search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                                search2Utils$Companion$mergeSearchResponses$1.label = 5;
                                searchSection2 = companion.parseSearchSection(song2, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                                if (searchSection2 != enumC18475a) {
                                    searchResultsResponse7 = searchResultsResponse4;
                                    searchResultsResponse7.setSong((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                    String unused14 = Search2Utils.TAG;
                                    SearchResultsResponse.SearchSectionResultResponse playlist2 = searchResultsResponse4.getPlaylist();
                                    search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                                    search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                                    search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                                    search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                                    search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                                    search2Utils$Companion$mergeSearchResponses$1.label = 6;
                                    searchSection2 = companion.parseSearchSection(playlist2, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                                    if (searchSection2 != enumC18475a) {
                                        searchResultsResponse8 = searchResultsResponse4;
                                        searchResultsResponse8.setPlaylist((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                        String unused15 = Search2Utils.TAG;
                                        SearchResultsResponse.SearchSectionResultResponse album2 = searchResultsResponse4.getAlbum();
                                        search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                                        search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                                        search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                                        search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                                        search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                                        search2Utils$Companion$mergeSearchResponses$1.label = 7;
                                        searchSection2 = companion.parseSearchSection(album2, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                                        if (searchSection2 != enumC18475a) {
                                            searchResultsResponse9 = searchResultsResponse4;
                                            searchResultsResponse9.setAlbum((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                            String unused16 = Search2Utils.TAG;
                                            SearchResultsResponse.SearchSectionResultResponse artist2 = searchResultsResponse4.getArtist();
                                            search2Utils$Companion$mergeSearchResponses$1.L$0 = searchResultsResponse4;
                                            search2Utils$Companion$mergeSearchResponses$1.L$1 = searchResultsResponse4;
                                            search2Utils$Companion$mergeSearchResponses$1.L$2 = null;
                                            search2Utils$Companion$mergeSearchResponses$1.L$3 = null;
                                            search2Utils$Companion$mergeSearchResponses$1.L$4 = null;
                                            search2Utils$Companion$mergeSearchResponses$1.label = 8;
                                            searchSection2 = companion.parseSearchSection(artist2, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                                            if (searchSection2 != enumC18475a) {
                                                searchResultsResponse10 = searchResultsResponse4;
                                                searchResultsResponse11 = searchResultsResponse10;
                                                searchResultsResponse10.setArtist((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                                return searchResultsResponse11;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return enumC18475a;
                case 2:
                    searchResultsResponse3 = (SearchResultsResponse) search2Utils$Companion$mergeSearchResponses$1.L$4;
                    set3 = (Set) search2Utils$Companion$mergeSearchResponses$1.L$3;
                    searchResultsResponse4 = (SearchResultsResponse) search2Utils$Companion$mergeSearchResponses$1.L$2;
                    mediaApiResponse2 = (MediaApiResponse) search2Utils$Companion$mergeSearchResponses$1.L$1;
                    companion = (Companion) search2Utils$Companion$mergeSearchResponses$1.L$0;
                    C8541r.m11034b(searchSection2);
                    searchResultsResponse3.setTop((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                    String unused17 = Search2Utils.TAG;
                    SearchResultsResponse.SearchSectionResultResponse tv_movies3 = searchResultsResponse4.getTv_movies();
                    search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                    search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                    search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                    search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                    search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                    search2Utils$Companion$mergeSearchResponses$1.label = 3;
                    searchSection2 = companion.parseSearchSection(tv_movies3, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                    if (searchSection2 != enumC18475a) {
                        searchResultsResponse5 = searchResultsResponse4;
                        searchResultsResponse5.setTv_movies((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                        String unused18 = Search2Utils.TAG;
                        SearchResultsResponse.SearchSectionResultResponse episode3 = searchResultsResponse4.getEpisode();
                        search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                        search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                        search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                        search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                        search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                        search2Utils$Companion$mergeSearchResponses$1.label = 4;
                        searchSection2 = companion.parseSearchSection(episode3, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                        if (searchSection2 != enumC18475a) {
                            searchResultsResponse6 = searchResultsResponse4;
                            searchResultsResponse6.setEpisode((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                            String unused19 = Search2Utils.TAG;
                            SearchResultsResponse.SearchSectionResultResponse song3 = searchResultsResponse4.getSong();
                            search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                            search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                            search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                            search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                            search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                            search2Utils$Companion$mergeSearchResponses$1.label = 5;
                            searchSection2 = companion.parseSearchSection(song3, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                            if (searchSection2 != enumC18475a) {
                                searchResultsResponse7 = searchResultsResponse4;
                                searchResultsResponse7.setSong((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                String unused110 = Search2Utils.TAG;
                                SearchResultsResponse.SearchSectionResultResponse playlist3 = searchResultsResponse4.getPlaylist();
                                search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                                search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                                search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                                search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                                search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                                search2Utils$Companion$mergeSearchResponses$1.label = 6;
                                searchSection2 = companion.parseSearchSection(playlist3, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                                if (searchSection2 != enumC18475a) {
                                    searchResultsResponse8 = searchResultsResponse4;
                                    searchResultsResponse8.setPlaylist((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                    String unused111 = Search2Utils.TAG;
                                    SearchResultsResponse.SearchSectionResultResponse album3 = searchResultsResponse4.getAlbum();
                                    search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                                    search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                                    search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                                    search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                                    search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                                    search2Utils$Companion$mergeSearchResponses$1.label = 7;
                                    searchSection2 = companion.parseSearchSection(album3, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                                    if (searchSection2 != enumC18475a) {
                                        searchResultsResponse9 = searchResultsResponse4;
                                        searchResultsResponse9.setAlbum((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                        String unused112 = Search2Utils.TAG;
                                        SearchResultsResponse.SearchSectionResultResponse artist3 = searchResultsResponse4.getArtist();
                                        search2Utils$Companion$mergeSearchResponses$1.L$0 = searchResultsResponse4;
                                        search2Utils$Companion$mergeSearchResponses$1.L$1 = searchResultsResponse4;
                                        search2Utils$Companion$mergeSearchResponses$1.L$2 = null;
                                        search2Utils$Companion$mergeSearchResponses$1.L$3 = null;
                                        search2Utils$Companion$mergeSearchResponses$1.L$4 = null;
                                        search2Utils$Companion$mergeSearchResponses$1.label = 8;
                                        searchSection2 = companion.parseSearchSection(artist3, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                                        if (searchSection2 != enumC18475a) {
                                            searchResultsResponse10 = searchResultsResponse4;
                                            searchResultsResponse11 = searchResultsResponse10;
                                            searchResultsResponse10.setArtist((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                            return searchResultsResponse11;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return enumC18475a;
                case 3:
                    searchResultsResponse5 = (SearchResultsResponse) search2Utils$Companion$mergeSearchResponses$1.L$4;
                    set3 = (Set) search2Utils$Companion$mergeSearchResponses$1.L$3;
                    searchResultsResponse4 = (SearchResultsResponse) search2Utils$Companion$mergeSearchResponses$1.L$2;
                    mediaApiResponse2 = (MediaApiResponse) search2Utils$Companion$mergeSearchResponses$1.L$1;
                    companion = (Companion) search2Utils$Companion$mergeSearchResponses$1.L$0;
                    C8541r.m11034b(searchSection2);
                    searchResultsResponse5.setTv_movies((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                    String unused113 = Search2Utils.TAG;
                    SearchResultsResponse.SearchSectionResultResponse episode4 = searchResultsResponse4.getEpisode();
                    search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                    search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                    search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                    search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                    search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                    search2Utils$Companion$mergeSearchResponses$1.label = 4;
                    searchSection2 = companion.parseSearchSection(episode4, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                    if (searchSection2 != enumC18475a) {
                        searchResultsResponse6 = searchResultsResponse4;
                        searchResultsResponse6.setEpisode((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                        String unused114 = Search2Utils.TAG;
                        SearchResultsResponse.SearchSectionResultResponse song4 = searchResultsResponse4.getSong();
                        search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                        search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                        search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                        search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                        search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                        search2Utils$Companion$mergeSearchResponses$1.label = 5;
                        searchSection2 = companion.parseSearchSection(song4, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                        if (searchSection2 != enumC18475a) {
                            searchResultsResponse7 = searchResultsResponse4;
                            searchResultsResponse7.setSong((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                            String unused115 = Search2Utils.TAG;
                            SearchResultsResponse.SearchSectionResultResponse playlist4 = searchResultsResponse4.getPlaylist();
                            search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                            search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                            search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                            search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                            search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                            search2Utils$Companion$mergeSearchResponses$1.label = 6;
                            searchSection2 = companion.parseSearchSection(playlist4, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                            if (searchSection2 != enumC18475a) {
                                searchResultsResponse8 = searchResultsResponse4;
                                searchResultsResponse8.setPlaylist((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                String unused116 = Search2Utils.TAG;
                                SearchResultsResponse.SearchSectionResultResponse album4 = searchResultsResponse4.getAlbum();
                                search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                                search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                                search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                                search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                                search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                                search2Utils$Companion$mergeSearchResponses$1.label = 7;
                                searchSection2 = companion.parseSearchSection(album4, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                                if (searchSection2 != enumC18475a) {
                                    searchResultsResponse9 = searchResultsResponse4;
                                    searchResultsResponse9.setAlbum((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                    String unused117 = Search2Utils.TAG;
                                    SearchResultsResponse.SearchSectionResultResponse artist4 = searchResultsResponse4.getArtist();
                                    search2Utils$Companion$mergeSearchResponses$1.L$0 = searchResultsResponse4;
                                    search2Utils$Companion$mergeSearchResponses$1.L$1 = searchResultsResponse4;
                                    search2Utils$Companion$mergeSearchResponses$1.L$2 = null;
                                    search2Utils$Companion$mergeSearchResponses$1.L$3 = null;
                                    search2Utils$Companion$mergeSearchResponses$1.L$4 = null;
                                    search2Utils$Companion$mergeSearchResponses$1.label = 8;
                                    searchSection2 = companion.parseSearchSection(artist4, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                                    if (searchSection2 != enumC18475a) {
                                        searchResultsResponse10 = searchResultsResponse4;
                                        searchResultsResponse11 = searchResultsResponse10;
                                        searchResultsResponse10.setArtist((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                        return searchResultsResponse11;
                                    }
                                }
                            }
                        }
                    }
                    return enumC18475a;
                case 4:
                    searchResultsResponse6 = (SearchResultsResponse) search2Utils$Companion$mergeSearchResponses$1.L$4;
                    set3 = (Set) search2Utils$Companion$mergeSearchResponses$1.L$3;
                    searchResultsResponse4 = (SearchResultsResponse) search2Utils$Companion$mergeSearchResponses$1.L$2;
                    mediaApiResponse2 = (MediaApiResponse) search2Utils$Companion$mergeSearchResponses$1.L$1;
                    companion = (Companion) search2Utils$Companion$mergeSearchResponses$1.L$0;
                    C8541r.m11034b(searchSection2);
                    searchResultsResponse6.setEpisode((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                    String unused118 = Search2Utils.TAG;
                    SearchResultsResponse.SearchSectionResultResponse song5 = searchResultsResponse4.getSong();
                    search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                    search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                    search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                    search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                    search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                    search2Utils$Companion$mergeSearchResponses$1.label = 5;
                    searchSection2 = companion.parseSearchSection(song5, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                    if (searchSection2 != enumC18475a) {
                        searchResultsResponse7 = searchResultsResponse4;
                        searchResultsResponse7.setSong((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                        String unused119 = Search2Utils.TAG;
                        SearchResultsResponse.SearchSectionResultResponse playlist5 = searchResultsResponse4.getPlaylist();
                        search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                        search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                        search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                        search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                        search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                        search2Utils$Companion$mergeSearchResponses$1.label = 6;
                        searchSection2 = companion.parseSearchSection(playlist5, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                        if (searchSection2 != enumC18475a) {
                            searchResultsResponse8 = searchResultsResponse4;
                            searchResultsResponse8.setPlaylist((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                            String unused1110 = Search2Utils.TAG;
                            SearchResultsResponse.SearchSectionResultResponse album5 = searchResultsResponse4.getAlbum();
                            search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                            search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                            search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                            search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                            search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                            search2Utils$Companion$mergeSearchResponses$1.label = 7;
                            searchSection2 = companion.parseSearchSection(album5, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                            if (searchSection2 != enumC18475a) {
                                searchResultsResponse9 = searchResultsResponse4;
                                searchResultsResponse9.setAlbum((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                String unused1111 = Search2Utils.TAG;
                                SearchResultsResponse.SearchSectionResultResponse artist5 = searchResultsResponse4.getArtist();
                                search2Utils$Companion$mergeSearchResponses$1.L$0 = searchResultsResponse4;
                                search2Utils$Companion$mergeSearchResponses$1.L$1 = searchResultsResponse4;
                                search2Utils$Companion$mergeSearchResponses$1.L$2 = null;
                                search2Utils$Companion$mergeSearchResponses$1.L$3 = null;
                                search2Utils$Companion$mergeSearchResponses$1.L$4 = null;
                                search2Utils$Companion$mergeSearchResponses$1.label = 8;
                                searchSection2 = companion.parseSearchSection(artist5, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                                if (searchSection2 != enumC18475a) {
                                    searchResultsResponse10 = searchResultsResponse4;
                                    searchResultsResponse11 = searchResultsResponse10;
                                    searchResultsResponse10.setArtist((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                    return searchResultsResponse11;
                                }
                            }
                        }
                    }
                    return enumC18475a;
                case 5:
                    searchResultsResponse7 = (SearchResultsResponse) search2Utils$Companion$mergeSearchResponses$1.L$4;
                    set3 = (Set) search2Utils$Companion$mergeSearchResponses$1.L$3;
                    searchResultsResponse4 = (SearchResultsResponse) search2Utils$Companion$mergeSearchResponses$1.L$2;
                    mediaApiResponse2 = (MediaApiResponse) search2Utils$Companion$mergeSearchResponses$1.L$1;
                    companion = (Companion) search2Utils$Companion$mergeSearchResponses$1.L$0;
                    C8541r.m11034b(searchSection2);
                    searchResultsResponse7.setSong((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                    String unused1112 = Search2Utils.TAG;
                    SearchResultsResponse.SearchSectionResultResponse playlist6 = searchResultsResponse4.getPlaylist();
                    search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                    search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                    search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                    search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                    search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                    search2Utils$Companion$mergeSearchResponses$1.label = 6;
                    searchSection2 = companion.parseSearchSection(playlist6, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                    if (searchSection2 != enumC18475a) {
                        searchResultsResponse8 = searchResultsResponse4;
                        searchResultsResponse8.setPlaylist((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                        String unused1113 = Search2Utils.TAG;
                        SearchResultsResponse.SearchSectionResultResponse album6 = searchResultsResponse4.getAlbum();
                        search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                        search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                        search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                        search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                        search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                        search2Utils$Companion$mergeSearchResponses$1.label = 7;
                        searchSection2 = companion.parseSearchSection(album6, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                        if (searchSection2 != enumC18475a) {
                            searchResultsResponse9 = searchResultsResponse4;
                            searchResultsResponse9.setAlbum((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                            String unused1114 = Search2Utils.TAG;
                            SearchResultsResponse.SearchSectionResultResponse artist6 = searchResultsResponse4.getArtist();
                            search2Utils$Companion$mergeSearchResponses$1.L$0 = searchResultsResponse4;
                            search2Utils$Companion$mergeSearchResponses$1.L$1 = searchResultsResponse4;
                            search2Utils$Companion$mergeSearchResponses$1.L$2 = null;
                            search2Utils$Companion$mergeSearchResponses$1.L$3 = null;
                            search2Utils$Companion$mergeSearchResponses$1.L$4 = null;
                            search2Utils$Companion$mergeSearchResponses$1.label = 8;
                            searchSection2 = companion.parseSearchSection(artist6, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                            if (searchSection2 != enumC18475a) {
                                searchResultsResponse10 = searchResultsResponse4;
                                searchResultsResponse11 = searchResultsResponse10;
                                searchResultsResponse10.setArtist((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                                return searchResultsResponse11;
                            }
                        }
                    }
                    return enumC18475a;
                case 6:
                    searchResultsResponse8 = (SearchResultsResponse) search2Utils$Companion$mergeSearchResponses$1.L$4;
                    set3 = (Set) search2Utils$Companion$mergeSearchResponses$1.L$3;
                    searchResultsResponse4 = (SearchResultsResponse) search2Utils$Companion$mergeSearchResponses$1.L$2;
                    mediaApiResponse2 = (MediaApiResponse) search2Utils$Companion$mergeSearchResponses$1.L$1;
                    companion = (Companion) search2Utils$Companion$mergeSearchResponses$1.L$0;
                    C8541r.m11034b(searchSection2);
                    searchResultsResponse8.setPlaylist((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                    String unused1115 = Search2Utils.TAG;
                    SearchResultsResponse.SearchSectionResultResponse album7 = searchResultsResponse4.getAlbum();
                    search2Utils$Companion$mergeSearchResponses$1.L$0 = companion;
                    search2Utils$Companion$mergeSearchResponses$1.L$1 = mediaApiResponse2;
                    search2Utils$Companion$mergeSearchResponses$1.L$2 = searchResultsResponse4;
                    search2Utils$Companion$mergeSearchResponses$1.L$3 = set3;
                    search2Utils$Companion$mergeSearchResponses$1.L$4 = searchResultsResponse4;
                    search2Utils$Companion$mergeSearchResponses$1.label = 7;
                    searchSection2 = companion.parseSearchSection(album7, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                    if (searchSection2 != enumC18475a) {
                        searchResultsResponse9 = searchResultsResponse4;
                        searchResultsResponse9.setAlbum((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                        String unused1116 = Search2Utils.TAG;
                        SearchResultsResponse.SearchSectionResultResponse artist7 = searchResultsResponse4.getArtist();
                        search2Utils$Companion$mergeSearchResponses$1.L$0 = searchResultsResponse4;
                        search2Utils$Companion$mergeSearchResponses$1.L$1 = searchResultsResponse4;
                        search2Utils$Companion$mergeSearchResponses$1.L$2 = null;
                        search2Utils$Companion$mergeSearchResponses$1.L$3 = null;
                        search2Utils$Companion$mergeSearchResponses$1.L$4 = null;
                        search2Utils$Companion$mergeSearchResponses$1.label = 8;
                        searchSection2 = companion.parseSearchSection(artist7, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                        if (searchSection2 != enumC18475a) {
                            searchResultsResponse10 = searchResultsResponse4;
                            searchResultsResponse11 = searchResultsResponse10;
                            searchResultsResponse10.setArtist((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                            return searchResultsResponse11;
                        }
                    }
                    return enumC18475a;
                case 7:
                    searchResultsResponse9 = (SearchResultsResponse) search2Utils$Companion$mergeSearchResponses$1.L$4;
                    set3 = (Set) search2Utils$Companion$mergeSearchResponses$1.L$3;
                    searchResultsResponse4 = (SearchResultsResponse) search2Utils$Companion$mergeSearchResponses$1.L$2;
                    mediaApiResponse2 = (MediaApiResponse) search2Utils$Companion$mergeSearchResponses$1.L$1;
                    companion = (Companion) search2Utils$Companion$mergeSearchResponses$1.L$0;
                    C8541r.m11034b(searchSection2);
                    searchResultsResponse9.setAlbum((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                    String unused1117 = Search2Utils.TAG;
                    SearchResultsResponse.SearchSectionResultResponse artist8 = searchResultsResponse4.getArtist();
                    search2Utils$Companion$mergeSearchResponses$1.L$0 = searchResultsResponse4;
                    search2Utils$Companion$mergeSearchResponses$1.L$1 = searchResultsResponse4;
                    search2Utils$Companion$mergeSearchResponses$1.L$2 = null;
                    search2Utils$Companion$mergeSearchResponses$1.L$3 = null;
                    search2Utils$Companion$mergeSearchResponses$1.L$4 = null;
                    search2Utils$Companion$mergeSearchResponses$1.label = 8;
                    searchSection2 = companion.parseSearchSection(artist8, mediaApiResponse2, set3, search2Utils$Companion$mergeSearchResponses$1);
                    if (searchSection2 != enumC18475a) {
                        searchResultsResponse10 = searchResultsResponse4;
                        searchResultsResponse11 = searchResultsResponse10;
                        searchResultsResponse10.setArtist((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                        return searchResultsResponse11;
                    }
                    return enumC18475a;
                case 8:
                    searchResultsResponse10 = (SearchResultsResponse) search2Utils$Companion$mergeSearchResponses$1.L$1;
                    searchResultsResponse11 = (SearchResultsResponse) search2Utils$Companion$mergeSearchResponses$1.L$0;
                    C8541r.m11034b(searchSection2);
                    searchResultsResponse10.setArtist((SearchResultsResponse.SearchSectionResultResponse) searchSection2);
                    return searchResultsResponse11;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:45:0x00db  */
        /* JADX WARN: Code duplicated, block: B:49:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:50:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:53:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:54:0x0103  */
        /* JADX WARN: Code duplicated, block: B:57:0x011a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:58:0x011b  */
        /* JADX WARN: Code duplicated, block: B:61:0x0127  */
        /* JADX WARN: Code duplicated, block: B:63:0x0130  */
        /* JADX WARN: Code duplicated, block: B:65:0x0135  */
        /* JADX WARN: Code duplicated, block: B:67:0x0142 A[LOOP:0: B:36:0x00a3->B:67:0x0142, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:75:0x00de A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x011b -> B:59:0x0123). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:38:0x00a9
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object parseSearchSection(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r10, com.apple.android.music.mediaapi.repository.MediaApiResponse r11, java.util.Set<java.lang.Integer> r12, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse> r13) {
            /*
                Method dump skipped, instruction units count: 366
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.Search2Utils.Companion.parseSearchSection(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse, com.apple.android.music.mediaapi.repository.MediaApiResponse, java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object mergeStoreResultsWithLibrary(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiSearchResultsResponse> continuation) {
            Search2Utils$Companion$mergeStoreResultsWithLibrary$1 search2Utils$Companion$mergeStoreResultsWithLibrary$1;
            SearchResultsResponse results;
            SearchResultsResponse.SearchSectionResultResponse artist;
            List<MediaEntity> data;
            SearchResultsResponse.SearchSectionResultResponse artist2;
            SearchResultsResponse results2;
            SearchResultsResponse.SearchSectionResultResponse album;
            SearchResultsResponse results3;
            SearchResultsResponse.SearchSectionResultResponse album2;
            SearchResultsResponse results4;
            SearchResultsResponse.SearchSectionResultResponse playlist;
            List<MediaEntity> data2;
            SearchResultsResponse.SearchSectionResultResponse playlist2;
            SearchResultsResponse results5;
            SearchResultsResponse.SearchSectionResultResponse episode;
            List<MediaEntity> data3;
            SearchResultsResponse.SearchSectionResultResponse episode2;
            SearchResultsResponse results6;
            SearchResultsResponse.SearchSectionResultResponse music_video;
            List<MediaEntity> data4;
            SearchResultsResponse.SearchSectionResultResponse music_video2;
            SearchResultsResponse results7;
            SearchResultsResponse.SearchSectionResultResponse tv_movies;
            List<MediaEntity> data5;
            SearchResultsResponse.SearchSectionResultResponse tv_movies2;
            SearchResultsResponse results8;
            SearchResultsResponse.SearchSectionResultResponse song;
            List<MediaEntity> data6;
            SearchResultsResponse.SearchSectionResultResponse song2;
            SearchResultsResponse results9;
            SearchResultsResponse.SearchSectionResultResponse top;
            List<MediaEntity> data7;
            SearchResultsResponse.SearchSectionResultResponse top2;
            MediaApiSearchResultsResponse mediaApiSearchResultsResponse2;
            MediaEntity[] data8;
            SearchResultsResponse searchResultsResponse;
            if (continuation instanceof Search2Utils$Companion$mergeStoreResultsWithLibrary$1) {
                search2Utils$Companion$mergeStoreResultsWithLibrary$1 = (Search2Utils$Companion$mergeStoreResultsWithLibrary$1) continuation;
                int i10 = search2Utils$Companion$mergeStoreResultsWithLibrary$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    search2Utils$Companion$mergeStoreResultsWithLibrary$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    search2Utils$Companion$mergeStoreResultsWithLibrary$1 = new Search2Utils$Companion$mergeStoreResultsWithLibrary$1(this, continuation);
                }
            } else {
                search2Utils$Companion$mergeStoreResultsWithLibrary$1 = new Search2Utils$Companion$mergeStoreResultsWithLibrary$1(this, continuation);
            }
            Object objQueryEntitiesInLibrary = search2Utils$Companion$mergeStoreResultsWithLibrary$1.result;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = search2Utils$Companion$mergeStoreResultsWithLibrary$1.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    mediaApiSearchResultsResponse = (MediaApiSearchResultsResponse) search2Utils$Companion$mergeStoreResultsWithLibrary$1.L$1;
                    this = (Companion) search2Utils$Companion$mergeStoreResultsWithLibrary$1.L$0;
                    C8541r.m11034b(objQueryEntitiesInLibrary);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mediaApiSearchResultsResponse2 = (MediaApiSearchResultsResponse) search2Utils$Companion$mergeStoreResultsWithLibrary$1.L$0;
                    C8541r.m11034b(objQueryEntitiesInLibrary);
                }
                searchResultsResponse = (SearchResultsResponse) objQueryEntitiesInLibrary;
                if (searchResultsResponse != null && mediaApiSearchResultsResponse2 != null) {
                    mediaApiSearchResultsResponse2.setResults(searchResultsResponse);
                }
                return mediaApiSearchResultsResponse2;
            }
            C8541r.m11034b(objQueryEntitiesInLibrary);
            String unused = Search2Utils.TAG;
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).mo15094r()) {
                String unused2 = Search2Utils.TAG;
                return mediaApiSearchResultsResponse;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (mediaApiSearchResultsResponse != null && (results9 = mediaApiSearchResultsResponse.getResults()) != null && (top = results9.getTop()) != null && (data7 = top.getData()) != null && (!data7.isEmpty())) {
                SearchResultsResponse results10 = mediaApiSearchResultsResponse.getResults();
                List<MediaEntity> data9 = (results10 == null || (top2 = results10.getTop()) == null) ? null : top2.getData();
                String unused3 = Search2Utils.TAG;
                if (data9 != null) {
                    new Integer(data9.size());
                }
                C19981l.m26522d(data9);
                linkedHashSet.addAll(data9);
            }
            if (mediaApiSearchResultsResponse != null && (results8 = mediaApiSearchResultsResponse.getResults()) != null && (song = results8.getSong()) != null && (data6 = song.getData()) != null && (!data6.isEmpty())) {
                SearchResultsResponse results11 = mediaApiSearchResultsResponse.getResults();
                List<MediaEntity> data10 = (results11 == null || (song2 = results11.getSong()) == null) ? null : song2.getData();
                String unused4 = Search2Utils.TAG;
                if (data10 != null) {
                    new Integer(data10.size());
                }
                C19981l.m26522d(data10);
                linkedHashSet.addAll(data10);
            }
            if (mediaApiSearchResultsResponse != null && (results7 = mediaApiSearchResultsResponse.getResults()) != null && (tv_movies = results7.getTv_movies()) != null && (data5 = tv_movies.getData()) != null && (!data5.isEmpty())) {
                SearchResultsResponse results12 = mediaApiSearchResultsResponse.getResults();
                List<MediaEntity> data11 = (results12 == null || (tv_movies2 = results12.getTv_movies()) == null) ? null : tv_movies2.getData();
                String unused5 = Search2Utils.TAG;
                if (data11 != null) {
                    new Integer(data11.size());
                }
                C19981l.m26522d(data11);
                linkedHashSet.addAll(data11);
            }
            if (mediaApiSearchResultsResponse != null && (results6 = mediaApiSearchResultsResponse.getResults()) != null && (music_video = results6.getMusic_video()) != null && (data4 = music_video.getData()) != null && (!data4.isEmpty())) {
                SearchResultsResponse results13 = mediaApiSearchResultsResponse.getResults();
                List<MediaEntity> data12 = (results13 == null || (music_video2 = results13.getMusic_video()) == null) ? null : music_video2.getData();
                String unused6 = Search2Utils.TAG;
                if (data12 != null) {
                    new Integer(data12.size());
                }
                C19981l.m26522d(data12);
                linkedHashSet.addAll(data12);
            }
            if (mediaApiSearchResultsResponse != null && (results5 = mediaApiSearchResultsResponse.getResults()) != null && (episode = results5.getEpisode()) != null && (data3 = episode.getData()) != null && (!data3.isEmpty())) {
                SearchResultsResponse results14 = mediaApiSearchResultsResponse.getResults();
                List<MediaEntity> data13 = (results14 == null || (episode2 = results14.getEpisode()) == null) ? null : episode2.getData();
                String unused7 = Search2Utils.TAG;
                if (data13 != null) {
                    new Integer(data13.size());
                }
                C19981l.m26522d(data13);
                linkedHashSet.addAll(data13);
            }
            if (mediaApiSearchResultsResponse != null && (results4 = mediaApiSearchResultsResponse.getResults()) != null && (playlist = results4.getPlaylist()) != null && (data2 = playlist.getData()) != null && (!data2.isEmpty())) {
                SearchResultsResponse results15 = mediaApiSearchResultsResponse.getResults();
                List<MediaEntity> data14 = (results15 == null || (playlist2 = results15.getPlaylist()) == null) ? null : playlist2.getData();
                C19981l.m26522d(data14);
                linkedHashSet.addAll(data14);
            }
            List<MediaEntity> data15 = (mediaApiSearchResultsResponse == null || (results3 = mediaApiSearchResultsResponse.getResults()) == null || (album2 = results3.getAlbum()) == null) ? null : album2.getData();
            if (data15 != null && !data15.isEmpty()) {
                List<MediaEntity> data16 = (mediaApiSearchResultsResponse == null || (results2 = mediaApiSearchResultsResponse.getResults()) == null || (album = results2.getAlbum()) == null) ? null : album.getData();
                String unused8 = Search2Utils.TAG;
                if (data16 != null) {
                    new Integer(data16.size());
                }
                C19981l.m26522d(data16);
                linkedHashSet.addAll(data16);
            }
            if (mediaApiSearchResultsResponse != null && (results = mediaApiSearchResultsResponse.getResults()) != null && (artist = results.getArtist()) != null && (data = artist.getData()) != null && (!data.isEmpty())) {
                SearchResultsResponse results16 = mediaApiSearchResultsResponse.getResults();
                List<MediaEntity> data17 = (results16 == null || (artist2 = results16.getArtist()) == null) ? null : artist2.getData();
                C19981l.m26522d(data17);
                linkedHashSet.addAll(data17);
            }
            String unused9 = Search2Utils.TAG;
            linkedHashSet.size();
            if (linkedHashSet.isEmpty()) {
                return mediaApiSearchResultsResponse;
            }
            List<? extends MediaEntity> listM14426M0 = C10083v.m14426M0(linkedHashSet);
            search2Utils$Companion$mergeStoreResultsWithLibrary$1.L$0 = this;
            search2Utils$Companion$mergeStoreResultsWithLibrary$1.L$1 = mediaApiSearchResultsResponse;
            search2Utils$Companion$mergeStoreResultsWithLibrary$1.label = 1;
            objQueryEntitiesInLibrary = queryEntitiesInLibrary(listM14426M0, interfaceC4052G, search2Utils$Companion$mergeStoreResultsWithLibrary$1);
            if (objQueryEntitiesInLibrary != enumC18475a) {
            }
            return enumC18475a;
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objQueryEntitiesInLibrary;
            if (mediaApiResponse != null && (data8 = mediaApiResponse.getData()) != null) {
                new Integer(data8.length);
            }
            String unused10 = Search2Utils.TAG;
            SearchResultsResponse results17 = mediaApiSearchResultsResponse != null ? mediaApiSearchResultsResponse.getResults() : null;
            Set<Integer> setM14383q0 = C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2)});
            search2Utils$Companion$mergeStoreResultsWithLibrary$1.L$0 = mediaApiSearchResultsResponse;
            search2Utils$Companion$mergeStoreResultsWithLibrary$1.L$1 = null;
            search2Utils$Companion$mergeStoreResultsWithLibrary$1.label = 2;
            objQueryEntitiesInLibrary = this.mergeSearchResponses(mediaApiResponse, results17, setM14383q0, search2Utils$Companion$mergeStoreResultsWithLibrary$1);
            if (objQueryEntitiesInLibrary != enumC18475a) {
                mediaApiSearchResultsResponse2 = mediaApiSearchResultsResponse;
                searchResultsResponse = (SearchResultsResponse) objQueryEntitiesInLibrary;
                if (searchResultsResponse != null) {
                    mediaApiSearchResultsResponse2.setResults(searchResultsResponse);
                }
                return mediaApiSearchResultsResponse2;
            }
            return enumC18475a;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object queryEntitiesInLibrary(List<? extends MediaEntity> list, InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiResponse> continuation) {
            Search2Utils$Companion$queryEntitiesInLibrary$1 search2Utils$Companion$queryEntitiesInLibrary$1;
            MediaApiResponse mediaApiResponse;
            MediaEntity[] data;
            MediaEntity[] data2;
            if (continuation instanceof Search2Utils$Companion$queryEntitiesInLibrary$1) {
                search2Utils$Companion$queryEntitiesInLibrary$1 = (Search2Utils$Companion$queryEntitiesInLibrary$1) continuation;
                int i10 = search2Utils$Companion$queryEntitiesInLibrary$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    search2Utils$Companion$queryEntitiesInLibrary$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    search2Utils$Companion$queryEntitiesInLibrary$1 = new Search2Utils$Companion$queryEntitiesInLibrary$1(this, continuation);
                }
            } else {
                search2Utils$Companion$queryEntitiesInLibrary$1 = new Search2Utils$Companion$queryEntitiesInLibrary$1(this, continuation);
            }
            Object objM1121b = search2Utils$Companion$queryEntitiesInLibrary$1.result;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = search2Utils$Companion$queryEntitiesInLibrary$1.label;
            if (i11 == 0) {
                C8541r.m11034b(objM1121b);
                String unused = Search2Utils.TAG;
                list.size();
                mediaApiResponse = null;
                if (list.isEmpty()) {
                    return null;
                }
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).mo15094r()) {
                    String unused2 = Search2Utils.TAG;
                    Objects.toString(mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).f38372h : null);
                } else {
                    List<InterfaceC4066N<MediaApiResponse>> listCreateDeferredQueriesPerType = createDeferredQueriesPerType(createEntityTypeBuckets(list), interfaceC4052G);
                    search2Utils$Companion$queryEntitiesInLibrary$1.label = 1;
                    objM1121b = C0582E.m1121b(listCreateDeferredQueriesPerType, search2Utils$Companion$queryEntitiesInLibrary$1);
                    if (objM1121b == enumC18475a) {
                        return enumC18475a;
                    }
                }
                String unused3 = Search2Utils.TAG;
                if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                    new Integer(data.length);
                }
                Objects.toString(mediaApiResponse);
                return mediaApiResponse;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM1121b);
            mediaApiResponse = (MediaApiResponse) objM1121b;
            String unused4 = Search2Utils.TAG;
            if (mediaApiResponse != null && (data2 = mediaApiResponse.getData()) != null) {
                new Integer(data2.length);
            }
            String unused5 = Search2Utils.TAG;
            if (mediaApiResponse != null) {
                new Integer(data.length);
            }
            Objects.toString(mediaApiResponse);
            return mediaApiResponse;
        }

        private Companion() {
        }
    }
}
