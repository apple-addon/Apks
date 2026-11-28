package com.apple.mediaservices.amsuikit.pageview.sheets;

import ai.C8541r;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.purchase.ExternalStoreDetail;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt;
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
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2", m24904f = "ServiceMultiPlatterView.kt", m24905l = {95}, m24906m = "invokeSuspend")
public final class ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ PageViewFinanceHandler.Factory $handlerFactory;
    final /* synthetic */ InterfaceC21233l<PageViewResult, Unit> $onComplete;
    final /* synthetic */ PageViewContents.DisplayPage.ServiceMultiPlatter $page;
    final /* synthetic */ PageViewContents.DisplayPage.ServiceMultiPlatter.Plan $plan;
    final /* synthetic */ PageViewState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2(PageViewState pageViewState, PageViewFinanceHandler.Factory factory, PageViewContents.DisplayPage.ServiceMultiPlatter.Plan plan, InterfaceC21233l<? super PageViewResult, Unit> interfaceC21233l, PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, Continuation<? super ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2> continuation) {
        super(2, continuation);
        this.$state = pageViewState;
        this.$handlerFactory = factory;
        this.$plan = plan;
        this.$onComplete = interfaceC21233l;
        this.$page = serviceMultiPlatter;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2(this.$state, this.$handlerFactory, this.$plan, this.$onComplete, this.$page, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2 serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;
        Throwable th2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                C8541r.m11034b(obj);
                serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2 = this;
                serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2.$page.isLoading().setValue(Boolean.FALSE);
                return Unit.f64582a;
            } catch (Throwable th3) {
                th2 = th3;
                serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2 = this;
                serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2.$page.isLoading().setValue(Boolean.FALSE);
                throw th2;
            }
        }
        C8541r.m11034b(obj);
        try {
            PageViewState pageViewState = this.$state;
            PageViewFinanceHandler.Factory factory = this.$handlerFactory;
            AMSAnyMap buyParams = this.$plan.getBuyParams();
            ExternalStoreDetail externalStoreDetail = this.$plan.getExternalStoreDetail();
            InterfaceC21233l<PageViewResult, Unit> interfaceC21233l = this.$onComplete;
            this.label = 1;
            serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2 = this;
            try {
                if (BuyKt.buy(pageViewState, factory, buyParams, externalStoreDetail, interfaceC21233l, serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2) == enumC18475a) {
                    return enumC18475a;
                }
                serviceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2.$page.isLoading().setValue(Boolean.FALSE);
                return Unit.f64582a;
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
