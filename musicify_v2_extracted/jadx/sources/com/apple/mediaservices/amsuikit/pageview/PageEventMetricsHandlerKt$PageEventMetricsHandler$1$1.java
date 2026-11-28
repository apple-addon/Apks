package com.apple.mediaservices.amsuikit.pageview;

import Nj.G;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amsuikit.AMSUIMetricsEvent;
import gk.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1", f = "PageEventMetricsHandler.kt", l = {}, m = "invokeSuspend")
public final class PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1 extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {
    final /* synthetic */ p308oi.l<z, Unit> $builderAction;
    final /* synthetic */ InterfaceC7000t0<Boolean> $didAppearState;
    final /* synthetic */ AMSAnyMap $metricsOverlay;
    final /* synthetic */ PageViewState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1(InterfaceC7000t0<Boolean> interfaceC7000t0, PageViewState pageViewState, AMSAnyMap aMSAnyMap, p308oi.l<? super z, Unit> lVar, Continuation<? super PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1> continuation) {
        super(2, continuation);
        this.$didAppearState = interfaceC7000t0;
        this.$state = pageViewState;
        this.$metricsOverlay = aMSAnyMap;
        this.$builderAction = lVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1(this.$didAppearState, this.$state, this.$metricsOverlay, this.$builderAction, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        if (this.$didAppearState.getValue().booleanValue()) {
            return Unit.f62964a;
        }
        this.$didAppearState.setValue(Boolean.TRUE);
        p308oi.l<AMSUIMetricsEvent, Unit> onMetricsEvent$AMSUIKit_release = this.$state.getOnMetricsEvent$AMSUIKit_release();
        if (onMetricsEvent$AMSUIKit_release == null) {
            return Unit.f62964a;
        }
        onMetricsEvent$AMSUIKit_release.invoke(new AMSUIMetricsEvent.Page(this.$metricsOverlay, this.$builderAction));
        return Unit.f62964a;
    }
}
