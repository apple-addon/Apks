package com.apple.android.music.search;

import D1.v;
import F9.j;
import H.C1151a;
import Ia.g;
import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.Y;
import Qj.InterfaceC1833h;
import Qj.n0;
import android.net.Uri;
import androidx.lifecycle.c0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSearchSession;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.h;
import p020ai.r;
import p042bi.H;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 62\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u000278B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0019\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010#\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b%\u0010\u0010J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000eH\u0014¢\u0006\u0004\b+\u0010\u0015R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R$\u0010/\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u0010*\"\u0004\b2\u0010\u0010R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/apple/android/music/search/Search2HintsViewModel;", "Lcom/apple/android/music/search/Search2ViewModel;", "Lcom/apple/android/music/search/Search2HintsViewModel$b;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "searchTerm", "", "load", "(Ljava/lang/String;)V", "", "getHintsParams", "()Ljava/util/Map;", "registerHintsSearchResultsListener", "()V", "notifyCachedResults", "notifyLoading", "Lcom/apple/android/music/mediaapi/models/Error;", "error", "notifyError", "(Lcom/apple/android/music/mediaapi/models/Error;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "response", "notifyResults", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;)V", "Lcom/apple/android/music/common/U0;", "state", "payload", "postPageResponse", "(Lcom/apple/android/music/common/U0;Lcom/apple/android/music/search/Search2HintsViewModel$b;)V", "performHintSearch", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "getPageUrl", "()Ljava/lang/String;", "onCleared", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "searchHintsResult", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "storeFrontID", "Ljava/lang/String;", "getStoreFrontID", "setStoreFrontID", "LNj/r0;", "hintsSearchJob", "LNj/r0;", "Companion", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Search2HintsViewModel extends Search2ViewModel<b> {
    public static final int $stable = 8;
    private static final String TAG = "Search2HintsViewModel";
    private InterfaceC1721r0 hintsSearchJob;
    private ResultsHintsResponse searchHintsResult;
    private String storeFrontID;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ResultsHintsResponse f48801a;

        public b(Da.a.EnumC0030a type, ResultsHintsResponse resultsHintsResponse) {
            l.g(type, "type");
            this.f48801a = resultsHintsResponse;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search.Search2HintsViewModel$load$1", f = "Search2HintsViewModel.kt", l = {91}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Search2HintsViewModel f48802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48803b;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Search2HintsViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Search2HintsViewModel search2HintsViewModel;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48803b;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                Search2HintsViewModel search2HintsViewModel2 = Search2HintsViewModel.this;
                this.f48802a = search2HintsViewModel2;
                this.f48803b = 1;
                obj = mediaApi.f0(this);
                if (obj == aVar) {
                    return aVar;
                }
                search2HintsViewModel = search2HintsViewModel2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                search2HintsViewModel = this.f48802a;
                r.b(obj);
            }
            search2HintsViewModel.setStoreFrontID((String) obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search.Search2HintsViewModel$registerHintsSearchResultsListener$1", f = "Search2HintsViewModel.kt", l = {142}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48805a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Search2HintsViewModel f48807a;

            public a(Search2HintsViewModel search2HintsViewModel) {
                this.f48807a = search2HintsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MediaApiSearchHintsResponse mediaApiSearchHintsResponse = (MediaApiSearchHintsResponse) obj;
                Search2HintsViewModel search2HintsViewModel = this.f48807a;
                search2HintsViewModel.setForceRequery(false);
                if (mediaApiSearchHintsResponse.getError() != null) {
                    search2HintsViewModel.notifyError(mediaApiSearchHintsResponse.getError());
                } else {
                    search2HintsViewModel.notifyResults(mediaApiSearchHintsResponse);
                }
                return Unit.f62964a;
            }
        }

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Search2HintsViewModel.this.new d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            n0<MediaApiSearchHintsResponse> n0VarSearchResultsHintsResponseSharedFlow;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48805a;
            if (i10 == 0) {
                r.b(obj);
                Search2HintsViewModel search2HintsViewModel = Search2HintsViewModel.this;
                MediaApiSearchSession searchSession = search2HintsViewModel.getSearchSession();
                if (searchSession == null || (n0VarSearchResultsHintsResponseSharedFlow = searchSession.searchResultsHintsResponseSharedFlow()) == null) {
                    return Unit.f62964a;
                }
                a aVar2 = new a(search2HintsViewModel);
                this.f48805a = 1;
                if (n0VarSearchResultsHintsResponseSharedFlow.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            throw new h();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Search2HintsViewModel(com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface, com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        l.g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        l.g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        l.g(notifyActivityOfChanges, "notifyActivityOfChanges");
        registerHintsSearchResultsListener();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    private final Map<String, String> getHintsParams() {
        LinkedHashMap linkedHashMapB = H.B(g.f7575c);
        ConfigurationStore configurationStoreD = v.e().d();
        BagConfig bagConfigLastBagConfig = configurationStoreD.lastBagConfig();
        if (bagConfigLastBagConfig != null) {
            if (bagConfigLastBagConfig.getSearchSuggestionsLimit() > 0) {
                linkedHashMapB.put("limit", String.valueOf(bagConfigLastBagConfig.getSearchSuggestionsLimit()));
            }
            if (bagConfigLastBagConfig.getSearchSuggestionsTermsLimit() > 0) {
                linkedHashMapB.put("limit[results:terms]", String.valueOf(bagConfigLastBagConfig.getSearchSuggestionsTermsLimit()));
            }
            if (bagConfigLastBagConfig.getSearchSuggestionsTopResultsLimit() > 0) {
                linkedHashMapB.put("limit[results:topResults]", String.valueOf(bagConfigLastBagConfig.getSearchSuggestionsTopResultsLimit()));
            }
            linkedHashMapB.put("l", configurationStoreD.storeFrontLanguageOrDefault());
        }
        if (getIsAddMusicMode()) {
            linkedHashMapB.put("types", "albums,music-videos,playlists,songs,music-movies,tv-episodes,tv-shows,artists");
        }
        return linkedHashMapB;
    }

    private final void load(String searchTerm) {
        if (!canLoadContent() || C1151a.b() == null) {
            getPageResponse().postValue(new T0<>(U0.NETWORK_FAIL, null, null));
            return;
        }
        setLastHintSearchTerm(searchTerm);
        notifyLoading();
        Map<String, String> hintsParams = getHintsParams();
        MediaApiSearchSession searchSession = getSearchSession();
        if (searchSession != null) {
            searchSession.searchCatalogue(searchTerm, p515z9.f.NONE, MediaApiRepository.CATALOGUE_TYPE.HINTS, hintsParams);
        }
        if (this.storeFrontID == null) {
            p413u3.a aVarA = c0.a(this);
            Xj.c cVar = Y.f13596a;
            C1699g.c(aVarA, Xj.b.f26480b, null, new c(null), 2);
        }
    }

    private final void notifyCachedResults() {
        postPageResponse(U0.CACHED, new b(Da.a.EnumC0030a.HINTS, this.searchHintsResult));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyError(Error error) {
        if (error != null) {
            error.getCode();
        }
        if (error != null) {
            error.getId();
        }
        if (error != null) {
            error.getTitle();
        }
        if (error != null) {
            error.getDetail();
        }
        postPageResponse(U0.FAIL, new b(Da.a.EnumC0030a.HINTS, null));
    }

    private final void notifyLoading() {
        postPageResponse(U0.LOADING, new b(Da.a.EnumC0030a.HINTS, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyResults(MediaApiSearchHintsResponse response) {
        ResultsHintsResponse results = response != null ? response.getResults() : null;
        this.searchHintsResult = results;
        postPageResponse(U0.SUCCESS, new b(Da.a.EnumC0030a.HINTS, results));
    }

    private final void postPageResponse(U0 state, b payload) {
        getPageResponse().postValue(new T0<>(state, payload, null));
    }

    private final void registerHintsSearchResultsListener() {
        InterfaceC1721r0 interfaceC1721r0;
        InterfaceC1721r0 interfaceC1721r1 = this.hintsSearchJob;
        if (interfaceC1721r1 != null && interfaceC1721r1.isActive() && (interfaceC1721r0 = this.hintsSearchJob) != null) {
            interfaceC1721r0.a(null);
        }
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        this.hintsSearchJob = C1699g.c(aVarA, Xj.b.f26480b, null, new d(null), 2);
    }

    public final String getPageUrl() {
        String mediaApiDefaultDomain;
        if (getLastHintSearchTerm() == null) {
            return null;
        }
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB == null || (mediaApiDefaultDomain = bagConfigB.getMediaApiDefaultDomain()) == null) {
            mediaApiDefaultDomain = "amp-api.music.apple.com";
        }
        String strC = j.c("/v1/catalog/", this.storeFrontID, "/search/suggestions");
        Map<String, String> hintsParams = getHintsParams();
        Uri.Builder builderAppendQueryParameter = Uri.parse(mediaApiDefaultDomain + strC).buildUpon().appendQueryParameter("term", getLastHintSearchTerm());
        for (Map.Entry<String, String> entry : hintsParams.entrySet()) {
            builderAppendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        return builderAppendQueryParameter.build().toString();
    }

    public final String getStoreFrontID() {
        return this.storeFrontID;
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel, com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
        InterfaceC1721r0 interfaceC1721r0;
        super.onCleared();
        InterfaceC1721r0 interfaceC1721r1 = this.hintsSearchJob;
        if (interfaceC1721r1 == null || !interfaceC1721r1.isActive() || (interfaceC1721r0 = this.hintsSearchJob) == null) {
            return;
        }
        interfaceC1721r0.a(null);
    }

    public final void performHintSearch(String searchTerm) {
        setLastSearchedTerm(null);
        getLastHintSearchTerm();
        if (searchTerm == null) {
            return;
        }
        if (!searchTerm.equals(getLastHintSearchTerm()) || getForceRequery()) {
            load(searchTerm);
        } else {
            getLastHintSearchTerm();
            notifyCachedResults();
        }
    }

    @Override // com.apple.android.music.search.Search2ViewModel
    public MediaApiRepository.SearchSessionType sessionType() {
        return MediaApiRepository.SearchSessionType.CATALOGUE;
    }

    public final void setStoreFrontID(String str) {
        this.storeFrontID = str;
    }
}
