package com.apple.mediaservices.amsuikit.pageview.sheets;

import N5.S;
import Nj.C1699g;
import O.C1777u;
import S.C2062f1;
import com.apple.android.music.common.views.N0;
import com.apple.android.music.playback.BR;
import com.apple.applemediaservices.amsuikit.R;
import com.apple.mediaservices.amskit.metrics.MetricsEventKeys;
import com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.controls.PhoneNumberFieldKt;
import com.apple.mediaservices.amsuikit.pageview.controls.SMSInputKt;
import com.apple.mediaservices.amsuikit.pageview.controls.SMSScaffoldKt;
import com.apple.mediaservices.amsuikit.pageview.controls.UpsellInformationLockupKt;
import com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import p024b0.Q;
import p024b0.R0;
import p024b0.S0;
import p312p1.C5651c1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u001aI\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001aK\u0010\f\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\f\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0017\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a²\u0006\u000e\u0010\u0019\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;", "sendSMS", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;", "", "onContinue", "Lkotlin/Function0;", "onDismissRequest", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "handlerFactory", SendSMSViewKt.TAG, "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lz0/n;I)V", "", "carrierName", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;", "error", "", "isLoading", "(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;ZLoi/a;Loi/l;Lz0/n;I)V", "SendSMSViewPreview", "(Lz0/n;I)V", "TAG", "Ljava/lang/String;", "phoneNumber", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SendSMSViewKt {
    private static final String TAG = "SendSMSView";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt$SendSMSView$6, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass6 implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ String $carrierName;
        final /* synthetic */ ChannelLinkError $error;
        final /* synthetic */ boolean $isLoading;
        final /* synthetic */ p308oi.l<String, Unit> $onContinue;
        final /* synthetic */ InterfaceC7000t0<String> $phoneNumber$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass6(String str, boolean z10, ChannelLinkError channelLinkError, p308oi.l<? super String, Unit> lVar, InterfaceC7000t0<String> interfaceC7000t0) {
            this.$carrierName = str;
            this.$isLoading = z10;
            this.$error = channelLinkError;
            this.$onContinue = lVar;
            this.$phoneNumber$delegate = interfaceC7000t0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(p308oi.l lVar, InterfaceC7000t0 interfaceC7000t0, R0 KeyboardActions) {
            kotlin.jvm.internal.l.g(KeyboardActions, "$this$KeyboardActions");
            lVar.invoke(SendSMSViewKt.SendSMSView$lambda$8(interfaceC7000t0));
            return Unit.f62964a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(InterfaceC7000t0 interfaceC7000t0, String it) {
            kotlin.jvm.internal.l.g(it, "it");
            SendSMSViewKt.SendSMSView$lambda$9(interfaceC7000t0, it);
            return Unit.f62964a;
        }

        @Override // p308oi.q
        public /* bridge */ /* synthetic */ Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(a10, interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(S.A SMSScaffold, InterfaceC6988n interfaceC6988n, int i10) {
            int i11;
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
            UpsellInformationLockupKt.m375UpsellInformationLockupTitle8iNrtrE(SMSScaffold, O1.q.s(interfaceC6988n, R.string.verify_phone_number_title), 0, interfaceC6988n, i11 & 14, 2);
            String strR = O1.q.r(R.string.verify_phone_number_description, new Object[]{this.$carrierName}, interfaceC6988n);
            O0.i.a aVar = O0.i.a.f14365a;
            S5.b(strR, C2062f1.e(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC6988n, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, null, interfaceC6988n, 48, 0, 261112);
            String strSendSMSView$lambda$8 = SendSMSViewKt.SendSMSView$lambda$8(this.$phoneNumber$delegate);
            boolean z10 = !this.$isLoading;
            O0.i iVarE = C2062f1.e(C5651c1.a(aVar, "phone-number-input"), 1.0f);
            boolean z11 = this.$error != null;
            String strS = O1.q.s(interfaceC6988n, R.string.phone_number_input_placeholder);
            interfaceC6988n.P(-1633490746);
            boolean zO = interfaceC6988n.O(this.$onContinue) | interfaceC6988n.O(this.$phoneNumber$delegate);
            final p308oi.l<String, Unit> lVar = this.$onContinue;
            final InterfaceC7000t0<String> interfaceC7000t0 = this.$phoneNumber$delegate;
            Object objA = interfaceC6988n.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.p
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        return SendSMSViewKt.AnonymousClass6.invoke$lambda$1$lambda$0(lVar, interfaceC7000t0, (R0) obj);
                    }
                };
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            S0 s10 = new S0((p308oi.l) objA, null, null, null, null, 62);
            interfaceC6988n.P(5004770);
            boolean zO2 = interfaceC6988n.O(this.$phoneNumber$delegate);
            final InterfaceC7000t0<String> interfaceC7000t1 = this.$phoneNumber$delegate;
            Object objA2 = interfaceC6988n.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.q
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        return SendSMSViewKt.AnonymousClass6.invoke$lambda$3$lambda$2(interfaceC7000t1, (String) obj);
                    }
                };
                interfaceC6988n.t(objA2);
            }
            interfaceC6988n.J();
            PhoneNumberFieldKt.PhoneNumberField(strSendSMSView$lambda$8, iVarE, z10, strS, z11, s10, (p308oi.l) objA2, interfaceC6988n, 48, 0);
            ChannelLinkError channelLinkError = this.$error;
            interfaceC6988n.P(-2096596687);
            String localizedErrorMessage = channelLinkError == null ? null : channelLinkError.getLocalizedErrorMessage(interfaceC6988n, 0);
            interfaceC6988n.J();
            SMSInputKt.SMSInputError(localizedErrorMessage, C5651c1.a(aVar, "send-sms-error-message"), interfaceC6988n, 48);
        }
    }

    public static final void SendSMSView(final PageViewState state, final PageViewContents.DisplayPage.SendSMS sendSMS, final p308oi.l<? super PageViewContents.DisplayPage.VerifySMS, Unit> onContinue, final p308oi.a<Unit> onDismissRequest, final PageViewFinanceHandler.Factory handlerFactory, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(sendSMS, "sendSMS");
        kotlin.jvm.internal.l.g(onContinue, "onContinue");
        kotlin.jvm.internal.l.g(onDismissRequest, "onDismissRequest");
        kotlin.jvm.internal.l.g(handlerFactory, "handlerFactory");
        C6994q c6994qI = interfaceC6988n.i(1169460295);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(state) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(sendSMS) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(onContinue) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(onDismissRequest) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(handlerFactory) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        int i12 = i11;
        if ((i12 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            InterfaceC7000t0<Boolean> didAppear = sendSMS.getDidAppear();
            c6994qI.P(1849434622);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new C1777u(3);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            PageEventMetricsHandlerKt.PageEventMetricsHandler(state, didAppear, null, (p308oi.l) objA, c6994qI, (i12 & 14) | 3072, 4);
            String carrierName = sendSMS.getCarrierName();
            ChannelLinkError value = sendSMS.getError().getValue();
            boolean zBooleanValue = sendSMS.isLoading().getValue().booleanValue();
            c6994qI.P(-1224400529);
            boolean zC = c6994qI.C(state) | ((i12 & 112) == 32) | c6994qI.C(handlerFactory) | ((i12 & 896) == 256);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.l
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        return SendSMSViewKt.SendSMSView$lambda$4$lambda$3(state, sendSMS, handlerFactory, onContinue, (String) obj);
                    }
                };
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            SendSMSView(carrierName, value, zBooleanValue, onDismissRequest, (p308oi.l<? super String, Unit>) objA2, c6994qI, i12 & 7168);
            c6994qI = c6994qI;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.m
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return SendSMSViewKt.SendSMSView$lambda$5(state, sendSMS, onContinue, onDismissRequest, handlerFactory, i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendSMSView$lambda$1$lambda$0(gk.z PageEventMetricsHandler) {
        kotlin.jvm.internal.l.g(PageEventMetricsHandler, "$this$PageEventMetricsHandler");
        MetricsEventKeys metricsEventKeys = MetricsEventKeys.INSTANCE;
        E1.M.q(PageEventMetricsHandler, metricsEventKeys.getPageContext(), "transient");
        E1.M.q(PageEventMetricsHandler, metricsEventKeys.getPageIdentifier(), "CarrierPhoneNumberLink");
        E1.M.q(PageEventMetricsHandler, metricsEventKeys.getPageType(), "account");
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendSMSView$lambda$11$lambda$10(p308oi.a aVar) {
        aVar.invoke();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendSMSView$lambda$13$lambda$12(p308oi.l lVar, InterfaceC7000t0 interfaceC7000t0) {
        lVar.invoke(SendSMSView$lambda$8(interfaceC7000t0));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendSMSView$lambda$14(String str, ChannelLinkError channelLinkError, boolean z10, p308oi.a aVar, p308oi.l lVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        SendSMSView(str, channelLinkError, z10, (p308oi.a<Unit>) aVar, (p308oi.l<? super String, Unit>) lVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendSMSView$lambda$4$lambda$3(PageViewState pageViewState, PageViewContents.DisplayPage.SendSMS sendSMS, PageViewFinanceHandler.Factory factory, p308oi.l lVar, String phoneNumber) {
        kotlin.jvm.internal.l.g(phoneNumber, "phoneNumber");
        PageViewState.handleClickMetricsEvent$AMSUIKit_release$default(pageViewState, null, new N0(3), 1, null);
        C1699g.c(pageViewState.getScope$AMSUIKit_release(), null, null, new SendSMSViewKt$SendSMSView$2$1$2(sendSMS, pageViewState, phoneNumber, factory, lVar, null), 3);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendSMSView$lambda$4$lambda$3$lambda$2(gk.z handleClickMetricsEvent) {
        kotlin.jvm.internal.l.g(handleClickMetricsEvent, "$this$handleClickMetricsEvent");
        MetricsEventKeys metricsEventKeys = MetricsEventKeys.INSTANCE;
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getActionType(), "navigate");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getPageContext(), "transient");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getPageIdentifier(), "CarrierPhoneNumberLink");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getPageType(), "account");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getTargetIdentifier(), "Continue");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getTargetType(), com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendSMSView$lambda$5(PageViewState pageViewState, PageViewContents.DisplayPage.SendSMS sendSMS, p308oi.l lVar, p308oi.a aVar, PageViewFinanceHandler.Factory factory, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        SendSMSView(pageViewState, sendSMS, (p308oi.l<? super PageViewContents.DisplayPage.VerifySMS, Unit>) lVar, (p308oi.a<Unit>) aVar, factory, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC7000t0 SendSMSView$lambda$7$lambda$6() {
        return C4.f.h("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SendSMSView$lambda$8(InterfaceC7000t0<String> interfaceC7000t0) {
        return interfaceC7000t0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SendSMSView$lambda$9(InterfaceC7000t0<String> interfaceC7000t0, String str) {
        interfaceC7000t0.setValue(str);
    }

    private static final void SendSMSViewPreview(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1937656906);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$SendSMSViewKt.INSTANCE.m378getLambda$506272398$AMSUIKit_release(), c6994qI, 12582912, 127);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.n
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return SendSMSViewKt.SendSMSViewPreview$lambda$15(i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendSMSViewPreview$lambda$15(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        SendSMSViewPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SendSMSView(final String str, final ChannelLinkError channelLinkError, final boolean z10, final p308oi.a<Unit> aVar, final p308oi.l<? super String, Unit> lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        String str2;
        int i11;
        boolean z11;
        C6994q c6994qI = interfaceC6988n.i(-697451031);
        if ((i10 & 6) == 0) {
            str2 = str;
            i11 = (c6994qI.O(str2) ? 4 : 2) | i10;
        } else {
            str2 = str;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(channelLinkError) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            z11 = z10;
            i11 |= c6994qI.c(z11) ? 256 : 128;
        } else {
            z11 = z10;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(aVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(lVar) ? 16384 : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Object[] objArr = new Object[0];
            c6994qI.P(1849434622);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new Rb.l(5);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, c6994qI, 48);
            c6994qI.P(5004770);
            boolean z12 = (i11 & 7168) == 2048;
            Object objA2 = c6994qI.A();
            if (z12 || objA2 == c0912a) {
                objA2 = new S(aVar, 9);
                c6994qI.t(objA2);
            }
            p308oi.a aVar2 = (p308oi.a) objA2;
            c6994qI.Y(false);
            O0.i.a aVar3 = O0.i.a.f14365a;
            O0.i iVarA = C5651c1.a(aVar3, TAG);
            O0.i iVarA2 = C5651c1.a(aVar3, "phone-number-continue");
            c6994qI.P(-1633490746);
            boolean zO = ((i11 & 57344) == 16384) | c6994qI.O(interfaceC7000t0);
            Object objA3 = c6994qI.A();
            if (zO || objA3 == c0912a) {
                objA3 = new Q(lVar, 2, interfaceC7000t0);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            SMSScaffoldKt.SMSScaffold(aVar2, iVarA, iVarA2, (p308oi.a) objA3, z10, true, H0.i.c(391113943, true, new AnonymousClass6(str2, z11, channelLinkError, lVar, interfaceC7000t0), c6994qI), c6994qI, ((i11 << 6) & 57344) | 1769904, 0);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.o
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    p308oi.l lVar2 = lVar;
                    int i12 = i10;
                    return SendSMSViewKt.SendSMSView$lambda$14(str, channelLinkError, z10, aVar, lVar2, i12, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }
}
