package com.apple.mediaservices.amskit.purchase;

import ai.C8537n;
import ai.C8541r;
import android.app.Activity;
import android.content.Context;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.AMSErrorCode;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.BillingMode;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.authentication.AuthContext;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.network.FinanceRequestHandler;
import com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p034Bc.C0348a;
import p279N5.C3874b0;
import p389Sb.C5925O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0087@¢\u0006\u0002\u0010\u000bJ.\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0002\u0010\u000fJ.\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0002\u0010\u000f¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applePurchase", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "playStorePurchase", "Options", "Result", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AndroidPurchaseTask {
    public static final AndroidPurchaseTask INSTANCE = new AndroidPurchaseTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;", "", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "<init>", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Result {
        private final MediaAccount account;

        public Result(MediaAccount mediaAccount) {
            this.account = mediaAccount;
        }

        public final MediaAccount getAccount() {
            return this.account;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BillingMode.values().length];
            try {
                iArr[BillingMode.Apple.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BillingMode.PlayStore.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BillingMode.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$applePurchase$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask", m24904f = "AndroidPurchaseTask.kt", m24905l = {114}, m24906m = "applePurchase")
    public static final class C158911 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C158911(Continuation<? super C158911> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidPurchaseTask.this.applePurchase(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$playStorePurchase$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask", m24904f = "AndroidPurchaseTask.kt", m24905l = {C13449BR.hasArtistLink, C13449BR.hasVariation}, m24906m = "playStorePurchase")
    public static final class C158921 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C158921(Continuation<? super C158921> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidPurchaseTask.this.playStorePurchase(null, null, null, this);
        }
    }

    private AndroidPurchaseTask() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object applePurchase(AMSKit aMSKit, Options options, MediaAccount mediaAccount, Continuation<? super Expected<Result>> continuation) throws Exception {
        C158911 c158911;
        if (continuation instanceof C158911) {
            c158911 = (C158911) continuation;
            int i10 = c158911.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158911.label = i10 - Integer.MIN_VALUE;
            } else {
                c158911 = new C158911(continuation);
            }
        } else {
            c158911 = new C158911(continuation);
        }
        Object objPerform = c158911.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158911.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objPerform);
                AMSAnyMap buyParams = options.getBuyParams();
                if (buyParams == null) {
                    return Expected.INSTANCE.failure(new AMSException(AMSErrorCode.Generic.ValueMissing, "An Apple purchase requires buyParams, but none were provided", (String) null, (Throwable) null, (AMSAnyMap) null, 28, (C19976g) null));
                }
                PurchaseTask.Options.Companion companion = PurchaseTask.Options.INSTANCE;
                PurchaseTask.OptionsBuilder optionsBuilderInvoke = PurchaseTask.OptionsBuilder.INSTANCE.invoke(aMSKit, buyParams, options.getBagService(), new FinancePurchaseHandler(options.getHandler()));
                optionsBuilderInvoke.setAccount(mediaAccount);
                PurchaseTask.Options optionsBuild = optionsBuilderInvoke.build();
                PurchaseTask purchaseTask = PurchaseTask.INSTANCE;
                c158911.label = 1;
                objPerform = purchaseTask.perform(aMSKit, optionsBuild, c158911);
                if (objPerform == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objPerform);
            }
            return ExpectedKt.map((Expected) objPerform, new C0348a(6));
        } catch (AMSException e10) {
            return Expected.INSTANCE.failure(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result applePurchase$lambda$2(PurchaseTaskResult it) {
        C19981l.m26525g(it, "it");
        return new Result(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v11, types: [com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r2v13 */
    public final Object playStorePurchase(AMSKit aMSKit, Options options, MediaAccount mediaAccount, Continuation<? super Expected<Result>> continuation) {
        C158921 c158921;
        AMSKit aMSKit2;
        Options options2;
        ExternalStoreDetail externalStoreDetail;
        Activity activity;
        MediaAccount mediaAccount2;
        ?? googlePurchaseTask;
        ?? r10;
        Throwable th2;
        if (continuation instanceof C158921) {
            c158921 = (C158921) continuation;
            int i10 = c158921.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158921.label = i10 - Integer.MIN_VALUE;
            } else {
                c158921 = new C158921(continuation);
            }
        } else {
            c158921 = new C158921(continuation);
        }
        C158921 c158922 = c158921;
        Object objM32623purchaseDFOHRDs = c158922.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158922.label;
        if (i11 == 0) {
            C8541r.m11034b(objM32623purchaseDFOHRDs);
            ExternalStoreDetail externalStoreDetail2 = options.getExternalStoreDetail();
            if (externalStoreDetail2 == null) {
                return Expected.INSTANCE.failure(new AMSException(AMSErrorCode.Generic.ValueMissing, "A Play Store purchase requires an externalStoreDetail, but none was provided", (String) null, (Throwable) null, (AMSAnyMap) null, 28, (C19976g) null));
            }
            if (!C19981l.m26521c(externalStoreDetail2.getPartner(), ExternalStoreDetail.PARTNER_GOOGLE_PLAY)) {
                return Expected.INSTANCE.failure(new AMSException(AMSErrorCode.Generic.NotSupported, "Play Store billing can't buy an offer sold by partner " + externalStoreDetail2.getPartner(), (String) null, (Throwable) null, (AMSAnyMap) null, 28, (C19976g) null));
            }
            Activity activity2 = options.getActivity();
            if (activity2 == null) {
                return Expected.INSTANCE.failure(new AMSException(AMSErrorCode.Generic.InvalidArgument, "A Play Store purchase requires an Activity, but none was provided", (String) null, (Throwable) null, (AMSAnyMap) null, 28, (C19976g) null));
            }
            BagService bagService = options.getBagService();
            aMSKit2 = aMSKit;
            c158922.L$0 = aMSKit2;
            options2 = options;
            c158922.L$1 = options2;
            c158922.L$2 = mediaAccount;
            c158922.L$3 = externalStoreDetail2;
            c158922.L$4 = activity2;
            c158922.label = 1;
            Object objCreateBag$default = BagService.createBag$default(bagService, null, null, false, c158922, 7, null);
            if (objCreateBag$default != enumC18475a) {
                externalStoreDetail = externalStoreDetail2;
                objM32623purchaseDFOHRDs = objCreateBag$default;
                activity = activity2;
                mediaAccount2 = mediaAccount;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r10 = (AutoCloseable) c158922.L$0;
            try {
                C8541r.m11034b(objM32623purchaseDFOHRDs);
                r10 = r10;
                Expected map = ExpectedKt.map((Expected) objM32623purchaseDFOHRDs, new C5925O4(4));
                C3874b0.m5957b(r10, null);
                return map;
            } catch (Throwable th3) {
                th = th3;
                googlePurchaseTask = r10;
                th2 = th;
                try {
                    throw th2;
                } catch (Throwable th4) {
                    C3874b0.m5957b(googlePurchaseTask, th2);
                    throw th4;
                }
            }
        }
        Activity activity3 = (Activity) c158922.L$4;
        ExternalStoreDetail externalStoreDetail3 = (ExternalStoreDetail) c158922.L$3;
        MediaAccount mediaAccount3 = (MediaAccount) c158922.L$2;
        Options options3 = (Options) c158922.L$1;
        AMSKit aMSKit3 = (AMSKit) c158922.L$0;
        C8541r.m11034b(objM32623purchaseDFOHRDs);
        activity = activity3;
        externalStoreDetail = externalStoreDetail3;
        options2 = options3;
        aMSKit2 = aMSKit3;
        mediaAccount2 = mediaAccount3;
        Expected expected = (Expected) objM32623purchaseDFOHRDs;
        if (!(expected instanceof Expected.Success)) {
            if (!(expected instanceof Expected.Failure)) {
                throw new C8537n();
            }
            return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
        }
        Bag bag = (Bag) ((Expected.Success) expected).getValue();
        ExternalStoreDetail externalStoreDetail4 = externalStoreDetail;
        Context applicationContext = activity.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        googlePurchaseTask = new GooglePurchaseTask(aMSKit2, applicationContext);
        try {
            String strM32616getSkuIdXDnIXWU = externalStoreDetail4.m32616getSkuIdXDnIXWU();
            String strM32615getOfferIdT_o1NVU = externalStoreDetail4.m32615getOfferIdT_o1NVU();
            FinanceRequestHandler handler = options2.getHandler();
            c158922.L$0 = googlePurchaseTask;
            c158922.L$1 = null;
            c158922.L$2 = null;
            c158922.L$3 = null;
            c158922.L$4 = null;
            c158922.label = 2;
            objM32623purchaseDFOHRDs = googlePurchaseTask.m32623purchaseDFOHRDs(activity, bag, mediaAccount2, strM32616getSkuIdXDnIXWU, strM32615getOfferIdT_o1NVU, (C13449BR.hasVariation & 32) != 0 ? 0 : 0, handler, (C13449BR.hasVariation & 128) != 0 ? AuthContext.INSTANCE.purchaseOrFreeTrial(null) : null, c158922);
            if (objM32623purchaseDFOHRDs != enumC18475a) {
                r10 = googlePurchaseTask;
                Expected map2 = ExpectedKt.map((Expected) objM32623purchaseDFOHRDs, new C5925O4(4));
                C3874b0.m5957b(r10, null);
                return map2;
            }
            return enumC18475a;
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result playStorePurchase$lambda$5$lambda$4(MediaAccount it) {
        C19981l.m26525g(it, "it");
        return new Result(it);
    }

    public final Object perform(AMSKit aMSKit, Options options, Continuation<? super Expected<Result>> continuation) {
        MediaAccount account = options.getAccount();
        if (account == null || account.getIsLocal()) {
            account = null;
        }
        BillingMode billingMode = aMSKit.getAndroidOptions().getBillingMode();
        int i10 = WhenMappings.$EnumSwitchMapping$0[billingMode.ordinal()];
        if (i10 == 1) {
            return applePurchase(aMSKit, options, account, continuation);
        }
        if (i10 == 2) {
            return playStorePurchase(aMSKit, options, account, continuation);
        }
        if (i10 != 3) {
            throw new C8537n();
        }
        return Expected.INSTANCE.failure(new AMSException(AMSErrorCode.Purchase.PurchaseFailed, "Purchases are unavailable because AMSKit was created with " + billingMode + " billing mode", (String) null, (Throwable) null, (AMSAnyMap) null, 28, (C19976g) null));
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;", "", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "handler", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "buyParams", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "externalStoreDetail", "Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "activity", "Landroid/app/Activity;", "<init>", "(Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;Landroid/app/Activity;)V", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getHandler", "()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "getBuyParams", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getExternalStoreDetail", "()Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "getActivity", "()Landroid/app/Activity;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Options {
        private final MediaAccount account;
        private final Activity activity;
        private final BagService bagService;
        private final AMSAnyMap buyParams;
        private final ExternalStoreDetail externalStoreDetail;
        private final FinanceRequestHandler handler;

        public Options(BagService bagService, MediaAccount mediaAccount, FinanceRequestHandler handler, AMSAnyMap aMSAnyMap, ExternalStoreDetail externalStoreDetail, Activity activity) {
            C19981l.m26525g(bagService, "bagService");
            C19981l.m26525g(handler, "handler");
            this.bagService = bagService;
            this.account = mediaAccount;
            this.handler = handler;
            this.buyParams = aMSAnyMap;
            this.externalStoreDetail = externalStoreDetail;
            this.activity = activity;
        }

        public final MediaAccount getAccount() {
            return this.account;
        }

        public final Activity getActivity() {
            return this.activity;
        }

        public final BagService getBagService() {
            return this.bagService;
        }

        public final AMSAnyMap getBuyParams() {
            return this.buyParams;
        }

        public final ExternalStoreDetail getExternalStoreDetail() {
            return this.externalStoreDetail;
        }

        public final FinanceRequestHandler getHandler() {
            return this.handler;
        }

        public /* synthetic */ Options(BagService bagService, MediaAccount mediaAccount, FinanceRequestHandler financeRequestHandler, AMSAnyMap aMSAnyMap, ExternalStoreDetail externalStoreDetail, Activity activity, int i10, C19976g c19976g) {
            this(bagService, mediaAccount, financeRequestHandler, (i10 & 8) != 0 ? null : aMSAnyMap, (i10 & 16) != 0 ? null : externalStoreDetail, (i10 & 32) != 0 ? null : activity);
        }
    }
}
