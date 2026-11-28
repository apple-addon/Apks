package com.apple.android.music.search;

import H.C1151a;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.Y;
import Qj.InterfaceC1833h;
import Qj.n0;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSearchSession;
import com.apple.android.music.mediaapi.repository.Search2Utils;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.BagConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.C3140d;
import p042bi.H;
import p042bi.L;
import p042bi.n;
import p042bi.v;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 p2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0003qrsB)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00170\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00170\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u001f\u0010 \u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0011¢\u0006\u0004\b'\u0010(J\u0015\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u0004\u0018\u00010.2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b2\u00103J\u001d\u00107\u001a\u00020\u00112\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020)¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\u00020\u00112\b\u0010;\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010@\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0011H\u0002¢\u0006\u0004\bB\u0010(J\u000f\u0010C\u001a\u00020\u0011H\u0002¢\u0006\u0004\bC\u0010(J\u000f\u0010D\u001a\u00020\u0011H\u0002¢\u0006\u0004\bD\u0010(J\u0019\u0010E\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\bE\u0010AJ9\u0010J\u001a\u00020\u00112\u0016\u0010F\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0017\u0018\u00010\u00162\u0006\u0010H\u001a\u00020G2\b\u0010I\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\bJ\u0010KJ\u0019\u0010L\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\bL\u0010AJ\u000f\u0010M\u001a\u00020\u001cH\u0002¢\u0006\u0004\bM\u0010&J\u000f\u0010N\u001a\u00020>H\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020+H\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bR\u0010SJ!\u0010T\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bT\u00101J\u0017\u0010W\u001a\n\u0012\u0004\u0012\u00020V\u0018\u00010UH\u0002¢\u0006\u0004\bW\u0010XJ'\u0010Z\u001a\u00020\u00112\u000e\u0010Y\u001a\n\u0012\u0004\u0012\u00020V\u0018\u00010U2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bZ\u0010[R$\u0010\\\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R$\u0010^\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010aR\u0018\u0010b\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010fR\u001c\u0010i\u001a\b\u0012\u0004\u0012\u00020)0h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0017\u0010l\u001a\u00020k8\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o¨\u0006t"}, d2 = {"Lcom/apple/android/music/search/Search2PageResultsViewModel;", "Lcom/apple/android/music/search/Search2ViewModel;", "Lcom/apple/android/music/search/Search2PageResultsViewModel$d;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getSearchResultsMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "", "selectedFilterIndex", "", "setSelectedFilterIndex", "(I)V", "getSelectedFilterIndex", "()I", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "getSearchResultsPageLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/search/Search2PageResultsViewModel$c;", "getParsedEntitiesLiveData", "", "searchTerm", "LDa/a$a;", "searchType", "performSearch", "(Ljava/lang/String;LDa/a$a;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "getPageUrl", "()Ljava/lang/String;", "refreshSearchResultsData", "()V", "Lz9/f;", "searchSectionType", "", "isSearchSectionFetched", "(Lz9/f;)Z", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "searchResponse", "fetchEntities", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lz9/f;)V", "getCacheEntities", "(Lz9/f;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "e", "searchSection", "removeItemForSearchSection", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;Lz9/f;)V", "registerSearchResultsListener", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "meta", "setSearchResultsMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "response", "maybeUpdateLocalCache", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V", "notifySearchCachedResponse", "notifyLoading", "notifyError", "notifyResults", "liveData", "Lcom/apple/android/music/common/U0;", "state", "payload", "postToLiveData", "(Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/common/U0;Lcom/apple/android/music/search/Search2PageResultsViewModel$d;)V", "mergeLibraryTvEpisodesToTvMoviesFilter", "getStoreConfigLanguage", "getCachedSearchResultsResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "isSearchResultsCacheResponseExist", "()Z", "addFetchedSection", "(Lz9/f;)V", "notifyFetchedEntitiesResults", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSharedPlaylists", "()Ljava/util/List;", "parsedEntities", "cacheEntities", "(Ljava/util/List;Lz9/f;)V", "pageResultsLiveData", "Landroidx/lifecycle/MutableLiveData;", "parsedEntitiesLiveData", "searchResultsMeta", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "I", "storeFrontID", "Ljava/lang/String;", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "appSearchResultsResponse", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "appSearchSocialProfilesResultsResponse", "", "fetchedSearchSectionsSet", "Ljava/util/Set;", "LNj/D;", "searchErrorHandler", "LNj/D;", "getSearchErrorHandler", "()LNj/D;", "Companion", "d", "c", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Search2PageResultsViewModel extends Search2ViewModel<d> {
    public static final int $stable = 8;
    private static final String TAG = "Search2PageResultsViewModel";
    private SearchResultsResponse appSearchResultsResponse;
    private SearchResultsResponse appSearchSocialProfilesResultsResponse;
    private Set<? extends p515z9.f> fetchedSearchSectionsSet;
    private MutableLiveData<T0<d>> pageResultsLiveData;
    private MutableLiveData<T0<c>> parsedEntitiesLiveData;
    private final D searchErrorHandler;
    private Meta searchResultsMeta;
    private int selectedFilterIndex;
    private String storeFrontID;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search.Search2PageResultsViewModel$1", f = "Search2PageResultsViewModel.kt", l = {69}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48808a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Search2PageResultsViewModel.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48808a;
            if (i10 == 0) {
                r.b(obj);
                this.f48808a = 1;
                if (Search2PageResultsViewModel.this.registerSearchResultsListener(this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SearchResultsResponse.SearchSectionResultResponse f48810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p515z9.f f48811b;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AppSearchResultsResponse f48812a;

        public d() {
            this(null);
        }

        public d(AppSearchResultsResponse appSearchResultsResponse) {
            this.f48812a = appSearchResultsResponse;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48813a;

        static {
            int[] iArr = new int[p515z9.f.values().length];
            try {
                iArr[p515z9.f.PROFILES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p515z9.f.TOP_RESULTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p515z9.f.ARTISTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p515z9.f.ALBUMS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p515z9.f.SONGS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p515z9.f.PLAYLISTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p515z9.f.RADIO_EPISODES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[p515z9.f.STATIONS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[p515z9.f.MUSIC_VIDEOS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[p515z9.f.VIDEO_EXTRAS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[p515z9.f.RADIO_SHOWS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[p515z9.f.RECORD_LABELS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[p515z9.f.CURATORS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[p515z9.f.CATEGORIES.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            f48813a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search.Search2PageResultsViewModel$fetchEntities$1", f = "Search2PageResultsViewModel.kt", l = {BR.repeatActionAllowed}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p515z9.f f48815b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ SearchResultsResponse.SearchSectionResultResponse f48816c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Search2PageResultsViewModel f48817d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p515z9.f fVar, SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse, Search2PageResultsViewModel search2PageResultsViewModel, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f48815b = fVar;
            this.f48816c = searchSectionResultResponse;
            this.f48817d = search2PageResultsViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f48815b, this.f48816c, this.f48817d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.Map] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            List sharedPlaylists;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48814a;
            Search2PageResultsViewModel search2PageResultsViewModel = this.f48817d;
            p515z9.f fVar = this.f48815b;
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.f48816c;
            if (i10 == 0) {
                r.b(obj);
                String unused = Search2PageResultsViewModel.TAG;
                Objects.toString(fVar);
                List<MediaEntity> data = searchSectionResultResponse != null ? searchSectionResultResponse.getData() : null;
                List<MediaEntity> list = data;
                if (list == null || list.isEmpty()) {
                    String unused2 = Search2PageResultsViewModel.TAG;
                    return Unit.f62964a;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = data.iterator();
                while (it.hasNext()) {
                    String id2 = ((MediaEntity) it.next()).getId();
                    if (id2 != null) {
                        arrayList.add(id2);
                    }
                }
                MediaEntity mediaEntity = (MediaEntity) v.d0(data);
                String type = mediaEntity != null ? mediaEntity.getType() : null;
                String unused3 = Search2PageResultsViewModel.TAG;
                if (type == null || type.length() == 0) {
                    String unused4 = Search2PageResultsViewModel.TAG;
                    search2PageResultsViewModel.cacheEntities(searchSectionResultResponse.getData(), fVar);
                    search2PageResultsViewModel.notifyFetchedEntitiesResults(searchSectionResultResponse, fVar);
                    return Unit.f62964a;
                }
                MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
                ?? r10 = Ia.g.f7576d;
                this.f48814a = 1;
                obj = companion.getEntitiesWithIds(type, arrayList, r10, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            String unused5 = Search2PageResultsViewModel.TAG;
            Objects.toString(fVar);
            Objects.toString(mediaApiResponse);
            MediaEntity[] data2 = mediaApiResponse != null ? mediaApiResponse.getData() : null;
            if (data2 != null && data2.length != 0) {
                MediaEntity[] data3 = mediaApiResponse.getData();
                searchSectionResultResponse.setData(data3 != null ? n.m0(data3) : null);
            }
            if (fVar == p515z9.f.PLAYLISTS && (sharedPlaylists = search2PageResultsViewModel.getSharedPlaylists()) != null) {
                List<MediaEntity> data4 = searchSectionResultResponse.getData();
                ArrayList arrayListO0 = data4 != null ? v.O0(data4) : null;
                if (arrayListO0 != null) {
                    arrayListO0.addAll(sharedPlaylists);
                }
                searchSectionResultResponse.setData(arrayListO0);
            }
            search2PageResultsViewModel.cacheEntities(searchSectionResultResponse.getData(), fVar);
            search2PageResultsViewModel.notifyFetchedEntitiesResults(searchSectionResultResponse, fVar);
            search2PageResultsViewModel.addFetchedSection(fVar);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search.Search2PageResultsViewModel$performSearch$2", f = "Search2PageResultsViewModel.kt", l = {192}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Search2PageResultsViewModel f48818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48819b;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Search2PageResultsViewModel.this.new g(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Search2PageResultsViewModel search2PageResultsViewModel;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48819b;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                Search2PageResultsViewModel search2PageResultsViewModel2 = Search2PageResultsViewModel.this;
                this.f48818a = search2PageResultsViewModel2;
                this.f48819b = 1;
                obj = mediaApi.f0(this);
                if (obj == aVar) {
                    return aVar;
                }
                search2PageResultsViewModel = search2PageResultsViewModel2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                search2PageResultsViewModel = this.f48818a;
                r.b(obj);
            }
            search2PageResultsViewModel.storeFrontID = (String) obj;
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search.Search2PageResultsViewModel$refreshSearchResultsData$1", f = "Search2PageResultsViewModel.kt", l = {BR.nonProfileFollowButtonText}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MutableLiveData f48821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48822b;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Search2PageResultsViewModel.this.new h(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MutableLiveData mutableLiveData;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48822b;
            Search2PageResultsViewModel search2PageResultsViewModel = Search2PageResultsViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                if (search2PageResultsViewModel.isSearchResultsCacheResponseExist()) {
                    String unused = Search2PageResultsViewModel.TAG;
                    search2PageResultsViewModel.getLastSearchedTerm();
                    search2PageResultsViewModel.getLastSearchedTerm();
                    MutableLiveData mutableLiveData2 = search2PageResultsViewModel.pageResultsLiveData;
                    MediaApiSearchResultsResponse cachedSearchResultsResponse = search2PageResultsViewModel.getCachedSearchResultsResponse();
                    Search2Utils.Companion companion = Search2Utils.INSTANCE;
                    p413u3.a aVarA = c0.a(search2PageResultsViewModel);
                    this.f48821a = mutableLiveData2;
                    this.f48822b = 1;
                    Object objMergeStoreResultsWithLibrary = companion.mergeStoreResultsWithLibrary(cachedSearchResultsResponse, aVarA, this);
                    if (objMergeStoreResultsWithLibrary == aVar) {
                        return aVar;
                    }
                    obj = objMergeStoreResultsWithLibrary;
                    mutableLiveData = mutableLiveData2;
                }
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableLiveData = this.f48821a;
            r.b(obj);
            MediaApiSearchResultsResponse mediaApiSearchResultsResponse = (MediaApiSearchResultsResponse) obj;
            search2PageResultsViewModel.postToLiveData(mutableLiveData, U0.CACHED, new d(new AppSearchResultsResponse(mediaApiSearchResultsResponse != null ? mediaApiSearchResultsResponse.getResults() : null)));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search.Search2PageResultsViewModel", f = "Search2PageResultsViewModel.kt", l = {74}, m = "registerSearchResultsListener")
    public static final class i extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f48824a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f48826c;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f48824a = obj;
            this.f48826c |= Integer.MIN_VALUE;
            return Search2PageResultsViewModel.this.registerSearchResultsListener(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j<T> implements InterfaceC1833h {
        public j() {
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            MediaApiSearchResultsResponse mediaApiSearchResultsResponse = (MediaApiSearchResultsResponse) obj;
            String unused = Search2PageResultsViewModel.TAG;
            MediaApiRepository.SearchSessionType searchSessionType = mediaApiSearchResultsResponse.getSearchSessionType();
            p515z9.f searchSectionType = mediaApiSearchResultsResponse.getSearchSectionType();
            Objects.toString(searchSessionType);
            Objects.toString(searchSectionType);
            Search2PageResultsViewModel search2PageResultsViewModel = Search2PageResultsViewModel.this;
            search2PageResultsViewModel.setForceRequery(false);
            if (mediaApiSearchResultsResponse.getError() != null) {
                search2PageResultsViewModel.notifyError();
            } else {
                search2PageResultsViewModel.maybeUpdateLocalCache(mediaApiSearchResultsResponse);
                search2PageResultsViewModel.notifyResults(mediaApiSearchResultsResponse);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = Search2PageResultsViewModel.TAG;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Search2PageResultsViewModel(com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface, com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        l.g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        l.g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        l.g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.pageResultsLiveData = new MutableLiveData<>();
        this.parsedEntitiesLiveData = new MutableLiveData<>();
        this.selectedFilterIndex = -1;
        this.fetchedSearchSectionsSet = L.t(p515z9.f.TOP_RESULTS, p515z9.f.PROFILES);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new a(null), 2);
        this.searchErrorHandler = new k(D.a.f13561a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addFetchedSection(p515z9.f searchSectionType) {
        LinkedHashSet linkedHashSetV = L.v(this.fetchedSearchSectionsSet, searchSectionType);
        this.fetchedSearchSectionsSet = linkedHashSetV;
        Objects.toString(searchSectionType);
        Objects.toString(linkedHashSetV);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cacheEntities(List<? extends MediaEntity> parsedEntities, p515z9.f searchSectionType) {
        SearchResultsResponse.SearchSectionResultResponse profile;
        SearchResultsResponse.SearchSectionResultResponse top;
        SearchResultsResponse.SearchSectionResultResponse artist;
        SearchResultsResponse.SearchSectionResultResponse album;
        SearchResultsResponse.SearchSectionResultResponse song;
        SearchResultsResponse.SearchSectionResultResponse playlist;
        SearchResultsResponse.SearchSectionResultResponse radio_episode;
        SearchResultsResponse.SearchSectionResultResponse station;
        SearchResultsResponse.SearchSectionResultResponse music_video;
        SearchResultsResponse.SearchSectionResultResponse video_extra;
        SearchResultsResponse.SearchSectionResultResponse radio_show;
        SearchResultsResponse.SearchSectionResultResponse record_label;
        SearchResultsResponse.SearchSectionResultResponse curator;
        SearchResultsResponse.SearchSectionResultResponse category;
        switch (e.f48813a[searchSectionType.ordinal()]) {
            case 1:
                SearchResultsResponse searchResultsResponse = this.appSearchResultsResponse;
                if (searchResultsResponse != null && (profile = searchResultsResponse.getProfile()) != null) {
                    profile.setData(parsedEntities);
                    break;
                }
                break;
            case 2:
                SearchResultsResponse searchResultsResponse2 = this.appSearchResultsResponse;
                if (searchResultsResponse2 != null && (top = searchResultsResponse2.getTop()) != null) {
                    top.setData(parsedEntities);
                    break;
                }
                break;
            case 3:
                SearchResultsResponse searchResultsResponse3 = this.appSearchResultsResponse;
                if (searchResultsResponse3 != null && (artist = searchResultsResponse3.getArtist()) != null) {
                    artist.setData(parsedEntities);
                    break;
                }
                break;
            case 4:
                SearchResultsResponse searchResultsResponse4 = this.appSearchResultsResponse;
                if (searchResultsResponse4 != null && (album = searchResultsResponse4.getAlbum()) != null) {
                    album.setData(parsedEntities);
                    break;
                }
                break;
            case 5:
                SearchResultsResponse searchResultsResponse5 = this.appSearchResultsResponse;
                if (searchResultsResponse5 != null && (song = searchResultsResponse5.getSong()) != null) {
                    song.setData(parsedEntities);
                    break;
                }
                break;
            case 6:
                SearchResultsResponse searchResultsResponse6 = this.appSearchResultsResponse;
                if (searchResultsResponse6 != null && (playlist = searchResultsResponse6.getPlaylist()) != null) {
                    playlist.setData(parsedEntities);
                    break;
                }
                break;
            case 7:
                SearchResultsResponse searchResultsResponse7 = this.appSearchResultsResponse;
                if (searchResultsResponse7 != null && (radio_episode = searchResultsResponse7.getRadio_episode()) != null) {
                    radio_episode.setData(parsedEntities);
                    break;
                }
                break;
            case 8:
                SearchResultsResponse searchResultsResponse8 = this.appSearchResultsResponse;
                if (searchResultsResponse8 != null && (station = searchResultsResponse8.getStation()) != null) {
                    station.setData(parsedEntities);
                    break;
                }
                break;
            case 9:
                SearchResultsResponse searchResultsResponse9 = this.appSearchResultsResponse;
                if (searchResultsResponse9 != null && (music_video = searchResultsResponse9.getMusic_video()) != null) {
                    music_video.setData(parsedEntities);
                    break;
                }
                break;
            case 10:
                SearchResultsResponse searchResultsResponse10 = this.appSearchResultsResponse;
                if (searchResultsResponse10 != null && (video_extra = searchResultsResponse10.getVideo_extra()) != null) {
                    video_extra.setData(parsedEntities);
                    break;
                }
                break;
            case 11:
                SearchResultsResponse searchResultsResponse11 = this.appSearchResultsResponse;
                if (searchResultsResponse11 != null && (radio_show = searchResultsResponse11.getRadio_show()) != null) {
                    radio_show.setData(parsedEntities);
                    break;
                }
                break;
            case 12:
                SearchResultsResponse searchResultsResponse12 = this.appSearchResultsResponse;
                if (searchResultsResponse12 != null && (record_label = searchResultsResponse12.getRecord_label()) != null) {
                    record_label.setData(parsedEntities);
                    break;
                }
                break;
            case 13:
                SearchResultsResponse searchResultsResponse13 = this.appSearchResultsResponse;
                if (searchResultsResponse13 != null && (curator = searchResultsResponse13.getCurator()) != null) {
                    curator.setData(parsedEntities);
                    break;
                }
                break;
            case 14:
                SearchResultsResponse searchResultsResponse14 = this.appSearchResultsResponse;
                if (searchResultsResponse14 != null && (category = searchResultsResponse14.getCategory()) != null) {
                    category.setData(parsedEntities);
                    break;
                }
                break;
            default:
                searchSectionType.toString();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaApiSearchResultsResponse getCachedSearchResultsResponse() {
        MediaApiSearchResultsResponse mediaApiSearchResultsResponse = new MediaApiSearchResultsResponse();
        mediaApiSearchResultsResponse.setSearchTerm(getLastSearchedTerm());
        mediaApiSearchResultsResponse.setSearchSessionType(MediaApiRepository.SearchSessionType.CATALOGUE);
        mediaApiSearchResultsResponse.setResults(this.appSearchResultsResponse);
        return mediaApiSearchResultsResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<MediaEntity> getSharedPlaylists() {
        SearchResultsResponse.SearchSectionResultResponse shared_playlist;
        SearchResultsResponse searchResultsResponse = this.appSearchResultsResponse;
        if (searchResultsResponse == null || (shared_playlist = searchResultsResponse.getShared_playlist()) == null) {
            return null;
        }
        return shared_playlist.getData();
    }

    private final String getStoreConfigLanguage() {
        return D1.v.e().d().storeFrontLanguageOrDefault();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSearchResultsCacheResponseExist() {
        String lastSearchedTerm = getLastSearchedTerm();
        return (lastSearchedTerm == null || lastSearchedTerm.length() == 0 || this.appSearchResultsResponse == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void maybeUpdateLocalCache(MediaApiSearchResultsResponse response) {
        p515z9.f searchSectionType = response != null ? response.getSearchSectionType() : null;
        if ((searchSectionType == null ? -1 : e.f48813a[searchSectionType.ordinal()]) == 1) {
            setLastSocialProfiletSearchTerm(response.getSearchTerm());
            this.appSearchSocialProfilesResultsResponse = response.getResults();
        } else {
            if ((response != null ? response.getSearchSessionCatalogueType() : null) != MediaApiRepository.CATALOGUE_TYPE.LOADMOREWITH) {
                this.appSearchResultsResponse = response != null ? response.getResults() : null;
                setLastHintSearchTerm(response != null ? response.getSearchTerm() : null);
            }
        }
    }

    private final void mergeLibraryTvEpisodesToTvMoviesFilter(MediaApiSearchResultsResponse response) {
        SearchResultsResponse.SearchSectionResultResponse tv_movies;
        SearchResultsResponse.SearchSectionResultResponse tv_movies2;
        List<MediaEntity> data;
        SearchResultsResponse.SearchSectionResultResponse tv_movies3;
        SearchResultsResponse results;
        SearchResultsResponse.SearchSectionResultResponse episode;
        List<MediaEntity> data2 = (response == null || (results = response.getResults()) == null || (episode = results.getEpisode()) == null) ? null : episode.getData();
        if (data2 != null) {
            SearchResultsResponse results2 = response.getResults();
            if (((results2 == null || (tv_movies3 = results2.getTv_movies()) == null) ? null : tv_movies3.getData()) == null) {
                SearchResultsResponse results3 = response.getResults();
                if (results3 != null) {
                    SearchResultsResponse results4 = response.getResults();
                    results3.setTv_movies(results4 != null ? results4.getEpisode() : null);
                    return;
                }
                return;
            }
            SearchResultsResponse results5 = response.getResults();
            Set setQ0 = (results5 == null || (tv_movies2 = results5.getTv_movies()) == null || (data = tv_movies2.getData()) == null) ? null : v.Q0(data);
            if (setQ0 != null) {
                setQ0.addAll(data2);
            }
            SearchResultsResponse results6 = response.getResults();
            if (results6 == null || (tv_movies = results6.getTv_movies()) == null) {
                return;
            }
            tv_movies.setData(setQ0 != null ? v.O0(setQ0) : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyError() {
        postToLiveData(this.pageResultsLiveData, U0.FAIL, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyFetchedEntitiesResults(SearchResultsResponse.SearchSectionResultResponse searchResponse, p515z9.f searchSectionType) {
        l.g(searchSectionType, "searchSectionType");
        c cVar = new c();
        cVar.f48810a = searchResponse;
        cVar.f48811b = searchSectionType;
        this.parsedEntitiesLiveData.postValue(new T0<>(U0.SUCCESS, cVar, null));
    }

    private final void notifyLoading() {
        postToLiveData(this.pageResultsLiveData, U0.LOADING, new d(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyResults(MediaApiSearchResultsResponse response) {
        SearchResultsResponse.SearchSectionResultResponse episode;
        SearchResultsResponse results;
        SearchResultsResponse.SearchSectionResultResponse shared_top;
        List<MediaEntity> data;
        SearchResultsResponse.SearchSectionResultResponse top;
        SearchResultsResponse.SearchSectionResultResponse top2;
        List<MediaEntity> data2;
        Objects.toString(response != null ? response.getSearchSectionType() : null);
        if (response != null && (results = response.getResults()) != null && (shared_top = results.getShared_top()) != null && (data = shared_top.getData()) != null) {
            SearchResultsResponse results2 = response.getResults();
            ArrayList arrayListO0 = (results2 == null || (top2 = results2.getTop()) == null || (data2 = top2.getData()) == null) ? null : v.O0(data2);
            if (arrayListO0 != null) {
                arrayListO0.addAll(data);
            }
            SearchResultsResponse results3 = response.getResults();
            if (results3 != null && (top = results3.getTop()) != null) {
                top.setData(arrayListO0);
            }
        }
        setSearchResultsMeta(response != null ? response.getMeta() : null);
        MutableLiveData<T0<d>> mutableLiveData = this.pageResultsLiveData;
        if ((response != null ? response.getSearchSessionType() : null) == MediaApiRepository.SearchSessionType.LIBRARY) {
            SearchResultsResponse results4 = response.getResults();
            List<MediaEntity> data3 = (results4 == null || (episode = results4.getEpisode()) == null) ? null : episode.getData();
            if (data3 != null && !data3.isEmpty()) {
                mergeLibraryTvEpisodesToTvMoviesFilter(response);
            }
        }
        postToLiveData(mutableLiveData, U0.SUCCESS, new d(new AppSearchResultsResponse(response != null ? response.getResults() : null)));
    }

    private final void notifySearchCachedResponse() {
        postToLiveData(this.pageResultsLiveData, U0.CACHED, new d(new AppSearchResultsResponse(this.appSearchResultsResponse)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postToLiveData(MutableLiveData<T0<d>> liveData, U0 state, d payload) {
        if (liveData != null) {
            liveData.postValue(new T0<>(state, payload, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object registerSearchResultsListener(Continuation<? super Unit> continuation) {
        i iVar;
        n0<MediaApiSearchResultsResponse> n0VarSearchResultsResponseSharedFlow;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i10 = iVar.f48826c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f48826c = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object obj = iVar.f48824a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = iVar.f48826c;
        if (i11 == 0) {
            r.b(obj);
            MediaApiSearchSession searchSession = getSearchSession();
            if (searchSession == null || (n0VarSearchResultsResponseSharedFlow = searchSession.searchResultsResponseSharedFlow()) == null) {
                return Unit.f62964a;
            }
            j jVar = new j();
            iVar.f48826c = 1;
            if (n0VarSearchResultsResponseSharedFlow.collect(jVar, iVar) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new p020ai.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeItemForSearchSection$lambda$5$lambda$3(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent, MediaEntity it) {
        l.g(it, "it");
        return l.c(it.getId(), removeFromLibrarySuccessMLEvent.f3287a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeItemForSearchSection$lambda$5$lambda$4(p308oi.l lVar, Object obj) {
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    private final void setSearchResultsMeta(Meta meta) {
        this.searchResultsMeta = meta;
    }

    public final void fetchEntities(SearchResultsResponse.SearchSectionResultResponse searchResponse, p515z9.f searchSectionType) {
        l.g(searchSectionType, "searchSectionType");
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.searchErrorHandler), null, new f(searchSectionType, searchResponse, this, null), 2);
    }

    public final SearchResultsResponse.SearchSectionResultResponse getCacheEntities(p515z9.f searchSectionType) {
        l.g(searchSectionType, "searchSectionType");
        switch (e.f48813a[searchSectionType.ordinal()]) {
            case 1:
                SearchResultsResponse searchResultsResponse = this.appSearchResultsResponse;
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getProfile();
                }
                return null;
            case 2:
                SearchResultsResponse searchResultsResponse2 = this.appSearchResultsResponse;
                if (searchResultsResponse2 != null) {
                    return searchResultsResponse2.getTop();
                }
                return null;
            case 3:
                SearchResultsResponse searchResultsResponse3 = this.appSearchResultsResponse;
                if (searchResultsResponse3 != null) {
                    return searchResultsResponse3.getArtist();
                }
                return null;
            case 4:
                SearchResultsResponse searchResultsResponse4 = this.appSearchResultsResponse;
                if (searchResultsResponse4 != null) {
                    return searchResultsResponse4.getAlbum();
                }
                return null;
            case 5:
                SearchResultsResponse searchResultsResponse5 = this.appSearchResultsResponse;
                if (searchResultsResponse5 != null) {
                    return searchResultsResponse5.getSong();
                }
                return null;
            case 6:
                SearchResultsResponse searchResultsResponse6 = this.appSearchResultsResponse;
                if (searchResultsResponse6 != null) {
                    return searchResultsResponse6.getPlaylist();
                }
                return null;
            case 7:
                SearchResultsResponse searchResultsResponse7 = this.appSearchResultsResponse;
                if (searchResultsResponse7 != null) {
                    return searchResultsResponse7.getRadio_episode();
                }
                return null;
            case 8:
                SearchResultsResponse searchResultsResponse8 = this.appSearchResultsResponse;
                if (searchResultsResponse8 != null) {
                    return searchResultsResponse8.getStation();
                }
                return null;
            case 9:
                SearchResultsResponse searchResultsResponse9 = this.appSearchResultsResponse;
                if (searchResultsResponse9 != null) {
                    return searchResultsResponse9.getMusic_video();
                }
                return null;
            case 10:
                SearchResultsResponse searchResultsResponse10 = this.appSearchResultsResponse;
                if (searchResultsResponse10 != null) {
                    return searchResultsResponse10.getVideo_extra();
                }
                return null;
            case 11:
                SearchResultsResponse searchResultsResponse11 = this.appSearchResultsResponse;
                if (searchResultsResponse11 != null) {
                    return searchResultsResponse11.getRadio_show();
                }
                return null;
            case 12:
                SearchResultsResponse searchResultsResponse12 = this.appSearchResultsResponse;
                if (searchResultsResponse12 != null) {
                    return searchResultsResponse12.getRecord_label();
                }
                return null;
            case 13:
                SearchResultsResponse searchResultsResponse13 = this.appSearchResultsResponse;
                if (searchResultsResponse13 != null) {
                    return searchResultsResponse13.getCurator();
                }
                return null;
            case 14:
                SearchResultsResponse searchResultsResponse14 = this.appSearchResultsResponse;
                if (searchResultsResponse14 != null) {
                    return searchResultsResponse14.getCategory();
                }
                return null;
            default:
                searchSectionType.toString();
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    public final String getPageUrl() {
        String mediaApiDefaultDomain;
        if (getLastSearchedTerm() == null) {
            return null;
        }
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB == null || (mediaApiDefaultDomain = bagConfigB.getMediaApiDefaultDomain()) == null) {
            mediaApiDefaultDomain = "amp-api.music.apple.com";
        }
        String strC = F9.j.c("/v1/catalog/", this.storeFrontID, "/search");
        LinkedHashMap linkedHashMapB = H.B(Ia.g.f7574b);
        linkedHashMapB.put("l", getStoreConfigLanguage());
        Uri.Builder builderAppendQueryParameter = Uri.parse(mediaApiDefaultDomain + strC).buildUpon().appendQueryParameter("term", getLastSearchedTerm());
        for (Map.Entry entry : linkedHashMapB.entrySet()) {
            builderAppendQueryParameter.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return builderAppendQueryParameter.build().toString();
    }

    public final MutableLiveData<T0<c>> getParsedEntitiesLiveData() {
        return this.parsedEntitiesLiveData;
    }

    public final D getSearchErrorHandler() {
        return this.searchErrorHandler;
    }

    public final Meta getSearchResultsMeta() {
        return this.searchResultsMeta;
    }

    public final MutableLiveData<T0<d>> getSearchResultsPageLiveData() {
        return this.pageResultsLiveData;
    }

    public final int getSelectedFilterIndex() {
        return this.selectedFilterIndex;
    }

    public final boolean isSearchSectionFetched(p515z9.f searchSectionType) {
        l.g(searchSectionType, "searchSectionType");
        return this.fetchedSearchSectionsSet.contains(searchSectionType);
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, java.util.Map] */
    public final void performSearch(String searchTerm, Da.a.EnumC0030a searchType) {
        l.g(searchType, "searchType");
        if (searchTerm == null) {
            return;
        }
        getLastSearchedTerm();
        getForceRequery();
        if (searchTerm.equals(getLastSearchedTerm()) && this.appSearchResultsResponse != null && !getForceRequery()) {
            getLastSearchedTerm();
            notifySearchCachedResponse();
            return;
        }
        if (searchType != Da.a.EnumC0030a.STORE || canLoadContent() || C1151a.b() == null) {
            notifyLoading();
            setLastSearchedTerm(searchTerm);
            if (searchType == Da.a.EnumC0030a.LIBRARY) {
                N6.f.a aVar = new N6.f.a();
                aVar.b(N6.g.c.MediaTypeMovie);
                aVar.b(N6.g.c.MediaTypeTVShow);
                MediaApiSearchSession searchSession = getSearchSession();
                if (searchSession != null) {
                    MediaApiSearchSession.DefaultImpls.searchLibrary$default(searchSession, searchTerm, new N6.f(aVar), null, 4, null);
                    return;
                }
                return;
            }
            LinkedHashMap linkedHashMapB = H.B(Ia.g.f7574b);
            linkedHashMapB.put("l", getStoreConfigLanguage());
            if (getIsAddMusicMode()) {
                linkedHashMapB.put("types", "artists,albums,songs,playlists,activities,apple-curators,curators,music-movies,music-videos,stations,tv-episodes,tv-shows,editorial-items,record-labels");
            }
            LinkedHashMap linkedHashMapB2 = H.B(Ia.g.f7573a);
            linkedHashMapB2.put("l", getStoreConfigLanguage());
            BagConfig bagConfigLastBagConfig = D1.v.e().d().lastBagConfig();
            if (bagConfigLastBagConfig != null) {
                if (bagConfigLastBagConfig.getSearchResultsLimit() > 0) {
                    linkedHashMapB.put("limit", String.valueOf(bagConfigLastBagConfig.getSearchResultsLimit()));
                }
                if (bagConfigLastBagConfig.getSearchResultsParseCount() > 0) {
                    linkedHashMapB.put("sparseCount", String.valueOf(bagConfigLastBagConfig.getSearchResultsParseCount()));
                }
                if (bagConfigLastBagConfig.getSearchSocialResultLimit() > 0) {
                    linkedHashMapB2.put("limit", String.valueOf(bagConfigLastBagConfig.getSearchSocialResultLimit()));
                }
            }
            MediaApiSearchSession searchSession2 = getSearchSession();
            if (searchSession2 != null) {
                searchSession2.searchStoreWithSocial(searchTerm, linkedHashMapB, linkedHashMapB2);
            }
            if (this.storeFrontID == null) {
                p413u3.a aVarA = c0.a(this);
                Xj.c cVar = Y.f13596a;
                C1699g.c(aVarA, Xj.b.f26480b, null, new g(null), 2);
            }
        }
    }

    public final void refreshSearchResultsData() {
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new h(null), 2);
    }

    public final void removeItemForSearchSection(RemoveFromLibrarySuccessMLEvent e10, p515z9.f searchSection) {
        List<MediaEntity> data;
        l.g(e10, "e");
        l.g(searchSection, "searchSection");
        searchSection.toString();
        SearchResultsResponse.SearchSectionResultResponse cacheEntities = getCacheEntities(searchSection);
        ArrayList arrayListO0 = (cacheEntities == null || (data = cacheEntities.getData()) == null) ? null : v.O0(data);
        if (arrayListO0 != null) {
            final C3140d c3140d = new C3140d(e10, 4);
            arrayListO0.removeIf(new Predicate() { // from class: com.apple.android.music.search.b
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return Search2PageResultsViewModel.removeItemForSearchSection$lambda$5$lambda$4(c3140d, obj);
                }
            });
        }
        cacheEntities(arrayListO0, searchSection);
        refreshSearchResultsData();
    }

    @Override // com.apple.android.music.search.Search2ViewModel
    public MediaApiRepository.SearchSessionType sessionType() {
        return MediaApiRepository.SearchSessionType.CATALOGUE;
    }

    public final void setSelectedFilterIndex(int selectedFilterIndex) {
        this.selectedFilterIndex = selectedFilterIndex;
    }
}
