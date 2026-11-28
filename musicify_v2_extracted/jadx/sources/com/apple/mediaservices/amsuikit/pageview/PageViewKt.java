package com.apple.mediaservices.amsuikit.pageview;

import H.C1154b0;
import H.C1155c;
import H.C1182p0;
import H.InterfaceC1175m;
import H.InterfaceC1183q;
import H.N0;
import H.P0;
import K.C1565w;
import Qj.j0;
import S.C2062f1;
import S1.H;
import V0.a0;
import W.I;
import android.app.Activity;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import com.apple.android.music.settings2.fragment.z;
import com.apple.mediaservices.amskit.authentication.AuthContext;
import com.apple.mediaservices.amskit.authentication.AuthContextChannelLinkKt;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt;
import com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt;
import com.apple.mediaservices.amsuikit.pageview.sheets.ErrorViewKt;
import com.apple.mediaservices.amsuikit.pageview.sheets.LoadingViewKt;
import com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt;
import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt;
import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt;
import com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerViewThemeKt;
import com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.utils.ContextUtilsKt;
import com.google.android.exoplayer2.C;
import java.lang.ref.WeakReference;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.InterfaceC2824d;
import p042bi.v;
import p312p1.C5651c1;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.Q;
import p506z0.S;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a{\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022$\u0010\u000e\u001a \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\t2$\u0010\u0010\u001a \b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\t2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\u0011\u001a%\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018²\u0006\u000e\u0010\u0017\u001a\u0004\u0018\u00010\u00008\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lkotlin/Function0;", "", "onClose", "LO0/i;", "modifier", PageViewKt.TAG, "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;LO0/i;Lz0/n;II)V", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "Lkotlin/coroutines/Continuation;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "", "onAuthenticate", "Ljava/net/URL;", "onLegacyWebView", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/p;Loi/p;LO0/i;Lz0/n;II)V", "PageViewDialog", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Lz0/n;I)V", "", "TAG", "Ljava/lang/String;", "nestedAuthPageViewState", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PageViewKt {
    private static final String TAG = "PageView";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$5, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass5 implements p308oi.r<ModalBottomSheetScope<PageViewContents, PageViewResult>, PageViewContents, InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ p308oi.p<URL, Continuation<? super Unit>, Object> $onLegacyWebView;
        final /* synthetic */ PageViewState $state;

        /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$5$2, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class AnonymousClass2 implements p308oi.r<InterfaceC1175m, PageViewContents.DisplayPage, InterfaceC6988n, Integer, Unit> {
            final /* synthetic */ PageViewContents $bottomSheetState;
            final /* synthetic */ p308oi.p<URL, Continuation<? super Unit>, Object> $onLegacyWebView;
            final /* synthetic */ PageViewState $state;
            final /* synthetic */ ModalBottomSheetScope<PageViewContents, PageViewResult> $this_NavigableModalBottomSheet;

            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope, PageViewState pageViewState, p308oi.p<? super URL, ? super Continuation<? super Unit>, ? extends Object> pVar, PageViewContents pageViewContents) {
                this.$this_NavigableModalBottomSheet = modalBottomSheetScope;
                this.$state = pageViewState;
                this.$onLegacyWebView = pVar;
                this.$bottomSheetState = pageViewContents;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(ModalBottomSheetScope modalBottomSheetScope, PageViewContents.DisplayPage displayPage) {
                modalBottomSheetScope.getModal$AMSUIKit_release().requestClose$AMSUIKit_release(new PageViewResult.Error(((PageViewContents.DisplayPage.Error) displayPage).getCause()));
                return Unit.f62964a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$10$lambda$9(ModalBottomSheetScope modalBottomSheetScope, PageViewResult it) {
                kotlin.jvm.internal.l.g(it, "it");
                modalBottomSheetScope.getModal$AMSUIKit_release().requestClose$AMSUIKit_release(it);
                return Unit.f62964a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$12$lambda$11(ModalBottomSheetScope modalBottomSheetScope) {
                modalBottomSheetScope.getModal$AMSUIKit_release().requestClose$AMSUIKit_release(PageViewResult.UserCancelled.INSTANCE);
                return Unit.f62964a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$14$lambda$13(ModalBottomSheetScope modalBottomSheetScope, PageViewResult it) {
                kotlin.jvm.internal.l.g(it, "it");
                modalBottomSheetScope.getModal$AMSUIKit_release().requestClose$AMSUIKit_release(it);
                return Unit.f62964a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$16$lambda$15(ModalBottomSheetScope modalBottomSheetScope, PageViewContents.DisplayPage.VerifySMS page) {
                kotlin.jvm.internal.l.g(page, "page");
                modalBottomSheetScope.getModal$AMSUIKit_release().addPage(new PageViewContents(page));
                return Unit.f62964a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$18$lambda$17(ModalBottomSheetScope modalBottomSheetScope) {
                modalBottomSheetScope.getModal$AMSUIKit_release().requestClose$AMSUIKit_release(PageViewResult.UserCancelled.INSTANCE);
                return Unit.f62964a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$20$lambda$19(ModalBottomSheetScope modalBottomSheetScope) {
                modalBottomSheetScope.getModal$AMSUIKit_release().requestClose$AMSUIKit_release(PageViewResult.UserCancelled.INSTANCE);
                return Unit.f62964a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$22$lambda$21(PageViewContents pageViewContents, PageViewContents.DisplayPage.VerifySMS it) {
                kotlin.jvm.internal.l.g(it, "it");
                pageViewContents.updateDisplayPage(it);
                return Unit.f62964a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$24$lambda$23(ModalBottomSheetScope modalBottomSheetScope) {
                modalBottomSheetScope.getModal$AMSUIKit_release().requestClose$AMSUIKit_release(PageViewResult.SMSVerified.INSTANCE);
                return Unit.f62964a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final PageViewFinanceHandler.Factory invoke$lambda$4$lambda$3(PageViewState pageViewState, p308oi.p pVar, PageViewContents.DisplayPage.ServiceProduct.Action.Transacting action) {
                kotlin.jvm.internal.l.g(action, "action");
                PageViewContext pageViewContext = pageViewState.getPageViewContext();
                PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink channelLink = action instanceof PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink ? (PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink) action : null;
                return pageViewContext.makeFinanceHandlerFactory$AMSUIKit_release(pVar, channelLink != null ? AuthContextChannelLinkKt.fromChannelLink(AuthContext.INSTANCE, channelLink.getLinkParams()) : null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$6$lambda$5(ModalBottomSheetScope modalBottomSheetScope, PageViewContents pageViewContents, PageViewState pageViewState, String url) {
                kotlin.jvm.internal.l.g(url, "url");
                if (((ModalBottomSheetState.PageWithState) modalBottomSheetScope.getModal$AMSUIKit_release().getCurrentPage$AMSUIKit_release().getValue()).getState() != pageViewContents) {
                    return Unit.f62964a;
                }
                PageViewContents pageViewContentsLoading = PageViewContents.INSTANCE.loading();
                modalBottomSheetScope.getModal$AMSUIKit_release().addPage(pageViewContentsLoading);
                URLPageContentsKt.handleURLPageStyle(new PageViewStyle.URL(url), pageViewState.getPageViewContext(), pageViewContentsLoading, modalBottomSheetScope.getModal$AMSUIKit_release());
                return Unit.f62964a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$8$lambda$7(ModalBottomSheetScope modalBottomSheetScope) {
                modalBottomSheetScope.getModal$AMSUIKit_release().requestClose$AMSUIKit_release(PageViewResult.UserCancelled.INSTANCE);
                return Unit.f62964a;
            }

            @Override // p308oi.r
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1175m interfaceC1175m, PageViewContents.DisplayPage displayPage, InterfaceC6988n interfaceC6988n, Integer num) {
                invoke(interfaceC1175m, displayPage, interfaceC6988n, num.intValue());
                return Unit.f62964a;
            }

            public final void invoke(InterfaceC1175m AnimatedContent, final PageViewContents.DisplayPage pageContentsState, InterfaceC6988n interfaceC6988n, int i10) {
                kotlin.jvm.internal.l.g(AnimatedContent, "$this$AnimatedContent");
                kotlin.jvm.internal.l.g(pageContentsState, "pageContentsState");
                if (pageContentsState.equals(PageViewContents.DisplayPage.Loading.INSTANCE)) {
                    interfaceC6988n.P(2027728291);
                    LoadingViewKt.LoadingView(C2062f1.d(O0.i.a.f14365a, 1.0f), interfaceC6988n, 6, 0);
                    interfaceC6988n.J();
                    return;
                }
                boolean z10 = pageContentsState instanceof PageViewContents.DisplayPage.Error;
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                boolean z11 = true;
                if (z10) {
                    interfaceC6988n.P(2027732136);
                    PageViewContents.DisplayPage.Error error = (PageViewContents.DisplayPage.Error) pageContentsState;
                    String strS = O1.q.s(interfaceC6988n, error.getMessageID());
                    interfaceC6988n.P(-1633490746);
                    boolean zC = interfaceC6988n.C(this.$this_NavigableModalBottomSheet);
                    if ((((i10 & 112) ^ 48) <= 32 || !interfaceC6988n.C(pageContentsState)) && (i10 & 48) != 32) {
                        z11 = false;
                    }
                    boolean z12 = z11 | zC;
                    final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope = this.$this_NavigableModalBottomSheet;
                    Object objA = interfaceC6988n.A();
                    if (z12 || objA == c0912a) {
                        objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.f
                            @Override // p308oi.a
                            public final Object invoke() {
                                return PageViewKt.AnonymousClass5.AnonymousClass2.invoke$lambda$1$lambda$0(modalBottomSheetScope, pageContentsState);
                            }
                        };
                        interfaceC6988n.t(objA);
                    }
                    interfaceC6988n.J();
                    ErrorViewKt.ErrorView(strS, (p308oi.a) objA, error.getOnRetry(), interfaceC6988n, 0);
                    interfaceC6988n.J();
                    return;
                }
                if (pageContentsState instanceof PageViewContents.DisplayPage.ServiceProduct) {
                    interfaceC6988n.P(2027744602);
                    PageViewContents.DisplayPage.ServiceProduct serviceProduct = (PageViewContents.DisplayPage.ServiceProduct) pageContentsState;
                    PageViewState pageViewState = this.$state;
                    interfaceC6988n.P(-1633490746);
                    boolean zC2 = interfaceC6988n.C(this.$state) | interfaceC6988n.C(this.$onLegacyWebView);
                    final PageViewState pageViewState2 = this.$state;
                    final p308oi.p<URL, Continuation<? super Unit>, Object> pVar = this.$onLegacyWebView;
                    Object objA2 = interfaceC6988n.A();
                    if (zC2 || objA2 == c0912a) {
                        objA2 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.k
                            @Override // p308oi.l
                            public final Object invoke(Object obj) {
                                return PageViewKt.AnonymousClass5.AnonymousClass2.invoke$lambda$4$lambda$3(pageViewState2, pVar, (PageViewContents.DisplayPage.ServiceProduct.Action.Transacting) obj);
                            }
                        };
                        interfaceC6988n.t(objA2);
                    }
                    p308oi.l lVar = (p308oi.l) objA2;
                    interfaceC6988n.J();
                    interfaceC6988n.P(-1746271574);
                    boolean zC3 = interfaceC6988n.C(this.$this_NavigableModalBottomSheet) | interfaceC6988n.O(this.$bottomSheetState) | interfaceC6988n.C(this.$state);
                    final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope2 = this.$this_NavigableModalBottomSheet;
                    final PageViewContents pageViewContents = this.$bottomSheetState;
                    final PageViewState pageViewState3 = this.$state;
                    Object objA3 = interfaceC6988n.A();
                    if (zC3 || objA3 == c0912a) {
                        objA3 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.l
                            @Override // p308oi.l
                            public final Object invoke(Object obj) {
                                return PageViewKt.AnonymousClass5.AnonymousClass2.invoke$lambda$6$lambda$5(modalBottomSheetScope2, pageViewContents, pageViewState3, (String) obj);
                            }
                        };
                        interfaceC6988n.t(objA3);
                    }
                    p308oi.l lVar2 = (p308oi.l) objA3;
                    interfaceC6988n.J();
                    interfaceC6988n.P(5004770);
                    boolean zC4 = interfaceC6988n.C(this.$this_NavigableModalBottomSheet);
                    final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope3 = this.$this_NavigableModalBottomSheet;
                    Object objA4 = interfaceC6988n.A();
                    if (zC4 || objA4 == c0912a) {
                        objA4 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.m
                            @Override // p308oi.a
                            public final Object invoke() {
                                return PageViewKt.AnonymousClass5.AnonymousClass2.invoke$lambda$8$lambda$7(modalBottomSheetScope3);
                            }
                        };
                        interfaceC6988n.t(objA4);
                    }
                    p308oi.a aVar = (p308oi.a) objA4;
                    interfaceC6988n.J();
                    interfaceC6988n.P(5004770);
                    boolean zC5 = interfaceC6988n.C(this.$this_NavigableModalBottomSheet);
                    final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope4 = this.$this_NavigableModalBottomSheet;
                    Object objA5 = interfaceC6988n.A();
                    if (zC5 || objA5 == c0912a) {
                        objA5 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.n
                            @Override // p308oi.l
                            public final Object invoke(Object obj) {
                                return PageViewKt.AnonymousClass5.AnonymousClass2.invoke$lambda$10$lambda$9(modalBottomSheetScope4, (PageViewResult) obj);
                            }
                        };
                        interfaceC6988n.t(objA5);
                    }
                    interfaceC6988n.J();
                    ServiceProductViewKt.ServiceProductView(serviceProduct, pageViewState, lVar, lVar2, aVar, (p308oi.l) objA5, interfaceC6988n, 0);
                    interfaceC6988n.J();
                    return;
                }
                if (pageContentsState instanceof PageViewContents.DisplayPage.ServiceMultiPlatter) {
                    interfaceC6988n.P(2027793441);
                    PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter = (PageViewContents.DisplayPage.ServiceMultiPlatter) pageContentsState;
                    PageViewState pageViewState4 = this.$state;
                    PageViewFinanceHandler.Factory factoryMakeFinanceHandlerFactory$AMSUIKit_release$default = PageViewContext.makeFinanceHandlerFactory$AMSUIKit_release$default(pageViewState4.getPageViewContext(), this.$onLegacyWebView, null, 2, null);
                    interfaceC6988n.P(5004770);
                    boolean zC6 = interfaceC6988n.C(this.$this_NavigableModalBottomSheet);
                    final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope5 = this.$this_NavigableModalBottomSheet;
                    Object objA6 = interfaceC6988n.A();
                    if (zC6 || objA6 == c0912a) {
                        objA6 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.o
                            @Override // p308oi.a
                            public final Object invoke() {
                                return PageViewKt.AnonymousClass5.AnonymousClass2.invoke$lambda$12$lambda$11(modalBottomSheetScope5);
                            }
                        };
                        interfaceC6988n.t(objA6);
                    }
                    p308oi.a aVar2 = (p308oi.a) objA6;
                    interfaceC6988n.J();
                    interfaceC6988n.P(5004770);
                    boolean zC7 = interfaceC6988n.C(this.$this_NavigableModalBottomSheet);
                    final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope6 = this.$this_NavigableModalBottomSheet;
                    Object objA7 = interfaceC6988n.A();
                    if (zC7 || objA7 == c0912a) {
                        objA7 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.p
                            @Override // p308oi.l
                            public final Object invoke(Object obj) {
                                return PageViewKt.AnonymousClass5.AnonymousClass2.invoke$lambda$14$lambda$13(modalBottomSheetScope6, (PageViewResult) obj);
                            }
                        };
                        interfaceC6988n.t(objA7);
                    }
                    interfaceC6988n.J();
                    ServiceMultiPlatterViewKt.ServiceMultiPlatterView(serviceMultiPlatter, pageViewState4, factoryMakeFinanceHandlerFactory$AMSUIKit_release$default, aVar2, (p308oi.l) objA7, interfaceC6988n, 0);
                    interfaceC6988n.J();
                    return;
                }
                if (pageContentsState instanceof PageViewContents.DisplayPage.SendSMS) {
                    interfaceC6988n.P(-1562418410);
                    PageViewContents.DisplayPage.SendSMS sendSMS = (PageViewContents.DisplayPage.SendSMS) pageContentsState;
                    PageViewFinanceHandler.Factory factoryMakeFinanceHandlerFactory$AMSUIKit_release$default2 = PageViewContext.makeFinanceHandlerFactory$AMSUIKit_release$default(this.$state.getPageViewContext(), this.$onLegacyWebView, null, 2, null);
                    PageViewState pageViewState5 = this.$state;
                    interfaceC6988n.P(5004770);
                    boolean zC8 = interfaceC6988n.C(this.$this_NavigableModalBottomSheet);
                    final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope7 = this.$this_NavigableModalBottomSheet;
                    Object objA8 = interfaceC6988n.A();
                    if (zC8 || objA8 == c0912a) {
                        objA8 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.q
                            @Override // p308oi.l
                            public final Object invoke(Object obj) {
                                return PageViewKt.AnonymousClass5.AnonymousClass2.invoke$lambda$16$lambda$15(modalBottomSheetScope7, (PageViewContents.DisplayPage.VerifySMS) obj);
                            }
                        };
                        interfaceC6988n.t(objA8);
                    }
                    p308oi.l lVar3 = (p308oi.l) objA8;
                    interfaceC6988n.J();
                    interfaceC6988n.P(5004770);
                    boolean zC9 = interfaceC6988n.C(this.$this_NavigableModalBottomSheet);
                    final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope8 = this.$this_NavigableModalBottomSheet;
                    Object objA9 = interfaceC6988n.A();
                    if (zC9 || objA9 == c0912a) {
                        objA9 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.g
                            @Override // p308oi.a
                            public final Object invoke() {
                                return PageViewKt.AnonymousClass5.AnonymousClass2.invoke$lambda$18$lambda$17(modalBottomSheetScope8);
                            }
                        };
                        interfaceC6988n.t(objA9);
                    }
                    interfaceC6988n.J();
                    SendSMSViewKt.SendSMSView(pageViewState5, sendSMS, (p308oi.l<? super PageViewContents.DisplayPage.VerifySMS, Unit>) lVar3, (p308oi.a<Unit>) objA9, factoryMakeFinanceHandlerFactory$AMSUIKit_release$default2, interfaceC6988n, 0);
                    interfaceC6988n.J();
                    return;
                }
                if (!(pageContentsState instanceof PageViewContents.DisplayPage.VerifySMS)) {
                    if (!(pageContentsState instanceof PageViewContents.DisplayPage.WebContainerRoot)) {
                        interfaceC6988n.P(2027729385);
                        interfaceC6988n.J();
                        throw new p020ai.n();
                    }
                    interfaceC6988n.P(2027844629);
                    WebContainerViewThemeKt.WebContainerTheme(H0.i.c(-1912236659, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewKt.PageView.5.2.13
                        @Override // p308oi.p
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC6988n interfaceC6988n2, int i11) {
                            if ((i11 & 3) == 2 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                            } else {
                                ((PageViewContents.DisplayPage.WebContainerRoot) pageContentsState).getView().Render(interfaceC6988n2, 0);
                            }
                        }
                    }, interfaceC6988n), interfaceC6988n, 6);
                    interfaceC6988n.J();
                    return;
                }
                interfaceC6988n.P(-1561908894);
                PageViewContents.DisplayPage.VerifySMS verifySMS = (PageViewContents.DisplayPage.VerifySMS) pageContentsState;
                PageViewFinanceHandler.Factory factoryMakeFinanceHandlerFactory$AMSUIKit_release$default3 = PageViewContext.makeFinanceHandlerFactory$AMSUIKit_release$default(this.$state.getPageViewContext(), this.$onLegacyWebView, null, 2, null);
                PageViewState pageViewState6 = this.$state;
                interfaceC6988n.P(5004770);
                boolean zC10 = interfaceC6988n.C(this.$this_NavigableModalBottomSheet);
                final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope9 = this.$this_NavigableModalBottomSheet;
                Object objA10 = interfaceC6988n.A();
                if (zC10 || objA10 == c0912a) {
                    objA10 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.h
                        @Override // p308oi.a
                        public final Object invoke() {
                            return PageViewKt.AnonymousClass5.AnonymousClass2.invoke$lambda$20$lambda$19(modalBottomSheetScope9);
                        }
                    };
                    interfaceC6988n.t(objA10);
                }
                p308oi.a aVar3 = (p308oi.a) objA10;
                interfaceC6988n.J();
                interfaceC6988n.P(5004770);
                boolean zO = interfaceC6988n.O(this.$bottomSheetState);
                final PageViewContents pageViewContents2 = this.$bottomSheetState;
                Object objA11 = interfaceC6988n.A();
                if (zO || objA11 == c0912a) {
                    objA11 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.i
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            return PageViewKt.AnonymousClass5.AnonymousClass2.invoke$lambda$22$lambda$21(pageViewContents2, (PageViewContents.DisplayPage.VerifySMS) obj);
                        }
                    };
                    interfaceC6988n.t(objA11);
                }
                p308oi.l lVar4 = (p308oi.l) objA11;
                interfaceC6988n.J();
                interfaceC6988n.P(5004770);
                boolean zC11 = interfaceC6988n.C(this.$this_NavigableModalBottomSheet);
                final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope10 = this.$this_NavigableModalBottomSheet;
                Object objA12 = interfaceC6988n.A();
                if (zC11 || objA12 == c0912a) {
                    objA12 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.j
                        @Override // p308oi.a
                        public final Object invoke() {
                            return PageViewKt.AnonymousClass5.AnonymousClass2.invoke$lambda$24$lambda$23(modalBottomSheetScope10);
                        }
                    };
                    interfaceC6988n.t(objA12);
                }
                interfaceC6988n.J();
                VerifySMSViewKt.VerifyView(verifySMS, pageViewState6, (p308oi.a<Unit>) aVar3, (p308oi.l<? super PageViewContents.DisplayPage.VerifySMS, Unit>) lVar4, (p308oi.a<Unit>) objA12, factoryMakeFinanceHandlerFactory$AMSUIKit_release$default3, interfaceC6988n, 0);
                interfaceC6988n.J();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass5(PageViewState pageViewState, p308oi.p<? super URL, ? super Continuation<? super Unit>, ? extends Object> pVar) {
            this.$state = pageViewState;
            this.$onLegacyWebView = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C1154b0 invoke$lambda$1$lambda$0(InterfaceC1183q AnimatedContent) {
            kotlin.jvm.internal.l.g(AnimatedContent, "$this$AnimatedContent");
            N0 n0E = C1182p0.e(null, 3);
            P0 p0F = C1182p0.f(null, 3);
            int i10 = C1155c.f5745b;
            return new C1154b0(n0E, p0F);
        }

        @Override // p308oi.r
        public /* bridge */ /* synthetic */ Unit invoke(ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope, PageViewContents pageViewContents, InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(modalBottomSheetScope, pageViewContents, interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(ModalBottomSheetScope<PageViewContents, PageViewResult> NavigableModalBottomSheet, PageViewContents bottomSheetState, InterfaceC6988n interfaceC6988n, int i10) {
            kotlin.jvm.internal.l.g(NavigableModalBottomSheet, "$this$NavigableModalBottomSheet");
            kotlin.jvm.internal.l.g(bottomSheetState, "bottomSheetState");
            PageViewContents.DisplayPage value = bottomSheetState.getDisplayPage().getValue();
            O0.i iVarB = C1565w.b(O0.i.a.f14365a, AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC6988n, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a);
            interfaceC6988n.P(1849434622);
            Object objA = interfaceC6988n.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new e();
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            C1155c.b(value, iVarB, (p308oi.l) objA, null, null, null, H0.i.c(-520794432, true, new AnonymousClass2(NavigableModalBottomSheet, this.$state, this.$onLegacyWebView, bottomSheetState), interfaceC6988n), interfaceC6988n, 1573248, 56);
        }
    }

    public static final void PageView(PageViewState state, p308oi.a<Unit> onClose, O0.i iVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        O0.i iVar2;
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(onClose, "onClose");
        C6994q c6994qI = interfaceC6988n.i(1918553034);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(state) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(onClose) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(iVar) ? 256 : 128;
        }
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            O0.i iVar3 = i13 != 0 ? O0.i.a.f14365a : iVar;
            PageView(state, onClose, null, null, iVar3, c6994qI, (i12 & 14) | 3456 | (i12 & 112) | ((i12 << 6) & 57344), 0);
            iVar2 = iVar3;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new a(state, onClose, iVar2, i10, i11, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageView$lambda$0(PageViewState pageViewState, p308oi.a aVar, O0.i iVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        PageView(pageViewState, aVar, iVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    private static final PageViewState PageView$lambda$10(D1<PageViewState> d10) {
        return d10.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageView$lambda$13$lambda$12$lambda$11(PageViewState pageViewState) {
        pageViewState.getPageViewContext().getNestedAuthPageViewState$AMSUIKit_release().setValue(null);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageView$lambda$14(PageViewState pageViewState, p308oi.a aVar, p308oi.p pVar, p308oi.p pVar2, O0.i iVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        PageView(pageViewState, aVar, pVar, pVar2, iVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q PageView$lambda$4$lambda$3(PageViewState pageViewState, final Context context, S DisposableEffect) {
        kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
        final j0<WeakReference<Context>> activityContextHint = pageViewState.getPageViewContext().getActivityContextHint();
        activityContextHint.setValue(new WeakReference<>(context));
        return new Q() { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$lambda$4$lambda$3$$inlined$onDispose$1
            @Override // p506z0.Q
            public void dispose() {
                if (((WeakReference) activityContextHint.getValue()).get() == context) {
                    activityContextHint.setValue(new WeakReference(null));
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q PageView$lambda$9$lambda$8(final PageViewState pageViewState, final Context context, S DisposableEffect) {
        kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
        pageViewState.getPageViewContext().onPresented();
        return new Q() { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$lambda$9$lambda$8$$inlined$onDispose$1
            @Override // p506z0.Q
            public void dispose() {
                Activity activityFindActivity = ContextUtilsKt.findActivity(context);
                if (activityFindActivity == null || !activityFindActivity.isChangingConfigurations()) {
                    pageViewState.getPageViewContext().onPresenterGone();
                }
            }
        };
    }

    private static final void PageViewDialog(PageViewState pageViewState, p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        int i12 = 0;
        C6994q c6994qI = interfaceC6988n.i(1762609397);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(pageViewState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            PageViewState.Dialog dialog = (PageViewState.Dialog) v.d0(pageViewState.getPageViewContext().getDialog$AMSUIKit_release());
            c6994qI.P(1650522020);
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (dialog != null) {
                c6994qI.F(1644323245, dialog.getDialogRequest());
                DialogRequest dialogRequest = dialog.getDialogRequest();
                c6994qI.P(-1633490746);
                boolean zC = c6994qI.C(pageViewState) | c6994qI.C(dialog);
                Object objA = c6994qI.A();
                if (zC || objA == c0912a) {
                    objA = new d(pageViewState, i12, dialog);
                    c6994qI.t(objA);
                }
                p308oi.l lVar = (p308oi.l) objA;
                c6994qI.Y(false);
                AppleDialogKt.AppleDialog(dialogRequest, lVar, new H(4, dialog.getEnableBackButton() && dialog.getAllowDismiss(), dialog.getAllowDismiss()), C5651c1.a(O0.i.a.f14365a, "dialog"), c6994qI, 3072, 0);
                c6994qI.Y(false);
                Unit unit = Unit.f62964a;
            }
            c6994qI.Y(false);
            if (pageViewState.isMainDialogComplete$AMSUIKit_release()) {
                Unit unit2 = Unit.f62964a;
                c6994qI.P(5004770);
                boolean z10 = (i11 & 112) == 32;
                Object objA2 = c6994qI.A();
                if (z10 || objA2 == c0912a) {
                    objA2 = new PageViewKt$PageViewDialog$2$1(aVar, null);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                V.g(unit2, (p308oi.p) objA2, c6994qI);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new I(pageViewState, aVar, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageViewDialog$lambda$17$lambda$16$lambda$15(PageViewState pageViewState, PageViewState.Dialog dialog, Expected result) {
        kotlin.jvm.internal.l.g(result, "result");
        pageViewState.getPageViewContext().completeDialog(dialog, result);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageViewDialog$lambda$19(PageViewState pageViewState, p308oi.a aVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        PageViewDialog(pageViewState, aVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:60:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x010e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0157 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x0159  */
    /* JADX WARN: Code duplicated, block: B:71:0x017d  */
    /* JADX WARN: Code duplicated, block: B:73:0x018d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x018f  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    @InterfaceC2824d
    public static final void PageView(final PageViewState state, p308oi.a<Unit> aVar, final p308oi.p<? super AuthenticateRequest, ? super Continuation<? super AuthenticateResult>, ? extends Object> pVar, final p308oi.p<? super URL, ? super Continuation<? super Unit>, ? extends Object> pVar2, O0.i iVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final O0.i iVar2;
        int i13;
        long jM458getTintColor0d7_KjU;
        Context context;
        boolean zC;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        boolean zC2;
        Object objA2;
        Object objA3;
        boolean zC3;
        Object objA4;
        PageViewState pageViewStatePageView$lambda$10;
        boolean zC4;
        Object objA5;
        S0 s0A0;
        final p308oi.a<Unit> onClose = aVar;
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(onClose, "onClose");
        C6994q c6994qI = interfaceC6988n.i(-839596694);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(state) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(onClose) ? 32 : 16;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c6994qI.C(pVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i14 = i11 & 16;
        if (i14 == 0) {
            if ((i10 & 24576) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
            }
            i13 = i12;
            if ((i13 & 9235) != 9234 && c6994qI.j()) {
                c6994qI.I();
            } else {
                if (i14 != 0) {
                    iVar2 = O0.i.a.f14365a;
                }
                jM458getTintColor0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).m458getTintColor0d7_KjU();
                context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
                Unit unit = Unit.f62964a;
                c6994qI.P(-1633490746);
                zC = c6994qI.C(state) | c6994qI.f(jM458getTintColor0d7_KjU);
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (!zC || objA == c0912a) {
                    objA = new PageViewKt$PageView$2$1(state, jM458getTintColor0d7_KjU, null);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                V.g(unit, (p308oi.p) objA, c6994qI);
                c6994qI.P(-1633490746);
                zC2 = c6994qI.C(state) | c6994qI.C(context);
                objA2 = c6994qI.A();
                if (!zC2 || objA2 == c0912a) {
                    objA2 = new b(state, 0, context);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                V.a(state, context, (p308oi.l) objA2, c6994qI);
                ModalBottomSheetState<PageViewContents, PageViewResult> modalState = state.getPageViewContext().getModalState();
                c6994qI.P(1849434622);
                objA3 = c6994qI.A();
                if (objA3 == c0912a) {
                    objA3 = new Rb.m(2);
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                NavigableModalBottomSheetKt.NavigableModalBottomSheet(modalState, (p308oi.a) objA3, onClose, iVar2, H0.i.c(473549836, true, new AnonymousClass5(state, pVar2), c6994qI), c6994qI, ((i13 << 3) & 896) | 24624 | ((i13 >> 3) & 7168), 0);
                onClose = onClose;
                O0.i iVar3 = iVar2;
                PageViewDialog(state, onClose, c6994qI, i13 & 126);
                c6994qI.P(-1633490746);
                zC3 = c6994qI.C(state) | c6994qI.C(context);
                objA4 = c6994qI.A();
                if (!zC3 || objA4 == c0912a) {
                    objA4 = new z(state, 1, context);
                    c6994qI.t(objA4);
                }
                c6994qI.Y(false);
                V.c(state, (p308oi.l) objA4, c6994qI);
                pageViewStatePageView$lambda$10 = PageView$lambda$10(C4.f.c(state.getPageViewContext().getNestedAuthPageViewState$AMSUIKit_release(), c6994qI));
                if (pageViewStatePageView$lambda$10 != null) {
                    c6994qI.P(5004770);
                    zC4 = c6994qI.C(state);
                    objA5 = c6994qI.A();
                    if (!zC4 || objA5 == c0912a) {
                        objA5 = new F5.j(state, 7);
                        c6994qI.t(objA5);
                    }
                    c6994qI.Y(false);
                    PageView(pageViewStatePageView$lambda$10, (p308oi.a) objA5, null, c6994qI, 0, 4);
                }
                iVar2 = iVar3;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.c
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        PageViewState pageViewState = state;
                        p308oi.a aVar2 = onClose;
                        int i15 = i10;
                        int i16 = i11;
                        return PageViewKt.PageView$lambda$14(pageViewState, aVar2, pVar, pVar2, iVar2, i15, i16, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 24576;
        iVar2 = iVar;
        i13 = i12;
        if ((i13 & 9235) != 9234) {
            if (i14 != 0) {
                iVar2 = O0.i.a.f14365a;
            }
            jM458getTintColor0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).m458getTintColor0d7_KjU();
            context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            Unit unit2 = Unit.f62964a;
            c6994qI.P(-1633490746);
            zC = c6994qI.C(state) | c6994qI.f(jM458getTintColor0d7_KjU);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (!zC) {
                objA = new PageViewKt$PageView$2$1(state, jM458getTintColor0d7_KjU, null);
                c6994qI.t(objA);
            } else {
                objA = new PageViewKt$PageView$2$1(state, jM458getTintColor0d7_KjU, null);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            V.g(unit2, (p308oi.p) objA, c6994qI);
            c6994qI.P(-1633490746);
            zC2 = c6994qI.C(state) | c6994qI.C(context);
            objA2 = c6994qI.A();
            if (!zC2) {
                objA2 = new b(state, 0, context);
                c6994qI.t(objA2);
            } else {
                objA2 = new b(state, 0, context);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            V.a(state, context, (p308oi.l) objA2, c6994qI);
            ModalBottomSheetState<PageViewContents, PageViewResult> modalState2 = state.getPageViewContext().getModalState();
            c6994qI.P(1849434622);
            objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new Rb.m(2);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            NavigableModalBottomSheetKt.NavigableModalBottomSheet(modalState2, (p308oi.a) objA3, onClose, iVar2, H0.i.c(473549836, true, new AnonymousClass5(state, pVar2), c6994qI), c6994qI, ((i13 << 3) & 896) | 24624 | ((i13 >> 3) & 7168), 0);
            onClose = onClose;
            O0.i iVar4 = iVar2;
            PageViewDialog(state, onClose, c6994qI, i13 & 126);
            c6994qI.P(-1633490746);
            zC3 = c6994qI.C(state) | c6994qI.C(context);
            objA4 = c6994qI.A();
            if (!zC3) {
                objA4 = new z(state, 1, context);
                c6994qI.t(objA4);
            } else {
                objA4 = new z(state, 1, context);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            V.c(state, (p308oi.l) objA4, c6994qI);
            pageViewStatePageView$lambda$10 = PageView$lambda$10(C4.f.c(state.getPageViewContext().getNestedAuthPageViewState$AMSUIKit_release(), c6994qI));
            if (pageViewStatePageView$lambda$10 != null) {
                c6994qI.P(5004770);
                zC4 = c6994qI.C(state);
                objA5 = c6994qI.A();
                if (!zC4) {
                    objA5 = new F5.j(state, 7);
                    c6994qI.t(objA5);
                } else {
                    objA5 = new F5.j(state, 7);
                    c6994qI.t(objA5);
                }
                c6994qI.Y(false);
                PageView(pageViewStatePageView$lambda$10, (p308oi.a) objA5, null, c6994qI, 0, 4);
            }
            iVar2 = iVar4;
        } else {
            if (i14 != 0) {
                iVar2 = O0.i.a.f14365a;
            }
            jM458getTintColor0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).m458getTintColor0d7_KjU();
            context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            Unit unit3 = Unit.f62964a;
            c6994qI.P(-1633490746);
            zC = c6994qI.C(state) | c6994qI.f(jM458getTintColor0d7_KjU);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (!zC) {
                objA = new PageViewKt$PageView$2$1(state, jM458getTintColor0d7_KjU, null);
                c6994qI.t(objA);
            } else {
                objA = new PageViewKt$PageView$2$1(state, jM458getTintColor0d7_KjU, null);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            V.g(unit3, (p308oi.p) objA, c6994qI);
            c6994qI.P(-1633490746);
            zC2 = c6994qI.C(state) | c6994qI.C(context);
            objA2 = c6994qI.A();
            if (!zC2) {
                objA2 = new b(state, 0, context);
                c6994qI.t(objA2);
            } else {
                objA2 = new b(state, 0, context);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            V.a(state, context, (p308oi.l) objA2, c6994qI);
            ModalBottomSheetState<PageViewContents, PageViewResult> modalState3 = state.getPageViewContext().getModalState();
            c6994qI.P(1849434622);
            objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new Rb.m(2);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            NavigableModalBottomSheetKt.NavigableModalBottomSheet(modalState3, (p308oi.a) objA3, onClose, iVar2, H0.i.c(473549836, true, new AnonymousClass5(state, pVar2), c6994qI), c6994qI, ((i13 << 3) & 896) | 24624 | ((i13 >> 3) & 7168), 0);
            onClose = onClose;
            O0.i iVar5 = iVar2;
            PageViewDialog(state, onClose, c6994qI, i13 & 126);
            c6994qI.P(-1633490746);
            zC3 = c6994qI.C(state) | c6994qI.C(context);
            objA4 = c6994qI.A();
            if (!zC3) {
                objA4 = new z(state, 1, context);
                c6994qI.t(objA4);
            } else {
                objA4 = new z(state, 1, context);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            V.c(state, (p308oi.l) objA4, c6994qI);
            pageViewStatePageView$lambda$10 = PageView$lambda$10(C4.f.c(state.getPageViewContext().getNestedAuthPageViewState$AMSUIKit_release(), c6994qI));
            if (pageViewStatePageView$lambda$10 != null) {
                c6994qI.P(5004770);
                zC4 = c6994qI.C(state);
                objA5 = c6994qI.A();
                if (!zC4) {
                    objA5 = new F5.j(state, 7);
                    c6994qI.t(objA5);
                } else {
                    objA5 = new F5.j(state, 7);
                    c6994qI.t(objA5);
                }
                c6994qI.Y(false);
                PageView(pageViewStatePageView$lambda$10, (p308oi.a) objA5, null, c6994qI, 0, 4);
            }
            iVar2 = iVar5;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.c
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PageViewState pageViewState = state;
                    p308oi.a aVar2 = onClose;
                    int i15 = i10;
                    int i16 = i11;
                    return PageViewKt.PageView$lambda$14(pageViewState, aVar2, pVar, pVar2, iVar2, i15, i16, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }
}
