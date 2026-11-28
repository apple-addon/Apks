package com.apple.android.music.listennow;

import F7.C1130i;
import I.F0;
import Nj.C1699g;
import Nj.Y;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.mediaapi.models.MarketingItems;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.mediaservices.amskit.purchase.ExternalStoreDetail;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\r¢\u0006\u0004\b\u0018\u0010\u0012J\u001f\u0010\u001b\u001a\u00020\b2\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\"\u0010'\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00190&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R-\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;", "response", "", "checkIfCIPOffer", "(Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;)V", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "Lcom/apple/android/music/mediaapi/models/MarketingItems;", "getMarketingItemsLiveResult", "()Landroidx/lifecycle/H;", "Lcom/apple/android/music/listennow/ListenNowEpoxyController;", "epoxyCtrl", "onSaveInstanceState", "(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V", "onRestoreInstanceState", "loadUnsubscribedMarketingItems", "Landroidx/lifecycle/MutableLiveData;", "liveEngagementResponse", "addSource", "(Landroidx/lifecycle/MutableLiveData;)V", "", "isCarrier", "Z", "()Z", "setCarrier", "(Z)V", "showTasteProfileUpsell", "getShowTasteProfileUpsell", "setShowTasteProfileUpsell", "", "mMarketingItemsSources", "Ljava/util/Set;", "Landroidx/lifecycle/MediatorLiveData;", "mMarketingItemsResult$delegate", "Lai/k;", "getMMarketingItemsResult", "()Landroidx/lifecycle/MediatorLiveData;", "mMarketingItemsResult", "Landroid/os/Bundle;", "mEpoxyBundle$delegate", "getMEpoxyBundle", "()Landroid/os/Bundle;", "mEpoxyBundle", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListenNowUnsubscribedViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "ListenNowUnsubscribedViewModel";
    private boolean isCarrier;

    /* JADX INFO: renamed from: mEpoxyBundle$delegate, reason: from kotlin metadata */
    private final p020ai.k mEpoxyBundle;

    /* JADX INFO: renamed from: mMarketingItemsResult$delegate, reason: from kotlin metadata */
    private final p020ai.k mMarketingItemsResult;
    private final Set<MutableLiveData<MediaApiEngagementResponse>> mMarketingItemsSources;
    private boolean showTasteProfileUpsell;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$loadUnsubscribedMarketingItems$1", f = "ListenNowUnsubscribedViewModel.kt", l = {104, 109}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ LinkedHashMap f45136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ListenNowUnsubscribedViewModel f45137c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$loadUnsubscribedMarketingItems$1$1", f = "ListenNowUnsubscribedViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ListenNowUnsubscribedViewModel f45138a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MutableLiveData<MediaApiEngagementResponse> f45139b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ListenNowUnsubscribedViewModel listenNowUnsubscribedViewModel, MutableLiveData<MediaApiEngagementResponse> mutableLiveData, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f45138a = listenNowUnsubscribedViewModel;
                this.f45139b = mutableLiveData;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f45138a, this.f45139b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                ListenNowUnsubscribedViewModel listenNowUnsubscribedViewModel = this.f45138a;
                Set set = listenNowUnsubscribedViewModel.mMarketingItemsSources;
                MutableLiveData<MediaApiEngagementResponse> mutableLiveData = this.f45139b;
                set.add(mutableLiveData);
                listenNowUnsubscribedViewModel.addSource(mutableLiveData);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LinkedHashMap linkedHashMap, ListenNowUnsubscribedViewModel listenNowUnsubscribedViewModel, Continuation continuation) {
            super(2, continuation);
            this.f45136b = linkedHashMap;
            this.f45137c = listenNowUnsubscribedViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f45136b, this.f45137c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
        
            if (Nj.C1699g.f(r7, r4, r6) == r0) goto L17;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f45135a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r7)
                goto L51
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L18:
                p020ai.r.b(r7)
                goto L30
            L1c:
                p020ai.r.b(r7)
                w9.Q r7 = new w9.Q
                r1 = 0
                r7.<init>(r1)
                r6.f45135a = r3
                java.util.LinkedHashMap r1 = r6.f45136b
                java.lang.Object r7 = r7.J(r1, r6)
                if (r7 != r0) goto L30
                goto L50
            L30:
                com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse) r7
                if (r7 == 0) goto L54
                com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r1 = r6.f45137c
                com.apple.android.music.listennow.ListenNowUnsubscribedViewModel.access$checkIfCIPOffer(r1, r7)
                androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
                r3.<init>(r7)
                Xj.c r7 = Nj.Y.f13596a
                Oj.e r7 = Uj.q.f22955a
                com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$b$a r4 = new com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$b$a
                r5 = 0
                r4.<init>(r1, r3, r5)
                r6.f45135a = r2
                java.lang.Object r6 = Nj.C1699g.f(r7, r4, r6)
                if (r6 != r0) goto L51
            L50:
                return r0
            L51:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L54:
                com.apple.android.music.listennow.ListenNowUnsubscribedViewModel.access$getTAG$cp()
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.listennow.ListenNowUnsubscribedViewModel.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenNowUnsubscribedViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.mMarketingItemsSources = new LinkedHashSet();
        this.mMarketingItemsResult = p020ai.l.b(new Sa.G(6));
        this.mEpoxyBundle = p020ai.l.b(new C1130i(4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addSource$lambda$4(ListenNowUnsubscribedViewModel listenNowUnsubscribedViewModel, MutableLiveData mutableLiveData, MediaApiEngagementResponse mediaApiEngagementResponse) {
        MediaApiResponse marketingItemsResults;
        MediaEntity[] data;
        Objects.toString(mediaApiEngagementResponse);
        if (mediaApiEngagementResponse != null && (marketingItemsResults = mediaApiEngagementResponse.getMarketingItemsResults()) != null && (data = marketingItemsResults.getData()) != null) {
            ArrayList arrayList = new ArrayList(data.length);
            for (MediaEntity mediaEntity : data) {
                kotlin.jvm.internal.l.e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.MarketingItems");
                MarketingItems marketingItems = (MarketingItems) mediaEntity;
                marketingItems.getId();
                arrayList.add(marketingItems);
            }
            listenNowUnsubscribedViewModel.getMMarketingItemsResult().postValue(new T0<>(U0.SUCCESS, arrayList, null));
        }
        listenNowUnsubscribedViewModel.getMMarketingItemsResult().removeSource(mutableLiveData);
        listenNowUnsubscribedViewModel.mMarketingItemsSources.remove(mutableLiveData);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkIfCIPOffer(MediaApiEngagementResponse response) {
        MediaEntity[] data;
        MediaEntity mediaEntity;
        Attributes attributes;
        Map<String, Offer> offers;
        Offer offer;
        MediaApiResponse marketingItemsResults = response.getMarketingItemsResults();
        a1.l((marketingItemsResults == null || (data = marketingItemsResults.getData()) == null || (mediaEntity = (MediaEntity) p042bi.n.W(0, data)) == null || (attributes = mediaEntity.getAttributes()) == null || (offers = attributes.getOffers()) == null || (offer = offers.get(OfferKt.LINK_OFFER)) == null) ? null : offer.getProductCode());
    }

    private final Bundle getMEpoxyBundle() {
        return (Bundle) this.mEpoxyBundle.getValue();
    }

    private final MediatorLiveData<T0<List<MarketingItems>>> getMMarketingItemsResult() {
        return (MediatorLiveData) this.mMarketingItemsResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle mEpoxyBundle_delegate$lambda$1() {
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediatorLiveData mMarketingItemsResult_delegate$lambda$0() {
        return new MediatorLiveData();
    }

    public final void addSource(MutableLiveData<MediaApiEngagementResponse> liveEngagementResponse) {
        kotlin.jvm.internal.l.g(liveEngagementResponse, "liveEngagementResponse");
        getMMarketingItemsResult().addSource(liveEngagementResponse, new ListenNowUnsubscribedViewModel$sam$androidx_lifecycle_Observer$0(new F0(this, 3, liveEngagementResponse)));
    }

    public final androidx.lifecycle.H<T0<List<MarketingItems>>> getMarketingItemsLiveResult() {
        return getMMarketingItemsResult();
    }

    public final boolean getShowTasteProfileUpsell() {
        return this.showTasteProfileUpsell;
    }

    /* JADX INFO: renamed from: isCarrier, reason: from getter */
    public final boolean getIsCarrier() {
        return this.isCarrier;
    }

    public final androidx.lifecycle.H<T0<List<MarketingItems>>> loadUnsubscribedMarketingItems() {
        Pair pair = new Pair("platform", "android");
        Pair pair2 = new Pair("placement", "musicListenNowUpsell");
        Pair pair3 = new Pair("serviceType", "music");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        LinkedHashMap linkedHashMapT = p042bi.H.t(pair, pair2, pair3, new Pair("appPackage", AppleMusicApplication.a.a().getPackageName()), new Pair("externalDistributor", ExternalStoreDetail.PARTNER_GOOGLE_PLAY));
        if (this.isCarrier) {
            linkedHashMapT.put("offerHints", "CARRIER");
        }
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new b(linkedHashMapT, this, null), 2);
        return getMMarketingItemsResult();
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        Iterator<MutableLiveData<MediaApiEngagementResponse>> it = this.mMarketingItemsSources.iterator();
        while (it.hasNext()) {
            getMMarketingItemsResult().removeSource(it.next());
            it.remove();
        }
    }

    public final void onRestoreInstanceState(ListenNowEpoxyController epoxyCtrl) {
        if (!getMEpoxyBundle().containsKey("saved_state_view_holders") || epoxyCtrl == null) {
            return;
        }
        epoxyCtrl.onRestoreInstanceState(getMEpoxyBundle());
    }

    public final void onSaveInstanceState(ListenNowEpoxyController epoxyCtrl) {
        if (epoxyCtrl != null) {
            epoxyCtrl.onSaveInstanceState(getMEpoxyBundle());
        }
    }

    public final void setCarrier(boolean z10) {
        this.isCarrier = z10;
    }

    public final void setShowTasteProfileUpsell(boolean z10) {
        this.showTasteProfileUpsell = z10;
    }
}
