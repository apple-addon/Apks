package com.apple.mediaservices.amsuikit.pageview.authentication;

import Nj.N;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3", f = "LoudAuthentication.kt", l = {112}, m = "invokeSuspend")
public final class LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3 extends i implements p<PageViewResult, Continuation<? super Unit>, Object> {
    final /* synthetic */ N<Unit> $resultHandled;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3(N<Unit> n10, Continuation<? super LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3> continuation) {
        super(2, continuation);
        this.$resultHandled = n10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3(this.$resultHandled, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(PageViewResult pageViewResult, Continuation<? super Unit> continuation) {
        return ((LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3) create(pageViewResult, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            r.b(obj);
            N<Unit> n10 = this.$resultHandled;
            this.label = 1;
            if (n10.l(this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
