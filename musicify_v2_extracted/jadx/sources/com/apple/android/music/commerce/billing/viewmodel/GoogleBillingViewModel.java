package com.apple.android.music.commerce.billing.viewmodel;

import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.J0;
import Nj.K;
import Nj.Y;
import P9.f;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.commerce.billing.network.CommerceApi;
import com.apple.android.music.commerce.billing.repository.BillingDataRepository;
import com.apple.android.music.commerce.model.CommerceOffer;
import com.apple.android.music.commerce.model.CommerceOffersResponse;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse;
import com.apple.android.music.playback.BR;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p202ja.a1;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007H\u0016¢\u0006\u0004\b\f\u0010\nJ#\u0010\u0010\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r0\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\nJ\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\nJ\r\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#J)\u0010(\u001a\u00020\u00162\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0016¢\u0006\u0004\b*\u0010\u0018J\r\u0010+\u001a\u00020\u0016¢\u0006\u0004\b+\u0010\u0018J\u0015\u0010-\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u001f¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0016¢\u0006\u0004\b/\u0010\u0018J\r\u00100\u001a\u00020\u0016¢\u0006\u0004\b0\u0010\u0018J\u0015\u00102\u001a\u00020\u00162\u0006\u00101\u001a\u00020&¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0016H\u0014¢\u0006\u0004\b4\u0010\u0018J\u0019\u00106\u001a\u0004\u0018\u00010!2\b\u00105\u001a\u0004\u0018\u00010&¢\u0006\u0004\b6\u00107J\u0015\u0010:\u001a\u00020\u00162\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020\u00162\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u0018\u0010@\u001a\u00020\u00162\u0006\u0010=\u001a\u00020<H\u0082@¢\u0006\u0004\b@\u0010AR\u0016\u0010B\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR$\u0010G\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u00103R\"\u0010L\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010C\u001a\u0004\bM\u0010\u001b\"\u0004\bN\u0010OR\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010PR\u0014\u0010Q\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020\b0S8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\b\t\u0010VR\u001f\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00078\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010\nR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00110\u00078\u0006¢\u0006\f\n\u0004\bZ\u0010X\u001a\u0004\b[\u0010\nR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020&0\u00078\u0006¢\u0006\f\n\u0004\b\\\u0010X\u001a\u0004\b]\u0010\nR\"\u0010^\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010C\u001a\u0004\b_\u0010\u001b\"\u0004\b`\u0010O¨\u0006a"}, d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "getOffersLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "getDefaultOfferLiveData", "Lkotlin/Pair;", "", "Landroid/os/Bundle;", "getPageAction", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "getSkuDetailsLiveData", "", "getIsReadyLiveData", "getPurchaseResultLiveData", "", "restartService", "()V", "getPCResultLiveData", "isServiceStarted", "()Z", "params", "launchPCFlow", "(Landroid/os/Bundle;)V", "", "sku", "Landroid/content/Intent;", "getPlayStoreIntent", "(Ljava/lang/String;)Landroid/content/Intent;", "Landroid/app/Activity;", "activity", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "newSku", "launchBillingFlow", "(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)V", "getCommerceOffers", "getOffersToDisplay", "skuId", "getOffersToDetailsWithSkuId", "(Ljava/lang/String;)V", "refreshOffers", "closePage", "offer", "updateUserSelectedOffer", "(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)V", "onCleared", "purchasedSku", "getResultIntent", "(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Landroid/content/Intent;", "Landroidx/lifecycle/C;", "lifecycleOwner", "checkForPendingPanamaTasks", "(Landroidx/lifecycle/C;)V", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "googleBilling", "doPanamaHouseKeeping", "(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)V", "ackPendingPurchasesIfAny", "(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isFreshBuy", "Z", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "unidaysResponse", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "selectedOffer", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "getSelectedOffer", "()Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "setSelectedOffer", "purchaseSuccessful", "getPurchaseSuccessful", "setPurchaseSuccessful", "(Z)V", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "TAG", "Ljava/lang/String;", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "offersLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "defaultOffersLiveData", "Landroidx/lifecycle/MutableLiveData;", "getDefaultOffersLiveData", "googleSkuDetailsLiveData", "getGoogleSkuDetailsLiveData", "userSelectedOfferLiveData", "getUserSelectedOfferLiveData", "continuePurchaseAfterAuth", "getContinuePurchaseAfterAuth", "setContinuePurchaseAfterAuth", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel", f = "GoogleBillingViewModel.kt", l = {347}, m = "ackPendingPurchasesIfAny")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleBillingViewModel.this.ackPendingPurchasesIfAny(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$ackPendingPurchasesIfAny$2", f = "GoogleBillingViewModel.kt", l = {BR.querySummarizationLink}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ GoogleBillingUIInterface $googleBilling;
        final /* synthetic */ B $purchasesAcked;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(B b10, GoogleBillingUIInterface googleBillingUIInterface, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$purchasesAcked = b10;
            this.$googleBilling = googleBillingUIInterface;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingViewModel.this.new AnonymousClass2(this.$purchasesAcked, this.$googleBilling, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            B b10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                String unused = GoogleBillingViewModel.this.TAG;
                B b11 = this.$purchasesAcked;
                BillingDataRepository repository = this.$googleBilling.getRepository();
                this.L$0 = b11;
                this.label = 1;
                Object objAckPurchases = repository.ackPurchases(this);
                if (objAckPurchases == aVar) {
                    return aVar;
                }
                obj = objAckPurchases;
                b10 = b11;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b10 = (B) this.L$0;
                r.b(obj);
            }
            b10.f62965a = ((Boolean) obj).booleanValue();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$doPanamaHouseKeeping$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$doPanamaHouseKeeping$1", f = "GoogleBillingViewModel.kt", l = {BR.nrPlayShareParticipantsText, 315, 326, BR.pointerCenterX}, m = "invokeSuspend")
    public static final class C33611 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ GoogleBillingUIInterface $googleBilling;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C33611(GoogleBillingUIInterface googleBillingUIInterface, Continuation<? super C33611> continuation) {
            super(2, continuation);
            this.$googleBilling = googleBillingUIInterface;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingViewModel.this.new C33611(this.$googleBilling, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C33611) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 249
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.C33611.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getCommerceOffers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getCommerceOffers$1", f = "GoogleBillingViewModel.kt", l = {BR.invitee_first_name}, m = "invokeSuspend")
    public static final class C33621 extends i implements p<G, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C33621(Continuation<? super C33621> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C33621 c33621 = GoogleBillingViewModel.this.new C33621(continuation);
            c33621.L$0 = obj;
            return c33621;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C33621) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    G g11 = (G) this.L$0;
                    CommerceApi commerceApi = GoogleBillingViewModel.this.googleBilling.getCommerceApi();
                    this.L$0 = g11;
                    this.label = 1;
                    Object offers = commerceApi.getOffers(this);
                    if (offers == aVar) {
                        return aVar;
                    }
                    g10 = g11;
                    obj = offers;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g10 = (G) this.L$0;
                    r.b(obj);
                }
                CommerceOffersResponse commerceOffersResponse = (CommerceOffersResponse) obj;
                String unused = GoogleBillingViewModel.this.TAG;
                Objects.toString(g10);
                Objects.toString(commerceOffersResponse);
                GoogleBillingViewModel.this.getOffersLiveData().postValue(commerceOffersResponse);
            } catch (IOException unused2) {
                String unused3 = GoogleBillingViewModel.this.TAG;
                GoogleBillingViewModel.this.getOffersLiveData().postValue(null);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDetailsWithSkuId$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDetailsWithSkuId$1", f = "GoogleBillingViewModel.kt", l = {BR.isGroup}, m = "invokeSuspend")
    public static final class C33631 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $skuId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C33631(String str, Continuation<? super C33631> continuation) {
            super(2, continuation);
            this.$skuId = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingViewModel.this.new C33631(this.$skuId, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C33631) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    BillingDataRepository repository = GoogleBillingViewModel.this.googleBilling.getRepository();
                    String str = this.$skuId;
                    this.label = 1;
                    obj = repository.querySkuDetails(str, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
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
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDisplay$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDisplay$1", f = "GoogleBillingViewModel.kt", l = {BR.isDarkBackground}, m = "invokeSuspend")
    public static final class C33641 extends i implements p<G, Continuation<? super Unit>, Object> {
        int label;

        public C33641(Continuation<? super C33641> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingViewModel.this.new C33641(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C33641) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    BillingDataRepository repository = GoogleBillingViewModel.this.googleBilling.getRepository();
                    this.label = 1;
                    obj = repository.querySkuDetails(this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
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
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1", f = "GoogleBillingViewModel.kt", l = {172, BR.hideSeparatorItemAtPosition}, m = "invokeSuspend")
    public static final class C33651 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ FuseSkuDetails $newSku;
        final /* synthetic */ Bundle $params;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
        @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1$1", f = "GoogleBillingViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class C04821 extends i implements p<G, Continuation<? super Unit>, Object> {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ FuseSkuDetails $newSku;
            int label;
            final /* synthetic */ GoogleBillingViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04821(GoogleBillingViewModel googleBillingViewModel, Activity activity, FuseSkuDetails fuseSkuDetails, Continuation<? super C04821> continuation) {
                super(2, continuation);
                this.this$0 = googleBillingViewModel;
                this.$activity = activity;
                this.$newSku = fuseSkuDetails;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C04821(this.this$0, this.$activity, this.$newSku, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C04821) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                String unused = this.this$0.TAG;
                Thread.currentThread().getName();
                GoogleBillingViewModel googleBillingViewModel = this.this$0;
                Qb.a.f15781a.getClass();
                googleBillingViewModel.isFreshBuy = !Qb.a.h();
                this.this$0.googleBilling.launchBillingFlow(this.$activity, this.$newSku, c0.a(this.this$0));
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C33651(Bundle bundle, Activity activity, FuseSkuDetails fuseSkuDetails, Continuation<? super C33651> continuation) {
            super(2, continuation);
            this.$params = bundle;
            this.$activity = activity;
            this.$newSku = fuseSkuDetails;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingViewModel.this.new C33651(this.$params, this.$activity, this.$newSku, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C33651) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a9, code lost:
        
            if (Nj.C1699g.f(r8, r1, r7) == r0) goto L33;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 219
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.C33651.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchPCFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchPCFlow$1", f = "GoogleBillingViewModel.kt", l = {108, 124}, m = "invokeSuspend")
    public static final class C33661 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bundle $params;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C33661(Bundle bundle, Continuation<? super C33661> continuation) {
            super(2, continuation);
            this.$params = bundle;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingViewModel.this.new C33661(this.$params, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C33661) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:57:0x010d A[Catch: IOException -> 0x013f, TryCatch #0 {IOException -> 0x013f, blocks: (B:7:0x0012, B:55:0x00f7, B:57:0x010d, B:60:0x0115, B:61:0x0119, B:11:0x001f, B:17:0x003a, B:19:0x0043, B:21:0x0049, B:22:0x004f, B:24:0x0055, B:26:0x0069, B:27:0x006c, B:29:0x0077, B:30:0x007a, B:33:0x0080, B:34:0x0083, B:36:0x0087, B:38:0x008f, B:40:0x0093, B:42:0x0099, B:44:0x009f, B:46:0x00aa, B:47:0x00ad, B:48:0x00d9, B:51:0x00f1, B:14:0x0026), top: B:66:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x0112  */
        /* JADX WARN: Code duplicated, block: B:60:0x0115 A[Catch: IOException -> 0x013f, TryCatch #0 {IOException -> 0x013f, blocks: (B:7:0x0012, B:55:0x00f7, B:57:0x010d, B:60:0x0115, B:61:0x0119, B:11:0x001f, B:17:0x003a, B:19:0x0043, B:21:0x0049, B:22:0x004f, B:24:0x0055, B:26:0x0069, B:27:0x006c, B:29:0x0077, B:30:0x007a, B:33:0x0080, B:34:0x0083, B:36:0x0087, B:38:0x008f, B:40:0x0093, B:42:0x0099, B:44:0x009f, B:46:0x00aa, B:47:0x00ad, B:48:0x00d9, B:51:0x00f1, B:14:0x0026), top: B:66:0x0008 }] */
        /* JADX WARN: Type inference failed for: r7v6, types: [T, com.apple.android.music.commerce.model.FuseSkuDetails] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            FuseSkuDetailsResponse fuseSkuDetailsResponse;
            String sku;
            List<FuseSkuDetails> skuList;
            List<FuseSkuDetails> skuList2;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    BillingDataRepository repository = GoogleBillingViewModel.this.googleBilling.getRepository();
                    this.label = 1;
                    obj = repository.querySkuDetails(this);
                    if (obj == aVar) {
                    }
                    return aVar;
                }
                if (i10 == 1) {
                    r.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fuseSkuDetailsResponse = (FuseSkuDetailsResponse) this.L$0;
                    r.b(obj);
                }
                GoogleBillingViewModel.this.getPCResultLiveData().postValue(new Integer(5));
                String str = GoogleBillingViewModel.this.TAG;
                if (fuseSkuDetailsResponse != null) {
                    skuList2 = fuseSkuDetailsResponse.getSkuList();
                } else {
                    skuList2 = null;
                }
                K.c(Log.e(str, "launchPriceChangeFlow: error! null currentSku " + skuList2 + ": " + (fuseSkuDetailsResponse != null ? fuseSkuDetailsResponse.getCurrentSkuId() : null) + ". Posting DEVELOPER_ERROR"));
                return Unit.f62964a;
                FuseSkuDetailsResponse fuseSkuDetailsResponse2 = (FuseSkuDetailsResponse) obj;
                F f10 = new F();
                if (fuseSkuDetailsResponse2 != null && (skuList = fuseSkuDetailsResponse2.getSkuList()) != null) {
                    Iterator<T> it = skuList.iterator();
                    while (it.hasNext()) {
                        ?? r10 = (FuseSkuDetails) it.next();
                        if (l.c(fuseSkuDetailsResponse2.getCurrentSkuId(), r10.getSku())) {
                            f10.f62969a = r10;
                        }
                    }
                }
                String unused = GoogleBillingViewModel.this.TAG;
                FuseSkuDetails fuseSkuDetails = (FuseSkuDetails) f10.f62969a;
                if (fuseSkuDetails != null) {
                    fuseSkuDetails.getSku();
                }
                Bundle bundle = this.$params;
                if (bundle != null) {
                    bundle.getString("sku_id");
                }
                T t9 = f10.f62969a;
                if (t9 != 0 && (sku = ((FuseSkuDetails) t9).getSku()) != null) {
                    Bundle bundle2 = this.$params;
                    if (sku.equals(bundle2 != null ? bundle2.getString("sku_id") : null)) {
                        String unused2 = GoogleBillingViewModel.this.TAG;
                        FuseSkuDetails fuseSkuDetails2 = (FuseSkuDetails) f10.f62969a;
                        if (fuseSkuDetails2 != null) {
                            fuseSkuDetails2.getSku();
                        }
                        Bundle bundle3 = new Bundle();
                        T t10 = f10.f62969a;
                        l.d(t10);
                        bundle3.putString("price_change_sku", ((FuseSkuDetails) t10).getSku());
                        GoogleBillingViewModel.this.getPageAction().postValue(new Pair<>(new Integer(105), bundle3));
                    }
                    return Unit.f62964a;
                }
                a1 a1Var = a1.f60659a;
                this.L$0 = fuseSkuDetailsResponse2;
                this.label = 2;
                a1Var.getClass();
                Object objG = a1.j().g(a1.f60670m, null, this);
                if (objG != p129fi.a.COROUTINE_SUSPENDED) {
                    objG = Unit.f62964a;
                }
                if (objG != aVar) {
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
                    K.c(Log.e(str2, "launchPriceChangeFlow: error! null currentSku " + skuList2 + ": " + (fuseSkuDetailsResponse != null ? fuseSkuDetailsResponse.getCurrentSkuId() : null) + ". Posting DEVELOPER_ERROR"));
                    return Unit.f62964a;
                }
                return aVar;
            } catch (IOException unused3) {
                String unused4 = GoogleBillingViewModel.this.TAG;
                GoogleBillingViewModel.this.getPCResultLiveData().postValue(new Integer(5));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleBillingViewModel(Application application) {
        super(application);
        l.g(application, "application");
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
        AnonymousClass1 anonymousClass1;
        B b10;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(obj);
            b10 = new B();
            if (!A.b.g()) {
                return Unit.f62964a;
            }
            Thread.currentThread().getName();
            Xj.c cVar = Y.f13596a;
            J0 j0C = C1699g.c(H.a(Xj.b.f26480b), null, null, new AnonymousClass2(b10, googleBillingUIInterface, null), 3);
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = b10;
            anonymousClass1.label = 1;
            if (j0C.L(anonymousClass1) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            B b11 = (B) anonymousClass1.L$1;
            GoogleBillingViewModel googleBillingViewModel = (GoogleBillingViewModel) anonymousClass1.L$0;
            r.b(obj);
            b10 = b11;
            this = googleBillingViewModel;
        }
        String str = this.TAG;
        if (b10.f62965a) {
            f.a(new P9.a(com.apple.android.music.viewmodel.e.COMMERCE_ACTION_ENDED, null));
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkForPendingPanamaTasks$lambda$0(GoogleBillingViewModel googleBillingViewModel, GoogleBillingUIInterface googleBillingUIInterface, Boolean bool) {
        String str = googleBillingViewModel.TAG;
        Thread.currentThread().getName();
        googleBillingViewModel.doPanamaHouseKeeping(googleBillingUIInterface);
    }

    private final void doPanamaHouseKeeping(GoogleBillingUIInterface googleBilling) {
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new C33611(googleBilling, null), 2);
    }

    public final void checkForPendingPanamaTasks(C lifecycleOwner) {
        l.g(lifecycleOwner, "lifecycleOwner");
        final GoogleBillingUIInterface companion = GoogleBillingUIInterface.INSTANCE.getInstance();
        companion.isServiceStarted();
        lifecycleOwner.toString();
        if (companion.isServiceStarted()) {
            doPanamaHouseKeeping(companion);
        } else {
            companion.isReadyLiveData().observe(lifecycleOwner, new androidx.lifecycle.K() { // from class: com.apple.android.music.commerce.billing.viewmodel.a
                @Override // androidx.lifecycle.K
                public final void onChanged(Object obj) {
                    GoogleBillingViewModel.checkForPendingPanamaTasks$lambda$0(this.f40035a, companion, (Boolean) obj);
                }
            });
        }
    }

    public final void closePage() {
        this.googleBilling.getPageAction().postValue(new Pair<>(1, null));
    }

    public final void getCommerceOffers() {
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new C33621(null), 2);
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
        l.g(skuId, "skuId");
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new C33631(skuId, null), 2);
    }

    public final void getOffersToDisplay() {
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new C33641(null), 2);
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
        l.g(sku, "sku");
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
        Qb.a.f15781a.getClass();
        Qb.a.h();
        if (!this.purchaseSuccessful || purchasedSku == null || !Qb.a.h()) {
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
        int i10 = WhenMappings.$EnumSwitchMapping$0[studentVerificationStatus.ordinal()];
        if (i10 == 1 || i10 == 2) {
            Qb.a.f15781a.getClass();
            this.isFreshBuy = !Qb.a.h();
            this.googleBilling.launchBillingFlow(activity, newSku, c0.a(this));
        } else if (i10 != 3) {
            if (i10 != 4) {
                throw new n();
            }
        } else {
            p413u3.a aVarA = c0.a(this);
            Xj.c cVar = Y.f13596a;
            C1699g.c(aVarA, Xj.b.f26480b, null, new C33651(params, activity, newSku, null), 2);
        }
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public void launchPCFlow(Bundle params) {
        isServiceStarted();
        if (isServiceStarted()) {
            p413u3.a aVarA = c0.a(this);
            Xj.c cVar = Y.f13596a;
            C1699g.c(aVarA, Xj.b.f26480b, null, new C33661(params, null), 2);
        }
    }

    @Override // androidx.lifecycle.b0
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
        l.g(offer, "offer");
        this.selectedOffer = offer;
        this.userSelectedOfferLiveData.postValue(offer);
    }

    @Override // com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public MutableLiveData<CommerceOffersResponse> getOffersLiveData() {
        return this.offersLiveData;
    }
}
