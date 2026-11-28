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
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt$SendSMSView$2$1$2", m24904f = "SendSMSView.kt", m24905l = {71}, m24906m = "invokeSuspend")
public final class SendSMSViewKt$SendSMSView$2$1$2 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ PageViewFinanceHandler.Factory $handlerFactory;
    final /* synthetic */ InterfaceC21233l<PageViewContents.DisplayPage.VerifySMS, Unit> $onContinue;
    final /* synthetic */ String $phoneNumber;
    final /* synthetic */ PageViewContents.DisplayPage.SendSMS $sendSMS;
    final /* synthetic */ PageViewState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SendSMSViewKt$SendSMSView$2$1$2(PageViewContents.DisplayPage.SendSMS sendSMS, PageViewState pageViewState, String str, PageViewFinanceHandler.Factory factory, InterfaceC21233l<? super PageViewContents.DisplayPage.VerifySMS, Unit> interfaceC21233l, Continuation<? super SendSMSViewKt$SendSMSView$2$1$2> continuation) {
        super(2, continuation);
        this.$sendSMS = sendSMS;
        this.$state = pageViewState;
        this.$phoneNumber = str;
        this.$handlerFactory = factory;
        this.$onContinue = interfaceC21233l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SendSMSViewKt$SendSMSView$2$1$2(this.$sendSMS, this.$state, this.$phoneNumber, this.$handlerFactory, this.$onContinue, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((SendSMSViewKt$SendSMSView$2$1$2) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        SendSMSViewKt$SendSMSView$2$1$2 sendSMSViewKt$SendSMSView$2$1$2;
        Throwable th2;
        ChannelLinkError channelLinkError;
        InterfaceC25623t0<Boolean> interfaceC25623t0IsLoading;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.$sendSMS.isLoading().setValue(Boolean.TRUE);
            try {
                PageViewState pageViewState = this.$state;
                String str = this.$phoneNumber;
                String productCode = this.$sendSMS.getProductCode();
                String carrier = this.$sendSMS.getCarrier();
                String carrierName = this.$sendSMS.getCarrierName();
                PageViewFinanceHandler.Factory factory = this.$handlerFactory;
                this.label = 1;
                sendSMSViewKt$SendSMSView$2$1$2 = this;
                try {
                    try {
                        obj = SMSVerificationKt.sendSMS$default(pageViewState, str, productCode, carrier, carrierName, factory, null, sendSMSViewKt$SendSMSView$2$1$2, 32, null);
                        if (obj == enumC18475a) {
                            return enumC18475a;
                        }
                    } catch (ChannelLinkError e10) {
                        e = e10;
                        channelLinkError = e;
                        sendSMSViewKt$SendSMSView$2$1$2.$sendSMS.getError().setValue(channelLinkError);
                        interfaceC25623t0IsLoading = sendSMSViewKt$SendSMSView$2$1$2.$sendSMS.isLoading();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th2 = th;
                    sendSMSViewKt$SendSMSView$2$1$2.$sendSMS.isLoading().setValue(Boolean.FALSE);
                    throw th2;
                }
            } catch (ChannelLinkError e11) {
                e = e11;
                sendSMSViewKt$SendSMSView$2$1$2 = this;
                channelLinkError = e;
                sendSMSViewKt$SendSMSView$2$1$2.$sendSMS.getError().setValue(channelLinkError);
                interfaceC25623t0IsLoading = sendSMSViewKt$SendSMSView$2$1$2.$sendSMS.isLoading();
            } catch (Throwable th4) {
                th = th4;
                sendSMSViewKt$SendSMSView$2$1$2 = this;
                th2 = th;
                sendSMSViewKt$SendSMSView$2$1$2.$sendSMS.isLoading().setValue(Boolean.FALSE);
                throw th2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                C8541r.m11034b(obj);
                sendSMSViewKt$SendSMSView$2$1$2 = this;
            } catch (ChannelLinkError e12) {
                channelLinkError = e12;
                sendSMSViewKt$SendSMSView$2$1$2 = this;
                sendSMSViewKt$SendSMSView$2$1$2.$sendSMS.getError().setValue(channelLinkError);
                interfaceC25623t0IsLoading = sendSMSViewKt$SendSMSView$2$1$2.$sendSMS.isLoading();
            } catch (Throwable th5) {
                th2 = th5;
                sendSMSViewKt$SendSMSView$2$1$2 = this;
                sendSMSViewKt$SendSMSView$2$1$2.$sendSMS.isLoading().setValue(Boolean.FALSE);
                throw th2;
            }
        }
        sendSMSViewKt$SendSMSView$2$1$2.$onContinue.invoke((PageViewContents.DisplayPage.VerifySMS) obj);
        interfaceC25623t0IsLoading = sendSMSViewKt$SendSMSView$2$1$2.$sendSMS.isLoading();
        interfaceC25623t0IsLoading.setValue(Boolean.FALSE);
        return Unit.f64582a;
    }
}
