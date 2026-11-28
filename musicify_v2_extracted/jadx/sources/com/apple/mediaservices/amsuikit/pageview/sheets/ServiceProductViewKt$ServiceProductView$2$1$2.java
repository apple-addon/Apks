package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ServiceProductView$2$1$2", f = "ServiceProductView.kt", l = {111}, m = "invokeSuspend")
public final class ServiceProductViewKt$ServiceProductView$2$1$2 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
    final /* synthetic */ PageViewContents.DisplayPage.ServiceProduct.Action $action;
    final /* synthetic */ p308oi.l<PageViewContents.DisplayPage.ServiceProduct.Action.Transacting, PageViewFinanceHandler.Factory> $makeHandlerFactory;
    final /* synthetic */ p308oi.l<PageViewResult, Unit> $onComplete;
    final /* synthetic */ PageViewContents.DisplayPage.ServiceProduct $serviceProduct;
    final /* synthetic */ PageViewState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ServiceProductViewKt$ServiceProductView$2$1$2(PageViewState pageViewState, PageViewContents.DisplayPage.ServiceProduct.Action action, p308oi.l<? super PageViewContents.DisplayPage.ServiceProduct.Action.Transacting, PageViewFinanceHandler.Factory> lVar, p308oi.l<? super PageViewResult, Unit> lVar2, PageViewContents.DisplayPage.ServiceProduct serviceProduct, Continuation<? super ServiceProductViewKt$ServiceProductView$2$1$2> continuation) {
        super(2, continuation);
        this.$state = pageViewState;
        this.$action = action;
        this.$makeHandlerFactory = lVar;
        this.$onComplete = lVar2;
        this.$serviceProduct = serviceProduct;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ServiceProductViewKt$ServiceProductView$2$1$2(this.$state, this.$action, this.$makeHandlerFactory, this.$onComplete, this.$serviceProduct, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((ServiceProductViewKt$ServiceProductView$2$1$2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                PageViewState pageViewState = this.$state;
                PageViewContents.DisplayPage.ServiceProduct.Action.Transacting transacting = (PageViewContents.DisplayPage.ServiceProduct.Action.Transacting) this.$action;
                p308oi.l<PageViewContents.DisplayPage.ServiceProduct.Action.Transacting, PageViewFinanceHandler.Factory> lVar = this.$makeHandlerFactory;
                p308oi.l<PageViewResult, Unit> lVar2 = this.$onComplete;
                this.label = 1;
                if (ServiceProductViewKt.perform(pageViewState, transacting, lVar, lVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
        } catch (ChannelLinkError unused) {
        } finally {
            this.$serviceProduct.getLoadingAction().setValue(null);
        }
        return Unit.f62964a;
    }
}
