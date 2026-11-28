package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError;
import com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$3$1$2", f = "VerifySMSView.kt", l = {103}, m = "invokeSuspend")
public final class VerifySMSViewKt$VerifyView$3$1$2 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
    final /* synthetic */ PageViewFinanceHandler.Factory $handlerFactory;
    final /* synthetic */ p308oi.l<PageViewContents.DisplayPage.VerifySMS, Unit> $onRequestNewCode;
    final /* synthetic */ PageViewState $state;
    final /* synthetic */ PageViewContents.DisplayPage.VerifySMS $verifySMS;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VerifySMSViewKt$VerifyView$3$1$2(PageViewState pageViewState, PageViewContents.DisplayPage.VerifySMS verifySMS, PageViewFinanceHandler.Factory factory, p308oi.l<? super PageViewContents.DisplayPage.VerifySMS, Unit> lVar, Continuation<? super VerifySMSViewKt$VerifyView$3$1$2> continuation) {
        super(2, continuation);
        this.$state = pageViewState;
        this.$verifySMS = verifySMS;
        this.$handlerFactory = factory;
        this.$onRequestNewCode = lVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VerifySMSViewKt$VerifyView$3$1$2(this.$state, this.$verifySMS, this.$handlerFactory, this.$onRequestNewCode, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((VerifySMSViewKt$VerifyView$3$1$2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th2;
        VerifySMSViewKt$VerifyView$3$1$2 verifySMSViewKt$VerifyView$3$1$2;
        ChannelLinkError channelLinkError;
        InterfaceC7000t0<Boolean> interfaceC7000t0IsResendCodeLoading;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                try {
                    PageViewState pageViewState = this.$state;
                    String msisdn = this.$verifySMS.getMsisdn();
                    String productCode = this.$verifySMS.getProductCode();
                    String carrier = this.$verifySMS.getCarrier();
                    String carrierName = this.$verifySMS.getCarrierName();
                    PageViewFinanceHandler.Factory factory = this.$handlerFactory;
                    String sessionId = this.$verifySMS.getSessionId();
                    this.label = 1;
                    verifySMSViewKt$VerifyView$3$1$2 = this;
                    try {
                        obj = SMSVerificationKt.sendSMS(pageViewState, msisdn, productCode, carrier, carrierName, factory, sessionId, verifySMSViewKt$VerifyView$3$1$2);
                        if (obj == aVar) {
                            return aVar;
                        }
                    } catch (ChannelLinkError e10) {
                        e = e10;
                        channelLinkError = e;
                        verifySMSViewKt$VerifyView$3$1$2.$verifySMS.getError().setValue(channelLinkError);
                        interfaceC7000t0IsResendCodeLoading = verifySMSViewKt$VerifyView$3$1$2.$verifySMS.isResendCodeLoading();
                    }
                } catch (ChannelLinkError e11) {
                    e = e11;
                    verifySMSViewKt$VerifyView$3$1$2 = this;
                    channelLinkError = e;
                    verifySMSViewKt$VerifyView$3$1$2.$verifySMS.getError().setValue(channelLinkError);
                    interfaceC7000t0IsResendCodeLoading = verifySMSViewKt$VerifyView$3$1$2.$verifySMS.isResendCodeLoading();
                } catch (Throwable th3) {
                    th = th3;
                    th2 = th;
                    this.$verifySMS.isResendCodeLoading().setValue(Boolean.FALSE);
                    throw th2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    p020ai.r.b(obj);
                    verifySMSViewKt$VerifyView$3$1$2 = this;
                } catch (ChannelLinkError e12) {
                    channelLinkError = e12;
                    verifySMSViewKt$VerifyView$3$1$2 = this;
                    verifySMSViewKt$VerifyView$3$1$2.$verifySMS.getError().setValue(channelLinkError);
                    interfaceC7000t0IsResendCodeLoading = verifySMSViewKt$VerifyView$3$1$2.$verifySMS.isResendCodeLoading();
                } catch (Throwable th4) {
                    th2 = th4;
                    this.$verifySMS.isResendCodeLoading().setValue(Boolean.FALSE);
                    throw th2;
                }
            }
            verifySMSViewKt$VerifyView$3$1$2.$onRequestNewCode.invoke((PageViewContents.DisplayPage.VerifySMS) obj);
            interfaceC7000t0IsResendCodeLoading = verifySMSViewKt$VerifyView$3$1$2.$verifySMS.isResendCodeLoading();
            interfaceC7000t0IsResendCodeLoading.setValue(Boolean.FALSE);
            return Unit.f62964a;
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
