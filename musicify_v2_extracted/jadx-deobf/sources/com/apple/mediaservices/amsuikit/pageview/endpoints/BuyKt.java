package com.apple.mediaservices.amsuikit.pageview.endpoints;

import ai.C8537n;
import ai.C8541r;
import android.app.Activity;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.mediaservices.amskit.AMSErrorCode;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask;
import com.apple.mediaservices.amskit.purchase.ExternalStoreDetail;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.PageViewStateKt;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001aB\u0010\u000b\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0081@¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "handlerFactory", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "buyParams", "Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "externalStoreDetail", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "", "onComplete", OfferKt.BUY_OFFER, "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class BuyKt {
    private static final String TAG = "Buy";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt$buy$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt$buy$2", m24904f = "Buy.kt", m24905l = {27, 39}, m24906m = "invokeSuspend")
    public static final class C160242 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ AMSAnyMap $buyParams;
        final /* synthetic */ ExternalStoreDetail $externalStoreDetail;
        final /* synthetic */ PageViewFinanceHandler.Factory $handlerFactory;
        final /* synthetic */ InterfaceC21233l<PageViewResult, Unit> $onComplete;
        final /* synthetic */ PageViewState $this_buy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C160242(PageViewState pageViewState, PageViewFinanceHandler.Factory factory, AMSAnyMap aMSAnyMap, ExternalStoreDetail externalStoreDetail, InterfaceC21233l<? super PageViewResult, Unit> interfaceC21233l, Continuation<? super C160242> continuation) {
            super(2, continuation);
            this.$this_buy = pageViewState;
            this.$handlerFactory = factory;
            this.$buyParams = aMSAnyMap;
            this.$externalStoreDetail = externalStoreDetail;
            this.$onComplete = interfaceC21233l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C160242(this.$this_buy, this.$handlerFactory, this.$buyParams, this.$externalStoreDetail, this.$onComplete, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C160242) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0056, code lost:
        
            if (r12 == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                PageViewState pageViewState = this.$this_buy;
                this.label = 1;
                obj = PageViewStateKt.awaitActivity(pageViewState, this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Expected expected = (Expected) obj;
            if (expected instanceof Expected.Success) {
                MediaAccount account = ((AndroidPurchaseTask.Result) ((Expected.Success) expected).getValue()).getAccount();
                if (account != null) {
                    this.$this_buy.getPageViewContext().setAccount(account);
                }
                this.$onComplete.invoke(new PageViewResult.UpsellComplete(true));
                return Unit.f64582a;
            }
            if (!(expected instanceof Expected.Failure)) {
                throw new C8537n();
            }
            AMSErrorCode aMSErrorCode = ((Expected.Failure) expected).getException().amsErrorCode;
            AMSErrorCode.Generic generic = AMSErrorCode.Generic.Ok;
            return Unit.f64582a;
            AndroidPurchaseTask.Options options = new AndroidPurchaseTask.Options(this.$this_buy.getBagService$AMSUIKit_release(), this.$this_buy.getAccount$AMSUIKit_release(), this.$handlerFactory.make(), this.$buyParams, this.$externalStoreDetail, (Activity) obj);
            AndroidPurchaseTask androidPurchaseTask = AndroidPurchaseTask.INSTANCE;
            AMSKit amsKit$AMSUIKit_release = this.$this_buy.getAmsKit$AMSUIKit_release();
            this.label = 2;
            obj = androidPurchaseTask.perform(amsKit$AMSUIKit_release, options, this);
        }
    }

    public static final Object buy(PageViewState pageViewState, PageViewFinanceHandler.Factory factory, AMSAnyMap aMSAnyMap, ExternalStoreDetail externalStoreDetail, InterfaceC21233l<? super PageViewResult, Unit> interfaceC21233l, Continuation<? super Unit> continuation) {
        Object objM6224f = C4101g.m6224f(pageViewState.getScope$AMSUIKit_release().getCoroutineContext(), new C160242(pageViewState, factory, aMSAnyMap, externalStoreDetail, interfaceC21233l, null), continuation);
        return objM6224f == EnumC18475a.COROUTINE_SUSPENDED ? objM6224f : Unit.f64582a;
    }
}
