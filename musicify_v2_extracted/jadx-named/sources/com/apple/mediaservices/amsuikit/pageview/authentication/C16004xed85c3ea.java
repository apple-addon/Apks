package com.apple.mediaservices.amsuikit.pageview.authentication;

import ai.C8541r;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4066N;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m26487d2 = {"<anonymous>", "", "it", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3", m24904f = "LoudAuthentication.kt", m24905l = {112}, m24906m = "invokeSuspend")
public final class C16004xed85c3ea extends AbstractC18781i implements InterfaceC21237p<PageViewResult, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC4066N<Unit> $resultHandled;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16004xed85c3ea(InterfaceC4066N<Unit> interfaceC4066N, Continuation<? super C16004xed85c3ea> continuation) {
        super(2, continuation);
        this.$resultHandled = interfaceC4066N;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C16004xed85c3ea(this.$resultHandled, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(PageViewResult pageViewResult, Continuation<? super Unit> continuation) {
        return ((C16004xed85c3ea) create(pageViewResult, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4066N<Unit> interfaceC4066N = this.$resultHandled;
            this.label = 1;
            if (interfaceC4066N.mo6171l(this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
