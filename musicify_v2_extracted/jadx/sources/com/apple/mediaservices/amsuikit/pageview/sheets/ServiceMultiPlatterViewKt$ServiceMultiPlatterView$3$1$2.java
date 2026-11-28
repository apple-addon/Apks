package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.purchase.ExternalStoreDetail;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2", f = "ServiceMultiPlatterView.kt", l = {95}, m = "invokeSuspend")
public final class ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
    final /* synthetic */ PageViewFinanceHandler.Factory $handlerFactory;
    final /* synthetic */ p308oi.l<PageViewResult, Unit> $onComplete;
    final /* synthetic */ PageViewContents.DisplayPage.ServiceMultiPlatter $page;
    final /* synthetic */ PageViewContents.DisplayPage.ServiceMultiPlatter.Plan $plan;
    final /* synthetic */ PageViewState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2(PageViewState pageViewState, PageViewFinanceHandler.Factory factory, PageViewContents.DisplayPage.ServiceMultiPlatter.Plan plan, p308oi.l<? super PageViewResult, Unit> lVar, PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, Continuation<? super ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2> continuation) {
        super(2, continuation);
        this.$state = pageViewState;
        this.$handlerFactory = factory;
        this.$plan = plan;
        this.$onComplete = lVar;
        this.$page = serviceMultiPlatter;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2(this.$state, this.$handlerFactory, this.$plan, this.$onComplete, this.$page, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2 serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;
        Throwable th2;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                p020ai.r.b(obj);
                serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2 = this;
                serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2.$page.isLoading().setValue(Boolean.FALSE);
                return Unit.f62964a;
            } catch (Throwable th3) {
                th2 = th3;
                serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2 = this;
                serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2.$page.isLoading().setValue(Boolean.FALSE);
                throw th2;
            }
        }
        p020ai.r.b(obj);
        try {
            PageViewState pageViewState = this.$state;
            PageViewFinanceHandler.Factory factory = this.$handlerFactory;
            AMSAnyMap buyParams = this.$plan.getBuyParams();
            ExternalStoreDetail externalStoreDetail = this.$plan.getExternalStoreDetail();
            p308oi.l<PageViewResult, Unit> lVar = this.$onComplete;
            this.label = 1;
            serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2 = this;
            try {
                if (BuyKt.buy(pageViewState, factory, buyParams, externalStoreDetail, lVar, serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2) == aVar) {
                    return aVar;
                }
                serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2.$page.isLoading().setValue(Boolean.FALSE);
                return Unit.f62964a;
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2.$page.isLoading().setValue(Boolean.FALSE);
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2 = this;
        }
    }
}
