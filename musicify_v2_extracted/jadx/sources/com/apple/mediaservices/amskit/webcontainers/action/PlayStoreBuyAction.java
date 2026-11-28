package com.apple.mediaservices.amskit.webcontainers.action;

import Gj.C1149a;
import I.U0;
import N5.b0;
import Nj.Q0;
import Nj.S0;
import Qj.j0;
import android.app.Activity;
import android.content.Context;
import com.apple.android.music.model.BaseResponse;
import com.apple.mediaservices.amskit.AMSErrorCode;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.authentication.AuthContext;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder;
import com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor;
import com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask;
import com.apple.mediaservices.amskit.purchase.google.OfferTag;
import com.apple.mediaservices.amskit.purchase.google.StoreSKU;
import com.apple.mediaservices.amskit.webcontainers.IWebAction;
import com.apple.mediaservices.amskit.webcontainers.JSAccountOption;
import com.apple.mediaservices.amskit.webcontainers.WebActionContext;
import com.apple.mediaservices.amskit.webcontainers.WebClientContext;
import gk.AbstractC5005c;
import gk.g;
import gk.s;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p044bk.i;
import p057cb.k1;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001!BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001f¨\u0006\""}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "LQj/j0;", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "activityContextHint", "Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;", "externalStoreSKU", "Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;", "externalOfferTag", "Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;", "accountOption", "", "redeemCode", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;LQj/j0;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;Ljava/lang/String;Lkotlin/jvm/internal/g;)V", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;", "webActionContext", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "runAction", "(Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/bag/Bag;", "LQj/j0;", "getActivityContextHint", "()LQj/j0;", "Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayStoreBuyAction implements IWebAction {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AbstractC5005c json = s.a(new U0(6));
    private final JSAccountOption accountOption;
    private final j0<WeakReference<Context>> activityContextHint;
    private final AMSKit amsKit;
    private final Bag bag;
    private final String externalOfferTag;
    private final String externalStoreSKU;
    private final String redeemCode;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\nj\u0002`\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LQj/j0;", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "activityContextHint", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;", "makeFactory", "(Lcom/apple/mediaservices/amskit/AMSKit;LQj/j0;)Loi/p;", "Lgk/c;", "json", "Lgk/c;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[BuyType.values().length];
                try {
                    iArr[BuyType.BuyProduct.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[BuyType.BackgroundUpdateProduct.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[BuyType.DownloadProduct.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[BuyType.InAppBuy.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[BuyType.UpdateProduct.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[BuyType.VolumeStoreDownloadProduct.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Expected makeFactory$lambda$1(AMSKit aMSKit, j0 j0Var, AMSAnyMap data, WebClientContext context) {
            l.g(data, "data");
            l.g(context, "context");
            Expected<JSAccountOption> expectedMake = JSAccountOption.INSTANCE.make(data);
            if (!(expectedMake instanceof Expected.Success)) {
                if (expectedMake instanceof Expected.Failure) {
                    return Expected.INSTANCE.failure(((Expected.Failure) expectedMake).getException());
                }
                throw new n();
            }
            JSAccountOption jSAccountOption = (JSAccountOption) ((Expected.Success) expectedMake).getValue();
            try {
                AbstractC5005c abstractC5005c = PlayStoreBuyAction.json;
                String json$default = AMSAnyMap.toJson$default(data, null, 1, null);
                abstractC5005c.getClass();
                PlayStoreBuyActionData playStoreBuyActionData = (PlayStoreBuyActionData) abstractC5005c.b(PlayStoreBuyActionData.INSTANCE.serializer(), json$default);
                switch (WhenMappings.$EnumSwitchMapping$0[playStoreBuyActionData.getType().ordinal()]) {
                    case 1:
                        String externalStoreSKU = playStoreBuyActionData.getExternalStoreSKU();
                        if (externalStoreSKU == null) {
                            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.invalidArgument, AMSException.Category.Generic, "externalStoreSKU missing from `Buy` type purchase with Android billing", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                        }
                        Expected.Companion companion = Expected.INSTANCE;
                        Bag bag = context.getBag();
                        if (bag == null) {
                            return companion.failure(new AMSException(AMSException.ErrorCode.invalidArgument, AMSException.Category.Generic, "Bag was null", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                        }
                        String strM343constructorimpl = StoreSKU.m343constructorimpl(externalStoreSKU);
                        String externalOfferTag = playStoreBuyActionData.getExternalOfferTag();
                        return companion.success(new PlayStoreBuyAction(aMSKit, bag, j0Var, strM343constructorimpl, externalOfferTag != null ? OfferTag.m329constructorimpl(externalOfferTag) : null, jSAccountOption, playStoreBuyActionData.getRedeemCode(), null));
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.invalidArgument, AMSException.Category.Generic, "Unsupported buy type " + playStoreBuyActionData.getType(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                    default:
                        throw new n();
                }
            } catch (i e10) {
                return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.invalidArgument, AMSException.Category.Generic, "failed to parse json data", (String) null, e10, (AMSAnyMap) null, 40, (C5263g) null));
            }
        }

        public final p<AMSAnyMap, WebClientContext, Expected<IWebAction>> makeFactory(AMSKit amsKit, j0<WeakReference<Context>> activityContextHint) {
            l.g(amsKit, "amsKit");
            l.g(activityContextHint, "activityContextHint");
            return new k1(amsKit, activityContextHint);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction", f = "AndroidBuyAction.kt", l = {79, 97, 109}, m = "runAction")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlayStoreBuyAction.this.runAction(null, this);
        }
    }

    public /* synthetic */ PlayStoreBuyAction(AMSKit aMSKit, Bag bag, j0 j0Var, String str, String str2, JSAccountOption jSAccountOption, String str3, C5263g c5263g) {
        this(aMSKit, bag, j0Var, str, str2, jSAccountOption, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$3(g Json) {
        l.g(Json, "$this$Json");
        Json.f58912c = true;
        return Unit.f62964a;
    }

    public final j0<WeakReference<Context>> getActivityContextHint() {
        return this.activityContextHint;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00f0 A[Catch: all -> 0x0166, AMSException -> 0x016c, TRY_LEAVE, TryCatch #16 {AMSException -> 0x016c, all -> 0x0166, blocks: (B:53:0x00d6, B:55:0x00f0), top: B:122:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0123  */
    /* JADX WARN: Code duplicated, block: B:85:0x0172  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v28, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v26, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v18, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // com.apple.mediaservices.amskit.webcontainers.IWebAction
    public Object runAction(WebActionContext webActionContext, Continuation<? super Expected<AMSAny>> continuation) {
        AnonymousClass1 anonymousClass1;
        ?? r10;
        ?? r11;
        ?? r12;
        WebActionContext webActionContext2;
        ?? r13;
        Object objResolveAccount;
        ?? r17;
        Activity activity;
        ?? r14;
        ?? r15;
        ?? r16;
        ?? r18;
        MediaAccount mediaAccount;
        AuthContext authContextPurchaseOrFreeTrial;
        FinanceRequestHandlerAdaptor financeRequestHandler$AMSKit_fullRelease;
        GooglePurchaseTask googlePurchaseTask;
        ?? r19;
        GooglePurchaseTask googlePurchaseTask2;
        Throwable th2;
        AutoCloseable autoCloseable;
        Object objM319purchaseDFOHRDs$AMSKit_fullRelease;
        ?? r20;
        ?? r21;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objC = anonymousClass2.result;
        a aVar = a.COROUTINE_SUSPENDED;
        ?? r22 = anonymousClass2.label;
        try {
            if (r22 == 0) {
                r.b(objC);
                r11 = Expected.INSTANCE;
                try {
                    int i11 = Hj.a.f6551d;
                    long jU = C1149a.u(2, Hj.c.SECONDS);
                    PlayStoreBuyAction$runAction$2$context$1 playStoreBuyAction$runAction$2$context$1 = new PlayStoreBuyAction$runAction$2$context$1(this, null);
                    anonymousClass2.L$0 = webActionContext;
                    anonymousClass2.L$1 = r11;
                    anonymousClass2.L$2 = r11;
                    anonymousClass2.label = 1;
                    objC = S0.c(jU, playStoreBuyAction$runAction$2$context$1, anonymousClass2);
                    if (objC != aVar) {
                        r12 = r11;
                        webActionContext2 = webActionContext;
                        r13 = r11;
                    }
                    return aVar;
                } catch (Q0 e10) {
                    e = e10;
                    throw new AMSException(AMSException.ErrorCode.invalidArgument, AMSException.Category.Generic, "PlayStoreBuyAction requires an Activity Context;", (String) null, e, (AMSAnyMap) null, 40, (C5263g) null);
                } catch (AMSException e11) {
                    e = e11;
                } catch (Throwable th3) {
                    th = th3;
                    return r11.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th, (AMSAnyMap) null, 40, (C5263g) null));
                }
            } else if (r22 == 1) {
                Expected.Companion companion = (Expected.Companion) anonymousClass2.L$2;
                r12 = (Expected.Companion) anonymousClass2.L$1;
                webActionContext2 = (WebActionContext) anonymousClass2.L$0;
                try {
                    try {
                        r.b(objC);
                        r13 = companion;
                        r12 = r12;
                    } catch (Q0 e12) {
                        e = e12;
                        throw new AMSException(AMSException.ErrorCode.invalidArgument, AMSException.Category.Generic, "PlayStoreBuyAction requires an Activity Context;", (String) null, e, (AMSAnyMap) null, 40, (C5263g) null);
                    }
                } catch (AMSException e13) {
                    e = e13;
                    r10 = r12;
                } catch (Throwable th4) {
                    th = th4;
                    r10 = r12;
                    r11 = r10;
                    return r11.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th, (AMSAnyMap) null, 40, (C5263g) null));
                }
            } else {
                if (r22 != 2) {
                    if (r22 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Expected.Companion companion2 = (Expected.Companion) anonymousClass2.L$2;
                    autoCloseable = (AutoCloseable) anonymousClass2.L$1;
                    r21 = (Expected.Companion) anonymousClass2.L$0;
                    try {
                        r.b(objC);
                        r20 = companion2;
                        r21 = r21;
                        b0.b(autoCloseable, null);
                        AMSAnyMapBuilder aMSAnyMapBuilder = new AMSAnyMapBuilder();
                        aMSAnyMapBuilder.put(BaseResponse.SUCCESS, "true");
                        return r20.success(new AMSAny(aMSAnyMapBuilder.getData()));
                    } catch (Throwable th5) {
                        th2 = th5;
                        r22 = r21;
                        try {
                            throw th2;
                        } catch (Throwable th6) {
                            b0.b(autoCloseable, th2);
                            throw th6;
                        }
                    }
                }
                Expected.Companion companion3 = (Expected.Companion) anonymousClass2.L$3;
                activity = (Activity) anonymousClass2.L$2;
                r10 = (Expected.Companion) anonymousClass2.L$1;
                webActionContext2 = (WebActionContext) anonymousClass2.L$0;
                try {
                    r.b(objC);
                    r17 = r10;
                    objResolveAccount = objC;
                    r14 = companion3;
                    r15 = r14;
                    r16 = r17;
                    try {
                        mediaAccount = (MediaAccount) ((Expected) objResolveAccount).getOrThrow();
                        authContextPurchaseOrFreeTrial = AuthContext.INSTANCE.purchaseOrFreeTrial(this.redeemCode);
                        financeRequestHandler$AMSKit_fullRelease = webActionContext2.getContext().getFinanceRequestHandler$AMSKit_fullRelease();
                        if (financeRequestHandler$AMSKit_fullRelease == null) {
                            AMSKit aMSKit = this.amsKit;
                            Context applicationContext = activity.getApplicationContext();
                            l.f(applicationContext, "getApplicationContext(...)");
                            googlePurchaseTask = new GooglePurchaseTask(aMSKit, applicationContext);
                            Activity activity2 = activity;
                            try {
                                Bag bag = this.bag;
                                String str = this.externalStoreSKU;
                                String str2 = this.externalOfferTag;
                                anonymousClass2.L$0 = r16;
                                anonymousClass2.L$1 = googlePurchaseTask;
                                anonymousClass2.L$2 = r15;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.label = 3;
                                googlePurchaseTask2 = googlePurchaseTask;
                                r19 = r16;
                                try {
                                    objM319purchaseDFOHRDs$AMSKit_fullRelease = googlePurchaseTask2.m319purchaseDFOHRDs$AMSKit_fullRelease(activity2, bag, mediaAccount, str, str2, (32 & 32) != 0 ? 0 : 0, financeRequestHandler$AMSKit_fullRelease, (32 & 128) != 0 ? null : authContextPurchaseOrFreeTrial, anonymousClass2);
                                    if (objM319purchaseDFOHRDs$AMSKit_fullRelease != aVar) {
                                        objC = objM319purchaseDFOHRDs$AMSKit_fullRelease;
                                        r20 = r15;
                                        autoCloseable = googlePurchaseTask2;
                                        r21 = r19;
                                        b0.b(autoCloseable, null);
                                        AMSAnyMapBuilder aMSAnyMapBuilder2 = new AMSAnyMapBuilder();
                                        aMSAnyMapBuilder2.put(BaseResponse.SUCCESS, "true");
                                        return r20.success(new AMSAny(aMSAnyMapBuilder2.getData()));
                                    }
                                    return aVar;
                                } catch (Throwable th7) {
                                    th = th7;
                                    th2 = th;
                                    autoCloseable = googlePurchaseTask2;
                                    r22 = r19;
                                    throw th2;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                r19 = r16;
                                googlePurchaseTask2 = googlePurchaseTask;
                            }
                        } else {
                            r18 = r16;
                            try {
                                throw new AMSException(AMSErrorCode.Network.FinanceError, "The webActionContext.context.networkHandler was not a FinanceRequestHandler", "", (Throwable) null, (AMSAnyMap) null);
                            } catch (AMSException e14) {
                                e = e14;
                            } catch (Throwable th9) {
                                th = th9;
                                r10 = r18;
                                r11 = r10;
                                return r11.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th, (AMSAnyMap) null, 40, (C5263g) null));
                            }
                        }
                    } catch (AMSException e15) {
                        e = e15;
                        r18 = r16;
                    } catch (Throwable th10) {
                        th = th10;
                        r18 = r16;
                    }
                } catch (AMSException e16) {
                    e = e16;
                } catch (Throwable th11) {
                    th = th11;
                    r11 = r10;
                    return r11.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th, (AMSAnyMap) null, 40, (C5263g) null));
                }
            }
            Context context = (Context) objC;
            Activity activity3 = context instanceof Activity ? (Activity) context : null;
            if (activity3 == null) {
                throw new AMSException(AMSException.ErrorCode.invalidArgument, AMSException.Category.Generic, "requires an Activity Context", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
            }
            JSAccountOption jSAccountOption = this.accountOption;
            WebClientContext context2 = webActionContext2.getContext();
            anonymousClass2.L$0 = webActionContext2;
            anonymousClass2.L$1 = r12;
            anonymousClass2.L$2 = activity3;
            anonymousClass2.L$3 = r13;
            anonymousClass2.label = 2;
            objResolveAccount = jSAccountOption.resolveAccount(context2, anonymousClass2);
            if (objResolveAccount != aVar) {
                r17 = r12;
                activity = activity3;
                r14 = r13;
                r15 = r14;
                r16 = r17;
                mediaAccount = (MediaAccount) ((Expected) objResolveAccount).getOrThrow();
                authContextPurchaseOrFreeTrial = AuthContext.INSTANCE.purchaseOrFreeTrial(this.redeemCode);
                financeRequestHandler$AMSKit_fullRelease = webActionContext2.getContext().getFinanceRequestHandler$AMSKit_fullRelease();
                if (financeRequestHandler$AMSKit_fullRelease == null) {
                    r18 = r16;
                    throw new AMSException(AMSErrorCode.Network.FinanceError, "The webActionContext.context.networkHandler was not a FinanceRequestHandler", "", (Throwable) null, (AMSAnyMap) null);
                }
                AMSKit aMSKit2 = this.amsKit;
                Context applicationContext2 = activity.getApplicationContext();
                l.f(applicationContext2, "getApplicationContext(...)");
                googlePurchaseTask = new GooglePurchaseTask(aMSKit2, applicationContext2);
                Activity activity4 = activity;
                Bag bag2 = this.bag;
                String str3 = this.externalStoreSKU;
                String str4 = this.externalOfferTag;
                anonymousClass2.L$0 = r16;
                anonymousClass2.L$1 = googlePurchaseTask;
                anonymousClass2.L$2 = r15;
                anonymousClass2.L$3 = null;
                anonymousClass2.label = 3;
                googlePurchaseTask2 = googlePurchaseTask;
                r19 = r16;
                objM319purchaseDFOHRDs$AMSKit_fullRelease = googlePurchaseTask2.m319purchaseDFOHRDs$AMSKit_fullRelease(activity4, bag2, mediaAccount, str3, str4, (32 & 32) != 0 ? 0 : 0, financeRequestHandler$AMSKit_fullRelease, (32 & 128) != 0 ? null : authContextPurchaseOrFreeTrial, anonymousClass2);
                if (objM319purchaseDFOHRDs$AMSKit_fullRelease != aVar) {
                    objC = objM319purchaseDFOHRDs$AMSKit_fullRelease;
                    r20 = r15;
                    autoCloseable = googlePurchaseTask2;
                    r21 = r19;
                    b0.b(autoCloseable, null);
                    AMSAnyMapBuilder aMSAnyMapBuilder3 = new AMSAnyMapBuilder();
                    aMSAnyMapBuilder3.put(BaseResponse.SUCCESS, "true");
                    return r20.success(new AMSAny(aMSAnyMapBuilder3.getData()));
                }
                r10 = r18;
                r11 = r10;
                return r11.failure(e);
            }
            return aVar;
        } catch (AMSException e17) {
            e = e17;
            r10 = r22;
        } catch (Throwable th12) {
            th = th12;
            r10 = r22;
            r11 = r10;
            return r11.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th, (AMSAnyMap) null, 40, (C5263g) null));
        }
    }

    private PlayStoreBuyAction(AMSKit amsKit, Bag bag, j0<WeakReference<Context>> activityContextHint, String externalStoreSKU, String str, JSAccountOption accountOption, String str2) {
        l.g(amsKit, "amsKit");
        l.g(bag, "bag");
        l.g(activityContextHint, "activityContextHint");
        l.g(externalStoreSKU, "externalStoreSKU");
        l.g(accountOption, "accountOption");
        this.amsKit = amsKit;
        this.bag = bag;
        this.activityContextHint = activityContextHint;
        this.externalStoreSKU = externalStoreSKU;
        this.externalOfferTag = str;
        this.accountOption = accountOption;
        this.redeemCode = str2;
    }
}
