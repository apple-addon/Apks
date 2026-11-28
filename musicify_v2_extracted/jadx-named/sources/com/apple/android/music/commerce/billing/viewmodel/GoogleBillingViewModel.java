package com.apple.android.music.commerce.billing.viewmodel;

import ai.C8537n;
import ai.C8541r;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.commerce.billing.network.CommerceApi;
import com.apple.android.music.commerce.billing.repository.BillingDataRepository;
import com.apple.android.music.commerce.model.CommerceOffer;
import com.apple.android.music.commerce.model.CommerceOffersResponse;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse;
import com.apple.android.music.model.notifications.PUPayload;
import com.apple.android.music.model.notifications.Payload;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.pushnotifications.PendingDialog;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.utils.C15483B0;
import com.apple.android.music.viewmodel.EnumC15618e;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p195J3.C2446B;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p324P9.C4589a;
import p324P9.C4594f;
import p347Qb.C4777a;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19418a1;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007H\u0016¢\u0006\u0004\b\f\u0010\nJ#\u0010\u0010\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r0\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\nJ\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\nJ\r\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#J)\u0010(\u001a\u00020\u00162\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0016¢\u0006\u0004\b*\u0010\u0018J\r\u0010+\u001a\u00020\u0016¢\u0006\u0004\b+\u0010\u0018J\u0015\u0010-\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u001f¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0016¢\u0006\u0004\b/\u0010\u0018J\r\u00100\u001a\u00020\u0016¢\u0006\u0004\b0\u0010\u0018J\u0015\u00102\u001a\u00020\u00162\u0006\u00101\u001a\u00020&¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0016H\u0014¢\u0006\u0004\b4\u0010\u0018J\u0019\u00106\u001a\u0004\u0018\u00010!2\b\u00105\u001a\u0004\u0018\u00010&¢\u0006\u0004\b6\u00107J\u0015\u0010:\u001a\u00020\u00162\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020\u00162\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u0018\u0010@\u001a\u00020\u00162\u0006\u0010=\u001a\u00020<H\u0082@¢\u0006\u0004\b@\u0010AR\u0016\u0010B\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR$\u0010G\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u00103R\"\u0010L\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010C\u001a\u0004\bM\u0010\u001b\"\u0004\bN\u0010OR\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010PR\u0014\u0010Q\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020\b0S8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\b\t\u0010VR\u001f\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00078\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010\nR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00110\u00078\u0006¢\u0006\f\n\u0004\bZ\u0010X\u001a\u0004\b[\u0010\nR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020&0\u00078\u0006¢\u0006\f\n\u0004\b\\\u0010X\u001a\u0004\b]\u0010\nR\"\u0010^\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010C\u001a\u0004\b_\u0010\u001b\"\u0004\b`\u0010O¨\u0006a"}, m26487d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "getOffersLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "getDefaultOfferLiveData", "Lkotlin/Pair;", "", "Landroid/os/Bundle;", "getPageAction", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "getSkuDetailsLiveData", "", "getIsReadyLiveData", "getPurchaseResultLiveData", "", "restartService", "()V", "getPCResultLiveData", "isServiceStarted", "()Z", "params", "launchPCFlow", "(Landroid/os/Bundle;)V", "", "sku", "Landroid/content/Intent;", "getPlayStoreIntent", "(Ljava/lang/String;)Landroid/content/Intent;", "Landroid/app/Activity;", "activity", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "newSku", "launchBillingFlow", "(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)V", "getCommerceOffers", "getOffersToDisplay", "skuId", "getOffersToDetailsWithSkuId", "(Ljava/lang/String;)V", "refreshOffers", "closePage", "offer", "updateUserSelectedOffer", "(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)V", "onCleared", "purchasedSku", "getResultIntent", "(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Landroid/content/Intent;", "Landroidx/lifecycle/C;", "lifecycleOwner", "checkForPendingPanamaTasks", "(Landroidx/lifecycle/C;)V", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "googleBilling", "doPanamaHouseKeeping", "(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)V", "ackPendingPurchasesIfAny", "(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isFreshBuy", "Z", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "unidaysResponse", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "selectedOffer", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "getSelectedOffer", "()Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "setSelectedOffer", "purchaseSuccessful", "getPurchaseSuccessful", "setPurchaseSuccessful", "(Z)V", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "TAG", "Ljava/lang/String;", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "offersLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "defaultOffersLiveData", "Landroidx/lifecycle/MutableLiveData;", "getDefaultOffersLiveData", "googleSkuDetailsLiveData", "getGoogleSkuDetailsLiveData", "userSelectedOfferLiveData", "getUserSelectedOfferLiveData", "continuePurchaseAfterAuth", "getContinuePurchaseAfterAuth", "setContinuePurchaseAfterAuth", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GoogleBillingViewModel extends AndroidViewModel implements PartnerBillingViewModelApi {
    public static final int $stable = 8;
    private final String TAG;
    private boolean continuePurchaseAfterAuth;
    private final MutableLiveData<CommerceOffer> defaultOffersLiveData;
    private GoogleBillingUIInterface googleBilling;
    private final MutableLiveData<FuseSkuDetailsResponse> googleSkuDetailsLiveData;
    private boolean isFreshBuy;
    private final SingleLiveEventObservable<CommerceOffersResponse> offersLiveData;
    private boolean purchaseSuccessful;
    private FuseSkuDetails selectedOffer;
    private UpdateUnidaysStatusResponse unidaysResponse;
    private final MutableLiveData<FuseSkuDetails> userSelectedOfferLiveData;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel", m24904f = "GoogleBillingViewModel.kt", m24905l = {347}, m24906m = "ackPendingPurchasesIfAny")
    public static final class C112991 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C112991(Continuation<? super C112991> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleBillingViewModel.this.ackPendingPurchasesIfAny(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$2", m24904f = "GoogleBillingViewModel.kt", m24905l = {C13449BR.querySummarizationLink}, m24906m = "invokeSuspend")
    public static final class C113002 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ GoogleBillingUIInterface $googleBilling;
        final /* synthetic */ C19960B $purchasesAcked;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C113002(C19960B c19960b, GoogleBillingUIInterface googleBillingUIInterface, Continuation<? super C113002> continuation) {
            super(2, continuation);
            this.$purchasesAcked = c19960b;
            this.$googleBilling = googleBillingUIInterface;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingViewModel.this.new C113002(this.$purchasesAcked, this.$googleBilling, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C113002) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C19960B c19960b;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String unused = GoogleBillingViewModel.this.TAG;
                C19960B c19960b2 = this.$purchasesAcked;
                BillingDataRepository repository = this.$googleBilling.getRepository();
                this.L$0 = c19960b2;
                this.label = 1;
                Object objAckPurchases = repository.ackPurchases(this);
                if (objAckPurchases == enumC18475a) {
                    return enumC18475a;
                }
                obj = objAckPurchases;
                c19960b = c19960b2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c19960b = (C19960B) this.L$0;
                C8541r.m11034b(obj);
            }
            c19960b.f64583a = ((Boolean) obj).booleanValue();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$doPanamaHouseKeeping$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$doPanamaHouseKeeping$1", m24904f = "GoogleBillingViewModel.kt", m24905l = {C13449BR.nrPlayShareParticipantsText, 315, 326, C13449BR.pointerCenterX}, m24906m = "invokeSuspend")
    public static final class C113011 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ GoogleBillingUIInterface $googleBilling;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C113011(GoogleBillingUIInterface googleBillingUIInterface, Continuation<? super C113011> continuation) {
            super(2, continuation);
            this.$googleBilling = googleBillingUIInterface;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingViewModel.this.new C113011(this.$googleBilling, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C113011) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0068 A[Catch: Exception -> 0x0025, TRY_ENTER, TryCatch #0 {Exception -> 0x0025, blocks: (B:11:0x0020, B:16:0x002c, B:33:0x007a, B:35:0x007e, B:37:0x0084, B:39:0x008a, B:41:0x0090, B:43:0x0094, B:46:0x009a, B:48:0x00a0, B:50:0x00a7, B:52:0x00ad, B:53:0x00b6, B:56:0x00d3, B:30:0x0068), top: B:65:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x0078  */
        /* JADX WARN: Code duplicated, block: B:33:0x007a A[Catch: Exception -> 0x0025, PHI: r1 r8
          0x007a: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v22 java.lang.String) binds: [B:31:0x0076, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE]
          0x007a: PHI (r8v8 java.lang.Object) = (r8v7 java.lang.Object), (r8v0 java.lang.Object) binds: [B:31:0x0076, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0025, blocks: (B:11:0x0020, B:16:0x002c, B:33:0x007a, B:35:0x007e, B:37:0x0084, B:39:0x008a, B:41:0x0090, B:43:0x0094, B:46:0x009a, B:48:0x00a0, B:50:0x00a7, B:52:0x00ad, B:53:0x00b6, B:56:0x00d3, B:30:0x0068), top: B:65:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x007e A[Catch: Exception -> 0x0025, TryCatch #0 {Exception -> 0x0025, blocks: (B:11:0x0020, B:16:0x002c, B:33:0x007a, B:35:0x007e, B:37:0x0084, B:39:0x008a, B:41:0x0090, B:43:0x0094, B:46:0x009a, B:48:0x00a0, B:50:0x00a7, B:52:0x00ad, B:53:0x00b6, B:56:0x00d3, B:30:0x0068), top: B:65:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x0083  */
        /* JADX WARN: Code duplicated, block: B:39:0x008a A[Catch: Exception -> 0x0025, TryCatch #0 {Exception -> 0x0025, blocks: (B:11:0x0020, B:16:0x002c, B:33:0x007a, B:35:0x007e, B:37:0x0084, B:39:0x008a, B:41:0x0090, B:43:0x0094, B:46:0x009a, B:48:0x00a0, B:50:0x00a7, B:52:0x00ad, B:53:0x00b6, B:56:0x00d3, B:30:0x0068), top: B:65:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x008f  */
        /* JADX WARN: Code duplicated, block: B:43:0x0094 A[Catch: Exception -> 0x0025, TryCatch #0 {Exception -> 0x0025, blocks: (B:11:0x0020, B:16:0x002c, B:33:0x007a, B:35:0x007e, B:37:0x0084, B:39:0x008a, B:41:0x0090, B:43:0x0094, B:46:0x009a, B:48:0x00a0, B:50:0x00a7, B:52:0x00ad, B:53:0x00b6, B:56:0x00d3, B:30:0x0068), top: B:65:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x0097  */
        /* JADX WARN: Code duplicated, block: B:46:0x009a A[Catch: Exception -> 0x0025, TryCatch #0 {Exception -> 0x0025, blocks: (B:11:0x0020, B:16:0x002c, B:33:0x007a, B:35:0x007e, B:37:0x0084, B:39:0x008a, B:41:0x0090, B:43:0x0094, B:46:0x009a, B:48:0x00a0, B:50:0x00a7, B:52:0x00ad, B:53:0x00b6, B:56:0x00d3, B:30:0x0068), top: B:65:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x009f  */
        /* JADX WARN: Code duplicated, block: B:50:0x00a7 A[Catch: Exception -> 0x0025, TryCatch #0 {Exception -> 0x0025, blocks: (B:11:0x0020, B:16:0x002c, B:33:0x007a, B:35:0x007e, B:37:0x0084, B:39:0x008a, B:41:0x0090, B:43:0x0094, B:46:0x009a, B:48:0x00a0, B:50:0x00a7, B:52:0x00ad, B:53:0x00b6, B:56:0x00d3, B:30:0x0068), top: B:65:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x00b6 A[Catch: Exception -> 0x0025, TryCatch #0 {Exception -> 0x0025, blocks: (B:11:0x0020, B:16:0x002c, B:33:0x007a, B:35:0x007e, B:37:0x0084, B:39:0x008a, B:41:0x0090, B:43:0x0094, B:46:0x009a, B:48:0x00a0, B:50:0x00a7, B:52:0x00ad, B:53:0x00b6, B:56:0x00d3, B:30:0x0068), top: B:65:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:55:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:56:0x00d3 A[Catch: Exception -> 0x0025, TRY_LEAVE, TryCatch #0 {Exception -> 0x0025, blocks: (B:11:0x0020, B:16:0x002c, B:33:0x007a, B:35:0x007e, B:37:0x0084, B:39:0x008a, B:41:0x0090, B:43:0x0094, B:46:0x009a, B:48:0x00a0, B:50:0x00a7, B:52:0x00ad, B:53:0x00b6, B:56:0x00d3, B:30:0x0068), top: B:65:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x00e7  */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00f3, code lost:
        
            if (r8.ackPendingPurchasesIfAny(r1, r7) == r0) goto L62;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String str;
            FuseSkuDetailsResponse fuseSkuDetailsResponse;
            String currentSkuId;
            PendingDialog pendingDialogM19277h;
            Payload payload;
            PUPayload pUPayload;
            String priceChangeSkuId;
            Object objM25682g;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                try {
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        C4777a.f15977a.getClass();
                        if (C4777a.m7054h()) {
                            C19418a1 c19418a1 = C19418a1.f62237a;
                            this.label = 1;
                            c19418a1.getClass();
                            obj = C19418a1.m25769j().m25681f(C19418a1.f62249m, this);
                            if (obj != enumC18475a) {
                                str = (String) obj;
                                String unused = GoogleBillingViewModel.this.TAG;
                                if (str != null) {
                                    BillingDataRepository repository = this.$googleBilling.getRepository();
                                    this.L$0 = str;
                                    this.label = 2;
                                    obj = repository.querySkuDetails(this);
                                    if (obj == enumC18475a) {
                                        fuseSkuDetailsResponse = (FuseSkuDetailsResponse) obj;
                                        if (fuseSkuDetailsResponse != null) {
                                            currentSkuId = fuseSkuDetailsResponse.getCurrentSkuId();
                                        } else {
                                            currentSkuId = null;
                                        }
                                        pendingDialogM19277h = C15483B0.m19277h(str);
                                        if (pendingDialogM19277h != null) {
                                            payload = pendingDialogM19277h.getPayload();
                                        } else {
                                            payload = null;
                                        }
                                        if (payload instanceof PUPayload) {
                                            pUPayload = (PUPayload) payload;
                                        } else {
                                            pUPayload = null;
                                        }
                                        if (pUPayload != null) {
                                            priceChangeSkuId = pUPayload.getPriceChangeSkuId();
                                        } else {
                                            priceChangeSkuId = null;
                                        }
                                        String unused2 = GoogleBillingViewModel.this.TAG;
                                        if (priceChangeSkuId != null) {
                                            String unused3 = GoogleBillingViewModel.this.TAG;
                                            C19418a1 c19418a2 = C19418a1.f62237a;
                                            this.L$0 = null;
                                            this.label = 3;
                                            c19418a2.getClass();
                                            objM25682g = C19418a1.m25769j().m25682g(C19418a1.f62249m, null, this);
                                            if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                                                objM25682g = Unit.f64582a;
                                            }
                                            if (objM25682g != enumC18475a) {
                                                GoogleBillingViewModel googleBillingViewModel = GoogleBillingViewModel.this;
                                                GoogleBillingUIInterface googleBillingUIInterface = this.$googleBilling;
                                                this.L$0 = null;
                                                this.label = 4;
                                            }
                                        } else {
                                            String unused4 = GoogleBillingViewModel.this.TAG;
                                            C19418a1 c19418a3 = C19418a1.f62237a;
                                            this.L$0 = null;
                                            this.label = 3;
                                            c19418a3.getClass();
                                            objM25682g = C19418a1.m25769j().m25682g(C19418a1.f62249m, null, this);
                                            if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                                                objM25682g = Unit.f64582a;
                                            }
                                            if (objM25682g != enumC18475a) {
                                                GoogleBillingViewModel googleBillingViewModel2 = GoogleBillingViewModel.this;
                                                GoogleBillingUIInterface googleBillingUIInterface2 = this.$googleBilling;
                                                this.L$0 = null;
                                                this.label = 4;
                                            }
                                        }
                                    }
                                } else {
                                    GoogleBillingViewModel googleBillingViewModel3 = GoogleBillingViewModel.this;
                                    GoogleBillingUIInterface googleBillingUIInterface3 = this.$googleBilling;
                                    this.L$0 = null;
                                    this.label = 4;
                                }
                            }
                        } else {
                            GoogleBillingViewModel googleBillingViewModel4 = GoogleBillingViewModel.this;
                            GoogleBillingUIInterface googleBillingUIInterface4 = this.$googleBilling;
                            this.L$0 = null;
                            this.label = 4;
                        }
                        return enumC18475a;
                    }
                    if (i10 == 1) {
                        C8541r.m11034b(obj);
                        str = (String) obj;
                        String unused5 = GoogleBillingViewModel.this.TAG;
                        if (str != null) {
                            BillingDataRepository repository2 = this.$googleBilling.getRepository();
                            this.L$0 = str;
                            this.label = 2;
                            obj = repository2.querySkuDetails(this);
                            if (obj == enumC18475a) {
                                fuseSkuDetailsResponse = (FuseSkuDetailsResponse) obj;
                                if (fuseSkuDetailsResponse != null) {
                                    currentSkuId = fuseSkuDetailsResponse.getCurrentSkuId();
                                } else {
                                    currentSkuId = null;
                                }
                                pendingDialogM19277h = C15483B0.m19277h(str);
                                if (pendingDialogM19277h != null) {
                                    payload = pendingDialogM19277h.getPayload();
                                } else {
                                    payload = null;
                                }
                                if (payload instanceof PUPayload) {
                                    pUPayload = (PUPayload) payload;
                                } else {
                                    pUPayload = null;
                                }
                                if (pUPayload != null) {
                                    priceChangeSkuId = pUPayload.getPriceChangeSkuId();
                                } else {
                                    priceChangeSkuId = null;
                                }
                                String unused6 = GoogleBillingViewModel.this.TAG;
                                if (priceChangeSkuId != null) {
                                    String unused7 = GoogleBillingViewModel.this.TAG;
                                    C19418a1 c19418a4 = C19418a1.f62237a;
                                    this.L$0 = null;
                                    this.label = 3;
                                    c19418a4.getClass();
                                    objM25682g = C19418a1.m25769j().m25682g(C19418a1.f62249m, null, this);
                                    if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM25682g = Unit.f64582a;
                                    }
                                    if (objM25682g != enumC18475a) {
                                        GoogleBillingViewModel googleBillingViewModel5 = GoogleBillingViewModel.this;
                                        GoogleBillingUIInterface googleBillingUIInterface5 = this.$googleBilling;
                                        this.L$0 = null;
                                        this.label = 4;
                                    }
                                } else {
                                    String unused8 = GoogleBillingViewModel.this.TAG;
                                    C19418a1 c19418a5 = C19418a1.f62237a;
                                    this.L$0 = null;
                                    this.label = 3;
                                    c19418a5.getClass();
                                    objM25682g = C19418a1.m25769j().m25682g(C19418a1.f62249m, null, this);
                                    if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM25682g = Unit.f64582a;
                                    }
                                    if (objM25682g != enumC18475a) {
                                        GoogleBillingViewModel googleBillingViewModel6 = GoogleBillingViewModel.this;
                                        GoogleBillingUIInterface googleBillingUIInterface6 = this.$googleBilling;
                                        this.L$0 = null;
                                        this.label = 4;
                                    }
                                }
                            }
                        } else {
                            GoogleBillingViewModel googleBillingViewModel7 = GoogleBillingViewModel.this;
                            GoogleBillingUIInterface googleBillingUIInterface7 = this.$googleBilling;
                            this.L$0 = null;
                            this.label = 4;
                        }
                        return enumC18475a;
                    }
                    if (i10 == 2) {
                        str = (String) this.L$0;
                        C8541r.m11034b(obj);
                        fuseSkuDetailsResponse = (FuseSkuDetailsResponse) obj;
                        if (fuseSkuDetailsResponse != null) {
                            currentSkuId = fuseSkuDetailsResponse.getCurrentSkuId();
                        } else {
                            currentSkuId = null;
                        }
                        pendingDialogM19277h = C15483B0.m19277h(str);
                        if (pendingDialogM19277h != null) {
                            payload = pendingDialogM19277h.getPayload();
                        } else {
                            payload = null;
                        }
                        if (payload instanceof PUPayload) {
                            pUPayload = (PUPayload) payload;
                        } else {
                            pUPayload = null;
                        }
                        if (pUPayload != null) {
                            priceChangeSkuId = pUPayload.getPriceChangeSkuId();
                        } else {
                            priceChangeSkuId = null;
                        }
                        String unused9 = GoogleBillingViewModel.this.TAG;
                        if (priceChangeSkuId != null || !priceChangeSkuId.equals(currentSkuId)) {
                            String unused10 = GoogleBillingViewModel.this.TAG;
                            C19418a1 c19418a6 = C19418a1.f62237a;
                            this.L$0 = null;
                            this.label = 3;
                            c19418a6.getClass();
                            objM25682g = C19418a1.m25769j().m25682g(C19418a1.f62249m, null, this);
                            if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM25682g = Unit.f64582a;
                            }
                            if (objM25682g != enumC18475a) {
                            }
                            return enumC18475a;
                        }
                        String unused11 = GoogleBillingViewModel.this.TAG;
                        PushNotificationsHandler.showPendingPriceChangeDialog();
                        GoogleBillingViewModel googleBillingViewModel8 = GoogleBillingViewModel.this;
                        GoogleBillingUIInterface googleBillingUIInterface8 = this.$googleBilling;
                        this.L$0 = null;
                        this.label = 4;
                    } else if (i10 == 3) {
                        C8541r.m11034b(obj);
                        GoogleBillingViewModel googleBillingViewModel9 = GoogleBillingViewModel.this;
                        GoogleBillingUIInterface googleBillingUIInterface9 = this.$googleBilling;
                        this.L$0 = null;
                        this.label = 4;
                    } else {
                        if (i10 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    return Unit.f64582a;
                } catch (Exception e10) {
                    C4060K.m6151c(Log.e(GoogleBillingViewModel.this.TAG, "doPanamaHouseKeeping: exception trying to calculate sku for priceChange: ", e10));
                }
            } catch (IOException unused12) {
                String unused13 = GoogleBillingViewModel.this.TAG;
                str = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getCommerceOffers$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getCommerceOffers$1", m24904f = "GoogleBillingViewModel.kt", m24905l = {C13449BR.invitee_first_name}, m24906m = "invokeSuspend")
    public static final class C113021 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C113021(Continuation<? super C113021> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C113021 c113021 = GoogleBillingViewModel.this.new C113021(continuation);
            c113021.L$0 = obj;
            return c113021;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C113021) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.L$0;
                    CommerceApi commerceApi = GoogleBillingViewModel.this.googleBilling.getCommerceApi();
                    this.L$0 = interfaceC4052G2;
                    this.label = 1;
                    Object offers = commerceApi.getOffers(this);
                    if (offers == enumC18475a) {
                        return enumC18475a;
                    }
                    interfaceC4052G = interfaceC4052G2;
                    obj = offers;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC4052G = (InterfaceC4052G) this.L$0;
                    C8541r.m11034b(obj);
                }
                CommerceOffersResponse commerceOffersResponse = (CommerceOffersResponse) obj;
                String unused = GoogleBillingViewModel.this.TAG;
                Objects.toString(interfaceC4052G);
                Objects.toString(commerceOffersResponse);
                GoogleBillingViewModel.this.getOffersLiveData().postValue(commerceOffersResponse);
            } catch (IOException unused2) {
                String unused3 = GoogleBillingViewModel.this.TAG;
                GoogleBillingViewModel.this.getOffersLiveData().postValue(null);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDetailsWithSkuId$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDetailsWithSkuId$1", m24904f = "GoogleBillingViewModel.kt", m24905l = {C13449BR.isGroup}, m24906m = "invokeSuspend")
    public static final class C113031 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $skuId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C113031(String str, Continuation<? super C113031> continuation) {
            super(2, continuation);
            this.$skuId = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingViewModel.this.new C113031(this.$skuId, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C113031) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    BillingDataRepository repository = GoogleBillingViewModel.this.googleBilling.getRepository();
                    String str = this.$skuId;
                    this.label = 1;
                    obj = repository.querySkuDetails(str, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                FuseSkuDetailsResponse fuseSkuDetailsResponse = (FuseSkuDetailsResponse) obj;
                String unused = GoogleBillingViewModel.this.TAG;
                Objects.toString(fuseSkuDetailsResponse);
                if (fuseSkuDetailsResponse != null) {
                    GoogleBillingViewModel.this.getGoogleSkuDetailsLiveData().postValue(fuseSkuDetailsResponse);
                }
            } catch (IOException unused2) {
                String unused3 = GoogleBillingViewModel.this.TAG;
                GoogleBillingViewModel.this.getGoogleSkuDetailsLiveData().postValue(new FuseSkuDetailsResponse());
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDisplay$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDisplay$1", m24904f = "GoogleBillingViewModel.kt", m24905l = {C13449BR.isDarkBackground}, m24906m = "invokeSuspend")
    public static final class C113041 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        int label;

        public C113041(Continuation<? super C113041> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingViewModel.this.new C113041(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C113041) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    BillingDataRepository repository = GoogleBillingViewModel.this.googleBilling.getRepository();
                    this.label = 1;
                    obj = repository.querySkuDetails(this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                FuseSkuDetailsResponse fuseSkuDetailsResponse = (FuseSkuDetailsResponse) obj;
                String unused = GoogleBillingViewModel.this.TAG;
                Objects.toString(fuseSkuDetailsResponse);
                if (fuseSkuDetailsResponse != null) {
                    GoogleBillingViewModel.this.getGoogleSkuDetailsLiveData().postValue(fuseSkuDetailsResponse);
                }
            } catch (IOException unused2) {
                String unused3 = GoogleBillingViewModel.this.TAG;
                GoogleBillingViewModel.this.getGoogleSkuDetailsLiveData().postValue(new FuseSkuDetailsResponse());
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1", m24904f = "GoogleBillingViewModel.kt", m24905l = {172, C13449BR.hideSeparatorItemAtPosition}, m24906m = "invokeSuspend")
    public static final class C113051 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ FuseSkuDetails $newSku;
        final /* synthetic */ Bundle $params;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
        @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1$1", m24904f = "GoogleBillingViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ FuseSkuDetails $newSku;
            int label;
            final /* synthetic */ GoogleBillingViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(GoogleBillingViewModel googleBillingViewModel, Activity activity, FuseSkuDetails fuseSkuDetails, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = googleBillingViewModel;
                this.$activity = activity;
                this.$newSku = fuseSkuDetails;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$activity, this.$newSku, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                String unused = this.this$0.TAG;
                Thread.currentThread().getName();
                GoogleBillingViewModel googleBillingViewModel = this.this$0;
                C4777a.f15977a.getClass();
                googleBillingViewModel.isFreshBuy = !C4777a.m7054h();
                this.this$0.googleBilling.launchBillingFlow(this.$activity, this.$newSku, C9161c0.m12808a(this.this$0));
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C113051(Bundle bundle, Activity activity, FuseSkuDetails fuseSkuDetails, Continuation<? super C113051> continuation) {
            super(2, continuation);
            this.$params = bundle;
            this.$activity = activity;
            this.$newSku = fuseSkuDetails;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingViewModel.this.new C113051(this.$params, this.$activity, this.$newSku, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C113051) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a9, code lost:
        
            if (p292Nj.C4101g.m6224f(r8, r1, r7) == r0) goto L33;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            GoogleBillingViewModel googleBillingViewModel;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    googleBillingViewModel = (GoogleBillingViewModel) this.L$0;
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
            String unused = GoogleBillingViewModel.this.TAG;
            Bundle bundle = this.$params;
            Serializable serializable = bundle != null ? bundle.getSerializable("pageParams") : null;
            HashMap<String, String> map = serializable instanceof HashMap ? (HashMap) serializable : null;
            if (map != null) {
                map.put("type", "0");
            }
            HashMap<String, String> mapM3848b = C2446B.m3848b("x-android-apple-music-source", "GooglePlay");
            GoogleBillingViewModel googleBillingViewModel2 = GoogleBillingViewModel.this;
            this.L$0 = googleBillingViewModel2;
            this.label = 1;
            obj = googleBillingViewModel2.updateUnidaysStatus(mapM3848b, map, this);
            if (obj != enumC18475a) {
                googleBillingViewModel = googleBillingViewModel2;
            }
            return enumC18475a;
            googleBillingViewModel.unidaysResponse = (UpdateUnidaysStatusResponse) obj;
            String unused2 = GoogleBillingViewModel.this.TAG;
            UpdateUnidaysStatusResponse updateUnidaysStatusResponse = GoogleBillingViewModel.this.unidaysResponse;
            UpdateUnidaysStatusResponse updateUnidaysStatusResponse2 = GoogleBillingViewModel.this.unidaysResponse;
            if (updateUnidaysStatusResponse2 != null) {
                new Integer(updateUnidaysStatusResponse2.getStatus());
            }
            Objects.toString(updateUnidaysStatusResponse);
            UpdateUnidaysStatusResponse updateUnidaysStatusResponse3 = GoogleBillingViewModel.this.unidaysResponse;
            if (updateUnidaysStatusResponse3 == null || updateUnidaysStatusResponse3.getStatus() != 0) {
                MutableLiveData<Pair<Integer, Bundle>> pageAction = GoogleBillingViewModel.this.getPageAction();
                Integer num = new Integer(105);
                Bundle errorAsBundle = GoogleBillingViewModel.this.googleBilling.getErrorAsBundle(GoogleBillingViewModel.this.unidaysResponse);
                if (errorAsBundle == null) {
                    errorAsBundle = new Bundle();
                }
                pageAction.postValue(new Pair<>(num, errorAsBundle));
            } else {
                C7858c c7858c = C4087Y.f13770a;
                AbstractC4538e abstractC4538e = C6890q.f23247a;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(GoogleBillingViewModel.this, this.$activity, this.$newSku, null);
                this.L$0 = null;
                this.label = 2;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchPCFlow$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchPCFlow$1", m24904f = "GoogleBillingViewModel.kt", m24905l = {108, 124}, m24906m = "invokeSuspend")
    public static final class C113061 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bundle $params;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C113061(Bundle bundle, Continuation<? super C113061> continuation) {
            super(2, continuation);
            this.$params = bundle;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingViewModel.this.new C113061(this.$params, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C113061) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:57:0x010d A[Catch: IOException -> 0x013f, TryCatch #0 {IOException -> 0x013f, blocks: (B:7:0x0012, B:55:0x00f7, B:57:0x010d, B:60:0x0115, B:61:0x0119, B:11:0x001f, B:17:0x003a, B:19:0x0043, B:21:0x0049, B:22:0x004f, B:24:0x0055, B:26:0x0069, B:27:0x006c, B:29:0x0077, B:30:0x007a, B:33:0x0080, B:34:0x0083, B:36:0x0087, B:38:0x008f, B:40:0x0093, B:42:0x0099, B:44:0x009f, B:46:0x00aa, B:47:0x00ad, B:48:0x00d9, B:51:0x00f1, B:14:0x0026), top: B:66:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x0112  */
        /* JADX WARN: Code duplicated, block: B:60:0x0115 A[Catch: IOException -> 0x013f, TryCatch #0 {IOException -> 0x013f, blocks: (B:7:0x0012, B:55:0x00f7, B:57:0x010d, B:60:0x0115, B:61:0x0119, B:11:0x001f, B:17:0x003a, B:19:0x0043, B:21:0x0049, B:22:0x004f, B:24:0x0055, B:26:0x0069, B:27:0x006c, B:29:0x0077, B:30:0x007a, B:33:0x0080, B:34:0x0083, B:36:0x0087, B:38:0x008f, B:40:0x0093, B:42:0x0099, B:44:0x009f, B:46:0x00aa, B:47:0x00ad, B:48:0x00d9, B:51:0x00f1, B:14:0x0026), top: B:66:0x0008 }] */
        /* JADX WARN: Type inference failed for: r7v6, types: [T, com.apple.android.music.commerce.model.FuseSkuDetails] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            FuseSkuDetailsResponse fuseSkuDetailsResponse;
            String sku;
            List<FuseSkuDetails> skuList;
            List<FuseSkuDetails> skuList2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    BillingDataRepository repository = GoogleBillingViewModel.this.googleBilling.getRepository();
                    this.label = 1;
                    obj = repository.querySkuDetails(this);
                    if (obj == enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fuseSkuDetailsResponse = (FuseSkuDetailsResponse) this.L$0;
                    C8541r.m11034b(obj);
                }
                GoogleBillingViewModel.this.getPCResultLiveData().postValue(new Integer(5));
                String str = GoogleBillingViewModel.this.TAG;
                if (fuseSkuDetailsResponse != null) {
                    skuList2 = fuseSkuDetailsResponse.getSkuList();
                } else {
                    skuList2 = null;
                }
                C4060K.m6151c(Log.e(str, "launchPriceChangeFlow: error! null currentSku " + skuList2 + ": " + (fuseSkuDetailsResponse != null ? fuseSkuDetailsResponse.getCurrentSkuId() : null) + ". Posting DEVELOPER_ERROR"));
                return Unit.f64582a;
                FuseSkuDetailsResponse fuseSkuDetailsResponse2 = (FuseSkuDetailsResponse) obj;
                C19964F c19964f = new C19964F();
                if (fuseSkuDetailsResponse2 != null && (skuList = fuseSkuDetailsResponse2.getSkuList()) != null) {
                    Iterator<T> it = skuList.iterator();
                    while (it.hasNext()) {
                        ?? r10 = (FuseSkuDetails) it.next();
                        if (C19981l.m26521c(fuseSkuDetailsResponse2.getCurrentSkuId(), r10.getSku())) {
                            c19964f.f64587a = r10;
                        }
                    }
                }
                String unused = GoogleBillingViewModel.this.TAG;
                FuseSkuDetails fuseSkuDetails = (FuseSkuDetails) c19964f.f64587a;
                if (fuseSkuDetails != null) {
                    fuseSkuDetails.getSku();
                }
                Bundle bundle = this.$params;
                if (bundle != null) {
                    bundle.getString("sku_id");
                }
                T t9 = c19964f.f64587a;
                if (t9 != 0 && (sku = ((FuseSkuDetails) t9).getSku()) != null) {
                    Bundle bundle2 = this.$params;
                    if (sku.equals(bundle2 != null ? bundle2.getString("sku_id") : null)) {
                        String unused2 = GoogleBillingViewModel.this.TAG;
                        FuseSkuDetails fuseSkuDetails2 = (FuseSkuDetails) c19964f.f64587a;
                        if (fuseSkuDetails2 != null) {
                            fuseSkuDetails2.getSku();
                        }
                        Bundle bundle3 = new Bundle();
                        T t10 = c19964f.f64587a;
                        C19981l.m26522d(t10);
                        bundle3.putString("price_change_sku", ((FuseSkuDetails) t10).getSku());
                        GoogleBillingViewModel.this.getPageAction().postValue(new Pair<>(new Integer(105), bundle3));
                    }
                    return Unit.f64582a;
                }
                C19418a1 c19418a1 = C19418a1.f62237a;
                this.L$0 = fuseSkuDetailsResponse2;
                this.label = 2;
                c19418a1.getClass();
                Object objM25682g = C19418a1.m25769j().m25682g(C19418a1.f62249m, null, this);
                if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                    objM25682g = Unit.f64582a;
                }
                if (objM25682g != enumC18475a) {
                    fuseSkuDetailsResponse = fuseSkuDetailsResponse2;
                    GoogleBillingViewModel.this.getPCResultLiveData().postValue(new Integer(5));
                    String str2 = GoogleBillingViewModel.this.TAG;
                    if (fuseSkuDetailsResponse != null) {
                        skuList2 = fuseSkuDetailsResponse.getSkuList();
                    } else {
                        skuList2 = null;
                    }
                    if (fuseSkuDetailsResponse != null) {
                    }
                    C4060K.m6151c(Log.e(str2, "launchPriceChangeFlow: error! null currentSku " + skuList2 + ": " + (fuseSkuDetailsResponse != null ? fuseSkuDetailsResponse.getCurrentSkuId() : null) + ". Posting DEVELOPER_ERROR"));
                    return Unit.f64582a;
                }
                return enumC18475a;
            } catch (IOException unused3) {
                String unused4 = GoogleBillingViewModel.this.TAG;
                GoogleBillingViewModel.this.getPCResultLiveData().postValue(new Integer(5));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleBillingViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.googleBilling = GoogleBillingUIInterface.INSTANCE.getInstance();
        this.TAG = GoogleBillingViewModel.class.getName();
        this.offersLiveData = new SingleLiveEventObservable<>();
        this.defaultOffersLiveData = new MutableLiveData<>();
        this.googleSkuDetailsLiveData = new MutableLiveData<>();
        this.userSelectedOfferLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ackPendingPurchasesIfAny(GoogleBillingUIInterface googleBillingUIInterface, Continuation<? super Unit> continuation) {
        C112991 c112991;
        C19960B c19960b;
        if (continuation instanceof C112991) {
            c112991 = (C112991) continuation;
            int i10 = c112991.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c112991.label = i10 - Integer.MIN_VALUE;
            } else {
                c112991 = new C112991(continuation);
            }
        } else {
            c112991 = new C112991(continuation);
        }
        Object obj = c112991.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c112991.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c19960b = new C19960B();
            if (!C0001b.m7g()) {
                return Unit.f64582a;
            }
            Thread.currentThread().getName();
            C7858c c7858c = C4087Y.f13770a;
            C4059J0 c4059j0M6221c = C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C113002(c19960b, googleBillingUIInterface, null), 3);
            c112991.L$0 = this;
            c112991.L$1 = c19960b;
            c112991.label = 1;
            if (c4059j0M6221c.mo6130L(c112991) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C19960B c19960b2 = (C19960B) c112991.L$1;
            GoogleBillingViewModel googleBillingViewModel = (GoogleBillingViewModel) c112991.L$0;
            C8541r.m11034b(obj);
            c19960b = c19960b2;
            this = googleBillingViewModel;
        }
        String str = this.TAG;
        if (c19960b.f64583a) {
            C4594f.m6896a(new C4589a(EnumC15618e.COMMERCE_ACTION_ENDED, null));
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkForPendingPanamaTasks$lambda$0(GoogleBillingViewModel googleBillingViewModel, GoogleBillingUIInterface googleBillingUIInterface, Boolean bool) {
        String str = googleBillingViewModel.TAG;
        Thread.currentThread().getName();
        googleBillingViewModel.doPanamaHouseKeeping(googleBillingUIInterface);
    }

    private final void doPanamaHouseKeeping(GoogleBillingUIInterface googleBilling) {
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C113011(googleBilling, null), 2);
    }

    public final void checkForPendingPanamaTasks(InterfaceC9131C lifecycleOwner) {
        C19981l.m26525g(lifecycleOwner, "lifecycleOwner");
        final GoogleBillingUIInterface companion = GoogleBillingUIInterface.INSTANCE.getInstance();
        companion.isServiceStarted();
        lifecycleOwner.toString();
        if (companion.isServiceStarted()) {
            doPanamaHouseKeeping(companion);
        } else {
            companion.isReadyLiveData().observe(lifecycleOwner, new InterfaceC9141K() { // from class: com.apple.android.music.commerce.billing.viewmodel.a
                @Override // androidx.lifecycle.InterfaceC9141K
                public final void onChanged(Object obj) {
                    GoogleBillingViewModel.checkForPendingPanamaTasks$lambda$0(this.f41215a, companion, (Boolean) obj);
                }
            });
        }
    }

    public final void closePage() {
        this.googleBilling.getPageAction().postValue(new Pair<>(1, null));
    }

    public final void getCommerceOffers() {
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C113021(null), 2);
    }

    public final boolean getContinuePurchaseAfterAuth() {
        return this.continuePurchaseAfterAuth;
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public MutableLiveData<CommerceOffer> getDefaultOfferLiveData() {
        return this.defaultOffersLiveData;
    }

    public final MutableLiveData<CommerceOffer> getDefaultOffersLiveData() {
        return this.defaultOffersLiveData;
    }

    public final MutableLiveData<FuseSkuDetailsResponse> getGoogleSkuDetailsLiveData() {
        return this.googleSkuDetailsLiveData;
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public MutableLiveData<Boolean> getIsReadyLiveData() {
        return this.googleBilling.isReadyLiveData();
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public final SingleLiveEventObservable<CommerceOffersResponse> getOffersLiveData() {
        return this.offersLiveData;
    }

    public final void getOffersToDetailsWithSkuId(String skuId) {
        C19981l.m26525g(skuId, "skuId");
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C113031(skuId, null), 2);
    }

    public final void getOffersToDisplay() {
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C113041(null), 2);
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public MutableLiveData<Integer> getPCResultLiveData() {
        return this.googleBilling.getPriceChangeResultLiveData();
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public MutableLiveData<Pair<Integer, Bundle>> getPageAction() {
        return this.googleBilling.getPageAction();
    }

    public final Intent getPlayStoreIntent(String sku) {
        C19981l.m26525g(sku, "sku");
        return this.googleBilling.getPlayStoreDeeplinkIntent(sku);
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public MutableLiveData<Integer> getPurchaseResultLiveData() {
        return this.googleBilling.getPurchaseResultLiveData();
    }

    public final boolean getPurchaseSuccessful() {
        return this.purchaseSuccessful;
    }

    public final Intent getResultIntent(FuseSkuDetails purchasedSku) {
        if (purchasedSku != null) {
            purchasedSku.getSku();
        }
        if (purchasedSku != null) {
            purchasedSku.isFamily();
        }
        C4777a.f15977a.getClass();
        C4777a.m7054h();
        if (!this.purchaseSuccessful || purchasedSku == null || !C4777a.m7054h()) {
            return null;
        }
        Intent intent = new Intent();
        if (!this.isFreshBuy) {
            intent.putExtra("intent_key_is_sub_update", true);
        }
        if (purchasedSku.isFamily()) {
            intent.putExtra("key_needs_family_setup", true);
        }
        this.purchaseSuccessful = false;
        this.isFreshBuy = false;
        return intent;
    }

    public final FuseSkuDetails getSelectedOffer() {
        return this.selectedOffer;
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public MutableLiveData<FuseSkuDetailsResponse> getSkuDetailsLiveData() {
        return this.googleSkuDetailsLiveData;
    }

    public final MutableLiveData<FuseSkuDetails> getUserSelectedOfferLiveData() {
        return this.userSelectedOfferLiveData;
    }

    public final boolean isServiceStarted() {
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
        int i10 = WhenMappings.$EnumSwitchMapping$0[studentVerificationStatus.ordinal()];
        if (i10 == 1 || i10 == 2) {
            C4777a.f15977a.getClass();
            this.isFreshBuy = !C4777a.m7054h();
            this.googleBilling.launchBillingFlow(activity, newSku, C9161c0.m12808a(this));
        } else if (i10 != 3) {
            if (i10 != 4) {
                throw new C8537n();
            }
        } else {
            C23408a c23408aM12808a = C9161c0.m12808a(this);
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C113051(params, activity, newSku, null), 2);
        }
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public void launchPCFlow(Bundle params) {
        isServiceStarted();
        if (isServiceStarted()) {
            C23408a c23408aM12808a = C9161c0.m12808a(this);
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C113061(params, null), 2);
        }
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
    }

    public final void refreshOffers() {
        getCommerceOffers();
    }

    public final void restartService() {
        if (this.googleBilling.isServiceStarted()) {
            return;
        }
        this.googleBilling.startConnection();
    }

    public final void setContinuePurchaseAfterAuth(boolean z10) {
        this.continuePurchaseAfterAuth = z10;
    }

    public final void setPurchaseSuccessful(boolean z10) {
        this.purchaseSuccessful = z10;
    }

    public final void setSelectedOffer(FuseSkuDetails fuseSkuDetails) {
        this.selectedOffer = fuseSkuDetails;
    }

    public final void updateUserSelectedOffer(FuseSkuDetails offer) {
        C19981l.m26525g(offer, "offer");
        this.selectedOffer = offer;
        this.userSelectedOfferLiveData.postValue(offer);
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public MutableLiveData<CommerceOffersResponse> getOffersLiveData() {
        return this.offersLiveData;
    }
}
