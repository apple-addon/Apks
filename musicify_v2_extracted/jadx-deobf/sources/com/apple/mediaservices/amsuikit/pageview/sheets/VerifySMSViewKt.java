package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.C13449BR;
import com.apple.applemediaservices.amsuikit.C15686R;
import com.apple.mediaservices.amskit.metrics.MetricsEventKeys;
import com.apple.mediaservices.amsuikit.p588ui.components.ButtonLoadingState;
import com.apple.mediaservices.amsuikit.p588ui.components.ButtonStyle;
import com.apple.mediaservices.amsuikit.p588ui.components.LargeButtonKt;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.controls.AppleTextFieldColorsKt;
import com.apple.mediaservices.amsuikit.pageview.controls.C16017g;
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
import p170I.C2085W0;
import p170I.C2087X0;
import p170I.C2089Y0;
import p214K1.C3076h;
import p234L0.C3411d;
import p292Nj.C4101g;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p361R4.C5009f;
import p377S.C5589f1;
import p377S.InterfaceC5512A;
import p388Sa.C5803h;
import p558b0.C9635S0;
import p558b0.InterfaceC9632R0;
import p567b9.C9904y;
import p660gk.C18831z;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21436c1;
import p920w0.C23926I5;
import p920w0.C23995S5;
import p920w0.C24206u5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u001aW\u0010\f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001aW\u0010\f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\f\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019²\u0006\u000e\u0010\u0018\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;", "verifySMS", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lkotlin/Function0;", "", "onDismissRequest", "Lkotlin/Function1;", "onRequestNewCode", "onClose", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "handlerFactory", VerifySMSViewKt.TAG, "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lz0/n;I)V", "", "isContinueLoading", "isResendLoading", "", "onContinue", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;ZZLoi/l;Loi/a;Loi/a;Lz0/n;I)V", "VerifySMSPreview", "(Lz0/n;I)V", "TAG", "Ljava/lang/String;", "verificationCode", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class VerifySMSViewKt {
    private static final String TAG = "VerifyView";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$7 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C160757 implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ boolean $isContinueLoading;
        final /* synthetic */ boolean $isResendLoading;
        final /* synthetic */ InterfaceC21233l<String, Unit> $onContinue;
        final /* synthetic */ InterfaceC21222a<Unit> $onRequestNewCode;
        final /* synthetic */ InterfaceC25623t0<String> $verificationCode$delegate;
        final /* synthetic */ PageViewContents.DisplayPage.VerifySMS $verifySMS;

        /* JADX WARN: Multi-variable type inference failed */
        public C160757(PageViewContents.DisplayPage.VerifySMS verifySMS, boolean z10, boolean z11, InterfaceC21233l<? super String, Unit> interfaceC21233l, InterfaceC25623t0<String> interfaceC25623t0, InterfaceC21222a<Unit> interfaceC21222a) {
            this.$verifySMS = verifySMS;
            this.$isContinueLoading = z10;
            this.$isResendLoading = z11;
            this.$onContinue = interfaceC21233l;
            this.$verificationCode$delegate = interfaceC25623t0;
            this.$onRequestNewCode = interfaceC21222a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC21233l interfaceC21233l, InterfaceC25623t0 interfaceC25623t0, InterfaceC9632R0 KeyboardActions) {
            C19981l.m26525g(KeyboardActions, "$this$KeyboardActions");
            interfaceC21233l.invoke(VerifySMSViewKt.VerifyView$lambda$11(interfaceC25623t0));
            return Unit.f64582a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(InterfaceC25623t0 interfaceC25623t0, String it) {
            C19981l.m26525g(it, "it");
            VerifySMSViewKt.VerifyView$lambda$12(interfaceC25623t0, it);
            return Unit.f64582a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(InterfaceC21222a interfaceC21222a) {
            interfaceC21222a.invoke();
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21238q
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC5512A, interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC5512A SMSScaffold, InterfaceC25604n interfaceC25604n, int i10) {
            int i11;
            boolean z10;
            String localizedErrorMessage;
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
            UpsellInformationLockupKt.m32680UpsellInformationLockupTitle8iNrtrE(SMSScaffold, C4303q.m6520s(interfaceC25604n, C15686R.string.enter_verification_code), 0, interfaceC25604n, i11 & 14, 2);
            String strM6519r = C4303q.m6519r(C15686R.string.verify_code_description, new Object[]{this.$verifySMS.getMsisdn()}, interfaceC25604n);
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            C25665X body = aMSUIKitTheme.getTypography(interfaceC25604n, 6).getBody();
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C23995S5.m30325b(strM6519r, C5589f1.m8194e(aVar, 1.0f), aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, body, interfaceC25604n, 48, 0, 130040);
            ChannelLinkError value = this.$verifySMS.getError().getValue();
            String strVerifyView$lambda$11 = VerifySMSViewKt.VerifyView$lambda$11(this.$verificationCode$delegate);
            boolean z11 = (this.$isContinueLoading || this.$isResendLoading) ? false : true;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C21436c1.m28181a(aVar, "code-input"), 1.0f);
            C24206u5 c24206u5AppleTextFieldColors = AppleTextFieldColorsKt.appleTextFieldColors(interfaceC25604n, 0);
            boolean z12 = value != null;
            interfaceC25604n.mo31810P(-1633490746);
            boolean zMo31809O = interfaceC25604n.mo31809O(this.$onContinue) | interfaceC25604n.mo31809O(this.$verificationCode$delegate);
            final InterfaceC21233l<String, Unit> interfaceC21233l = this.$onContinue;
            final InterfaceC25623t0<String> interfaceC25623t0 = this.$verificationCode$delegate;
            Object objMo31795A = interfaceC25604n.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.M
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        return VerifySMSViewKt.C160757.invoke$lambda$1$lambda$0(interfaceC21233l, interfaceC25623t0, (InterfaceC9632R0) obj);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            C9635S0 c9635s0 = new C9635S0((InterfaceC21233l) objMo31795A, null, null, null, null, 62);
            interfaceC25604n.mo31810P(5004770);
            boolean zMo31809O2 = interfaceC25604n.mo31809O(this.$verificationCode$delegate);
            final InterfaceC25623t0<String> interfaceC25623t1 = this.$verificationCode$delegate;
            Object objMo31795A2 = interfaceC25604n.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.N
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        return VerifySMSViewKt.C160757.invoke$lambda$3$lambda$2(interfaceC25623t1, (String) obj);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A2);
            }
            interfaceC25604n.mo31804J();
            C23926I5.m30289a(strVerifyView$lambda$11, (InterfaceC21233l) objMo31795A2, interfaceC4280iM8194e, z11, null, ComposableSingletons$VerifySMSViewKt.INSTANCE.m32685getLambda$1644746419$AMSUIKit_release(), z12, null, null, c9635s0, true, 0, 0, null, c24206u5AppleTextFieldColors, interfaceC25604n, 12583296, 12582912, 3989360);
            interfaceC25604n.mo31810P(-1380886932);
            if (value == null) {
                localizedErrorMessage = null;
                z10 = false;
            } else {
                z10 = false;
                localizedErrorMessage = value.getLocalizedErrorMessage(interfaceC25604n, 0);
            }
            interfaceC25604n.mo31804J();
            SMSInputKt.SMSInputError(localizedErrorMessage, C21436c1.m28181a(aVar, "verify-sms-error-message"), interfaceC25604n, 48);
            String strM6520s = C4303q.m6520s(interfaceC25604n, C15686R.string.request_a_new_code);
            ButtonStyle.Plain plain = ButtonStyle.Plain.INSTANCE;
            boolean z13 = (this.$isContinueLoading || this.$isResendLoading) ? z10 : true;
            ButtonLoadingState buttonLoadingStateFromBool$default = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, this.$isResendLoading, null, 2, null);
            InterfaceC4280i interfaceC4280iMo8122b = SMSScaffold.mo8122b(C21436c1.m28181a(aVar, "request-new-code"), InterfaceC4274c.a.f14533n);
            interfaceC25604n.mo31810P(5004770);
            boolean zMo31809O3 = interfaceC25604n.mo31809O(this.$onRequestNewCode);
            final InterfaceC21222a<Unit> interfaceC21222a = this.$onRequestNewCode;
            Object objMo31795A3 = interfaceC25604n.mo31795A();
            if (zMo31809O3 || objMo31795A3 == c26305a) {
                objMo31795A3 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.O
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return VerifySMSViewKt.C160757.invoke$lambda$5$lambda$4(interfaceC21222a);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A3);
            }
            interfaceC25604n.mo31804J();
            LargeButtonKt.LargeButton(strM6520s, interfaceC4280iMo8122b, null, z13, plain, buttonLoadingStateFromBool$default, (InterfaceC21222a) objMo31795A3, interfaceC25604n, 24576, 4);
        }
    }

    private static final void VerifySMSPreview(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1597745105);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$VerifySMSViewKt.INSTANCE.m32684getLambda$1265837683$AMSUIKit_release(), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C16065K(i10, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifySMSPreview$lambda$18(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        VerifySMSPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    public static final void VerifyView(final PageViewContents.DisplayPage.VerifySMS verifySMS, final PageViewState state, final InterfaceC21222a<Unit> onDismissRequest, final InterfaceC21233l<? super PageViewContents.DisplayPage.VerifySMS, Unit> onRequestNewCode, final InterfaceC21222a<Unit> onClose, final PageViewFinanceHandler.Factory handlerFactory, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        final PageViewFinanceHandler.Factory factory;
        final PageViewContents.DisplayPage.VerifySMS verifySMS2;
        C19981l.m26525g(verifySMS, "verifySMS");
        C19981l.m26525g(state, "state");
        C19981l.m26525g(onDismissRequest, "onDismissRequest");
        C19981l.m26525g(onRequestNewCode, "onRequestNewCode");
        C19981l.m26525g(onClose, "onClose");
        C19981l.m26525g(handlerFactory, "handlerFactory");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1896366569);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(verifySMS) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(state) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onDismissRequest) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onRequestNewCode) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onClose) ? 16384 : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(handlerFactory) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            int i12 = i11;
            InterfaceC25623t0<Boolean> didAppear = verifySMS.getDidAppear();
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C2089Y0(6);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            PageEventMetricsHandlerKt.PageEventMetricsHandler(state, didAppear, null, (InterfaceC21233l) objMo31795A, c25613qMo31819i, ((i12 >> 3) & 14) | 3072, 4);
            c25613q = c25613qMo31819i;
            boolean zBooleanValue = verifySMS.isContinueLoading().getValue().booleanValue();
            boolean zBooleanValue2 = verifySMS.isResendCodeLoading().getValue().booleanValue();
            c25613q.mo31810P(-1224400529);
            int i13 = i12 & 14;
            boolean zMo31797C = c25613q.mo31797C(state) | (i13 == 4) | c25613q.mo31797C(handlerFactory) | ((57344 & i12) == 16384);
            Object objMo31795A2 = c25613q.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                factory = handlerFactory;
                C5009f c5009f = new C5009f(state, verifySMS, factory, onClose, 1);
                verifySMS2 = verifySMS;
                c25613q.mo31830t(c5009f);
                objMo31795A2 = c5009f;
            } else {
                factory = handlerFactory;
                verifySMS2 = verifySMS;
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A2;
            c25613q.m31917Y(false);
            c25613q.mo31810P(-1224400529);
            boolean zMo31797C2 = c25613q.mo31797C(r1) | (i13 == 4) | c25613q.mo31797C(factory) | ((i12 & 7168) == 2048);
            Object objMo31795A3 = c25613q.mo31795A();
            if (zMo31797C2 || objMo31795A3 == c26305a) {
                objMo31795A3 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.I
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return VerifySMSViewKt.VerifyView$lambda$7$lambda$6(state, verifySMS2, factory, onRequestNewCode);
                    }
                };
                c25613q.mo31830t(objMo31795A3);
            }
            c25613q.m31917Y(false);
            VerifyView(verifySMS2, zBooleanValue, zBooleanValue2, (InterfaceC21233l<? super String, Unit>) interfaceC21233l, (InterfaceC21222a<Unit>) objMo31795A3, onDismissRequest, c25613q, ((i12 << 9) & 458752) | i13);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.J
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return VerifySMSViewKt.VerifyView$lambda$8(verifySMS, state, onDismissRequest, onRequestNewCode, onClose, handlerFactory, i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$1$lambda$0(C18831z PageEventMetricsHandler) {
        C19981l.m26525g(PageEventMetricsHandler, "$this$PageEventMetricsHandler");
        MetricsEventKeys metricsEventKeys = MetricsEventKeys.INSTANCE;
        C0953M.m1676q(PageEventMetricsHandler, metricsEventKeys.getPageContext(), "transient");
        C0953M.m1676q(PageEventMetricsHandler, metricsEventKeys.getPageIdentifier(), "pmtShipVerifySMS");
        C0953M.m1676q(PageEventMetricsHandler, metricsEventKeys.getPageType(), "account");
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC25623t0 VerifyView$lambda$10$lambda$9() {
        return C0558f.m1093h("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VerifyView$lambda$11(InterfaceC25623t0<String> interfaceC25623t0) {
        return interfaceC25623t0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VerifyView$lambda$12(InterfaceC25623t0<String> interfaceC25623t0, String str) {
        interfaceC25623t0.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$14$lambda$13(InterfaceC21222a interfaceC21222a) {
        interfaceC21222a.invoke();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$16$lambda$15(InterfaceC21233l interfaceC21233l, InterfaceC25623t0 interfaceC25623t0) {
        interfaceC21233l.invoke(VerifyView$lambda$11(interfaceC25623t0));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$17(PageViewContents.DisplayPage.VerifySMS verifySMS, boolean z10, boolean z11, InterfaceC21233l interfaceC21233l, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        VerifyView(verifySMS, z10, z11, (InterfaceC21233l<? super String, Unit>) interfaceC21233l, (InterfaceC21222a<Unit>) interfaceC21222a, (InterfaceC21222a<Unit>) interfaceC21222a2, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$4$lambda$3(PageViewState pageViewState, PageViewContents.DisplayPage.VerifySMS verifySMS, PageViewFinanceHandler.Factory factory, InterfaceC21222a interfaceC21222a, String verificationCode) {
        C19981l.m26525g(verificationCode, "verificationCode");
        PageViewState.handleClickMetricsEvent$AMSUIKit_release$default(pageViewState, null, new C2087X0(4), 1, null);
        verifySMS.isContinueLoading().setValue(Boolean.TRUE);
        C4101g.m6221c(pageViewState.getScope$AMSUIKit_release(), null, null, new VerifySMSViewKt$VerifyView$2$1$2(pageViewState, verificationCode, verifySMS, factory, interfaceC21222a, null), 3);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$4$lambda$3$lambda$2(C18831z handleClickMetricsEvent) {
        C19981l.m26525g(handleClickMetricsEvent, "$this$handleClickMetricsEvent");
        MetricsEventKeys metricsEventKeys = MetricsEventKeys.INSTANCE;
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getActionType(), "navigate");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getPageContext(), "transient");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getPageIdentifier(), "pmtShipVerifySMS");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getPageType(), "account");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getTargetIdentifier(), "Continue");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getTargetType(), EnumC13331b.ACTION_CONTEXT_BUTTON);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$7$lambda$6(PageViewState pageViewState, PageViewContents.DisplayPage.VerifySMS verifySMS, PageViewFinanceHandler.Factory factory, InterfaceC21233l interfaceC21233l) {
        PageViewState.handleClickMetricsEvent$AMSUIKit_release$default(pageViewState, null, new C2085W0(6), 1, null);
        verifySMS.isResendCodeLoading().setValue(Boolean.TRUE);
        C4101g.m6221c(pageViewState.getScope$AMSUIKit_release(), null, null, new VerifySMSViewKt$VerifyView$3$1$2(pageViewState, verifySMS, factory, interfaceC21233l, null), 3);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$7$lambda$6$lambda$5(C18831z handleClickMetricsEvent) {
        C19981l.m26525g(handleClickMetricsEvent, "$this$handleClickMetricsEvent");
        MetricsEventKeys metricsEventKeys = MetricsEventKeys.INSTANCE;
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getActionType(), "navigate");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getPageContext(), "transient");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getPageIdentifier(), "pmtShipVerifySMS");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getPageType(), "account");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getTargetIdentifier(), "ResendCode");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getTargetType(), OfferKt.LINK_OFFER);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$8(PageViewContents.DisplayPage.VerifySMS verifySMS, PageViewState pageViewState, InterfaceC21222a interfaceC21222a, InterfaceC21233l interfaceC21233l, InterfaceC21222a interfaceC21222a2, PageViewFinanceHandler.Factory factory, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        VerifyView(verifySMS, pageViewState, (InterfaceC21222a<Unit>) interfaceC21222a, (InterfaceC21233l<? super PageViewContents.DisplayPage.VerifySMS, Unit>) interfaceC21233l, (InterfaceC21222a<Unit>) interfaceC21222a2, factory, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VerifyView(final PageViewContents.DisplayPage.VerifySMS verifySMS, final boolean z10, final boolean z11, final InterfaceC21233l<? super String, Unit> interfaceC21233l, final InterfaceC21222a<Unit> interfaceC21222a, final InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        boolean z12;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(461581504);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(verifySMS) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            z12 = z10;
            i11 |= c25613qMo31819i.mo31813c(z12) ? 32 : 16;
        } else {
            z12 = z10;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i12 = i11;
        if ((74899 & i12) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            Object[] objArr = new Object[0];
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C5803h(5);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 48);
            c25613qMo31819i.mo31810P(5004770);
            boolean z13 = (458752 & i12) == 131072;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z13 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C16017g(1, interfaceC21222a2);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM28181a = C21436c1.m28181a(aVar, TAG);
            InterfaceC4280i interfaceC4280iM28181a2 = C21436c1.m28181a(aVar, "code-continue");
            c25613qMo31819i.mo31810P(-1633490746);
            boolean zMo31809O = ((i12 & 7168) == 2048) | c25613qMo31819i.mo31809O(interfaceC25623t0);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A3 == c26305a) {
                objMo31795A3 = new C9904y(interfaceC21233l, 2, interfaceC25623t0);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            SMSScaffoldKt.SMSScaffold(interfaceC21222a3, interfaceC4280iM28181a, interfaceC4280iM28181a2, (InterfaceC21222a) objMo31795A3, z10, !z11, C1853i.m3073c(753869458, true, new C160757(verifySMS, z12, z11, interfaceC21233l, interfaceC25623t0, interfaceC21222a), c25613qMo31819i), c25613q, ((i12 << 9) & 57344) | 1573296, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.L
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    InterfaceC21222a interfaceC21222a4 = interfaceC21222a2;
                    int i13 = i10;
                    return VerifySMSViewKt.VerifyView$lambda$17(verifySMS, z10, z11, interfaceC21233l, interfaceC21222a, interfaceC21222a4, i13, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }
}
