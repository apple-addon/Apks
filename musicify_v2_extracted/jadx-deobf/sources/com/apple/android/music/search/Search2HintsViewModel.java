package com.apple.android.music.search;

import ai.C8531h;
import ai.C8541r;
import android.net.Uri;
import androidx.lifecycle.C9161c0;
import bi.C10056H;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSearchSession;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p076Da.AbstractC0841a;
import p118F9.C1364j;
import p150H.C1787a;
import p181Ia.C2350g;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4879n0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p929w9.InterfaceC24474a;
import p993z9.EnumC25768f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 62\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u000278B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0019\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010#\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b%\u0010\u0010J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000eH\u0014¢\u0006\u0004\b+\u0010\u0015R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R$\u0010/\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u0010*\"\u0004\b2\u0010\u0010R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, m26487d2 = {"Lcom/apple/android/music/search/Search2HintsViewModel;", "Lcom/apple/android/music/search/Search2ViewModel;", "Lcom/apple/android/music/search/Search2HintsViewModel$b;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "searchTerm", "", "load", "(Ljava/lang/String;)V", "", "getHintsParams", "()Ljava/util/Map;", "registerHintsSearchResultsListener", "()V", "notifyCachedResults", "notifyLoading", "Lcom/apple/android/music/mediaapi/models/Error;", "error", "notifyError", "(Lcom/apple/android/music/mediaapi/models/Error;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "response", "notifyResults", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;)V", "Lcom/apple/android/music/common/U0;", "state", "payload", "postPageResponse", "(Lcom/apple/android/music/common/U0;Lcom/apple/android/music/search/Search2HintsViewModel$b;)V", "performHintSearch", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "getPageUrl", "()Ljava/lang/String;", "onCleared", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "searchHintsResult", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "storeFrontID", "Ljava/lang/String;", "getStoreFrontID", "setStoreFrontID", "LNj/r0;", "hintsSearchJob", "LNj/r0;", "Companion", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Search2HintsViewModel extends Search2ViewModel<C14642b> {
    public static final int $stable = 8;
    private static final String TAG = "Search2HintsViewModel";
    private InterfaceC4124r0 hintsSearchJob;
    private ResultsHintsResponse searchHintsResult;
    private String storeFrontID;

    /* JADX INFO: renamed from: com.apple.android.music.search.Search2HintsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14642b {

        /* JADX INFO: renamed from: a */
        public final ResultsHintsResponse f50164a;

        public C14642b(AbstractC0841a.a type, ResultsHintsResponse resultsHintsResponse) {
            C19981l.m26525g(type, "type");
            this.f50164a = resultsHintsResponse;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.Search2HintsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.search.Search2HintsViewModel$load$1", m24904f = "Search2HintsViewModel.kt", m24905l = {91}, m24906m = "invokeSuspend")
    public static final class C14643c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public Search2HintsViewModel f50165a;

        /* JADX INFO: renamed from: b */
        public int f50166b;

        public C14643c(Continuation<? super C14643c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Search2HintsViewModel.this.new C14643c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14643c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Search2HintsViewModel search2HintsViewModel;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50166b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                Search2HintsViewModel search2HintsViewModel2 = Search2HintsViewModel.this;
                this.f50165a = search2HintsViewModel2;
                this.f50166b = 1;
                obj = mediaApi.mo30609f0(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
                search2HintsViewModel = search2HintsViewModel2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                search2HintsViewModel = this.f50165a;
                C8541r.m11034b(obj);
            }
            search2HintsViewModel.setStoreFrontID((String) obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.Search2HintsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.search.Search2HintsViewModel$registerHintsSearchResultsListener$1", m24904f = "Search2HintsViewModel.kt", m24905l = {142}, m24906m = "invokeSuspend")
    public static final class C14644d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50168a;

        /* JADX INFO: renamed from: com.apple.android.music.search.Search2HintsViewModel$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Search2HintsViewModel f50170a;

            public a(Search2HintsViewModel search2HintsViewModel) {
                this.f50170a = search2HintsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MediaApiSearchHintsResponse mediaApiSearchHintsResponse = (MediaApiSearchHintsResponse) obj;
                Search2HintsViewModel search2HintsViewModel = this.f50170a;
                search2HintsViewModel.setForceRequery(false);
                if (mediaApiSearchHintsResponse.getError() != null) {
                    search2HintsViewModel.notifyError(mediaApiSearchHintsResponse.getError());
                } else {
                    search2HintsViewModel.notifyResults(mediaApiSearchHintsResponse);
                }
                return Unit.f64582a;
            }
        }

        public C14644d(Continuation<? super C14644d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Search2HintsViewModel.this.new C14644d(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14644d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4879n0<MediaApiSearchHintsResponse> interfaceC4879n0SearchResultsHintsResponseSharedFlow;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50168a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Search2HintsViewModel search2HintsViewModel = Search2HintsViewModel.this;
                MediaApiSearchSession searchSession = search2HintsViewModel.getSearchSession();
                if (searchSession == null || (interfaceC4879n0SearchResultsHintsResponseSharedFlow = searchSession.searchResultsHintsResponseSharedFlow()) == null) {
                    return Unit.f64582a;
                }
                a aVar = new a(search2HintsViewModel);
                this.f50168a = 1;
                if (interfaceC4879n0SearchResultsHintsResponseSharedFlow.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            throw new C8531h();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Search2HintsViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
        registerHintsSearchResultsListener();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    private final Map<String, String> getHintsParams() {
        LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(C2350g.f7655c);
        ConfigurationStore configurationStoreM26792d = C0767v.m1394e().m26792d();
        BagConfig bagConfigLastBagConfig = configurationStoreM26792d.lastBagConfig();
        if (bagConfigLastBagConfig != null) {
            if (bagConfigLastBagConfig.getSearchSuggestionsLimit() > 0) {
                linkedHashMapM14321B.put("limit", String.valueOf(bagConfigLastBagConfig.getSearchSuggestionsLimit()));
            }
            if (bagConfigLastBagConfig.getSearchSuggestionsTermsLimit() > 0) {
                linkedHashMapM14321B.put("limit[results:terms]", String.valueOf(bagConfigLastBagConfig.getSearchSuggestionsTermsLimit()));
            }
            if (bagConfigLastBagConfig.getSearchSuggestionsTopResultsLimit() > 0) {
                linkedHashMapM14321B.put("limit[results:topResults]", String.valueOf(bagConfigLastBagConfig.getSearchSuggestionsTopResultsLimit()));
            }
            linkedHashMapM14321B.put("l", configurationStoreM26792d.storeFrontLanguageOrDefault());
        }
        if (getIsAddMusicMode()) {
            linkedHashMapM14321B.put("types", "albums,music-videos,playlists,songs,music-movies,tv-episodes,tv-shows,artists");
        }
        return linkedHashMapM14321B;
    }

    private final void load(String searchTerm) {
        if (!canLoadContent() || C1787a.m3016b() == null) {
            getPageResponse().postValue(new C11590T0<>(EnumC11592U0.NETWORK_FAIL, null, null));
            return;
        }
        setLastHintSearchTerm(searchTerm);
        notifyLoading();
        Map<String, String> hintsParams = getHintsParams();
        MediaApiSearchSession searchSession = getSearchSession();
        if (searchSession != null) {
            searchSession.searchCatalogue(searchTerm, EnumC25768f.NONE, MediaApiRepository.CATALOGUE_TYPE.HINTS, hintsParams);
        }
        if (this.storeFrontID == null) {
            C23408a c23408aM12808a = C9161c0.m12808a(this);
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C14643c(null), 2);
        }
    }

    private final void notifyCachedResults() {
        postPageResponse(EnumC11592U0.CACHED, new C14642b(AbstractC0841a.a.HINTS, this.searchHintsResult));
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
        postPageResponse(EnumC11592U0.FAIL, new C14642b(AbstractC0841a.a.HINTS, null));
    }

    private final void notifyLoading() {
        postPageResponse(EnumC11592U0.LOADING, new C14642b(AbstractC0841a.a.HINTS, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyResults(MediaApiSearchHintsResponse response) {
        ResultsHintsResponse results = response != null ? response.getResults() : null;
        this.searchHintsResult = results;
        postPageResponse(EnumC11592U0.SUCCESS, new C14642b(AbstractC0841a.a.HINTS, results));
    }

    private final void postPageResponse(EnumC11592U0 state, C14642b payload) {
        getPageResponse().postValue(new C11590T0<>(state, payload, null));
    }

    private final void registerHintsSearchResultsListener() {
        InterfaceC4124r0 interfaceC4124r0;
        InterfaceC4124r0 interfaceC4124r1 = this.hintsSearchJob;
        if (interfaceC4124r1 != null && interfaceC4124r1.isActive() && (interfaceC4124r0 = this.hintsSearchJob) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        this.hintsSearchJob = C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C14644d(null), 2);
    }

    public final String getPageUrl() {
        String mediaApiDefaultDomain;
        if (getLastHintSearchTerm() == null) {
            return null;
        }
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b == null || (mediaApiDefaultDomain = bagConfigM3016b.getMediaApiDefaultDomain()) == null) {
            mediaApiDefaultDomain = "amp-api.music.apple.com";
        }
        String strM2297c = C1364j.m2297c("/v1/catalog/", this.storeFrontID, "/search/suggestions");
        Map<String, String> hintsParams = getHintsParams();
        Uri.Builder builderAppendQueryParameter = Uri.parse(mediaApiDefaultDomain + strM2297c).buildUpon().appendQueryParameter("term", getLastHintSearchTerm());
        for (Map.Entry<String, String> entry : hintsParams.entrySet()) {
            builderAppendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        return builderAppendQueryParameter.build().toString();
    }

    public final String getStoreFrontID() {
        return this.storeFrontID;
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel, com.apple.android.music.common.BaseViewModel, androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        InterfaceC4124r0 interfaceC4124r0;
        super.onCleared();
        InterfaceC4124r0 interfaceC4124r1 = this.hintsSearchJob;
        if (interfaceC4124r1 == null || !interfaceC4124r1.isActive() || (interfaceC4124r0 = this.hintsSearchJob) == null) {
            return;
        }
        interfaceC4124r0.mo6132a(null);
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
