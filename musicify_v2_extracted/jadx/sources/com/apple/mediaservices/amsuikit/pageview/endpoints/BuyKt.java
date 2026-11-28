package com.apple.mediaservices.amsuikit.pageview.endpoints;

import Nj.C1699g;
import Nj.G;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.purchase.ExternalStoreDetail;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001aB\u0010\u000b\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0081@¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "handlerFactory", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "buyParams", "Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "externalStoreDetail", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "", "onComplete", OfferKt.BUY_OFFER, "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BuyKt {
    private static final String TAG = "Buy";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt$buy$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt$buy$2", f = "Buy.kt", l = {27, 39}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ AMSAnyMap $buyParams;
        final /* synthetic */ ExternalStoreDetail $externalStoreDetail;
        final /* synthetic */ PageViewFinanceHandler.Factory $handlerFactory;
        final /* synthetic */ l<PageViewResult, Unit> $onComplete;
        final /* synthetic */ PageViewState $this_buy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(PageViewState pageViewState, PageViewFinanceHandler.Factory factory, AMSAnyMap aMSAnyMap, ExternalStoreDetail externalStoreDetail, l<? super PageViewResult, Unit> lVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_buy = pageViewState;
            this.$handlerFactory = factory;
            this.$buyParams = aMSAnyMap;
            this.$externalStoreDetail = externalStoreDetail;
            this.$onComplete = lVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_buy, this.$handlerFactory, this.$buyParams, this.$externalStoreDetail, this.$onComplete, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0056, code lost:
        
            if (r12 == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r12)
                goto L59
            L10:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L18:
                p020ai.r.b(r12)
                goto L2a
            L1c:
                p020ai.r.b(r12)
                com.apple.mediaservices.amsuikit.pageview.PageViewState r12 = r11.$this_buy
                r11.label = r3
                java.lang.Object r12 = com.apple.mediaservices.amsuikit.pageview.PageViewStateKt.awaitActivity(r12, r11)
                if (r12 != r0) goto L2a
                goto L58
            L2a:
                r10 = r12
                android.app.Activity r10 = (android.app.Activity) r10
                com.apple.mediaservices.amsuikit.pageview.PageViewState r12 = r11.$this_buy
                com.apple.mediaservices.amskit.bag.BagService r5 = r12.getBagService$AMSUIKit_release()
                com.apple.mediaservices.amsuikit.pageview.PageViewState r12 = r11.$this_buy
                com.apple.mediaservices.amskit.accounts.MediaAccount r6 = r12.getAccount$AMSUIKit_release()
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r12 = r11.$handlerFactory
                com.apple.mediaservices.amskit.network.FinanceRequestHandler r7 = r12.make()
                com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$Options r4 = new com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$Options
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r8 = r11.$buyParams
                com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r9 = r11.$externalStoreDetail
                r4.<init>(r5, r6, r7, r8, r9, r10)
                com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask r12 = com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.INSTANCE
                com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r11.$this_buy
                com.apple.mediaservices.amskit.AMSKit r1 = r1.getAmsKit$AMSUIKit_release()
                r11.label = r2
                java.lang.Object r12 = r12.perform(r1, r4, r11)
                if (r12 != r0) goto L59
            L58:
                return r0
            L59:
                com.apple.mediaservices.amskit.bindings.Expected r12 = (com.apple.mediaservices.amskit.bindings.Expected) r12
                boolean r0 = r12 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r0 == 0) goto L83
                com.apple.mediaservices.amskit.bindings.Expected$Success r12 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r12
                java.lang.Object r12 = r12.getValue()
                com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$Result r12 = (com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.Result) r12
                com.apple.mediaservices.amskit.accounts.MediaAccount r12 = r12.getAccount()
                if (r12 == 0) goto L76
                com.apple.mediaservices.amsuikit.pageview.PageViewState r0 = r11.$this_buy
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r0.getPageViewContext()
                r0.setAccount(r12)
            L76:
                oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r11 = r11.$onComplete
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$UpsellComplete r12 = new com.apple.mediaservices.amsuikit.pageview.PageViewResult$UpsellComplete
                r12.<init>(r3)
                r11.invoke(r12)
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            L83:
                boolean r11 = r12 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r11 == 0) goto L94
                com.apple.mediaservices.amskit.bindings.Expected$Failure r12 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r12
                com.apple.mediaservices.amskit.AMSException r11 = r12.getException()
                com.apple.mediaservices.amskit.AMSErrorCode r11 = r11.amsErrorCode
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r11 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.Ok
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            L94:
                ai.n r11 = new ai.n
                r11.<init>()
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Object buy(PageViewState pageViewState, PageViewFinanceHandler.Factory factory, AMSAnyMap aMSAnyMap, ExternalStoreDetail externalStoreDetail, l<? super PageViewResult, Unit> lVar, Continuation<? super Unit> continuation) {
        Object objF = C1699g.f(pageViewState.getScope$AMSUIKit_release().getCoroutineContext(), new AnonymousClass2(pageViewState, factory, aMSAnyMap, externalStoreDetail, lVar, null), continuation);
        return objF == a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
    }
}
