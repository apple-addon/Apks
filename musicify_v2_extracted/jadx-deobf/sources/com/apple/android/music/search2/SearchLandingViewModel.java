package com.apple.android.music.search2;

import ai.C8537n;
import ai.C8541r;
import android.accounts.NetworkErrorException;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import bi.C10080s;
import bi.C10083v;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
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
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.search.Search2ViewModel;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.mediaservices.amskit.purchase.ExternalStoreDetail;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p067D1.C0767v;
import p150H.C1787a;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p347Qb.C4777a;
import p347Qb.EnumC4783g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p712ja.C19418a1;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 62\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00040\u0001:\u00017B)\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R0\u0010-\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010%0,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00068"}, m26487d2 = {"Lcom/apple/android/music/search2/SearchLandingViewModel;", "Lcom/apple/android/music/search/Search2ViewModel;", "Ljava/util/ArrayList;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lkotlin/collections/ArrayList;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "data", "fetchSearchLandingItems", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;", "", "getLandingSearchItems", "()V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "", "b", "setSearchNonSubscriberUpsellVisible", "(Z)V", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "offer", "purchaseSubscription", "(Lcom/apple/android/music/mediaapi/models/internals/Offer;)V", "Lw9/a;", "mediaApi", "Lw9/a;", "searchNonSubscriberUpsellVisible", "Z", "", "dataSetId", "Ljava/lang/String;", "getDataSetId", "()Ljava/lang/String;", "setDataSetId", "(Ljava/lang/String;)V", "", "idsToRecommendationId", "Ljava/util/Map;", "getIdsToRecommendationId", "()Ljava/util/Map;", "setIdsToRecommendationId", "(Ljava/util/Map;)V", "LNj/r0;", "searchLandingRequestJob", "LNj/r0;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SearchLandingViewModel extends Search2ViewModel<ArrayList<MediaEntity>> {
    public static final int $stable = 8;
    private static final String TAG = "SearchLandingViewModel";
    private String dataSetId;
    private Map<String, String> idsToRecommendationId;
    private InterfaceC24474a mediaApi;
    private InterfaceC4124r0 searchLandingRequestJob;
    private boolean searchNonSubscriberUpsellVisible;

    /* JADX INFO: renamed from: com.apple.android.music.search2.SearchLandingViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14757b extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SearchLandingViewModel f50438a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C14757b(SearchLandingViewModel searchLandingViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f50438a = searchLandingViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = SearchLandingViewModel.TAG;
            boolean z10 = th2 instanceof NetworkErrorException;
            SearchLandingViewModel searchLandingViewModel = this.f50438a;
            if (z10 || (th2.getCause() instanceof NetworkErrorException) || (th2 instanceof ConnectionPendingException) || (th2.getCause() instanceof ConnectException)) {
                searchLandingViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.NETWORK_FAIL, null, th2));
            } else {
                searchLandingViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, th2));
            }
            String unused2 = SearchLandingViewModel.TAG;
            Objects.toString(th2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search2.SearchLandingViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.search2.SearchLandingViewModel$getLandingSearchItems$1", m24904f = "SearchLandingViewModel.kt", m24905l = {106}, m24906m = "invokeSuspend")
    public static final class C14758c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50439a;

        public C14758c(Continuation<? super C14758c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchLandingViewModel.this.new C14758c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14758c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Meta meta;
            Metrics metrics;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50439a;
            SearchLandingViewModel searchLandingViewModel = SearchLandingViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                searchLandingViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.LOADING, null, null));
                LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(new Pair("name", "search-landing"), new Pair("l", C0767v.m1394e().m26792d().storeFrontLanguageOrDefault()), new Pair("platform", "android"), new Pair("art[url]", "c"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "editorialArtwork"), new Pair("types", "editorial-items,apple-curators,activities"), new Pair("with", "concerts,generativePlaylist"));
                C4777a.f15977a.getClass();
                if (!C4777a.m7056j()) {
                    linkedHashMapM14325t.put("with", "marketingItems");
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    linkedHashMapM14325t.put("appPackage", AppleMusicApplication.C10541a.m15193a().getPackageName());
                    linkedHashMapM14325t.put("externalDistributor", ExternalStoreDetail.PARTNER_GOOGLE_PLAY);
                }
                InterfaceC24474a interfaceC24474a = searchLandingViewModel.mediaApi;
                this.f50439a = 1;
                obj = interfaceC24474a.mo30633s(linkedHashMapM14325t, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            if ((mediaApiResponse != null ? mediaApiResponse.getErrors() : null) != null) {
                searchLandingViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
            } else {
                MediaEntity[] data = mediaApiResponse != null ? mediaApiResponse.getData() : null;
                searchLandingViewModel.setDataSetId((mediaApiResponse == null || (meta = mediaApiResponse.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
                if (data == null || data.length == 0) {
                    searchLandingViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
                } else {
                    searchLandingViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, searchLandingViewModel.fetchSearchLandingItems(data), null));
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search2.SearchLandingViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.search2.SearchLandingViewModel$purchaseSubscription$1$1", m24904f = "SearchLandingViewModel.kt", m24905l = {C13449BR.hideSeparator}, m24906m = "invokeSuspend")
    public static final class C14759d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50441a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f50442b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ SearchLandingViewModel f50443c;

        /* JADX INFO: renamed from: com.apple.android.music.search2.SearchLandingViewModel$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f50444a;

            static {
                int[] iArr = new int[EnumC4783g.values().length];
                try {
                    iArr[EnumC4783g.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC4783g.FAILED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC4783g.CANCELLED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f50444a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14759d(String str, SearchLandingViewModel searchLandingViewModel, Continuation<? super C14759d> continuation) {
            super(2, continuation);
            this.f50442b = str;
            this.f50443c = searchLandingViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14759d(this.f50442b, this.f50443c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14759d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50441a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4777a c4777a = C4777a.f15977a;
                this.f50441a = 1;
                String str = this.f50442b;
                c4777a.getClass();
                obj = C4777a.m7058l(str, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            int i11 = a.f50444a[((EnumC4783g) obj).ordinal()];
            SearchLandingViewModel searchLandingViewModel = this.f50443c;
            if (i11 == 1) {
                String unused = SearchLandingViewModel.TAG;
                MutableLiveData<C11590T0<ArrayList<MediaEntity>>> pageResponse = searchLandingViewModel.getPageResponse();
                if (pageResponse != null) {
                    pageResponse.postValue(new C11590T0<>(EnumC11592U0.LOADING, null, new Throwable(SearchLandingEpoxyController.LOADER_HIDE_NO_REFRESH_DATA)));
                }
            } else if (i11 == 2) {
                String unused2 = SearchLandingViewModel.TAG;
                MutableLiveData<C11590T0<ArrayList<MediaEntity>>> pageResponse2 = searchLandingViewModel.getPageResponse();
                if (pageResponse2 != null) {
                    pageResponse2.postValue(new C11590T0<>(EnumC11592U0.LOADING, null, new Throwable(SearchLandingEpoxyController.LOADER_HIDE_NO_REFRESH_DATA)));
                }
            } else {
                if (i11 != 3) {
                    throw new C8537n();
                }
                String unused3 = SearchLandingViewModel.TAG;
                MutableLiveData<C11590T0<ArrayList<MediaEntity>>> pageResponse3 = searchLandingViewModel.getPageResponse();
                if (pageResponse3 != null) {
                    pageResponse3.postValue(new C11590T0<>(EnumC11592U0.LOADING, null, new Throwable(SearchLandingEpoxyController.LOADER_HIDE_NO_REFRESH_DATA)));
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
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
            if (C19981l.m26521c(mediaEntity.getType(), Type.PERSONAL_RECOMMENDATIONS.getType())) {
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
                    C10080s.m14401E(arrayList, entities);
                }
            } else if (C19981l.m26521c(mediaEntity.getType(), Type.MARKETING_ITEMS.getType()) && this.searchNonSubscriberUpsellVisible) {
                Attributes attributes = mediaEntity.getAttributes();
                if (attributes != null) {
                    attributes.getCampaignId();
                }
                Attributes attributes2 = ((MarketingItems) mediaEntity).getAttributes();
                Offer offer = (attributes2 == null || (offers = attributes2.getOffers()) == null) ? null : offers.get(OfferKt.LINK_OFFER);
                C19418a1.m25771l(offer != null ? offer.getProductCode() : null);
                arrayList.add(mediaEntity);
            }
            i10++;
            i11 = i12;
        }
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7056j() && (((MediaEntity) C10083v.m14448d0(arrayList)) instanceof Recommendation)) {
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
        InterfaceC4124r0 interfaceC4124r0;
        C14757b c14757b = new C14757b(this);
        if (!canLoadContent()) {
            getPageResponse().postValue(new C11590T0<>(EnumC11592U0.NETWORK_FAIL, null, null));
            return;
        }
        if (C1787a.m3016b() == null) {
            getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
            return;
        }
        InterfaceC4124r0 interfaceC4124r1 = this.searchLandingRequestJob;
        if (interfaceC4124r1 != null && interfaceC4124r1.isActive() && (interfaceC4124r0 = this.searchLandingRequestJob) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        this.searchLandingRequestJob = C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c14757b), null, new C14758c(null), 2);
    }

    public final void purchaseSubscription(Offer offer) {
        C19981l.m26525g(offer, "offer");
        String buyParams = offer.getBuyParams();
        if (buyParams != null) {
            C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14759d(buyParams, this, null), 3);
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
        C19981l.m26525g(map, "<set-?>");
        this.idsToRecommendationId = map;
    }

    public final void setSearchNonSubscriberUpsellVisible(boolean b10) {
        this.searchNonSubscriberUpsellVisible = b10;
        getLandingSearchItems();
    }
}
