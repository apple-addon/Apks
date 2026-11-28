package com.apple.android.music.listennow;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import bi.C10075n;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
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
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19981l;
import p116F7.C1326i;
import p170I.C2052F0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p388Sa.C5770G;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19418a1;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p929w9.C24445Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\r¢\u0006\u0004\b\u0018\u0010\u0012J\u001f\u0010\u001b\u001a\u00020\b2\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\"\u0010'\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00190&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R-\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u00102¨\u00066"}, m26487d2 = {"Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;", "response", "", "checkIfCIPOffer", "(Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;)V", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "Lcom/apple/android/music/mediaapi/models/MarketingItems;", "getMarketingItemsLiveResult", "()Landroidx/lifecycle/H;", "Lcom/apple/android/music/listennow/ListenNowEpoxyController;", "epoxyCtrl", "onSaveInstanceState", "(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V", "onRestoreInstanceState", "loadUnsubscribedMarketingItems", "Landroidx/lifecycle/MutableLiveData;", "liveEngagementResponse", "addSource", "(Landroidx/lifecycle/MutableLiveData;)V", "", "isCarrier", "Z", "()Z", "setCarrier", "(Z)V", "showTasteProfileUpsell", "getShowTasteProfileUpsell", "setShowTasteProfileUpsell", "", "mMarketingItemsSources", "Ljava/util/Set;", "Landroidx/lifecycle/MediatorLiveData;", "mMarketingItemsResult$delegate", "Lai/k;", "getMMarketingItemsResult", "()Landroidx/lifecycle/MediatorLiveData;", "mMarketingItemsResult", "Landroid/os/Bundle;", "mEpoxyBundle$delegate", "getMEpoxyBundle", "()Landroid/os/Bundle;", "mEpoxyBundle", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ListenNowUnsubscribedViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "ListenNowUnsubscribedViewModel";
    private boolean isCarrier;

    /* JADX INFO: renamed from: mEpoxyBundle$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mEpoxyBundle;

    /* JADX INFO: renamed from: mMarketingItemsResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mMarketingItemsResult;
    private final Set<MutableLiveData<MediaApiEngagementResponse>> mMarketingItemsSources;
    private boolean showTasteProfileUpsell;

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$loadUnsubscribedMarketingItems$1", m24904f = "ListenNowUnsubscribedViewModel.kt", m24905l = {104, 109}, m24906m = "invokeSuspend")
    public static final class C13153b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f46369a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ LinkedHashMap f46370b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ListenNowUnsubscribedViewModel f46371c;

        /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$loadUnsubscribedMarketingItems$1$1", m24904f = "ListenNowUnsubscribedViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ListenNowUnsubscribedViewModel f46372a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ MutableLiveData<MediaApiEngagementResponse> f46373b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ListenNowUnsubscribedViewModel listenNowUnsubscribedViewModel, MutableLiveData<MediaApiEngagementResponse> mutableLiveData, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f46372a = listenNowUnsubscribedViewModel;
                this.f46373b = mutableLiveData;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f46372a, this.f46373b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                ListenNowUnsubscribedViewModel listenNowUnsubscribedViewModel = this.f46372a;
                Set set = listenNowUnsubscribedViewModel.mMarketingItemsSources;
                MutableLiveData<MediaApiEngagementResponse> mutableLiveData = this.f46373b;
                set.add(mutableLiveData);
                listenNowUnsubscribedViewModel.addSource(mutableLiveData);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13153b(LinkedHashMap linkedHashMap, ListenNowUnsubscribedViewModel listenNowUnsubscribedViewModel, Continuation continuation) {
            super(2, continuation);
            this.f46370b = linkedHashMap;
            this.f46371c = listenNowUnsubscribedViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13153b(this.f46370b, this.f46371c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13153b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
        
            if (p292Nj.C4101g.m6224f(r7, r4, r6) == r0) goto L17;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46369a;
            if (i10 != 0) {
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            C24445Q c24445q = new C24445Q(false);
            this.f46369a = 1;
            obj = c24445q.mo30577J(this.f46370b, this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
            MediaApiEngagementResponse mediaApiEngagementResponse = (MediaApiEngagementResponse) obj;
            if (mediaApiEngagementResponse == null) {
                String unused = ListenNowUnsubscribedViewModel.TAG;
                return Unit.f64582a;
            }
            ListenNowUnsubscribedViewModel listenNowUnsubscribedViewModel = this.f46371c;
            listenNowUnsubscribedViewModel.checkIfCIPOffer(mediaApiEngagementResponse);
            MutableLiveData mutableLiveData = new MutableLiveData(mediaApiEngagementResponse);
            C7858c c7858c = C4087Y.f13770a;
            AbstractC4538e abstractC4538e = C6890q.f23247a;
            a aVar = new a(listenNowUnsubscribedViewModel, mutableLiveData, null);
            this.f46369a = 2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenNowUnsubscribedViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.mMarketingItemsSources = new LinkedHashSet();
        this.mMarketingItemsResult = C8535l.m11031b(new C5770G(6));
        this.mEpoxyBundle = C8535l.m11031b(new C1326i(4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addSource$lambda$4(ListenNowUnsubscribedViewModel listenNowUnsubscribedViewModel, MutableLiveData mutableLiveData, MediaApiEngagementResponse mediaApiEngagementResponse) {
        MediaApiResponse marketingItemsResults;
        MediaEntity[] data;
        Objects.toString(mediaApiEngagementResponse);
        if (mediaApiEngagementResponse != null && (marketingItemsResults = mediaApiEngagementResponse.getMarketingItemsResults()) != null && (data = marketingItemsResults.getData()) != null) {
            ArrayList arrayList = new ArrayList(data.length);
            for (MediaEntity mediaEntity : data) {
                C19981l.m26523e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.MarketingItems");
                MarketingItems marketingItems = (MarketingItems) mediaEntity;
                marketingItems.getId();
                arrayList.add(marketingItems);
            }
            listenNowUnsubscribedViewModel.getMMarketingItemsResult().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, arrayList, null));
        }
        listenNowUnsubscribedViewModel.getMMarketingItemsResult().removeSource(mutableLiveData);
        listenNowUnsubscribedViewModel.mMarketingItemsSources.remove(mutableLiveData);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkIfCIPOffer(MediaApiEngagementResponse response) {
        MediaEntity[] data;
        MediaEntity mediaEntity;
        Attributes attributes;
        Map<String, Offer> offers;
        Offer offer;
        MediaApiResponse marketingItemsResults = response.getMarketingItemsResults();
        C19418a1.m25771l((marketingItemsResults == null || (data = marketingItemsResults.getData()) == null || (mediaEntity = (MediaEntity) C10075n.m14363W(0, data)) == null || (attributes = mediaEntity.getAttributes()) == null || (offers = attributes.getOffers()) == null || (offer = offers.get(OfferKt.LINK_OFFER)) == null) ? null : offer.getProductCode());
    }

    private final Bundle getMEpoxyBundle() {
        return (Bundle) this.mEpoxyBundle.getValue();
    }

    private final MediatorLiveData<C11590T0<List<MarketingItems>>> getMMarketingItemsResult() {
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
        C19981l.m26525g(liveEngagementResponse, "liveEngagementResponse");
        getMMarketingItemsResult().addSource(liveEngagementResponse, new ListenNowUnsubscribedViewModel$sam$androidx_lifecycle_Observer$0(new C2052F0(this, 3, liveEngagementResponse)));
    }

    public final AbstractC9138H<C11590T0<List<MarketingItems>>> getMarketingItemsLiveResult() {
        return getMMarketingItemsResult();
    }

    public final boolean getShowTasteProfileUpsell() {
        return this.showTasteProfileUpsell;
    }

    /* JADX INFO: renamed from: isCarrier, reason: from getter */
    public final boolean getIsCarrier() {
        return this.isCarrier;
    }

    public final AbstractC9138H<C11590T0<List<MarketingItems>>> loadUnsubscribedMarketingItems() {
        Pair pair = new Pair("platform", "android");
        Pair pair2 = new Pair("placement", "musicListenNowUpsell");
        Pair pair3 = new Pair("serviceType", "music");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(pair, pair2, pair3, new Pair("appPackage", AppleMusicApplication.C10541a.m15193a().getPackageName()), new Pair("externalDistributor", ExternalStoreDetail.PARTNER_GOOGLE_PLAY));
        if (this.isCarrier) {
            linkedHashMapM14325t.put("offerHints", "CARRIER");
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C13153b(linkedHashMapM14325t, this, null), 2);
        return getMMarketingItemsResult();
    }

    @Override // androidx.lifecycle.AbstractC9159b0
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
