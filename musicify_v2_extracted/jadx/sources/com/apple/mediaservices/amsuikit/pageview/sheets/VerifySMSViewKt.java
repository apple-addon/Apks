package com.apple.mediaservices.amsuikit.pageview.sheets;

import I.W0;
import I.X0;
import I.Y0;
import Nj.C1699g;
import S.C2062f1;
import Sa.C2134h;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.playback.BR;
import com.apple.applemediaservices.amsuikit.R;
import com.apple.mediaservices.amskit.metrics.MetricsEventKeys;
import com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.controls.AppleTextFieldColorsKt;
import com.apple.mediaservices.amsuikit.pageview.controls.SMSInputKt;
import com.apple.mediaservices.amsuikit.pageview.controls.SMSScaffoldKt;
import com.apple.mediaservices.amsuikit.pageview.controls.UpsellInformationLockupKt;
import com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError;
import com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState;
import com.apple.mediaservices.amsuikit.ui.components.ButtonStyle;
import com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import p024b0.R0;
import p024b0.S0;
import p033b9.C3110y;
import p312p1.C5651c1;
import p446w0.C6510u5;
import p446w0.I5;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u001aW\u0010\f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001aW\u0010\f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\f\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019²\u0006\u000e\u0010\u0018\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;", "verifySMS", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lkotlin/Function0;", "", "onDismissRequest", "Lkotlin/Function1;", "onRequestNewCode", "onClose", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "handlerFactory", VerifySMSViewKt.TAG, "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lz0/n;I)V", "", "isContinueLoading", "isResendLoading", "", "onContinue", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;ZZLoi/l;Loi/a;Loi/a;Lz0/n;I)V", "VerifySMSPreview", "(Lz0/n;I)V", "TAG", "Ljava/lang/String;", "verificationCode", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VerifySMSViewKt {
    private static final String TAG = "VerifyView";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$7, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass7 implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ boolean $isContinueLoading;
        final /* synthetic */ boolean $isResendLoading;
        final /* synthetic */ p308oi.l<String, Unit> $onContinue;
        final /* synthetic */ p308oi.a<Unit> $onRequestNewCode;
        final /* synthetic */ InterfaceC7000t0<String> $verificationCode$delegate;
        final /* synthetic */ PageViewContents.DisplayPage.VerifySMS $verifySMS;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass7(PageViewContents.DisplayPage.VerifySMS verifySMS, boolean z10, boolean z11, p308oi.l<? super String, Unit> lVar, InterfaceC7000t0<String> interfaceC7000t0, p308oi.a<Unit> aVar) {
            this.$verifySMS = verifySMS;
            this.$isContinueLoading = z10;
            this.$isResendLoading = z11;
            this.$onContinue = lVar;
            this.$verificationCode$delegate = interfaceC7000t0;
            this.$onRequestNewCode = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(p308oi.l lVar, InterfaceC7000t0 interfaceC7000t0, R0 KeyboardActions) {
            kotlin.jvm.internal.l.g(KeyboardActions, "$this$KeyboardActions");
            lVar.invoke(VerifySMSViewKt.VerifyView$lambda$11(interfaceC7000t0));
            return Unit.f62964a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(InterfaceC7000t0 interfaceC7000t0, String it) {
            kotlin.jvm.internal.l.g(it, "it");
            VerifySMSViewKt.VerifyView$lambda$12(interfaceC7000t0, it);
            return Unit.f62964a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(p308oi.a aVar) {
            aVar.invoke();
            return Unit.f62964a;
        }

        @Override // p308oi.q
        public /* bridge */ /* synthetic */ Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(a10, interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(S.A SMSScaffold, InterfaceC6988n interfaceC6988n, int i10) {
            int i11;
            boolean z10;
            String localizedErrorMessage;
            kotlin.jvm.internal.l.g(SMSScaffold, "$this$SMSScaffold");
            if ((i10 & 6) == 0) {
                i11 = i10 | (interfaceC6988n.O(SMSScaffold) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            UpsellInformationLockupKt.m375UpsellInformationLockupTitle8iNrtrE(SMSScaffold, O1.q.s(interfaceC6988n, R.string.enter_verification_code), 0, interfaceC6988n, i11 & 14, 2);
            String strR = O1.q.r(R.string.verify_code_description, new Object[]{this.$verifySMS.getMsisdn()}, interfaceC6988n);
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            X body = aMSUIKitTheme.getTypography(interfaceC6988n, 6).getBody();
            O0.i.a aVar = O0.i.a.f14365a;
            S5.b(strR, C2062f1.e(aVar, 1.0f), aMSUIKitTheme.getColorScheme(interfaceC6988n, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, body, interfaceC6988n, 48, 0, 130040);
            ChannelLinkError value = this.$verifySMS.getError().getValue();
            String strVerifyView$lambda$11 = VerifySMSViewKt.VerifyView$lambda$11(this.$verificationCode$delegate);
            boolean z11 = (this.$isContinueLoading || this.$isResendLoading) ? false : true;
            O0.i iVarE = C2062f1.e(C5651c1.a(aVar, "code-input"), 1.0f);
            C6510u5 c6510u5AppleTextFieldColors = AppleTextFieldColorsKt.appleTextFieldColors(interfaceC6988n, 0);
            boolean z12 = value != null;
            interfaceC6988n.P(-1633490746);
            boolean zO = interfaceC6988n.O(this.$onContinue) | interfaceC6988n.O(this.$verificationCode$delegate);
            final p308oi.l<String, Unit> lVar = this.$onContinue;
            final InterfaceC7000t0<String> interfaceC7000t0 = this.$verificationCode$delegate;
            Object objA = interfaceC6988n.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.M
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        return VerifySMSViewKt.AnonymousClass7.invoke$lambda$1$lambda$0(lVar, interfaceC7000t0, (R0) obj);
                    }
                };
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            S0 s10 = new S0((p308oi.l) objA, null, null, null, null, 62);
            interfaceC6988n.P(5004770);
            boolean zO2 = interfaceC6988n.O(this.$verificationCode$delegate);
            final InterfaceC7000t0<String> interfaceC7000t1 = this.$verificationCode$delegate;
            Object objA2 = interfaceC6988n.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.N
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        return VerifySMSViewKt.AnonymousClass7.invoke$lambda$3$lambda$2(interfaceC7000t1, (String) obj);
                    }
                };
                interfaceC6988n.t(objA2);
            }
            interfaceC6988n.J();
            I5.a(strVerifyView$lambda$11, (p308oi.l) objA2, iVarE, z11, null, ComposableSingletons$VerifySMSViewKt.INSTANCE.m380getLambda$1644746419$AMSUIKit_release(), z12, null, null, s10, true, 0, 0, null, c6510u5AppleTextFieldColors, interfaceC6988n, 12583296, 12582912, 3989360);
            interfaceC6988n.P(-1380886932);
            if (value == null) {
                localizedErrorMessage = null;
                z10 = false;
            } else {
                z10 = false;
                localizedErrorMessage = value.getLocalizedErrorMessage(interfaceC6988n, 0);
            }
            interfaceC6988n.J();
            SMSInputKt.SMSInputError(localizedErrorMessage, C5651c1.a(aVar, "verify-sms-error-message"), interfaceC6988n, 48);
            String strS = O1.q.s(interfaceC6988n, R.string.request_a_new_code);
            ButtonStyle.Plain plain = ButtonStyle.Plain.INSTANCE;
            boolean z13 = (this.$isContinueLoading || this.$isResendLoading) ? z10 : true;
            ButtonLoadingState buttonLoadingStateFromBool$default = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, this.$isResendLoading, null, 2, null);
            O0.i iVarB = SMSScaffold.b(C5651c1.a(aVar, "request-new-code"), O0.c.a.f14351n);
            interfaceC6988n.P(5004770);
            boolean zO3 = interfaceC6988n.O(this.$onRequestNewCode);
            final p308oi.a<Unit> aVar2 = this.$onRequestNewCode;
            Object objA3 = interfaceC6988n.A();
            if (zO3 || objA3 == c0912a) {
                objA3 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.O
                    @Override // p308oi.a
                    public final Object invoke() {
                        return VerifySMSViewKt.AnonymousClass7.invoke$lambda$5$lambda$4(aVar2);
                    }
                };
                interfaceC6988n.t(objA3);
            }
            interfaceC6988n.J();
            LargeButtonKt.LargeButton(strS, iVarB, null, z13, plain, buttonLoadingStateFromBool$default, (p308oi.a) objA3, interfaceC6988n, 24576, 4);
        }
    }

    private static final void VerifySMSPreview(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1597745105);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$VerifySMSViewKt.INSTANCE.m379getLambda$1265837683$AMSUIKit_release(), c6994qI, 12582912, 127);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new K(i10, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifySMSPreview$lambda$18(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        VerifySMSPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    public static final void VerifyView(final PageViewContents.DisplayPage.VerifySMS verifySMS, final PageViewState state, final p308oi.a<Unit> onDismissRequest, final p308oi.l<? super PageViewContents.DisplayPage.VerifySMS, Unit> onRequestNewCode, final p308oi.a<Unit> onClose, final PageViewFinanceHandler.Factory handlerFactory, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        final PageViewFinanceHandler.Factory factory;
        final PageViewContents.DisplayPage.VerifySMS verifySMS2;
        kotlin.jvm.internal.l.g(verifySMS, "verifySMS");
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(onDismissRequest, "onDismissRequest");
        kotlin.jvm.internal.l.g(onRequestNewCode, "onRequestNewCode");
        kotlin.jvm.internal.l.g(onClose, "onClose");
        kotlin.jvm.internal.l.g(handlerFactory, "handlerFactory");
        C6994q c6994qI = interfaceC6988n.i(-1896366569);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(verifySMS) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(state) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(onDismissRequest) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(onRequestNewCode) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(onClose) ? 16384 : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(handlerFactory) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            int i12 = i11;
            InterfaceC7000t0<Boolean> didAppear = verifySMS.getDidAppear();
            c6994qI.P(1849434622);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new Y0(6);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            PageEventMetricsHandlerKt.PageEventMetricsHandler(state, didAppear, null, (p308oi.l) objA, c6994qI, ((i12 >> 3) & 14) | 3072, 4);
            c6994q = c6994qI;
            boolean zBooleanValue = verifySMS.isContinueLoading().getValue().booleanValue();
            boolean zBooleanValue2 = verifySMS.isResendCodeLoading().getValue().booleanValue();
            c6994q.P(-1224400529);
            int i13 = i12 & 14;
            boolean zC = c6994q.C(state) | (i13 == 4) | c6994q.C(handlerFactory) | ((57344 & i12) == 16384);
            Object objA2 = c6994q.A();
            if (zC || objA2 == c0912a) {
                factory = handlerFactory;
                R4.f fVar = new R4.f(state, verifySMS, factory, onClose, 1);
                verifySMS2 = verifySMS;
                c6994q.t(fVar);
                objA2 = fVar;
            } else {
                factory = handlerFactory;
                verifySMS2 = verifySMS;
            }
            p308oi.l lVar = (p308oi.l) objA2;
            c6994q.Y(false);
            c6994q.P(-1224400529);
            boolean zC2 = c6994q.C(r1) | (i13 == 4) | c6994q.C(factory) | ((i12 & 7168) == 2048);
            Object objA3 = c6994q.A();
            if (zC2 || objA3 == c0912a) {
                objA3 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.I
                    @Override // p308oi.a
                    public final Object invoke() {
                        return VerifySMSViewKt.VerifyView$lambda$7$lambda$6(state, verifySMS2, factory, onRequestNewCode);
                    }
                };
                c6994q.t(objA3);
            }
            c6994q.Y(false);
            VerifyView(verifySMS2, zBooleanValue, zBooleanValue2, (p308oi.l<? super String, Unit>) lVar, (p308oi.a<Unit>) objA3, onDismissRequest, c6994q, ((i12 << 9) & 458752) | i13);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.J
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return VerifySMSViewKt.VerifyView$lambda$8(verifySMS, state, onDismissRequest, onRequestNewCode, onClose, handlerFactory, i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$1$lambda$0(gk.z PageEventMetricsHandler) {
        kotlin.jvm.internal.l.g(PageEventMetricsHandler, "$this$PageEventMetricsHandler");
        MetricsEventKeys metricsEventKeys = MetricsEventKeys.INSTANCE;
        E1.M.q(PageEventMetricsHandler, metricsEventKeys.getPageContext(), "transient");
        E1.M.q(PageEventMetricsHandler, metricsEventKeys.getPageIdentifier(), "pmtShipVerifySMS");
        E1.M.q(PageEventMetricsHandler, metricsEventKeys.getPageType(), "account");
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC7000t0 VerifyView$lambda$10$lambda$9() {
        return C4.f.h("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VerifyView$lambda$11(InterfaceC7000t0<String> interfaceC7000t0) {
        return interfaceC7000t0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VerifyView$lambda$12(InterfaceC7000t0<String> interfaceC7000t0, String str) {
        interfaceC7000t0.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$14$lambda$13(p308oi.a aVar) {
        aVar.invoke();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$16$lambda$15(p308oi.l lVar, InterfaceC7000t0 interfaceC7000t0) {
        lVar.invoke(VerifyView$lambda$11(interfaceC7000t0));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$17(PageViewContents.DisplayPage.VerifySMS verifySMS, boolean z10, boolean z11, p308oi.l lVar, p308oi.a aVar, p308oi.a aVar2, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        VerifyView(verifySMS, z10, z11, (p308oi.l<? super String, Unit>) lVar, (p308oi.a<Unit>) aVar, (p308oi.a<Unit>) aVar2, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$4$lambda$3(PageViewState pageViewState, PageViewContents.DisplayPage.VerifySMS verifySMS, PageViewFinanceHandler.Factory factory, p308oi.a aVar, String verificationCode) {
        kotlin.jvm.internal.l.g(verificationCode, "verificationCode");
        PageViewState.handleClickMetricsEvent$AMSUIKit_release$default(pageViewState, null, new X0(4), 1, null);
        verifySMS.isContinueLoading().setValue(Boolean.TRUE);
        C1699g.c(pageViewState.getScope$AMSUIKit_release(), null, null, new VerifySMSViewKt$VerifyView$2$1$2(pageViewState, verificationCode, verifySMS, factory, aVar, null), 3);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$4$lambda$3$lambda$2(gk.z handleClickMetricsEvent) {
        kotlin.jvm.internal.l.g(handleClickMetricsEvent, "$this$handleClickMetricsEvent");
        MetricsEventKeys metricsEventKeys = MetricsEventKeys.INSTANCE;
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getActionType(), "navigate");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getPageContext(), "transient");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getPageIdentifier(), "pmtShipVerifySMS");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getPageType(), "account");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getTargetIdentifier(), "Continue");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getTargetType(), com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$7$lambda$6(PageViewState pageViewState, PageViewContents.DisplayPage.VerifySMS verifySMS, PageViewFinanceHandler.Factory factory, p308oi.l lVar) {
        PageViewState.handleClickMetricsEvent$AMSUIKit_release$default(pageViewState, null, new W0(6), 1, null);
        verifySMS.isResendCodeLoading().setValue(Boolean.TRUE);
        C1699g.c(pageViewState.getScope$AMSUIKit_release(), null, null, new VerifySMSViewKt$VerifyView$3$1$2(pageViewState, verifySMS, factory, lVar, null), 3);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$7$lambda$6$lambda$5(gk.z handleClickMetricsEvent) {
        kotlin.jvm.internal.l.g(handleClickMetricsEvent, "$this$handleClickMetricsEvent");
        MetricsEventKeys metricsEventKeys = MetricsEventKeys.INSTANCE;
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getActionType(), "navigate");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getPageContext(), "transient");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getPageIdentifier(), "pmtShipVerifySMS");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getPageType(), "account");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getTargetIdentifier(), "ResendCode");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getTargetType(), OfferKt.LINK_OFFER);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyView$lambda$8(PageViewContents.DisplayPage.VerifySMS verifySMS, PageViewState pageViewState, p308oi.a aVar, p308oi.l lVar, p308oi.a aVar2, PageViewFinanceHandler.Factory factory, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        VerifyView(verifySMS, pageViewState, (p308oi.a<Unit>) aVar, (p308oi.l<? super PageViewContents.DisplayPage.VerifySMS, Unit>) lVar, (p308oi.a<Unit>) aVar2, factory, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VerifyView(final PageViewContents.DisplayPage.VerifySMS verifySMS, final boolean z10, final boolean z11, final p308oi.l<? super String, Unit> lVar, final p308oi.a<Unit> aVar, final p308oi.a<Unit> aVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        boolean z12;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(461581504);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(verifySMS) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            z12 = z10;
            i11 |= c6994qI.c(z12) ? 32 : 16;
        } else {
            z12 = z10;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.c(z11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(lVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(aVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(aVar2) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i12 = i11;
        if ((74899 & i12) == 74898 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            Object[] objArr = new Object[0];
            c6994qI.P(1849434622);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new C2134h(5);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, c6994qI, 48);
            c6994qI.P(5004770);
            boolean z13 = (458752 & i12) == 131072;
            Object objA2 = c6994qI.A();
            if (z13 || objA2 == c0912a) {
                objA2 = new com.apple.mediaservices.amsuikit.pageview.controls.g(1, aVar2);
                c6994qI.t(objA2);
            }
            p308oi.a aVar3 = (p308oi.a) objA2;
            c6994qI.Y(false);
            O0.i.a aVar4 = O0.i.a.f14365a;
            O0.i iVarA = C5651c1.a(aVar4, TAG);
            O0.i iVarA2 = C5651c1.a(aVar4, "code-continue");
            c6994qI.P(-1633490746);
            boolean zO = ((i12 & 7168) == 2048) | c6994qI.O(interfaceC7000t0);
            Object objA3 = c6994qI.A();
            if (zO || objA3 == c0912a) {
                objA3 = new C3110y(lVar, 2, interfaceC7000t0);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            SMSScaffoldKt.SMSScaffold(aVar3, iVarA, iVarA2, (p308oi.a) objA3, z10, !z11, H0.i.c(753869458, true, new AnonymousClass7(verifySMS, z12, z11, lVar, interfaceC7000t0, aVar), c6994qI), c6994q, ((i12 << 9) & 57344) | 1573296, 0);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.L
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    p308oi.a aVar5 = aVar2;
                    int i13 = i10;
                    return VerifySMSViewKt.VerifyView$lambda$17(verifySMS, z10, z11, lVar, aVar, aVar5, i13, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }
}
