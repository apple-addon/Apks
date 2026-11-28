package com.apple.mediaservices.amsuikit.pageview;

import ai.C8541r;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amsuikit.AMSUIMetricsEvent;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p660gk.C18831z;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1", m24904f = "PageEventMetricsHandler.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC21233l<C18831z, Unit> $builderAction;
    final /* synthetic */ InterfaceC25623t0<Boolean> $didAppearState;
    final /* synthetic */ AMSAnyMap $metricsOverlay;
    final /* synthetic */ PageViewState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1(InterfaceC25623t0<Boolean> interfaceC25623t0, PageViewState pageViewState, AMSAnyMap aMSAnyMap, InterfaceC21233l<? super C18831z, Unit> interfaceC21233l, Continuation<? super PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1> continuation) {
        super(2, continuation);
        this.$didAppearState = interfaceC25623t0;
        this.$state = pageViewState;
        this.$metricsOverlay = aMSAnyMap;
        this.$builderAction = interfaceC21233l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1(this.$didAppearState, this.$state, this.$metricsOverlay, this.$builderAction, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        if (this.$didAppearState.getValue().booleanValue()) {
            return Unit.f64582a;
        }
        this.$didAppearState.setValue(Boolean.TRUE);
        InterfaceC21233l<AMSUIMetricsEvent, Unit> onMetricsEvent$AMSUIKit_release = this.$state.getOnMetricsEvent$AMSUIKit_release();
        if (onMetricsEvent$AMSUIKit_release == null) {
            return Unit.f64582a;
        }
        onMetricsEvent$AMSUIKit_release.invoke(new AMSUIMetricsEvent.Page(this.$metricsOverlay, this.$builderAction));
        return Unit.f64582a;
    }
}
