package com.apple.android.music.commerce.subscription;

import ai.C8537n;
import ai.C8541r;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10083v;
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
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p149Gj.C1732w;
import p220K7.C3242a;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\tJ\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\fJ\u000f\u0010 \u001a\u00020\u0011H\u0016¢\u0006\u0004\b \u0010\u0013J\u000f\u0010!\u001a\u00020\u0011H\u0016¢\u0006\u0004\b!\u0010\u0013J\u0019\u0010\"\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b$\u0010\u001cJ\u0017\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0011H\u0016¢\u0006\u0004\b0\u0010\u0013J\u0017\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010,H\u0016¢\u0006\u0004\b2\u0010/J\u0017\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,H\u0016¢\u0006\u0004\b4\u0010/J#\u00106\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u0001050\r0,H\u0016¢\u0006\u0004\b6\u0010/J\u0015\u00108\u001a\b\u0012\u0004\u0012\u0002070,H\u0016¢\u0006\u0004\b8\u0010/J\u0015\u00109\u001a\b\u0012\u0004\u0012\u00020\u00110,H\u0016¢\u0006\u0004\b9\u0010/J\u0015\u0010:\u001a\b\u0012\u0004\u0012\u00020-0,H\u0016¢\u0006\u0004\b:\u0010/J\u0015\u0010;\u001a\b\u0012\u0004\u0012\u00020-0,H\u0016¢\u0006\u0004\b;\u0010/J)\u0010?\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010=\u001a\u00020<2\b\u0010>\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u00020\u00072\b\u0010>\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\bA\u0010BJ\u0015\u0010E\u001a\u00020\u00172\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ\u0019\u0010H\u001a\u0004\u0018\u00010\u00172\u0006\u0010G\u001a\u000203H\u0002¢\u0006\u0004\bH\u0010IJ\u0019\u0010J\u001a\u0004\u0018\u00010\u00172\u0006\u0010G\u001a\u000203H\u0002¢\u0006\u0004\bJ\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010Q\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010S\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010U\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010W\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u0002010%8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b2\u0010(R\u001f\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010/R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u0002070,8\u0006¢\u0006\f\n\u0004\b^\u0010\\\u001a\u0004\b_\u0010/¨\u0006`"}, m26487d2 = {"Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;", "Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;", "Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "loadSubscriptionData", "()V", "LK7/a;", "getCurrentSubscriptionUIDetails", "()LK7/a;", "Lkotlin/Pair;", "", "getOffersUIDetails", "()Lkotlin/Pair;", "", "isReady", "()Z", "restartService", "Landroid/app/Activity;", "activity", "", "offerId", "onOfferClicked", "(Landroid/app/Activity;Ljava/lang/String;)V", "getStudentOfferId", "()Ljava/lang/String;", "onCancelSubClicked", "(Landroid/app/Activity;)V", "getCancelSubUIDetails", "isCancellationButtonVisible", "showRenewalOptions", "purchaseSubscription", "(Ljava/lang/String;)V", "getChosenOfferId", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/music/utils/K0;", "getPartnerBuyParamsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Landroid/content/Intent;", "getPageResultIntent", "()Landroid/content/Intent;", "Landroidx/lifecycle/MutableLiveData;", "", "getFusePurchaseResultLiveData", "()Landroidx/lifecycle/MutableLiveData;", "swapOutViewModel", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "getOffersLiveData", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "getDefaultOfferLiveData", "Landroid/os/Bundle;", "getPageAction", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "getSkuDetailsLiveData", "getIsReadyLiveData", "getPurchaseResultLiveData", "getPCResultLiveData", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "newSku", "params", "launchBillingFlow", "(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)V", "launchPCFlow", "(Landroid/os/Bundle;)V", "", "dateUTC", "formattedDate", "(J)Ljava/lang/String;", "offer", "getTitleFromGoogleSku", "(Lcom/apple/android/music/commerce/model/CommerceOffer;)Ljava/lang/String;", "getPriceFromGoogleSku", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "unidaysResponse", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "googleBilling", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "TAG", "Ljava/lang/String;", "commerceResponse", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "fuseSkuDetails", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "isSubscriptionChanged", "Z", "offersLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "defaultOffersLiveData", "Landroidx/lifecycle/MutableLiveData;", "getDefaultOffersLiveData", "googleSkuDetailsLiveData", "getGoogleSkuDetailsLiveData", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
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

    /* JADX INFO: renamed from: com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C11408a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41475a;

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
            f41475a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$launchBillingFlow$1", m24904f = "CommerceSubscriptionsViewModel.kt", m24905l = {354}, m24906m = "invokeSuspend")
    public static final class C11409b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public CommerceSubscriptionsViewModel f41476a;

        /* JADX INFO: renamed from: b */
        public int f41477b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Bundle f41479d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Activity f41480e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ FuseSkuDetails f41481f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11409b(Bundle bundle, Activity activity, FuseSkuDetails fuseSkuDetails, Continuation<? super C11409b> continuation) {
            super(2, continuation);
            this.f41479d = bundle;
            this.f41480e = activity;
            this.f41481f = fuseSkuDetails;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommerceSubscriptionsViewModel.this.new C11409b(this.f41479d, this.f41480e, this.f41481f, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11409b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            CommerceSubscriptionsViewModel commerceSubscriptionsViewModel;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41477b;
            CommerceSubscriptionsViewModel commerceSubscriptionsViewModel2 = CommerceSubscriptionsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                HashMap<String, String> map = new HashMap<>();
                map.put("x-android-apple-music-source", "GooglePlay");
                Bundle bundle = this.f41479d;
                Serializable serializable = bundle != null ? bundle.getSerializable("intent_key_bundle_extra") : null;
                HashMap<String, String> map2 = serializable instanceof HashMap ? (HashMap) serializable : null;
                this.f41476a = commerceSubscriptionsViewModel2;
                this.f41477b = 1;
                obj = commerceSubscriptionsViewModel2.updateUnidaysStatus(map, map2, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
                commerceSubscriptionsViewModel = commerceSubscriptionsViewModel2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                commerceSubscriptionsViewModel = this.f41476a;
                C8541r.m11034b(obj);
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
                commerceSubscriptionsViewModel2.googleBilling.launchBillingFlow(this.f41480e, this.f41481f, C9161c0.m12808a(commerceSubscriptionsViewModel2));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$loadSubscriptionData$1", m24904f = "CommerceSubscriptionsViewModel.kt", m24905l = {51, 52}, m24906m = "invokeSuspend")
    public static final class C11410c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public CommerceSubscriptionsViewModel f41482a;

        /* JADX INFO: renamed from: b */
        public int f41483b;

        public C11410c(Continuation<? super C11410c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommerceSubscriptionsViewModel.this.new C11410c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11410c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            CommerceSubscriptionsViewModel commerceSubscriptionsViewModel;
            CommerceSubscriptionsViewModel commerceSubscriptionsViewModel2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41483b;
            CommerceSubscriptionsViewModel commerceSubscriptionsViewModel3 = CommerceSubscriptionsViewModel.this;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    CommerceApi commerceApi = commerceSubscriptionsViewModel3.googleBilling.getCommerceApi();
                    this.f41482a = commerceSubscriptionsViewModel3;
                    this.f41483b = 1;
                    obj = commerceApi.getOffers(this);
                    if (obj != enumC18475a) {
                        commerceSubscriptionsViewModel = commerceSubscriptionsViewModel3;
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    commerceSubscriptionsViewModel = this.f41482a;
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    commerceSubscriptionsViewModel2 = this.f41482a;
                    C8541r.m11034b(obj);
                }
                commerceSubscriptionsViewModel2.fuseSkuDetails = (FuseSkuDetailsResponse) obj;
                String unused = commerceSubscriptionsViewModel3.TAG;
                Objects.toString(commerceSubscriptionsViewModel3.commerceResponse);
                commerceSubscriptionsViewModel3.getSubscriptionsLiveData().postValue(Boolean.TRUE);
                return Unit.f64582a;
                commerceSubscriptionsViewModel.commerceResponse = (CommerceOffersResponse) obj;
                BillingDataRepository repository = commerceSubscriptionsViewModel3.googleBilling.getRepository();
                CommerceOffersResponse commerceOffersResponse = commerceSubscriptionsViewModel3.commerceResponse;
                this.f41482a = commerceSubscriptionsViewModel3;
                this.f41483b = 2;
                obj = repository.querySkuDetails(commerceOffersResponse, this);
                if (obj != enumC18475a) {
                    commerceSubscriptionsViewModel2 = commerceSubscriptionsViewModel3;
                    commerceSubscriptionsViewModel2.fuseSkuDetails = (FuseSkuDetailsResponse) obj;
                    String unused2 = commerceSubscriptionsViewModel3.TAG;
                    Objects.toString(commerceSubscriptionsViewModel3.commerceResponse);
                    commerceSubscriptionsViewModel3.getSubscriptionsLiveData().postValue(Boolean.TRUE);
                    return Unit.f64582a;
                }
                return enumC18475a;
            } catch (IOException unused3) {
                String unused4 = commerceSubscriptionsViewModel3.TAG;
                commerceSubscriptionsViewModel3.getSubscriptionsLiveData().postValue(Boolean.FALSE);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$onOfferClicked$2", m24904f = "CommerceSubscriptionsViewModel.kt", m24905l = {C13449BR.isDescriptionVisible}, m24906m = "invokeSuspend")
    public static final class C11411d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41485a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C19964F<CommerceOffer> f41487c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Activity f41488d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11411d(C19964F<CommerceOffer> c19964f, Activity activity, Continuation<? super C11411d> continuation) {
            super(2, continuation);
            this.f41487c = c19964f;
            this.f41488d = activity;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommerceSubscriptionsViewModel.this.new C11411d(this.f41487c, this.f41488d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11411d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41485a;
            CommerceSubscriptionsViewModel commerceSubscriptionsViewModel = CommerceSubscriptionsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                BillingDataRepository repository = commerceSubscriptionsViewModel.googleBilling.getRepository();
                CommerceOffer commerceOffer = this.f41487c.f64587a;
                C19981l.m26522d(commerceOffer);
                this.f41485a = 1;
                obj = repository.querySkuDetailsForOffer(commerceOffer, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            List<FuseSkuDetails> skuList = ((FuseSkuDetailsResponse) obj).getSkuList();
            FuseSkuDetails fuseSkuDetails = skuList != null ? (FuseSkuDetails) C10083v.m14449e0(0, skuList) : null;
            String unused = commerceSubscriptionsViewModel.TAG;
            if (fuseSkuDetails != null) {
                fuseSkuDetails.getSku();
            }
            Thread.currentThread().getName();
            if (fuseSkuDetails != null) {
                commerceSubscriptionsViewModel.googleBilling.launchBillingFlow(this.f41488d, fuseSkuDetails, C9161c0.m12808a(commerceSubscriptionsViewModel));
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommerceSubscriptionsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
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
                if (C1732w.m2980y(offer.getSkuId(), fuseSkuDetails.getSku(), false)) {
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
                if (C1732w.m2980y(offer.getSkuId(), fuseSkuDetails.getSku(), false)) {
                    return fuseSkuDetails.getTitle();
                }
            }
        }
        return offer.getTitle();
    }

    public final String formattedDate(long dateUTC) {
        String str = new SimpleDateFormat("MMMM dd yyyy", Locale.getDefault()).format(Long.valueOf(dateUTC));
        C19981l.m26524f(str, "format(...)");
        return str;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public C3242a getCancelSubUIDetails() {
        UserInfo userInfo;
        PartnerSubscriptionInfo partnerSubscriptionInfo;
        C3242a c3242a = new C3242a();
        CommerceOffersResponse commerceOffersResponse = this.commerceResponse;
        if (commerceOffersResponse != null && (userInfo = commerceOffersResponse.getUserInfo()) != null && (partnerSubscriptionInfo = userInfo.getPartnerSubscriptionInfo()) != null && ((partnerSubscriptionInfo.isActive() && partnerSubscriptionInfo.isAutoRenewing()) || partnerSubscriptionInfo.isOnFreeTrial())) {
            c3242a.f10817a = getApplication().getApplicationContext().getString(R.string.account_subscription_cancel_subscription);
        }
        return c3242a;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public String getChosenOfferId() {
        return null;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public C3242a getCurrentSubscriptionUIDetails() {
        UserInfo userInfo;
        PartnerSubscriptionInfo partnerSubscriptionInfo;
        List<CommerceOffer> offers;
        UserInfo userInfo2;
        PartnerSubscriptionInfo partnerSubscriptionInfo2;
        UserInfo userInfo3;
        PartnerSubscriptionInfo partnerSubscriptionInfo3;
        C3242a c3242a = new C3242a();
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
                    if (C1732w.m2980y(commerceOffer.getSkuId(), currentSkuId, false)) {
                        c3242a.f10818b = getTitleFromGoogleSku(commerceOffer);
                        Context applicationContext = getApplication().getApplicationContext();
                        if (partnerSubscriptionInfo.isAutoRenewing() && C19981l.m26521c(currentSkuId, renewingSkuId)) {
                            c3242a.f10819c = applicationContext.getString(R.string.subcription_renews, formattedDate(partnerSubscriptionInfo.getExpireDateMillis()));
                        } else {
                            c3242a.f10819c = applicationContext.getString(R.string.subcription_ends, formattedDate(partnerSubscriptionInfo.getExpireDateMillis()));
                        }
                    }
                }
            }
        }
        return c3242a;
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
    public Pair<C3242a, List<C3242a>> getOffersUIDetails() {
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
        C3242a c3242a = new C3242a();
        String strM26799k = C0767v.m1394e().m26799k();
        boolean z10 = false;
        boolean z11 = true;
        boolean z12 = C1732w.m2973E(strM26799k, AccountStoreInterface.StoreFrontID.STOREFRONTID_TURKEY.getStoreFrontId(), false) || C1732w.m2973E(strM26799k, AccountStoreInterface.StoreFrontID.STOREFRONTID_SOUTHAFRICA.getStoreFrontId(), false) || C1732w.m2973E(strM26799k, AccountStoreInterface.StoreFrontID.STOREFRONTID_ISRAEL.getStoreFrontId(), false);
        Context applicationContext = getApplication().getApplicationContext();
        String string = applicationContext.getString(z12 ? R.string.account_subscription_renewal_options_altern : R.string.account_subscription_renewal_options);
        C19981l.m26524f(string, "getString(...)");
        c3242a.f10817a = string;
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
                    C3242a c3242a2 = new C3242a();
                    c3242a2.f10824h = commerceOffer.getSkuId();
                    c3242a2.f10817a = getTitleFromGoogleSku(commerceOffer);
                    c3242a2.f10823g = z10;
                    String skuId = commerceOffer.getSkuId();
                    if (C19981l.m26521c(skuId, currentSkuId)) {
                        c3242a2.f10823g = z11;
                        CommerceOffersResponse commerceOffersResponse5 = this.commerceResponse;
                        if (!((commerceOffersResponse5 == null || (userInfo4 = commerceOffersResponse5.getUserInfo()) == null || (partnerSubscriptionInfo2 = userInfo4.getPartnerSubscriptionInfo()) == null) ? z10 : partnerSubscriptionInfo2.isAutoRenewing())) {
                            c3242a2.f10818b = applicationContext.getString(R.string.subcription_ends, formattedDate(partnerSubscriptionInfo.getExpireDateMillis()));
                        } else if (C1732w.m2980y(commerceOffer.getSkuId(), renewingSkuId, z10)) {
                            c3242a2.f10818b = applicationContext.getString(R.string.subcription_renews, formattedDate(partnerSubscriptionInfo.getExpireDateMillis()));
                        } else {
                            c3242a2.f10818b = applicationContext.getString(R.string.subcription_ends, formattedDate(partnerSubscriptionInfo.getExpireDateMillis()));
                        }
                    } else if (C19981l.m26521c(skuId, renewingSkuId)) {
                        CommerceOffersResponse commerceOffersResponse6 = this.commerceResponse;
                        if (((commerceOffersResponse6 == null || (userInfo3 = commerceOffersResponse6.getUserInfo()) == null) ? null : userInfo3.getPartnerSubscriptionInfo()) != null) {
                            CommerceOffersResponse commerceOffersResponse7 = this.commerceResponse;
                            PartnerSubscriptionInfo partnerSubscriptionInfo5 = (commerceOffersResponse7 == null || (userInfo2 = commerceOffersResponse7.getUserInfo()) == null) ? null : userInfo2.getPartnerSubscriptionInfo();
                            C19981l.m26522d(partnerSubscriptionInfo5);
                            if (partnerSubscriptionInfo5.isAutoRenewing()) {
                                c3242a2.f10818b = applicationContext.getString(R.string.subcription_renews, formattedDate(partnerSubscriptionInfo.getExpireDateMillis()));
                            }
                        }
                    } else if (commerceOffer.getIsStudent()) {
                        c3242a2.f10818b = applicationContext.getString(R.string.add_child_ask_cvv_actionbar);
                        c3242a2.f10825i = R.color.color_primary;
                    } else {
                        c3242a2.f10818b = "";
                    }
                    c3242a2.f10821e = getPriceFromGoogleSku(commerceOffer);
                    arrayList.add(c3242a2);
                    z10 = false;
                    z11 = true;
                }
            }
        }
        return new Pair<>(c3242a, arrayList);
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
    public SingleLiveEventObservable<C15504K0> getPartnerBuyParamsLiveData() {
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
        C19981l.m26525g(activity, "activity");
        C19981l.m26525g(newSku, "newSku");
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
        int i10 = C11408a.f41475a[studentVerificationStatus.ordinal()];
        if (i10 == 1 || i10 == 2) {
            this.googleBilling.launchBillingFlow(activity, newSku, C9161c0.m12808a(this));
        } else if (i10 == 3) {
            C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11409b(params, activity, newSku, null), 3);
        } else if (i10 != 4) {
            throw new C8537n();
        }
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void loadSubscriptionData() {
        if (this.googleBilling.isServiceStarted()) {
            C23408a c23408aM12808a = C9161c0.m12808a(this);
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C11410c(null), 2);
        }
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void onCancelSubClicked(Activity activity) {
        UserInfo userInfo;
        PartnerSubscriptionInfo partnerSubscriptionInfo;
        C19981l.m26525g(activity, "activity");
        this.isSubscriptionChanged = true;
        GoogleBillingUIInterface googleBillingUIInterface = this.googleBilling;
        CommerceOffersResponse commerceOffersResponse = this.commerceResponse;
        String currentSkuId = (commerceOffersResponse == null || (userInfo = commerceOffersResponse.getUserInfo()) == null || (partnerSubscriptionInfo = userInfo.getPartnerSubscriptionInfo()) == null) ? null : partnerSubscriptionInfo.getCurrentSkuId();
        C19981l.m26522d(currentSkuId);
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
        C19981l.m26525g(activity, "activity");
        C19981l.m26525g(offerId, "offerId");
        C19964F c19964f = new C19964F();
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
                if (C1732w.m2980y(r10.getSkuId(), offerId, false)) {
                    c19964f.f64587a = r10;
                }
            }
        }
        if (c19964f.f64587a != 0) {
            CommerceOffersResponse commerceOffersResponse4 = this.commerceResponse;
            if (commerceOffersResponse4 != null && (userInfo = commerceOffersResponse4.getUserInfo()) != null) {
                zIsStudent = userInfo.isStudent();
            }
            T t9 = c19964f.f64587a;
            C19981l.m26522d(t9);
            if (((CommerceOffer) t9).getIsStudent() && !zIsStudent && getStudentVerificationTokens() == null) {
                this.googleBilling.getPageAction().postValue(new Pair<>(3, null));
            } else {
                this.googleBilling.getPageAction().postValue(new Pair<>(103, null));
                C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11411d(c19964f, activity, null), 3);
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
