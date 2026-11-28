package com.apple.mediaservices.amsuikit.pageview.sheets;

import ai.C8541r;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError;
import com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$2$1$2", m24904f = "VerifySMSView.kt", m24905l = {77}, m24906m = "invokeSuspend")
public final class VerifySMSViewKt$VerifyView$2$1$2 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ PageViewFinanceHandler.Factory $handlerFactory;
    final /* synthetic */ InterfaceC21222a<Unit> $onClose;
    final /* synthetic */ PageViewState $state;
    final /* synthetic */ String $verificationCode;
    final /* synthetic */ PageViewContents.DisplayPage.VerifySMS $verifySMS;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifySMSViewKt$VerifyView$2$1$2(PageViewState pageViewState, String str, PageViewContents.DisplayPage.VerifySMS verifySMS, PageViewFinanceHandler.Factory factory, InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super VerifySMSViewKt$VerifyView$2$1$2> continuation) {
        super(2, continuation);
        this.$state = pageViewState;
        this.$verificationCode = str;
        this.$verifySMS = verifySMS;
        this.$handlerFactory = factory;
        this.$onClose = interfaceC21222a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VerifySMSViewKt$VerifyView$2$1$2(this.$state, this.$verificationCode, this.$verifySMS, this.$handlerFactory, this.$onClose, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((VerifySMSViewKt$VerifyView$2$1$2) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC25623t0<Boolean> interfaceC25623t0IsContinueLoading;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        try {
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    PageViewState pageViewState = this.$state;
                    String str = this.$verificationCode;
                    PageViewContents.DisplayPage.VerifySMS verifySMS = this.$verifySMS;
                    PageViewFinanceHandler.Factory factory = this.$handlerFactory;
                    this.label = 1;
                    if (SMSVerificationKt.verifySMS(pageViewState, str, verifySMS, factory, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                this.$onClose.invoke();
                interfaceC25623t0IsContinueLoading = this.$verifySMS.isContinueLoading();
            } catch (ChannelLinkError e10) {
                this.$verifySMS.getError().setValue(e10);
                interfaceC25623t0IsContinueLoading = this.$verifySMS.isContinueLoading();
            }
            interfaceC25623t0IsContinueLoading.setValue(Boolean.FALSE);
            return Unit.f64582a;
        } catch (Throwable th2) {
            this.$verifySMS.isContinueLoading().setValue(Boolean.FALSE);
            throw th2;
        }
    }
}
