package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.android.music.common.views.C12097N0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.C13449BR;
import com.apple.applemediaservices.amsuikit.C15686R;
import com.apple.mediaservices.amskit.metrics.MetricsEventKeys;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.controls.PhoneNumberFieldKt;
import com.apple.mediaservices.amsuikit.pageview.controls.SMSInputKt;
import com.apple.mediaservices.amsuikit.pageview.controls.SMSScaffoldKt;
import com.apple.mediaservices.amsuikit.pageview.controls.UpsellInformationLockupKt;
import com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError;
import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p089E1.C0953M;
import p151H0.C1853i;
import p214K1.C3076h;
import p234L0.C3411d;
import p279N5.C3863S;
import p292Nj.C4101g;
import p293O.C4254u;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5066l;
import p377S.C5589f1;
import p377S.InterfaceC5512A;
import p558b0.C9629Q;
import p558b0.C9635S0;
import p558b0.InterfaceC9632R0;
import p660gk.C18831z;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21436c1;
import p920w0.C23995S5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u001aI\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001aK\u0010\f\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\f\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0017\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a²\u0006\u000e\u0010\u0019\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;", "sendSMS", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;", "", "onContinue", "Lkotlin/Function0;", "onDismissRequest", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "handlerFactory", SendSMSViewKt.TAG, "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lz0/n;I)V", "", "carrierName", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;", "error", "", "isLoading", "(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;ZLoi/a;Loi/l;Lz0/n;I)V", "SendSMSViewPreview", "(Lz0/n;I)V", "TAG", "Ljava/lang/String;", "phoneNumber", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SendSMSViewKt {
    private static final String TAG = "SendSMSView";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt$SendSMSView$6 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C160706 implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ String $carrierName;
        final /* synthetic */ ChannelLinkError $error;
        final /* synthetic */ boolean $isLoading;
        final /* synthetic */ InterfaceC21233l<String, Unit> $onContinue;
        final /* synthetic */ InterfaceC25623t0<String> $phoneNumber$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        public C160706(String str, boolean z10, ChannelLinkError channelLinkError, InterfaceC21233l<? super String, Unit> interfaceC21233l, InterfaceC25623t0<String> interfaceC25623t0) {
            this.$carrierName = str;
            this.$isLoading = z10;
            this.$error = channelLinkError;
            this.$onContinue = interfaceC21233l;
            this.$phoneNumber$delegate = interfaceC25623t0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC21233l interfaceC21233l, InterfaceC25623t0 interfaceC25623t0, InterfaceC9632R0 KeyboardActions) {
            C19981l.m26525g(KeyboardActions, "$this$KeyboardActions");
            interfaceC21233l.invoke(SendSMSViewKt.SendSMSView$lambda$8(interfaceC25623t0));
            return Unit.f64582a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(InterfaceC25623t0 interfaceC25623t0, String it) {
            C19981l.m26525g(it, "it");
            SendSMSViewKt.SendSMSView$lambda$9(interfaceC25623t0, it);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21238q
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC5512A, interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC5512A SMSScaffold, InterfaceC25604n interfaceC25604n, int i10) {
            int i11;
            C19981l.m26525g(SMSScaffold, "$this$SMSScaffold");
            if ((i10 & 6) == 0) {
                i11 = i10 | (interfaceC25604n.mo31809O(SMSScaffold) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            UpsellInformationLockupKt.m32680UpsellInformationLockupTitle8iNrtrE(SMSScaffold, C4303q.m6520s(interfaceC25604n, C15686R.string.verify_phone_number_title), 0, interfaceC25604n, i11 & 14, 2);
            String strM6519r = C4303q.m6519r(C15686R.string.verify_phone_number_description, new Object[]{this.$carrierName}, interfaceC25604n);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C23995S5.m30325b(strM6519r, C5589f1.m8194e(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC25604n, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, null, interfaceC25604n, 48, 0, 261112);
            String strSendSMSView$lambda$8 = SendSMSViewKt.SendSMSView$lambda$8(this.$phoneNumber$delegate);
            boolean z10 = !this.$isLoading;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C21436c1.m28181a(aVar, "phone-number-input"), 1.0f);
            boolean z11 = this.$error != null;
            String strM6520s = C4303q.m6520s(interfaceC25604n, C15686R.string.phone_number_input_placeholder);
            interfaceC25604n.mo31810P(-1633490746);
            boolean zMo31809O = interfaceC25604n.mo31809O(this.$onContinue) | interfaceC25604n.mo31809O(this.$phoneNumber$delegate);
            final InterfaceC21233l<String, Unit> interfaceC21233l = this.$onContinue;
            final InterfaceC25623t0<String> interfaceC25623t0 = this.$phoneNumber$delegate;
            Object objMo31795A = interfaceC25604n.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.p
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        return SendSMSViewKt.C160706.invoke$lambda$1$lambda$0(interfaceC21233l, interfaceC25623t0, (InterfaceC9632R0) obj);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            C9635S0 c9635s0 = new C9635S0((InterfaceC21233l) objMo31795A, null, null, null, null, 62);
            interfaceC25604n.mo31810P(5004770);
            boolean zMo31809O2 = interfaceC25604n.mo31809O(this.$phoneNumber$delegate);
            final InterfaceC25623t0<String> interfaceC25623t1 = this.$phoneNumber$delegate;
            Object objMo31795A2 = interfaceC25604n.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.q
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        return SendSMSViewKt.C160706.invoke$lambda$3$lambda$2(interfaceC25623t1, (String) obj);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A2);
            }
            interfaceC25604n.mo31804J();
            PhoneNumberFieldKt.PhoneNumberField(strSendSMSView$lambda$8, interfaceC4280iM8194e, z10, strM6520s, z11, c9635s0, (InterfaceC21233l) objMo31795A2, interfaceC25604n, 48, 0);
            ChannelLinkError channelLinkError = this.$error;
            interfaceC25604n.mo31810P(-2096596687);
            String localizedErrorMessage = channelLinkError == null ? null : channelLinkError.getLocalizedErrorMessage(interfaceC25604n, 0);
            interfaceC25604n.mo31804J();
            SMSInputKt.SMSInputError(localizedErrorMessage, C21436c1.m28181a(aVar, "send-sms-error-message"), interfaceC25604n, 48);
        }
    }

    public static final void SendSMSView(final PageViewState state, final PageViewContents.DisplayPage.SendSMS sendSMS, final InterfaceC21233l<? super PageViewContents.DisplayPage.VerifySMS, Unit> onContinue, final InterfaceC21222a<Unit> onDismissRequest, final PageViewFinanceHandler.Factory handlerFactory, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C19981l.m26525g(state, "state");
        C19981l.m26525g(sendSMS, "sendSMS");
        C19981l.m26525g(onContinue, "onContinue");
        C19981l.m26525g(onDismissRequest, "onDismissRequest");
        C19981l.m26525g(handlerFactory, "handlerFactory");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1169460295);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(state) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(sendSMS) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onContinue) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onDismissRequest) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(handlerFactory) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i12 = i11;
        if ((i12 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC25623t0<Boolean> didAppear = sendSMS.getDidAppear();
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C4254u(3);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            PageEventMetricsHandlerKt.PageEventMetricsHandler(state, didAppear, null, (InterfaceC21233l) objMo31795A, c25613qMo31819i, (i12 & 14) | 3072, 4);
            String carrierName = sendSMS.getCarrierName();
            ChannelLinkError value = sendSMS.getError().getValue();
            boolean zBooleanValue = sendSMS.isLoading().getValue().booleanValue();
            c25613qMo31819i.mo31810P(-1224400529);
            boolean zMo31797C = c25613qMo31819i.mo31797C(state) | ((i12 & 112) == 32) | c25613qMo31819i.mo31797C(handlerFactory) | ((i12 & 896) == 256);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.l
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        return SendSMSViewKt.SendSMSView$lambda$4$lambda$3(state, sendSMS, handlerFactory, onContinue, (String) obj);
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            SendSMSView(carrierName, value, zBooleanValue, onDismissRequest, (InterfaceC21233l<? super String, Unit>) objMo31795A2, c25613qMo31819i, i12 & 7168);
            c25613qMo31819i = c25613qMo31819i;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.m
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return SendSMSViewKt.SendSMSView$lambda$5(state, sendSMS, onContinue, onDismissRequest, handlerFactory, i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendSMSView$lambda$1$lambda$0(C18831z PageEventMetricsHandler) {
        C19981l.m26525g(PageEventMetricsHandler, "$this$PageEventMetricsHandler");
        MetricsEventKeys metricsEventKeys = MetricsEventKeys.INSTANCE;
        C0953M.m1676q(PageEventMetricsHandler, metricsEventKeys.getPageContext(), "transient");
        C0953M.m1676q(PageEventMetricsHandler, metricsEventKeys.getPageIdentifier(), "CarrierPhoneNumberLink");
        C0953M.m1676q(PageEventMetricsHandler, metricsEventKeys.getPageType(), "account");
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendSMSView$lambda$11$lambda$10(InterfaceC21222a interfaceC21222a) {
        interfaceC21222a.invoke();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendSMSView$lambda$13$lambda$12(InterfaceC21233l interfaceC21233l, InterfaceC25623t0 interfaceC25623t0) {
        interfaceC21233l.invoke(SendSMSView$lambda$8(interfaceC25623t0));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendSMSView$lambda$14(String str, ChannelLinkError channelLinkError, boolean z10, InterfaceC21222a interfaceC21222a, InterfaceC21233l interfaceC21233l, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        SendSMSView(str, channelLinkError, z10, (InterfaceC21222a<Unit>) interfaceC21222a, (InterfaceC21233l<? super String, Unit>) interfaceC21233l, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendSMSView$lambda$4$lambda$3(PageViewState pageViewState, PageViewContents.DisplayPage.SendSMS sendSMS, PageViewFinanceHandler.Factory factory, InterfaceC21233l interfaceC21233l, String phoneNumber) {
        C19981l.m26525g(phoneNumber, "phoneNumber");
        PageViewState.handleClickMetricsEvent$AMSUIKit_release$default(pageViewState, null, new C12097N0(3), 1, null);
        C4101g.m6221c(pageViewState.getScope$AMSUIKit_release(), null, null, new SendSMSViewKt$SendSMSView$2$1$2(sendSMS, pageViewState, phoneNumber, factory, interfaceC21233l, null), 3);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendSMSView$lambda$4$lambda$3$lambda$2(C18831z handleClickMetricsEvent) {
        C19981l.m26525g(handleClickMetricsEvent, "$this$handleClickMetricsEvent");
        MetricsEventKeys metricsEventKeys = MetricsEventKeys.INSTANCE;
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getActionType(), "navigate");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getPageContext(), "transient");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getPageIdentifier(), "CarrierPhoneNumberLink");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getPageType(), "account");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getTargetIdentifier(), "Continue");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getTargetType(), EnumC13331b.ACTION_CONTEXT_BUTTON);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendSMSView$lambda$5(PageViewState pageViewState, PageViewContents.DisplayPage.SendSMS sendSMS, InterfaceC21233l interfaceC21233l, InterfaceC21222a interfaceC21222a, PageViewFinanceHandler.Factory factory, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        SendSMSView(pageViewState, sendSMS, (InterfaceC21233l<? super PageViewContents.DisplayPage.VerifySMS, Unit>) interfaceC21233l, (InterfaceC21222a<Unit>) interfaceC21222a, factory, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC25623t0 SendSMSView$lambda$7$lambda$6() {
        return C0558f.m1093h("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SendSMSView$lambda$8(InterfaceC25623t0<String> interfaceC25623t0) {
        return interfaceC25623t0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SendSMSView$lambda$9(InterfaceC25623t0<String> interfaceC25623t0, String str) {
        interfaceC25623t0.setValue(str);
    }

    private static final void SendSMSViewPreview(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1937656906);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$SendSMSViewKt.INSTANCE.m32683getLambda$506272398$AMSUIKit_release(), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.n
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return SendSMSViewKt.SendSMSViewPreview$lambda$15(i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendSMSViewPreview$lambda$15(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        SendSMSViewPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SendSMSView(final String str, final ChannelLinkError channelLinkError, final boolean z10, final InterfaceC21222a<Unit> interfaceC21222a, final InterfaceC21233l<? super String, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        String str2;
        int i11;
        boolean z11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-697451031);
        if ((i10 & 6) == 0) {
            str2 = str;
            i11 = (c25613qMo31819i.mo31809O(str2) ? 4 : 2) | i10;
        } else {
            str2 = str;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(channelLinkError) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            z11 = z10;
            i11 |= c25613qMo31819i.mo31813c(z11) ? 256 : 128;
        } else {
            z11 = z10;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 16384 : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Object[] objArr = new Object[0];
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C5066l(5);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 48);
            c25613qMo31819i.mo31810P(5004770);
            boolean z12 = (i11 & 7168) == 2048;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C3863S(interfaceC21222a, 9);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM28181a = C21436c1.m28181a(aVar, TAG);
            InterfaceC4280i interfaceC4280iM28181a2 = C21436c1.m28181a(aVar, "phone-number-continue");
            c25613qMo31819i.mo31810P(-1633490746);
            boolean zMo31809O = ((i11 & 57344) == 16384) | c25613qMo31819i.mo31809O(interfaceC25623t0);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A3 == c26305a) {
                objMo31795A3 = new C9629Q(interfaceC21233l, 2, interfaceC25623t0);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            SMSScaffoldKt.SMSScaffold(interfaceC21222a2, interfaceC4280iM28181a, interfaceC4280iM28181a2, (InterfaceC21222a) objMo31795A3, z10, true, C1853i.m3073c(391113943, true, new C160706(str2, z11, channelLinkError, interfaceC21233l, interfaceC25623t0), c25613qMo31819i), c25613qMo31819i, ((i11 << 6) & 57344) | 1769904, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.o
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    InterfaceC21233l interfaceC21233l2 = interfaceC21233l;
                    int i12 = i10;
                    return SendSMSViewKt.SendSMSView$lambda$14(str, channelLinkError, z10, interfaceC21222a, interfaceC21233l2, i12, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }
}
