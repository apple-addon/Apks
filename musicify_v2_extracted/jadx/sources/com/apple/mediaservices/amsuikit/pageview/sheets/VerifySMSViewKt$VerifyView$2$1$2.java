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
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$2$1$2", f = "VerifySMSView.kt", l = {77}, m = "invokeSuspend")
public final class VerifySMSViewKt$VerifyView$2$1$2 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
    final /* synthetic */ PageViewFinanceHandler.Factory $handlerFactory;
    final /* synthetic */ p308oi.a<Unit> $onClose;
    final /* synthetic */ PageViewState $state;
    final /* synthetic */ String $verificationCode;
    final /* synthetic */ PageViewContents.DisplayPage.VerifySMS $verifySMS;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifySMSViewKt$VerifyView$2$1$2(PageViewState pageViewState, String str, PageViewContents.DisplayPage.VerifySMS verifySMS, PageViewFinanceHandler.Factory factory, p308oi.a<Unit> aVar, Continuation<? super VerifySMSViewKt$VerifyView$2$1$2> continuation) {
        super(2, continuation);
        this.$state = pageViewState;
        this.$verificationCode = str;
        this.$verifySMS = verifySMS;
        this.$handlerFactory = factory;
        this.$onClose = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VerifySMSViewKt$VerifyView$2$1$2(this.$state, this.$verificationCode, this.$verifySMS, this.$handlerFactory, this.$onClose, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((VerifySMSViewKt$VerifyView$2$1$2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC7000t0<Boolean> interfaceC7000t0IsContinueLoading;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        try {
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    PageViewState pageViewState = this.$state;
                    String str = this.$verificationCode;
                    PageViewContents.DisplayPage.VerifySMS verifySMS = this.$verifySMS;
                    PageViewFinanceHandler.Factory factory = this.$handlerFactory;
                    this.label = 1;
                    if (SMSVerificationKt.verifySMS(pageViewState, str, verifySMS, factory, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                this.$onClose.invoke();
                interfaceC7000t0IsContinueLoading = this.$verifySMS.isContinueLoading();
            } catch (ChannelLinkError e10) {
                this.$verifySMS.getError().setValue(e10);
                interfaceC7000t0IsContinueLoading = this.$verifySMS.isContinueLoading();
            }
            interfaceC7000t0IsContinueLoading.setValue(Boolean.FALSE);
            return Unit.f62964a;
        } catch (Throwable th2) {
            this.$verifySMS.isContinueLoading().setValue(Boolean.FALSE);
            throw th2;
        }
    }
}
