package com.apple.android.music.search2;

import D1.v;
import H.C1151a;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.Y;
import android.accounts.NetworkErrorException;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.MarketingItems;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import com.apple.android.music.search.Search2ViewModel;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.mediaservices.amskit.purchase.ExternalStoreDetail;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.net.ConnectException;
import java.nio.channels.ConnectionPendingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p042bi.H;
import p042bi.s;
import p202ja.a1;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 62\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00040\u0001:\u00017B)\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R0\u0010-\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010%0,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00068"}, d2 = {"Lcom/apple/android/music/search2/SearchLandingViewModel;", "Lcom/apple/android/music/search/Search2ViewModel;", "Ljava/util/ArrayList;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lkotlin/collections/ArrayList;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "data", "fetchSearchLandingItems", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;", "", "getLandingSearchItems", "()V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "", "b", "setSearchNonSubscriberUpsellVisible", "(Z)V", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "offer", "purchaseSubscription", "(Lcom/apple/android/music/mediaapi/models/internals/Offer;)V", "Lw9/a;", "mediaApi", "Lw9/a;", "searchNonSubscriberUpsellVisible", "Z", "", "dataSetId", "Ljava/lang/String;", "getDataSetId", "()Ljava/lang/String;", "setDataSetId", "(Ljava/lang/String;)V", "", "idsToRecommendationId", "Ljava/util/Map;", "getIdsToRecommendationId", "()Ljava/util/Map;", "setIdsToRecommendationId", "(Ljava/util/Map;)V", "LNj/r0;", "searchLandingRequestJob", "LNj/r0;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchLandingViewModel extends Search2ViewModel<ArrayList<MediaEntity>> {
    public static final int $stable = 8;
    private static final String TAG = "SearchLandingViewModel";
    private String dataSetId;
    private Map<String, String> idsToRecommendationId;
    private InterfaceC6589a mediaApi;
    private InterfaceC1721r0 searchLandingRequestJob;
    private boolean searchNonSubscriberUpsellVisible;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SearchLandingViewModel f49071a;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(SearchLandingViewModel searchLandingViewModel) {
            D.a aVar = D.a.f13561a;
            this.f49071a = searchLandingViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = SearchLandingViewModel.TAG;
            boolean z10 = th2 instanceof NetworkErrorException;
            SearchLandingViewModel searchLandingViewModel = this.f49071a;
            if (z10 || (th2.getCause() instanceof NetworkErrorException) || (th2 instanceof ConnectionPendingException) || (th2.getCause() instanceof ConnectException)) {
                searchLandingViewModel.getPageResponse().postValue(new T0<>(U0.NETWORK_FAIL, null, th2));
            } else {
                searchLandingViewModel.getPageResponse().postValue(new T0<>(U0.FAIL, null, th2));
            }
            String unused2 = SearchLandingViewModel.TAG;
            Objects.toString(th2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search2.SearchLandingViewModel$getLandingSearchItems$1", f = "SearchLandingViewModel.kt", l = {106}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49072a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchLandingViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Meta meta;
            Metrics metrics;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49072a;
            SearchLandingViewModel searchLandingViewModel = SearchLandingViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                searchLandingViewModel.getPageResponse().postValue(new T0<>(U0.LOADING, null, null));
                LinkedHashMap linkedHashMapT = H.t(new Pair("name", "search-landing"), new Pair("l", v.e().d().storeFrontLanguageOrDefault()), new Pair("platform", "android"), new Pair("art[url]", "c"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "editorialArtwork"), new Pair("types", "editorial-items,apple-curators,activities"), new Pair("with", "concerts,generativePlaylist"));
                Qb.a.f15781a.getClass();
                if (!Qb.a.j()) {
                    linkedHashMapT.put("with", "marketingItems");
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    linkedHashMapT.put("appPackage", AppleMusicApplication.a.a().getPackageName());
                    linkedHashMapT.put("externalDistributor", ExternalStoreDetail.PARTNER_GOOGLE_PLAY);
                }
                InterfaceC6589a interfaceC6589a = searchLandingViewModel.mediaApi;
                this.f49072a = 1;
                obj = interfaceC6589a.s(linkedHashMapT, this);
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
            if ((mediaApiResponse != null ? mediaApiResponse.getErrors() : null) != null) {
                searchLandingViewModel.getPageResponse().postValue(new T0<>(U0.FAIL, null, null));
            } else {
                MediaEntity[] data = mediaApiResponse != null ? mediaApiResponse.getData() : null;
                searchLandingViewModel.setDataSetId((mediaApiResponse == null || (meta = mediaApiResponse.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
                if (data == null || data.length == 0) {
                    searchLandingViewModel.getPageResponse().postValue(new T0<>(U0.FAIL, null, null));
                } else {
                    searchLandingViewModel.getPageResponse().postValue(new T0<>(U0.SUCCESS, searchLandingViewModel.fetchSearchLandingItems(data), null));
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search2.SearchLandingViewModel$purchaseSubscription$1$1", f = "SearchLandingViewModel.kt", l = {BR.hideSeparator}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f49075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ SearchLandingViewModel f49076c;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f49077a;

            static {
                int[] iArr = new int[Qb.g.values().length];
                try {
                    iArr[Qb.g.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Qb.g.FAILED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Qb.g.CANCELLED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f49077a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, SearchLandingViewModel searchLandingViewModel, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f49075b = str;
            this.f49076c = searchLandingViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f49075b, this.f49076c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49074a;
            if (i10 == 0) {
                r.b(obj);
                Qb.a aVar2 = Qb.a.f15781a;
                this.f49074a = 1;
                String str = this.f49075b;
                aVar2.getClass();
                obj = Qb.a.l(str, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            int i11 = a.f49077a[((Qb.g) obj).ordinal()];
            SearchLandingViewModel searchLandingViewModel = this.f49076c;
            if (i11 == 1) {
                String unused = SearchLandingViewModel.TAG;
                MutableLiveData<T0<ArrayList<MediaEntity>>> pageResponse = searchLandingViewModel.getPageResponse();
                if (pageResponse != null) {
                    pageResponse.postValue(new T0<>(U0.LOADING, null, new Throwable(SearchLandingEpoxyController.LOADER_HIDE_NO_REFRESH_DATA)));
                }
            } else if (i11 == 2) {
                String unused2 = SearchLandingViewModel.TAG;
                MutableLiveData<T0<ArrayList<MediaEntity>>> pageResponse2 = searchLandingViewModel.getPageResponse();
                if (pageResponse2 != null) {
                    pageResponse2.postValue(new T0<>(U0.LOADING, null, new Throwable(SearchLandingEpoxyController.LOADER_HIDE_NO_REFRESH_DATA)));
                }
            } else {
                if (i11 != 3) {
                    throw new n();
                }
                String unused3 = SearchLandingViewModel.TAG;
                MutableLiveData<T0<ArrayList<MediaEntity>>> pageResponse3 = searchLandingViewModel.getPageResponse();
                if (pageResponse3 != null) {
                    pageResponse3.postValue(new T0<>(U0.LOADING, null, new Throwable(SearchLandingEpoxyController.LOADER_HIDE_NO_REFRESH_DATA)));
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingViewModel(com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface, com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        l.g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        l.g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        l.g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
        this.searchNonSubscriberUpsellVisible = true;
        this.idsToRecommendationId = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayList<MediaEntity> fetchSearchLandingItems(MediaEntity[] data) {
        Map<String, Offer> offers;
        Relationship relationship;
        MediaEntity[] entities;
        ArrayList<MediaEntity> arrayList = new ArrayList<>();
        int length = data.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            MediaEntity mediaEntity = data[i10];
            int i12 = i11 + 1;
            if (l.c(mediaEntity.getType(), Type.PERSONAL_RECOMMENDATIONS.getType())) {
                Meta meta = mediaEntity.getMeta();
                if (i11 == 0) {
                    arrayList.add(mediaEntity);
                    this.mainDataMetricsPageUrl = mediaEntity.getHref();
                }
                Map<String, Relationship> relationships = mediaEntity.getRelationships();
                if (relationships != null && (relationship = relationships.get("contents")) != null && (entities = relationship.getEntities()) != null) {
                    for (MediaEntity mediaEntity2 : entities) {
                        mediaEntity2.setMeta(meta);
                        String id2 = mediaEntity2.getId();
                        if (id2 != null) {
                            this.idsToRecommendationId.put(id2, mediaEntity.getId());
                        }
                    }
                    s.E(arrayList, entities);
                }
            } else if (l.c(mediaEntity.getType(), Type.MARKETING_ITEMS.getType()) && this.searchNonSubscriberUpsellVisible) {
                Attributes attributes = mediaEntity.getAttributes();
                if (attributes != null) {
                    attributes.getCampaignId();
                }
                Attributes attributes2 = ((MarketingItems) mediaEntity).getAttributes();
                Offer offer = (attributes2 == null || (offers = attributes2.getOffers()) == null) ? null : offers.get(OfferKt.LINK_OFFER);
                a1.l(offer != null ? offer.getProductCode() : null);
                arrayList.add(mediaEntity);
            }
            i10++;
            i11 = i12;
        }
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.j() && (((MediaEntity) p042bi.v.d0(arrayList)) instanceof Recommendation)) {
                arrayList.remove(0);
            }
        }
        return arrayList;
    }

    public final String getDataSetId() {
        return this.dataSetId;
    }

    public final Map<String, String> getIdsToRecommendationId() {
        return this.idsToRecommendationId;
    }

    public final void getLandingSearchItems() {
        InterfaceC1721r0 interfaceC1721r0;
        b bVar = new b(this);
        if (!canLoadContent()) {
            getPageResponse().postValue(new T0<>(U0.NETWORK_FAIL, null, null));
            return;
        }
        if (C1151a.b() == null) {
            getPageResponse().postValue(new T0<>(U0.FAIL, null, null));
            return;
        }
        InterfaceC1721r0 interfaceC1721r1 = this.searchLandingRequestJob;
        if (interfaceC1721r1 != null && interfaceC1721r1.isActive() && (interfaceC1721r0 = this.searchLandingRequestJob) != null) {
            interfaceC1721r0.a(null);
        }
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        this.searchLandingRequestJob = C1699g.c(aVarA, Xj.b.f26480b.plus(bVar), null, new c(null), 2);
    }

    public final void purchaseSubscription(Offer offer) {
        l.g(offer, "offer");
        String buyParams = offer.getBuyParams();
        if (buyParams != null) {
            C1699g.c(c0.a(this), null, null, new d(buyParams, this, null), 3);
        }
    }

    @Override // com.apple.android.music.search.Search2ViewModel
    public MediaApiRepository.SearchSessionType sessionType() {
        return MediaApiRepository.SearchSessionType.LANDING;
    }

    public final void setDataSetId(String str) {
        this.dataSetId = str;
    }

    public final void setIdsToRecommendationId(Map<String, String> map) {
        l.g(map, "<set-?>");
        this.idsToRecommendationId = map;
    }

    public final void setSearchNonSubscriberUpsellVisible(boolean b10) {
        this.searchNonSubscriberUpsellVisible = b10;
        getLandingSearchItems();
    }
}
