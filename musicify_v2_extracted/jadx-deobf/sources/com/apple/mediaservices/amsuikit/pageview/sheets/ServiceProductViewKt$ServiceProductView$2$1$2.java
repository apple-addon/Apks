package com.apple.mediaservices.amsuikit.pageview.sheets;

import ai.C8541r;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ServiceProductView$2$1$2", m24904f = "ServiceProductView.kt", m24905l = {111}, m24906m = "invokeSuspend")
public final class ServiceProductViewKt$ServiceProductView$2$1$2 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ PageViewContents.DisplayPage.ServiceProduct.Action $action;
    final /* synthetic */ InterfaceC21233l<PageViewContents.DisplayPage.ServiceProduct.Action.Transacting, PageViewFinanceHandler.Factory> $makeHandlerFactory;
    final /* synthetic */ InterfaceC21233l<PageViewResult, Unit> $onComplete;
    final /* synthetic */ PageViewContents.DisplayPage.ServiceProduct $serviceProduct;
    final /* synthetic */ PageViewState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ServiceProductViewKt$ServiceProductView$2$1$2(PageViewState pageViewState, PageViewContents.DisplayPage.ServiceProduct.Action action, InterfaceC21233l<? super PageViewContents.DisplayPage.ServiceProduct.Action.Transacting, PageViewFinanceHandler.Factory> interfaceC21233l, InterfaceC21233l<? super PageViewResult, Unit> interfaceC21233l2, PageViewContents.DisplayPage.ServiceProduct serviceProduct, Continuation<? super ServiceProductViewKt$ServiceProductView$2$1$2> continuation) {
        super(2, continuation);
        this.$state = pageViewState;
        this.$action = action;
        this.$makeHandlerFactory = interfaceC21233l;
        this.$onComplete = interfaceC21233l2;
        this.$serviceProduct = serviceProduct;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ServiceProductViewKt$ServiceProductView$2$1$2(this.$state, this.$action, this.$makeHandlerFactory, this.$onComplete, this.$serviceProduct, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((ServiceProductViewKt$ServiceProductView$2$1$2) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                PageViewState pageViewState = this.$state;
                PageViewContents.DisplayPage.ServiceProduct.Action.Transacting transacting = (PageViewContents.DisplayPage.ServiceProduct.Action.Transacting) this.$action;
                InterfaceC21233l<PageViewContents.DisplayPage.ServiceProduct.Action.Transacting, PageViewFinanceHandler.Factory> interfaceC21233l = this.$makeHandlerFactory;
                InterfaceC21233l<PageViewResult, Unit> interfaceC21233l2 = this.$onComplete;
                this.label = 1;
                if (ServiceProductViewKt.perform(pageViewState, transacting, interfaceC21233l, interfaceC21233l2, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
        } catch (ChannelLinkError unused) {
        } finally {
            this.$serviceProduct.getLoadingAction().setValue(null);
        }
        return Unit.f64582a;
    }
}
