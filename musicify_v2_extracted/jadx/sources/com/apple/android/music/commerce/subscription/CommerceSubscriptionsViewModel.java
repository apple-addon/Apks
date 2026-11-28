package com.apple.android.music.commerce.subscription;

import Gj.w;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.R;
import com.apple.android.music.commerce.billing.network.CommerceApi;
import com.apple.android.music.commerce.billing.repository.BillingDataRepository;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface;
import com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi;
import com.apple.android.music.commerce.model.CommerceOffer;
import com.apple.android.music.commerce.model.CommerceOffersResponse;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.commerce.model.PartnerSubscriptionInfo;
import com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse;
import com.apple.android.music.commerce.model.UserInfo;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.android.music.utils.K0;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p042bi.v;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\tJ\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\fJ\u000f\u0010 \u001a\u00020\u0011H\u0016¢\u0006\u0004\b \u0010\u0013J\u000f\u0010!\u001a\u00020\u0011H\u0016¢\u0006\u0004\b!\u0010\u0013J\u0019\u0010\"\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b$\u0010\u001cJ\u0017\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0011H\u0016¢\u0006\u0004\b0\u0010\u0013J\u0017\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010,H\u0016¢\u0006\u0004\b2\u0010/J\u0017\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,H\u0016¢\u0006\u0004\b4\u0010/J#\u00106\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u0001050\r0,H\u0016¢\u0006\u0004\b6\u0010/J\u0015\u00108\u001a\b\u0012\u0004\u0012\u0002070,H\u0016¢\u0006\u0004\b8\u0010/J\u0015\u00109\u001a\b\u0012\u0004\u0012\u00020\u00110,H\u0016¢\u0006\u0004\b9\u0010/J\u0015\u0010:\u001a\b\u0012\u0004\u0012\u00020-0,H\u0016¢\u0006\u0004\b:\u0010/J\u0015\u0010;\u001a\b\u0012\u0004\u0012\u00020-0,H\u0016¢\u0006\u0004\b;\u0010/J)\u0010?\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010=\u001a\u00020<2\b\u0010>\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u00020\u00072\b\u0010>\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\bA\u0010BJ\u0015\u0010E\u001a\u00020\u00172\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ\u0019\u0010H\u001a\u0004\u0018\u00010\u00172\u0006\u0010G\u001a\u000203H\u0002¢\u0006\u0004\bH\u0010IJ\u0019\u0010J\u001a\u0004\u0018\u00010\u00172\u0006\u0010G\u001a\u000203H\u0002¢\u0006\u0004\bJ\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010Q\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010S\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010U\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010W\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u0002010%8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b2\u0010(R\u001f\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010/R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u0002070,8\u0006¢\u0006\f\n\u0004\b^\u0010\\\u001a\u0004\b_\u0010/¨\u0006`"}, d2 = {"Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;", "Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;", "Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "loadSubscriptionData", "()V", "LK7/a;", "getCurrentSubscriptionUIDetails", "()LK7/a;", "Lkotlin/Pair;", "", "getOffersUIDetails", "()Lkotlin/Pair;", "", "isReady", "()Z", "restartService", "Landroid/app/Activity;", "activity", "", "offerId", "onOfferClicked", "(Landroid/app/Activity;Ljava/lang/String;)V", "getStudentOfferId", "()Ljava/lang/String;", "onCancelSubClicked", "(Landroid/app/Activity;)V", "getCancelSubUIDetails", "isCancellationButtonVisible", "showRenewalOptions", "purchaseSubscription", "(Ljava/lang/String;)V", "getChosenOfferId", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/music/utils/K0;", "getPartnerBuyParamsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Landroid/content/Intent;", "getPageResultIntent", "()Landroid/content/Intent;", "Landroidx/lifecycle/MutableLiveData;", "", "getFusePurchaseResultLiveData", "()Landroidx/lifecycle/MutableLiveData;", "swapOutViewModel", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "getOffersLiveData", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "getDefaultOfferLiveData", "Landroid/os/Bundle;", "getPageAction", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "getSkuDetailsLiveData", "getIsReadyLiveData", "getPurchaseResultLiveData", "getPCResultLiveData", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "newSku", "params", "launchBillingFlow", "(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)V", "launchPCFlow", "(Landroid/os/Bundle;)V", "", "dateUTC", "formattedDate", "(J)Ljava/lang/String;", "offer", "getTitleFromGoogleSku", "(Lcom/apple/android/music/commerce/model/CommerceOffer;)Ljava/lang/String;", "getPriceFromGoogleSku", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "unidaysResponse", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "googleBilling", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "TAG", "Ljava/lang/String;", "commerceResponse", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "fuseSkuDetails", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "isSubscriptionChanged", "Z", "offersLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "defaultOffersLiveData", "Landroidx/lifecycle/MutableLiveData;", "getDefaultOffersLiveData", "googleSkuDetailsLiveData", "getGoogleSkuDetailsLiveData", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommerceSubscriptionsViewModel extends ManageSubscriptionsBaseVM implements PartnerBillingViewModelApi {
    public static final int $stable = 8;
    private final String TAG;
    private CommerceOffersResponse commerceResponse;
    private final MutableLiveData<CommerceOffer> defaultOffersLiveData;
    private FuseSkuDetailsResponse fuseSkuDetails;
    private GoogleBillingUIInterface googleBilling;
    private final MutableLiveData<FuseSkuDetailsResponse> googleSkuDetailsLiveData;
    private boolean isSubscriptionChanged;
    private final SingleLiveEventObservable<CommerceOffersResponse> offersLiveData;
    private UpdateUnidaysStatusResponse unidaysResponse;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40292a;

        static {
            int[] iArr = new int[PartnerBillingViewModelApi.Companion.VerificationStatus.values().length];
            try {
                iArr[PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_PRE_VERIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PartnerBillingViewModelApi.Companion.VerificationStatus.NON_STUDENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_VERIFIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_NEEDS_VERIFICATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f40292a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$launchBillingFlow$1", f = "CommerceSubscriptionsViewModel.kt", l = {354}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CommerceSubscriptionsViewModel f40293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f40294b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Bundle f40296d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Activity f40297e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ FuseSkuDetails f40298f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bundle bundle, Activity activity, FuseSkuDetails fuseSkuDetails, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f40296d = bundle;
            this.f40297e = activity;
            this.f40298f = fuseSkuDetails;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommerceSubscriptionsViewModel.this.new b(this.f40296d, this.f40297e, this.f40298f, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            CommerceSubscriptionsViewModel commerceSubscriptionsViewModel;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40294b;
            CommerceSubscriptionsViewModel commerceSubscriptionsViewModel2 = CommerceSubscriptionsViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                HashMap<String, String> map = new HashMap<>();
                map.put("x-android-apple-music-source", "GooglePlay");
                Bundle bundle = this.f40296d;
                Serializable serializable = bundle != null ? bundle.getSerializable("intent_key_bundle_extra") : null;
                HashMap<String, String> map2 = serializable instanceof HashMap ? (HashMap) serializable : null;
                this.f40293a = commerceSubscriptionsViewModel2;
                this.f40294b = 1;
                obj = commerceSubscriptionsViewModel2.updateUnidaysStatus(map, map2, this);
                if (obj == aVar) {
                    return aVar;
                }
                commerceSubscriptionsViewModel = commerceSubscriptionsViewModel2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                commerceSubscriptionsViewModel = this.f40293a;
                r.b(obj);
            }
            commerceSubscriptionsViewModel.unidaysResponse = (UpdateUnidaysStatusResponse) obj;
            String unused = commerceSubscriptionsViewModel2.TAG;
            UpdateUnidaysStatusResponse updateUnidaysStatusResponse = commerceSubscriptionsViewModel2.unidaysResponse;
            UpdateUnidaysStatusResponse updateUnidaysStatusResponse2 = commerceSubscriptionsViewModel2.unidaysResponse;
            if (updateUnidaysStatusResponse2 != null) {
                new Integer(updateUnidaysStatusResponse2.getStatus());
            }
            Objects.toString(updateUnidaysStatusResponse);
            UpdateUnidaysStatusResponse updateUnidaysStatusResponse3 = commerceSubscriptionsViewModel2.unidaysResponse;
            if (updateUnidaysStatusResponse3 != null && updateUnidaysStatusResponse3.getStatus() == 0) {
                commerceSubscriptionsViewModel2.googleBilling.launchBillingFlow(this.f40297e, this.f40298f, c0.a(commerceSubscriptionsViewModel2));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$loadSubscriptionData$1", f = "CommerceSubscriptionsViewModel.kt", l = {51, 52}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CommerceSubscriptionsViewModel f40299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f40300b;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommerceSubscriptionsViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            CommerceSubscriptionsViewModel commerceSubscriptionsViewModel;
            CommerceSubscriptionsViewModel commerceSubscriptionsViewModel2;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40300b;
            CommerceSubscriptionsViewModel commerceSubscriptionsViewModel3 = CommerceSubscriptionsViewModel.this;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    CommerceApi commerceApi = commerceSubscriptionsViewModel3.googleBilling.getCommerceApi();
                    this.f40299a = commerceSubscriptionsViewModel3;
                    this.f40300b = 1;
                    obj = commerceApi.getOffers(this);
                    if (obj != aVar) {
                        commerceSubscriptionsViewModel = commerceSubscriptionsViewModel3;
                    }
                    return aVar;
                }
                if (i10 == 1) {
                    commerceSubscriptionsViewModel = this.f40299a;
                    r.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    commerceSubscriptionsViewModel2 = this.f40299a;
                    r.b(obj);
                }
                commerceSubscriptionsViewModel2.fuseSkuDetails = (FuseSkuDetailsResponse) obj;
                String unused = commerceSubscriptionsViewModel3.TAG;
                Objects.toString(commerceSubscriptionsViewModel3.commerceResponse);
                commerceSubscriptionsViewModel3.getSubscriptionsLiveData().postValue(Boolean.TRUE);
                return Unit.f62964a;
                commerceSubscriptionsViewModel.commerceResponse = (CommerceOffersResponse) obj;
                BillingDataRepository repository = commerceSubscriptionsViewModel3.googleBilling.getRepository();
                CommerceOffersResponse commerceOffersResponse = commerceSubscriptionsViewModel3.commerceResponse;
                this.f40299a = commerceSubscriptionsViewModel3;
                this.f40300b = 2;
                obj = repository.querySkuDetails(commerceOffersResponse, this);
                if (obj != aVar) {
                    commerceSubscriptionsViewModel2 = commerceSubscriptionsViewModel3;
                    commerceSubscriptionsViewModel2.fuseSkuDetails = (FuseSkuDetailsResponse) obj;
                    String unused2 = commerceSubscriptionsViewModel3.TAG;
                    Objects.toString(commerceSubscriptionsViewModel3.commerceResponse);
                    commerceSubscriptionsViewModel3.getSubscriptionsLiveData().postValue(Boolean.TRUE);
                    return Unit.f62964a;
                }
                return aVar;
            } catch (IOException unused3) {
                String unused4 = commerceSubscriptionsViewModel3.TAG;
                commerceSubscriptionsViewModel3.getSubscriptionsLiveData().postValue(Boolean.FALSE);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$onOfferClicked$2", f = "CommerceSubscriptionsViewModel.kt", l = {BR.isDescriptionVisible}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40302a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ F<CommerceOffer> f40304c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Activity f40305d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(F<CommerceOffer> f10, Activity activity, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f40304c = f10;
            this.f40305d = activity;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommerceSubscriptionsViewModel.this.new d(this.f40304c, this.f40305d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40302a;
            CommerceSubscriptionsViewModel commerceSubscriptionsViewModel = CommerceSubscriptionsViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                BillingDataRepository repository = commerceSubscriptionsViewModel.googleBilling.getRepository();
                CommerceOffer commerceOffer = this.f40304c.f62969a;
                l.d(commerceOffer);
                this.f40302a = 1;
                obj = repository.querySkuDetailsForOffer(commerceOffer, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            List<FuseSkuDetails> skuList = ((FuseSkuDetailsResponse) obj).getSkuList();
            FuseSkuDetails fuseSkuDetails = skuList != null ? (FuseSkuDetails) v.e0(0, skuList) : null;
            String unused = commerceSubscriptionsViewModel.TAG;
            if (fuseSkuDetails != null) {
                fuseSkuDetails.getSku();
            }
            Thread.currentThread().getName();
            if (fuseSkuDetails != null) {
                commerceSubscriptionsViewModel.googleBilling.launchBillingFlow(this.f40305d, fuseSkuDetails, c0.a(commerceSubscriptionsViewModel));
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommerceSubscriptionsViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.googleBilling = GoogleBillingUIInterface.INSTANCE.getInstance();
        this.TAG = CommerceSubscriptionsViewModel.class.getName();
        this.offersLiveData = new SingleLiveEventObservable<>();
        this.defaultOffersLiveData = new MutableLiveData<>();
        this.googleSkuDetailsLiveData = new MutableLiveData<>();
    }

    private final String getPriceFromGoogleSku(CommerceOffer offer) {
        FuseSkuDetailsResponse fuseSkuDetailsResponse;
        List<FuseSkuDetails> skuList;
        if (offer.getSkuId() != null && (fuseSkuDetailsResponse = this.fuseSkuDetails) != null && (skuList = fuseSkuDetailsResponse.getSkuList()) != null) {
            for (FuseSkuDetails fuseSkuDetails : skuList) {
                if (w.y(offer.getSkuId(), fuseSkuDetails.getSku(), false)) {
                    return fuseSkuDetails.getOriginalPrice();
                }
            }
        }
        return offer.getPriceForDisplay();
    }

    private final String getTitleFromGoogleSku(CommerceOffer offer) {
        FuseSkuDetailsResponse fuseSkuDetailsResponse;
        List<FuseSkuDetails> skuList;
        if (offer.getSkuId() != null && (fuseSkuDetailsResponse = this.fuseSkuDetails) != null && (skuList = fuseSkuDetailsResponse.getSkuList()) != null) {
            for (FuseSkuDetails fuseSkuDetails : skuList) {
                if (w.y(offer.getSkuId(), fuseSkuDetails.getSku(), false)) {
                    return fuseSkuDetails.getTitle();
                }
            }
        }
        return offer.getTitle();
    }

    public final String formattedDate(long dateUTC) {
        String str = new SimpleDateFormat("MMMM dd yyyy", Locale.getDefault()).format(Long.valueOf(dateUTC));
        l.f(str, "format(...)");
        return str;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public K7.a getCancelSubUIDetails() {
        UserInfo userInfo;
        PartnerSubscriptionInfo partnerSubscriptionInfo;
        K7.a aVar = new K7.a();
        CommerceOffersResponse commerceOffersResponse = this.commerceResponse;
        if (commerceOffersResponse != null && (userInfo = commerceOffersResponse.getUserInfo()) != null && (partnerSubscriptionInfo = userInfo.getPartnerSubscriptionInfo()) != null && ((partnerSubscriptionInfo.isActive() && partnerSubscriptionInfo.isAutoRenewing()) || partnerSubscriptionInfo.isOnFreeTrial())) {
            aVar.f10695a = getApplication().getApplicationContext().getString(R.string.account_subscription_cancel_subscription);
        }
        return aVar;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public String getChosenOfferId() {
        return null;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public K7.a getCurrentSubscriptionUIDetails() {
        UserInfo userInfo;
        PartnerSubscriptionInfo partnerSubscriptionInfo;
        List<CommerceOffer> offers;
        UserInfo userInfo2;
        PartnerSubscriptionInfo partnerSubscriptionInfo2;
        UserInfo userInfo3;
        PartnerSubscriptionInfo partnerSubscriptionInfo3;
        K7.a aVar = new K7.a();
        CommerceOffersResponse commerceOffersResponse = this.commerceResponse;
        if (commerceOffersResponse != null && (userInfo = commerceOffersResponse.getUserInfo()) != null && (partnerSubscriptionInfo = userInfo.getPartnerSubscriptionInfo()) != null) {
            CommerceOffersResponse commerceOffersResponse2 = this.commerceResponse;
            String renewingSkuId = null;
            String currentSkuId = (commerceOffersResponse2 == null || (userInfo3 = commerceOffersResponse2.getUserInfo()) == null || (partnerSubscriptionInfo3 = userInfo3.getPartnerSubscriptionInfo()) == null) ? null : partnerSubscriptionInfo3.getCurrentSkuId();
            CommerceOffersResponse commerceOffersResponse3 = this.commerceResponse;
            if (commerceOffersResponse3 != null && (userInfo2 = commerceOffersResponse3.getUserInfo()) != null && (partnerSubscriptionInfo2 = userInfo2.getPartnerSubscriptionInfo()) != null) {
                renewingSkuId = partnerSubscriptionInfo2.getRenewingSkuId();
            }
            CommerceOffersResponse commerceOffersResponse4 = this.commerceResponse;
            if (commerceOffersResponse4 != null && (offers = commerceOffersResponse4.getOffers()) != null) {
                for (CommerceOffer commerceOffer : offers) {
                    if (w.y(commerceOffer.getSkuId(), currentSkuId, false)) {
                        aVar.f10696b = getTitleFromGoogleSku(commerceOffer);
                        Context applicationContext = getApplication().getApplicationContext();
                        if (partnerSubscriptionInfo.isAutoRenewing() && l.c(currentSkuId, renewingSkuId)) {
                            aVar.f10697c = applicationContext.getString(R.string.subcription_renews, formattedDate(partnerSubscriptionInfo.getExpireDateMillis()));
                        } else {
                            aVar.f10697c = applicationContext.getString(R.string.subcription_ends, formattedDate(partnerSubscriptionInfo.getExpireDateMillis()));
                        }
                    }
                }
            }
        }
        return aVar;
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public MutableLiveData<CommerceOffer> getDefaultOfferLiveData() {
        return this.defaultOffersLiveData;
    }

    public final MutableLiveData<CommerceOffer> getDefaultOffersLiveData() {
        return this.defaultOffersLiveData;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public MutableLiveData<Integer> getFusePurchaseResultLiveData() {
        return this.googleBilling.getPurchaseResultLiveData();
    }

    public final MutableLiveData<FuseSkuDetailsResponse> getGoogleSkuDetailsLiveData() {
        return this.googleSkuDetailsLiveData;
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public final SingleLiveEventObservable<CommerceOffersResponse> getOffersLiveData() {
        return this.offersLiveData;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public Pair<K7.a, List<K7.a>> getOffersUIDetails() {
        UserInfo userInfo;
        PartnerSubscriptionInfo partnerSubscriptionInfo;
        CommerceOffersResponse commerceOffersResponse;
        List<CommerceOffer> offers;
        UserInfo userInfo2;
        UserInfo userInfo3;
        UserInfo userInfo4;
        PartnerSubscriptionInfo partnerSubscriptionInfo2;
        UserInfo userInfo5;
        PartnerSubscriptionInfo partnerSubscriptionInfo3;
        PartnerSubscriptionInfo partnerSubscriptionInfo4;
        K7.a aVar = new K7.a();
        String strK = D1.v.e().k();
        boolean z10 = false;
        boolean z11 = true;
        boolean z12 = w.E(strK, AccountStoreInterface.StoreFrontID.STOREFRONTID_TURKEY.getStoreFrontId(), false) || w.E(strK, AccountStoreInterface.StoreFrontID.STOREFRONTID_SOUTHAFRICA.getStoreFrontId(), false) || w.E(strK, AccountStoreInterface.StoreFrontID.STOREFRONTID_ISRAEL.getStoreFrontId(), false);
        Context applicationContext = getApplication().getApplicationContext();
        String string = applicationContext.getString(z12 ? R.string.account_subscription_renewal_options_altern : R.string.account_subscription_renewal_options);
        l.f(string, "getString(...)");
        aVar.f10695a = string;
        ArrayList arrayList = new ArrayList();
        CommerceOffersResponse commerceOffersResponse2 = this.commerceResponse;
        if (commerceOffersResponse2 != null && (userInfo = commerceOffersResponse2.getUserInfo()) != null && (partnerSubscriptionInfo = userInfo.getPartnerSubscriptionInfo()) != null && (commerceOffersResponse = this.commerceResponse) != null) {
            UserInfo userInfo6 = commerceOffersResponse.getUserInfo();
            String currentSkuId = (userInfo6 == null || (partnerSubscriptionInfo4 = userInfo6.getPartnerSubscriptionInfo()) == null) ? null : partnerSubscriptionInfo4.getCurrentSkuId();
            CommerceOffersResponse commerceOffersResponse3 = this.commerceResponse;
            String renewingSkuId = (commerceOffersResponse3 == null || (userInfo5 = commerceOffersResponse3.getUserInfo()) == null || (partnerSubscriptionInfo3 = userInfo5.getPartnerSubscriptionInfo()) == null) ? null : partnerSubscriptionInfo3.getRenewingSkuId();
            CommerceOffersResponse commerceOffersResponse4 = this.commerceResponse;
            if (commerceOffersResponse4 != null && (offers = commerceOffersResponse4.getOffers()) != null) {
                for (CommerceOffer commerceOffer : offers) {
                    K7.a aVar2 = new K7.a();
                    aVar2.f10702h = commerceOffer.getSkuId();
                    aVar2.f10695a = getTitleFromGoogleSku(commerceOffer);
                    aVar2.f10701g = z10;
                    String skuId = commerceOffer.getSkuId();
                    if (l.c(skuId, currentSkuId)) {
                        aVar2.f10701g = z11;
                        CommerceOffersResponse commerceOffersResponse5 = this.commerceResponse;
                        if (!((commerceOffersResponse5 == null || (userInfo4 = commerceOffersResponse5.getUserInfo()) == null || (partnerSubscriptionInfo2 = userInfo4.getPartnerSubscriptionInfo()) == null) ? z10 : partnerSubscriptionInfo2.isAutoRenewing())) {
                            aVar2.f10696b = applicationContext.getString(R.string.subcription_ends, formattedDate(partnerSubscriptionInfo.getExpireDateMillis()));
                        } else if (w.y(commerceOffer.getSkuId(), renewingSkuId, z10)) {
                            aVar2.f10696b = applicationContext.getString(R.string.subcription_renews, formattedDate(partnerSubscriptionInfo.getExpireDateMillis()));
                        } else {
                            aVar2.f10696b = applicationContext.getString(R.string.subcription_ends, formattedDate(partnerSubscriptionInfo.getExpireDateMillis()));
                        }
                    } else if (l.c(skuId, renewingSkuId)) {
                        CommerceOffersResponse commerceOffersResponse6 = this.commerceResponse;
                        if (((commerceOffersResponse6 == null || (userInfo3 = commerceOffersResponse6.getUserInfo()) == null) ? null : userInfo3.getPartnerSubscriptionInfo()) != null) {
                            CommerceOffersResponse commerceOffersResponse7 = this.commerceResponse;
                            PartnerSubscriptionInfo partnerSubscriptionInfo5 = (commerceOffersResponse7 == null || (userInfo2 = commerceOffersResponse7.getUserInfo()) == null) ? null : userInfo2.getPartnerSubscriptionInfo();
                            l.d(partnerSubscriptionInfo5);
                            if (partnerSubscriptionInfo5.isAutoRenewing()) {
                                aVar2.f10696b = applicationContext.getString(R.string.subcription_renews, formattedDate(partnerSubscriptionInfo.getExpireDateMillis()));
                            }
                        }
                    } else if (commerceOffer.getIsStudent()) {
                        aVar2.f10696b = applicationContext.getString(R.string.add_child_ask_cvv_actionbar);
                        aVar2.f10703i = R.color.color_primary;
                    } else {
                        aVar2.f10696b = "";
                    }
                    aVar2.f10699e = getPriceFromGoogleSku(commerceOffer);
                    arrayList.add(aVar2);
                    z10 = false;
                    z11 = true;
                }
            }
        }
        return new Pair<>(aVar, arrayList);
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public MutableLiveData<Integer> getPCResultLiveData() {
        return this.googleBilling.getPurchaseResultLiveData();
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM, com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public MutableLiveData<Pair<Integer, Bundle>> getPageAction() {
        return this.googleBilling.getPageAction();
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public Intent getPageResultIntent() {
        if (!this.isSubscriptionChanged) {
            return null;
        }
        Intent intent = new Intent();
        intent.putExtras(new Bundle());
        return intent;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public SingleLiveEventObservable<K0> getPartnerBuyParamsLiveData() {
        return null;
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public MutableLiveData<Integer> getPurchaseResultLiveData() {
        return this.googleBilling.getPurchaseResultLiveData();
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public MutableLiveData<FuseSkuDetailsResponse> getSkuDetailsLiveData() {
        return this.googleSkuDetailsLiveData;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public String getStudentOfferId() {
        List<CommerceOffer> offers;
        CommerceOffersResponse commerceOffersResponse = this.commerceResponse;
        if (commerceOffersResponse == null || commerceOffersResponse == null || (offers = commerceOffersResponse.getOffers()) == null) {
            return null;
        }
        for (CommerceOffer commerceOffer : offers) {
            if (commerceOffer.getIsStudent()) {
                return commerceOffer.getSkuId();
            }
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public boolean isCancellationButtonVisible() {
        UserInfo userInfo;
        PartnerSubscriptionInfo partnerSubscriptionInfo;
        CommerceOffersResponse commerceOffersResponse = this.commerceResponse;
        return ((commerceOffersResponse == null || (userInfo = commerceOffersResponse.getUserInfo()) == null || (partnerSubscriptionInfo = userInfo.getPartnerSubscriptionInfo()) == null) ? null : partnerSubscriptionInfo.getCurrentSkuId()) != null;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public boolean isReady() {
        return this.googleBilling.isServiceStarted();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public void launchBillingFlow(Activity activity, FuseSkuDetails newSku, Bundle params) {
        PartnerBillingViewModelApi.Companion.VerificationStatus studentVerificationStatus;
        l.g(activity, "activity");
        l.g(newSku, "newSku");
        if (this.unidaysResponse != null) {
            studentVerificationStatus = PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_VERIFIED;
        } else if (newSku.isStudent()) {
            FuseSkuDetailsResponse value = this.googleSkuDetailsLiveData.getValue();
            if (value != null ? value.getIsVerifiedStudent() : false) {
                studentVerificationStatus = PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_PRE_VERIFIED;
            } else {
                studentVerificationStatus = getStudentVerificationStatus(newSku, params);
            }
        } else {
            studentVerificationStatus = getStudentVerificationStatus(newSku, params);
        }
        Objects.toString(studentVerificationStatus);
        int i10 = a.f40292a[studentVerificationStatus.ordinal()];
        if (i10 == 1 || i10 == 2) {
            this.googleBilling.launchBillingFlow(activity, newSku, c0.a(this));
        } else if (i10 == 3) {
            C1699g.c(c0.a(this), null, null, new b(params, activity, newSku, null), 3);
        } else if (i10 != 4) {
            throw new n();
        }
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void loadSubscriptionData() {
        if (this.googleBilling.isServiceStarted()) {
            p413u3.a aVarA = c0.a(this);
            Xj.c cVar = Y.f13596a;
            C1699g.c(aVarA, Xj.b.f26480b, null, new c(null), 2);
        }
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void onCancelSubClicked(Activity activity) {
        UserInfo userInfo;
        PartnerSubscriptionInfo partnerSubscriptionInfo;
        l.g(activity, "activity");
        this.isSubscriptionChanged = true;
        GoogleBillingUIInterface googleBillingUIInterface = this.googleBilling;
        CommerceOffersResponse commerceOffersResponse = this.commerceResponse;
        String currentSkuId = (commerceOffersResponse == null || (userInfo = commerceOffersResponse.getUserInfo()) == null || (partnerSubscriptionInfo = userInfo.getPartnerSubscriptionInfo()) == null) ? null : partnerSubscriptionInfo.getCurrentSkuId();
        l.d(currentSkuId);
        activity.startActivity(googleBillingUIInterface.getPlayStoreDeeplinkIntent(currentSkuId));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, com.apple.android.music.commerce.model.CommerceOffer] */
    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void onOfferClicked(Activity activity, String offerId) {
        UserInfo userInfo;
        List<CommerceOffer> offers;
        UserInfo userInfo2;
        PartnerSubscriptionInfo partnerSubscriptionInfo;
        UserInfo userInfo3;
        PartnerSubscriptionInfo partnerSubscriptionInfo2;
        l.g(activity, "activity");
        l.g(offerId, "offerId");
        F f10 = new F();
        CommerceOffersResponse commerceOffersResponse = this.commerceResponse;
        boolean zIsStudent = false;
        if (offerId.equals((commerceOffersResponse == null || (userInfo3 = commerceOffersResponse.getUserInfo()) == null || (partnerSubscriptionInfo2 = userInfo3.getPartnerSubscriptionInfo()) == null) ? null : partnerSubscriptionInfo2.getCurrentSkuId())) {
            CommerceOffersResponse commerceOffersResponse2 = this.commerceResponse;
            if ((commerceOffersResponse2 == null || (userInfo2 = commerceOffersResponse2.getUserInfo()) == null || (partnerSubscriptionInfo = userInfo2.getPartnerSubscriptionInfo()) == null) ? false : partnerSubscriptionInfo.isAutoRenewing()) {
                return;
            }
        }
        CommerceOffersResponse commerceOffersResponse3 = this.commerceResponse;
        if (commerceOffersResponse3 != null && (offers = commerceOffersResponse3.getOffers()) != null) {
            Iterator<T> it = offers.iterator();
            while (it.hasNext()) {
                ?? r10 = (CommerceOffer) it.next();
                if (w.y(r10.getSkuId(), offerId, false)) {
                    f10.f62969a = r10;
                }
            }
        }
        if (f10.f62969a != 0) {
            CommerceOffersResponse commerceOffersResponse4 = this.commerceResponse;
            if (commerceOffersResponse4 != null && (userInfo = commerceOffersResponse4.getUserInfo()) != null) {
                zIsStudent = userInfo.isStudent();
            }
            T t9 = f10.f62969a;
            l.d(t9);
            if (((CommerceOffer) t9).getIsStudent() && !zIsStudent && getStudentVerificationTokens() == null) {
                this.googleBilling.getPageAction().postValue(new Pair<>(3, null));
            } else {
                this.googleBilling.getPageAction().postValue(new Pair<>(103, null));
                C1699g.c(c0.a(this), null, null, new d(f10, activity, null), 3);
            }
        }
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void restartService() {
        if (this.googleBilling.isServiceStarted()) {
            return;
        }
        this.googleBilling.startConnection();
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public boolean showRenewalOptions() {
        return true;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public boolean swapOutViewModel() {
        return false;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public MutableLiveData<Boolean> getIsReadyLiveData() {
        return this.googleBilling.isReadyLiveData();
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public MutableLiveData<CommerceOffersResponse> getOffersLiveData() {
        return this.offersLiveData;
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public void launchPCFlow(Bundle params) {
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void purchaseSubscription(String offerId) {
    }
}
