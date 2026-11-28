package com.apple.mediaservices.amsuikit.pageview;

import ai.C8537n;
import ai.InterfaceC8527d;
import android.app.Activity;
import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings2.fragment.C14978z;
import com.apple.mediaservices.amskit.authentication.AuthContext;
import com.apple.mediaservices.amskit.authentication.AuthContextChannelLinkKt;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt;
import com.apple.mediaservices.amsuikit.p588ui.components.AppleDialogKt;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt;
import com.apple.mediaservices.amsuikit.pageview.sheets.ErrorViewKt;
import com.apple.mediaservices.amsuikit.pageview.sheets.LoadingViewKt;
import com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt;
import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt;
import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt;
import com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerViewThemeKt;
import com.apple.mediaservices.amsuikit.utils.ContextUtilsKt;
import com.google.android.exoplayer2.C16311C;
import java.lang.ref.WeakReference;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p114F5.C1288j;
import p150H.C1763N0;
import p150H.C1767P0;
import p150H.C1791b0;
import p150H.C1793c;
import p150H.C1824p0;
import p150H.InterfaceC1817m;
import p150H.InterfaceC1825q;
import p151H0.C1853i;
import p212K.C3058w;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p355Qj.InterfaceC4871j0;
import p368Rb.C5067m;
import p377S.C5589f1;
import p379S1.C5684H;
import p438V0.C6981a0;
import p457W.C7292I;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;
import p808p1.C21436c1;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a{\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022$\u0010\u000e\u001a \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\t2$\u0010\u0010\u001a \b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\t2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\u0011\u001a%\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018²\u0006\u000e\u0010\u0017\u001a\u0004\u0018\u00010\u00008\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lkotlin/Function0;", "", "onClose", "LO0/i;", "modifier", PageViewKt.TAG, "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;LO0/i;Lz0/n;II)V", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "Lkotlin/coroutines/Continuation;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "", "onAuthenticate", "Ljava/net/URL;", "onLegacyWebView", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/p;Loi/p;LO0/i;Lz0/n;II)V", "PageViewDialog", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Lz0/n;I)V", "", "TAG", "Ljava/lang/String;", "nestedAuthPageViewState", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PageViewKt {
    private static final String TAG = "PageView";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$5 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C159945 implements InterfaceC21239r<ModalBottomSheetScope<PageViewContents, PageViewResult>, PageViewContents, InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ InterfaceC21237p<URL, Continuation<? super Unit>, Object> $onLegacyWebView;
        final /* synthetic */ PageViewState $state;

        /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$5$2, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class AnonymousClass2 implements InterfaceC21239r<InterfaceC1817m, PageViewContents.DisplayPage, InterfaceC25604n, Integer, Unit> {
            final /* synthetic */ PageViewContents $bottomSheetState;
            final /* synthetic */ InterfaceC21237p<URL, Continuation<? super Unit>, Object> $onLegacyWebView;
            final /* synthetic */ PageViewState $state;
            final /* synthetic */ ModalBottomSheetScope<PageViewContents, PageViewResult> $this_NavigableModalBottomSheet;

            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope, PageViewState pageViewState, InterfaceC21237p<? super URL, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, PageViewContents pageViewContents) {
                this.$this_NavigableModalBottomSheet = modalBottomSheetScope;
                this.$state = pageViewState;
                this.$onLegacyWebView = interfaceC21237p;
                this.$bottomSheetState = pageViewContents;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(ModalBottomSheetScope modalBottomSheetScope, PageViewContents.DisplayPage displayPage) {
                modalBottomSheetScope.getModal$AMSUIKit_release().requestClose$AMSUIKit_release(new PageViewResult.Error(((PageViewContents.DisplayPage.Error) displayPage).getCause()));
                return Unit.f64582a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$10$lambda$9(ModalBottomSheetScope modalBottomSheetScope, PageViewResult it) {
                C19981l.m26525g(it, "it");
                modalBottomSheetScope.getModal$AMSUIKit_release().requestClose$AMSUIKit_release(it);
                return Unit.f64582a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$12$lambda$11(ModalBottomSheetScope modalBottomSheetScope) {
                modalBottomSheetScope.getModal$AMSUIKit_release().requestClose$AMSUIKit_release(PageViewResult.UserCancelled.INSTANCE);
                return Unit.f64582a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$14$lambda$13(ModalBottomSheetScope modalBottomSheetScope, PageViewResult it) {
                C19981l.m26525g(it, "it");
                modalBottomSheetScope.getModal$AMSUIKit_release().requestClose$AMSUIKit_release(it);
                return Unit.f64582a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$16$lambda$15(ModalBottomSheetScope modalBottomSheetScope, PageViewContents.DisplayPage.VerifySMS page) {
                C19981l.m26525g(page, "page");
                modalBottomSheetScope.getModal$AMSUIKit_release().addPage(new PageViewContents(page));
                return Unit.f64582a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$18$lambda$17(ModalBottomSheetScope modalBottomSheetScope) {
                modalBottomSheetScope.getModal$AMSUIKit_release().requestClose$AMSUIKit_release(PageViewResult.UserCancelled.INSTANCE);
                return Unit.f64582a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$20$lambda$19(ModalBottomSheetScope modalBottomSheetScope) {
                modalBottomSheetScope.getModal$AMSUIKit_release().requestClose$AMSUIKit_release(PageViewResult.UserCancelled.INSTANCE);
                return Unit.f64582a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$22$lambda$21(PageViewContents pageViewContents, PageViewContents.DisplayPage.VerifySMS it) {
                C19981l.m26525g(it, "it");
                pageViewContents.updateDisplayPage(it);
                return Unit.f64582a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$24$lambda$23(ModalBottomSheetScope modalBottomSheetScope) {
                modalBottomSheetScope.getModal$AMSUIKit_release().requestClose$AMSUIKit_release(PageViewResult.SMSVerified.INSTANCE);
                return Unit.f64582a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final PageViewFinanceHandler.Factory invoke$lambda$4$lambda$3(PageViewState pageViewState, InterfaceC21237p interfaceC21237p, PageViewContents.DisplayPage.ServiceProduct.Action.Transacting action) {
                C19981l.m26525g(action, "action");
                PageViewContext pageViewContext = pageViewState.getPageViewContext();
                PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink channelLink = action instanceof PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink ? (PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink) action : null;
                return pageViewContext.makeFinanceHandlerFactory$AMSUIKit_release(interfaceC21237p, channelLink != null ? AuthContextChannelLinkKt.fromChannelLink(AuthContext.INSTANCE, channelLink.getLinkParams()) : null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$6$lambda$5(ModalBottomSheetScope modalBottomSheetScope, PageViewContents pageViewContents, PageViewState pageViewState, String url) {
                C19981l.m26525g(url, "url");
                if (((ModalBottomSheetState.PageWithState) modalBottomSheetScope.getModal$AMSUIKit_release().getCurrentPage$AMSUIKit_release().getValue()).getState() != pageViewContents) {
                    return Unit.f64582a;
                }
                PageViewContents pageViewContentsLoading = PageViewContents.INSTANCE.loading();
                modalBottomSheetScope.getModal$AMSUIKit_release().addPage(pageViewContentsLoading);
                URLPageContentsKt.handleURLPageStyle(new PageViewStyle.URL(url), pageViewState.getPageViewContext(), pageViewContentsLoading, modalBottomSheetScope.getModal$AMSUIKit_release());
                return Unit.f64582a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$8$lambda$7(ModalBottomSheetScope modalBottomSheetScope) {
                modalBottomSheetScope.getModal$AMSUIKit_release().requestClose$AMSUIKit_release(PageViewResult.UserCancelled.INSTANCE);
                return Unit.f64582a;
            }

            @Override // p803oi.InterfaceC21239r
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1817m interfaceC1817m, PageViewContents.DisplayPage displayPage, InterfaceC25604n interfaceC25604n, Integer num) {
                invoke(interfaceC1817m, displayPage, interfaceC25604n, num.intValue());
                return Unit.f64582a;
            }

            public final void invoke(InterfaceC1817m AnimatedContent, final PageViewContents.DisplayPage pageContentsState, InterfaceC25604n interfaceC25604n, int i10) {
                C19981l.m26525g(AnimatedContent, "$this$AnimatedContent");
                C19981l.m26525g(pageContentsState, "pageContentsState");
                if (pageContentsState.equals(PageViewContents.DisplayPage.Loading.INSTANCE)) {
                    interfaceC25604n.mo31810P(2027728291);
                    LoadingViewKt.LoadingView(C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f), interfaceC25604n, 6, 0);
                    interfaceC25604n.mo31804J();
                    return;
                }
                boolean z10 = pageContentsState instanceof PageViewContents.DisplayPage.Error;
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                boolean z11 = true;
                if (z10) {
                    interfaceC25604n.mo31810P(2027732136);
                    PageViewContents.DisplayPage.Error error = (PageViewContents.DisplayPage.Error) pageContentsState;
                    String strM6520s = C4303q.m6520s(interfaceC25604n, error.getMessageID());
                    interfaceC25604n.mo31810P(-1633490746);
                    boolean zMo31797C = interfaceC25604n.mo31797C(this.$this_NavigableModalBottomSheet);
                    if ((((i10 & 112) ^ 48) <= 32 || !interfaceC25604n.mo31797C(pageContentsState)) && (i10 & 48) != 32) {
                        z11 = false;
                    }
                    boolean z12 = z11 | zMo31797C;
                    final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope = this.$this_NavigableModalBottomSheet;
                    Object objMo31795A = interfaceC25604n.mo31795A();
                    if (z12 || objMo31795A == c26305a) {
                        objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.f
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                return PageViewKt.C159945.AnonymousClass2.invoke$lambda$1$lambda$0(modalBottomSheetScope, pageContentsState);
                            }
                        };
                        interfaceC25604n.mo31830t(objMo31795A);
                    }
                    interfaceC25604n.mo31804J();
                    ErrorViewKt.ErrorView(strM6520s, (InterfaceC21222a) objMo31795A, error.getOnRetry(), interfaceC25604n, 0);
                    interfaceC25604n.mo31804J();
                    return;
                }
                if (pageContentsState instanceof PageViewContents.DisplayPage.ServiceProduct) {
                    interfaceC25604n.mo31810P(2027744602);
                    PageViewContents.DisplayPage.ServiceProduct serviceProduct = (PageViewContents.DisplayPage.ServiceProduct) pageContentsState;
                    PageViewState pageViewState = this.$state;
                    interfaceC25604n.mo31810P(-1633490746);
                    boolean zMo31797C2 = interfaceC25604n.mo31797C(this.$state) | interfaceC25604n.mo31797C(this.$onLegacyWebView);
                    final PageViewState pageViewState2 = this.$state;
                    final InterfaceC21237p<URL, Continuation<? super Unit>, Object> interfaceC21237p = this.$onLegacyWebView;
                    Object objMo31795A2 = interfaceC25604n.mo31795A();
                    if (zMo31797C2 || objMo31795A2 == c26305a) {
                        objMo31795A2 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.k
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj) {
                                return PageViewKt.C159945.AnonymousClass2.invoke$lambda$4$lambda$3(pageViewState2, interfaceC21237p, (PageViewContents.DisplayPage.ServiceProduct.Action.Transacting) obj);
                            }
                        };
                        interfaceC25604n.mo31830t(objMo31795A2);
                    }
                    InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A2;
                    interfaceC25604n.mo31804J();
                    interfaceC25604n.mo31810P(-1746271574);
                    boolean zMo31797C3 = interfaceC25604n.mo31797C(this.$this_NavigableModalBottomSheet) | interfaceC25604n.mo31809O(this.$bottomSheetState) | interfaceC25604n.mo31797C(this.$state);
                    final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope2 = this.$this_NavigableModalBottomSheet;
                    final PageViewContents pageViewContents = this.$bottomSheetState;
                    final PageViewState pageViewState3 = this.$state;
                    Object objMo31795A3 = interfaceC25604n.mo31795A();
                    if (zMo31797C3 || objMo31795A3 == c26305a) {
                        objMo31795A3 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.l
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj) {
                                return PageViewKt.C159945.AnonymousClass2.invoke$lambda$6$lambda$5(modalBottomSheetScope2, pageViewContents, pageViewState3, (String) obj);
                            }
                        };
                        interfaceC25604n.mo31830t(objMo31795A3);
                    }
                    InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A3;
                    interfaceC25604n.mo31804J();
                    interfaceC25604n.mo31810P(5004770);
                    boolean zMo31797C4 = interfaceC25604n.mo31797C(this.$this_NavigableModalBottomSheet);
                    final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope3 = this.$this_NavigableModalBottomSheet;
                    Object objMo31795A4 = interfaceC25604n.mo31795A();
                    if (zMo31797C4 || objMo31795A4 == c26305a) {
                        objMo31795A4 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.m
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                return PageViewKt.C159945.AnonymousClass2.invoke$lambda$8$lambda$7(modalBottomSheetScope3);
                            }
                        };
                        interfaceC25604n.mo31830t(objMo31795A4);
                    }
                    InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A4;
                    interfaceC25604n.mo31804J();
                    interfaceC25604n.mo31810P(5004770);
                    boolean zMo31797C5 = interfaceC25604n.mo31797C(this.$this_NavigableModalBottomSheet);
                    final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope4 = this.$this_NavigableModalBottomSheet;
                    Object objMo31795A5 = interfaceC25604n.mo31795A();
                    if (zMo31797C5 || objMo31795A5 == c26305a) {
                        objMo31795A5 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.n
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj) {
                                return PageViewKt.C159945.AnonymousClass2.invoke$lambda$10$lambda$9(modalBottomSheetScope4, (PageViewResult) obj);
                            }
                        };
                        interfaceC25604n.mo31830t(objMo31795A5);
                    }
                    interfaceC25604n.mo31804J();
                    ServiceProductViewKt.ServiceProductView(serviceProduct, pageViewState, interfaceC21233l, interfaceC21233l2, interfaceC21222a, (InterfaceC21233l) objMo31795A5, interfaceC25604n, 0);
                    interfaceC25604n.mo31804J();
                    return;
                }
                if (pageContentsState instanceof PageViewContents.DisplayPage.ServiceMultiPlatter) {
                    interfaceC25604n.mo31810P(2027793441);
                    PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter = (PageViewContents.DisplayPage.ServiceMultiPlatter) pageContentsState;
                    PageViewState pageViewState4 = this.$state;
                    PageViewFinanceHandler.Factory factoryMakeFinanceHandlerFactory$AMSUIKit_release$default = PageViewContext.makeFinanceHandlerFactory$AMSUIKit_release$default(pageViewState4.getPageViewContext(), this.$onLegacyWebView, null, 2, null);
                    interfaceC25604n.mo31810P(5004770);
                    boolean zMo31797C6 = interfaceC25604n.mo31797C(this.$this_NavigableModalBottomSheet);
                    final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope5 = this.$this_NavigableModalBottomSheet;
                    Object objMo31795A6 = interfaceC25604n.mo31795A();
                    if (zMo31797C6 || objMo31795A6 == c26305a) {
                        objMo31795A6 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.o
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                return PageViewKt.C159945.AnonymousClass2.invoke$lambda$12$lambda$11(modalBottomSheetScope5);
                            }
                        };
                        interfaceC25604n.mo31830t(objMo31795A6);
                    }
                    InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A6;
                    interfaceC25604n.mo31804J();
                    interfaceC25604n.mo31810P(5004770);
                    boolean zMo31797C7 = interfaceC25604n.mo31797C(this.$this_NavigableModalBottomSheet);
                    final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope6 = this.$this_NavigableModalBottomSheet;
                    Object objMo31795A7 = interfaceC25604n.mo31795A();
                    if (zMo31797C7 || objMo31795A7 == c26305a) {
                        objMo31795A7 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.p
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj) {
                                return PageViewKt.C159945.AnonymousClass2.invoke$lambda$14$lambda$13(modalBottomSheetScope6, (PageViewResult) obj);
                            }
                        };
                        interfaceC25604n.mo31830t(objMo31795A7);
                    }
                    interfaceC25604n.mo31804J();
                    ServiceMultiPlatterViewKt.ServiceMultiPlatterView(serviceMultiPlatter, pageViewState4, factoryMakeFinanceHandlerFactory$AMSUIKit_release$default, interfaceC21222a2, (InterfaceC21233l) objMo31795A7, interfaceC25604n, 0);
                    interfaceC25604n.mo31804J();
                    return;
                }
                if (pageContentsState instanceof PageViewContents.DisplayPage.SendSMS) {
                    interfaceC25604n.mo31810P(-1562418410);
                    PageViewContents.DisplayPage.SendSMS sendSMS = (PageViewContents.DisplayPage.SendSMS) pageContentsState;
                    PageViewFinanceHandler.Factory factoryMakeFinanceHandlerFactory$AMSUIKit_release$default2 = PageViewContext.makeFinanceHandlerFactory$AMSUIKit_release$default(this.$state.getPageViewContext(), this.$onLegacyWebView, null, 2, null);
                    PageViewState pageViewState5 = this.$state;
                    interfaceC25604n.mo31810P(5004770);
                    boolean zMo31797C8 = interfaceC25604n.mo31797C(this.$this_NavigableModalBottomSheet);
                    final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope7 = this.$this_NavigableModalBottomSheet;
                    Object objMo31795A8 = interfaceC25604n.mo31795A();
                    if (zMo31797C8 || objMo31795A8 == c26305a) {
                        objMo31795A8 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.q
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj) {
                                return PageViewKt.C159945.AnonymousClass2.invoke$lambda$16$lambda$15(modalBottomSheetScope7, (PageViewContents.DisplayPage.VerifySMS) obj);
                            }
                        };
                        interfaceC25604n.mo31830t(objMo31795A8);
                    }
                    InterfaceC21233l interfaceC21233l3 = (InterfaceC21233l) objMo31795A8;
                    interfaceC25604n.mo31804J();
                    interfaceC25604n.mo31810P(5004770);
                    boolean zMo31797C9 = interfaceC25604n.mo31797C(this.$this_NavigableModalBottomSheet);
                    final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope8 = this.$this_NavigableModalBottomSheet;
                    Object objMo31795A9 = interfaceC25604n.mo31795A();
                    if (zMo31797C9 || objMo31795A9 == c26305a) {
                        objMo31795A9 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.g
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                return PageViewKt.C159945.AnonymousClass2.invoke$lambda$18$lambda$17(modalBottomSheetScope8);
                            }
                        };
                        interfaceC25604n.mo31830t(objMo31795A9);
                    }
                    interfaceC25604n.mo31804J();
                    SendSMSViewKt.SendSMSView(pageViewState5, sendSMS, (InterfaceC21233l<? super PageViewContents.DisplayPage.VerifySMS, Unit>) interfaceC21233l3, (InterfaceC21222a<Unit>) objMo31795A9, factoryMakeFinanceHandlerFactory$AMSUIKit_release$default2, interfaceC25604n, 0);
                    interfaceC25604n.mo31804J();
                    return;
                }
                if (!(pageContentsState instanceof PageViewContents.DisplayPage.VerifySMS)) {
                    if (!(pageContentsState instanceof PageViewContents.DisplayPage.WebContainerRoot)) {
                        interfaceC25604n.mo31810P(2027729385);
                        interfaceC25604n.mo31804J();
                        throw new C8537n();
                    }
                    interfaceC25604n.mo31810P(2027844629);
                    WebContainerViewThemeKt.WebContainerTheme(C1853i.m3073c(-1912236659, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewKt.PageView.5.2.13
                        @Override // p803oi.InterfaceC21237p
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC25604n interfaceC25604n2, int i11) {
                            if ((i11 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                            } else {
                                ((PageViewContents.DisplayPage.WebContainerRoot) pageContentsState).getView().Render(interfaceC25604n2, 0);
                            }
                        }
                    }, interfaceC25604n), interfaceC25604n, 6);
                    interfaceC25604n.mo31804J();
                    return;
                }
                interfaceC25604n.mo31810P(-1561908894);
                PageViewContents.DisplayPage.VerifySMS verifySMS = (PageViewContents.DisplayPage.VerifySMS) pageContentsState;
                PageViewFinanceHandler.Factory factoryMakeFinanceHandlerFactory$AMSUIKit_release$default3 = PageViewContext.makeFinanceHandlerFactory$AMSUIKit_release$default(this.$state.getPageViewContext(), this.$onLegacyWebView, null, 2, null);
                PageViewState pageViewState6 = this.$state;
                interfaceC25604n.mo31810P(5004770);
                boolean zMo31797C10 = interfaceC25604n.mo31797C(this.$this_NavigableModalBottomSheet);
                final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope9 = this.$this_NavigableModalBottomSheet;
                Object objMo31795A10 = interfaceC25604n.mo31795A();
                if (zMo31797C10 || objMo31795A10 == c26305a) {
                    objMo31795A10 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.h
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            return PageViewKt.C159945.AnonymousClass2.invoke$lambda$20$lambda$19(modalBottomSheetScope9);
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A10);
                }
                InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A10;
                interfaceC25604n.mo31804J();
                interfaceC25604n.mo31810P(5004770);
                boolean zMo31809O = interfaceC25604n.mo31809O(this.$bottomSheetState);
                final PageViewContents pageViewContents2 = this.$bottomSheetState;
                Object objMo31795A11 = interfaceC25604n.mo31795A();
                if (zMo31809O || objMo31795A11 == c26305a) {
                    objMo31795A11 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.i
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            return PageViewKt.C159945.AnonymousClass2.invoke$lambda$22$lambda$21(pageViewContents2, (PageViewContents.DisplayPage.VerifySMS) obj);
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A11);
                }
                InterfaceC21233l interfaceC21233l4 = (InterfaceC21233l) objMo31795A11;
                interfaceC25604n.mo31804J();
                interfaceC25604n.mo31810P(5004770);
                boolean zMo31797C11 = interfaceC25604n.mo31797C(this.$this_NavigableModalBottomSheet);
                final ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope10 = this.$this_NavigableModalBottomSheet;
                Object objMo31795A12 = interfaceC25604n.mo31795A();
                if (zMo31797C11 || objMo31795A12 == c26305a) {
                    objMo31795A12 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.j
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            return PageViewKt.C159945.AnonymousClass2.invoke$lambda$24$lambda$23(modalBottomSheetScope10);
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A12);
                }
                interfaceC25604n.mo31804J();
                VerifySMSViewKt.VerifyView(verifySMS, pageViewState6, (InterfaceC21222a<Unit>) interfaceC21222a3, (InterfaceC21233l<? super PageViewContents.DisplayPage.VerifySMS, Unit>) interfaceC21233l4, (InterfaceC21222a<Unit>) objMo31795A12, factoryMakeFinanceHandlerFactory$AMSUIKit_release$default3, interfaceC25604n, 0);
                interfaceC25604n.mo31804J();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C159945(PageViewState pageViewState, InterfaceC21237p<? super URL, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p) {
            this.$state = pageViewState;
            this.$onLegacyWebView = interfaceC21237p;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C1791b0 invoke$lambda$1$lambda$0(InterfaceC1825q AnimatedContent) {
            C19981l.m26525g(AnimatedContent, "$this$AnimatedContent");
            C1763N0 c1763n0M3042e = C1824p0.m3042e(null, 3);
            C1767P0 c1767p0M3043f = C1824p0.m3043f(null, 3);
            int i10 = C1793c.f5791b;
            return new C1791b0(c1763n0M3042e, c1767p0M3043f);
        }

        @Override // p803oi.InterfaceC21239r
        public /* bridge */ /* synthetic */ Unit invoke(ModalBottomSheetScope<PageViewContents, PageViewResult> modalBottomSheetScope, PageViewContents pageViewContents, InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(modalBottomSheetScope, pageViewContents, interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(ModalBottomSheetScope<PageViewContents, PageViewResult> NavigableModalBottomSheet, PageViewContents bottomSheetState, InterfaceC25604n interfaceC25604n, int i10) {
            C19981l.m26525g(NavigableModalBottomSheet, "$this$NavigableModalBottomSheet");
            C19981l.m26525g(bottomSheetState, "bottomSheetState");
            PageViewContents.DisplayPage value = bottomSheetState.getDisplayPage().getValue();
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(InterfaceC4280i.a.f14547a, AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC25604n, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a);
            interfaceC25604n.mo31810P(1849434622);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C16023e();
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            C1793c.m3028b(value, interfaceC4280iM4886b, (InterfaceC21233l) objMo31795A, null, null, null, C1853i.m3073c(-520794432, true, new AnonymousClass2(NavigableModalBottomSheet, this.$state, this.$onLegacyWebView, bottomSheetState), interfaceC25604n), interfaceC25604n, 1573248, 56);
        }
    }

    public static final void PageView(PageViewState state, InterfaceC21222a<Unit> onClose, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        C19981l.m26525g(state, "state");
        C19981l.m26525g(onClose, "onClose");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1918553034);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(state) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onClose) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 256 : 128;
        }
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
        } else {
            InterfaceC4280i interfaceC4280i3 = i13 != 0 ? InterfaceC4280i.a.f14547a : interfaceC4280i;
            PageView(state, onClose, null, null, interfaceC4280i3, c25613qMo31819i, (i12 & 14) | 3456 | (i12 & 112) | ((i12 << 6) & 57344), 0);
            interfaceC4280i2 = interfaceC4280i3;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C15997a(state, onClose, interfaceC4280i2, i10, i11, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageView$lambda$0(PageViewState pageViewState, InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        PageView(pageViewState, interfaceC21222a, interfaceC4280i, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    private static final PageViewState PageView$lambda$10(InterfaceC25516D1<PageViewState> interfaceC25516D1) {
        return interfaceC25516D1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageView$lambda$13$lambda$12$lambda$11(PageViewState pageViewState) {
        pageViewState.getPageViewContext().getNestedAuthPageViewState$AMSUIKit_release().setValue(null);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageView$lambda$14(PageViewState pageViewState, InterfaceC21222a interfaceC21222a, InterfaceC21237p interfaceC21237p, InterfaceC21237p interfaceC21237p2, InterfaceC4280i interfaceC4280i, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        PageView(pageViewState, interfaceC21222a, interfaceC21237p, interfaceC21237p2, interfaceC4280i, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC25546Q PageView$lambda$4$lambda$3(PageViewState pageViewState, final Context context, C25549S DisposableEffect) {
        C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
        final InterfaceC4871j0<WeakReference<Context>> activityContextHint = pageViewState.getPageViewContext().getActivityContextHint();
        activityContextHint.setValue(new WeakReference<>(context));
        return new InterfaceC25546Q() { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$lambda$4$lambda$3$$inlined$onDispose$1
            @Override // p984z0.InterfaceC25546Q
            public void dispose() {
                if (((WeakReference) activityContextHint.getValue()).get() == context) {
                    activityContextHint.setValue(new WeakReference(null));
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC25546Q PageView$lambda$9$lambda$8(final PageViewState pageViewState, final Context context, C25549S DisposableEffect) {
        C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
        pageViewState.getPageViewContext().onPresented();
        return new InterfaceC25546Q() { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$lambda$9$lambda$8$$inlined$onDispose$1
            @Override // p984z0.InterfaceC25546Q
            public void dispose() {
                Activity activityFindActivity = ContextUtilsKt.findActivity(context);
                if (activityFindActivity == null || !activityFindActivity.isChangingConfigurations()) {
                    pageViewState.getPageViewContext().onPresenterGone();
                }
            }
        };
    }

    private static final void PageViewDialog(PageViewState pageViewState, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        int i12 = 0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1762609397);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(pageViewState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            PageViewState.Dialog dialog = (PageViewState.Dialog) C10083v.m14448d0(pageViewState.getPageViewContext().getDialog$AMSUIKit_release());
            c25613qMo31819i.mo31810P(1650522020);
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (dialog != null) {
                c25613qMo31819i.mo31800F(1644323245, dialog.getDialogRequest());
                DialogRequest dialogRequest = dialog.getDialogRequest();
                c25613qMo31819i.mo31810P(-1633490746);
                boolean zMo31797C = c25613qMo31819i.mo31797C(pageViewState) | c25613qMo31819i.mo31797C(dialog);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new C16022d(pageViewState, i12, dialog);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                AppleDialogKt.AppleDialog(dialogRequest, interfaceC21233l, new C5684H(4, dialog.getEnableBackButton() && dialog.getAllowDismiss(), dialog.getAllowDismiss()), C21436c1.m28181a(InterfaceC4280i.a.f14547a, "dialog"), c25613qMo31819i, 3072, 0);
                c25613qMo31819i.m31917Y(false);
                Unit unit = Unit.f64582a;
            }
            c25613qMo31819i.m31917Y(false);
            if (pageViewState.isMainDialogComplete$AMSUIKit_release()) {
                Unit unit2 = Unit.f64582a;
                c25613qMo31819i.mo31810P(5004770);
                boolean z10 = (i11 & 112) == 32;
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z10 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new PageViewKt$PageViewDialog$2$1(interfaceC21222a, null);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                C25555V.m31754g(unit2, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7292I(pageViewState, interfaceC21222a, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageViewDialog$lambda$17$lambda$16$lambda$15(PageViewState pageViewState, PageViewState.Dialog dialog, Expected result) {
        C19981l.m26525g(result, "result");
        pageViewState.getPageViewContext().completeDialog(dialog, result);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageViewDialog$lambda$19(PageViewState pageViewState, InterfaceC21222a interfaceC21222a, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        PageViewDialog(pageViewState, interfaceC21222a, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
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
    @InterfaceC8527d
    public static final void PageView(final PageViewState state, InterfaceC21222a<Unit> interfaceC21222a, final InterfaceC21237p<? super AuthenticateRequest, ? super Continuation<? super AuthenticateResult>, ? extends Object> interfaceC21237p, final InterfaceC21237p<? super URL, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p2, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final InterfaceC4280i interfaceC4280i2;
        int i13;
        long jM32763getTintColor0d7_KjU;
        Context context;
        boolean zMo31797C;
        Object objMo31795A;
        InterfaceC25604n.a.C26305a c26305a;
        boolean zMo31797C2;
        Object objMo31795A2;
        Object objMo31795A3;
        boolean zMo31797C3;
        Object objMo31795A4;
        PageViewState pageViewStatePageView$lambda$10;
        boolean zMo31797C4;
        Object objMo31795A5;
        C25550S0 c25550s0M31919a0;
        final InterfaceC21222a<Unit> onClose = interfaceC21222a;
        C19981l.m26525g(state, "state");
        C19981l.m26525g(onClose, "onClose");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-839596694);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(state) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onClose) ? 32 : 16;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21237p2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i14 = i11 & 16;
        if (i14 == 0) {
            if ((i10 & 24576) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            i13 = i12;
            if ((i13 & 9235) != 9234 && c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.mo31803I();
            } else {
                if (i14 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                jM32763getTintColor0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).m32763getTintColor0d7_KjU();
                context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
                Unit unit = Unit.f64582a;
                c25613qMo31819i.mo31810P(-1633490746);
                zMo31797C = c25613qMo31819i.mo31797C(state) | c25613qMo31819i.mo31816f(jM32763getTintColor0d7_KjU);
                objMo31795A = c25613qMo31819i.mo31795A();
                c26305a = InterfaceC25604n.a.f87992a;
                if (!zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new PageViewKt$PageView$2$1(state, jM32763getTintColor0d7_KjU, null);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
                c25613qMo31819i.mo31810P(-1633490746);
                zMo31797C2 = c25613qMo31819i.mo31797C(state) | c25613qMo31819i.mo31797C(context);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (!zMo31797C2 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C16007b(state, 0, context);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                C25555V.m31748a(state, context, (InterfaceC21233l) objMo31795A2, c25613qMo31819i);
                ModalBottomSheetState<PageViewContents, PageViewResult> modalState = state.getPageViewContext().getModalState();
                c25613qMo31819i.mo31810P(1849434622);
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (objMo31795A3 == c26305a) {
                    objMo31795A3 = new C5067m(2);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(false);
                NavigableModalBottomSheetKt.NavigableModalBottomSheet(modalState, (InterfaceC21222a) objMo31795A3, onClose, interfaceC4280i2, C1853i.m3073c(473549836, true, new C159945(state, interfaceC21237p2), c25613qMo31819i), c25613qMo31819i, ((i13 << 3) & 896) | 24624 | ((i13 >> 3) & 7168), 0);
                onClose = onClose;
                InterfaceC4280i interfaceC4280i3 = interfaceC4280i2;
                PageViewDialog(state, onClose, c25613qMo31819i, i13 & 126);
                c25613qMo31819i.mo31810P(-1633490746);
                zMo31797C3 = c25613qMo31819i.mo31797C(state) | c25613qMo31819i.mo31797C(context);
                objMo31795A4 = c25613qMo31819i.mo31795A();
                if (!zMo31797C3 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C14978z(state, 1, context);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                c25613qMo31819i.m31917Y(false);
                C25555V.m31750c(state, (InterfaceC21233l) objMo31795A4, c25613qMo31819i);
                pageViewStatePageView$lambda$10 = PageView$lambda$10(C0558f.m1089c(state.getPageViewContext().getNestedAuthPageViewState$AMSUIKit_release(), c25613qMo31819i));
                if (pageViewStatePageView$lambda$10 != null) {
                    c25613qMo31819i.mo31810P(5004770);
                    zMo31797C4 = c25613qMo31819i.mo31797C(state);
                    objMo31795A5 = c25613qMo31819i.mo31795A();
                    if (!zMo31797C4 || objMo31795A5 == c26305a) {
                        objMo31795A5 = new C1288j(state, 7);
                        c25613qMo31819i.mo31830t(objMo31795A5);
                    }
                    c25613qMo31819i.m31917Y(false);
                    PageView(pageViewStatePageView$lambda$10, (InterfaceC21222a) objMo31795A5, null, c25613qMo31819i, 0, 4);
                }
                interfaceC4280i2 = interfaceC4280i3;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.c
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        PageViewState pageViewState = state;
                        InterfaceC21222a interfaceC21222a2 = onClose;
                        int i15 = i10;
                        int i16 = i11;
                        return PageViewKt.PageView$lambda$14(pageViewState, interfaceC21222a2, interfaceC21237p, interfaceC21237p2, interfaceC4280i2, i15, i16, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 24576;
        interfaceC4280i2 = interfaceC4280i;
        i13 = i12;
        if ((i13 & 9235) != 9234) {
            if (i14 != 0) {
                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            }
            jM32763getTintColor0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).m32763getTintColor0d7_KjU();
            context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            Unit unit2 = Unit.f64582a;
            c25613qMo31819i.mo31810P(-1633490746);
            zMo31797C = c25613qMo31819i.mo31797C(state) | c25613qMo31819i.mo31816f(jM32763getTintColor0d7_KjU);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (!zMo31797C) {
                objMo31795A = new PageViewKt$PageView$2$1(state, jM32763getTintColor0d7_KjU, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new PageViewKt$PageView$2$1(state, jM32763getTintColor0d7_KjU, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(unit2, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1633490746);
            zMo31797C2 = c25613qMo31819i.mo31797C(state) | c25613qMo31819i.mo31797C(context);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (!zMo31797C2) {
                objMo31795A2 = new C16007b(state, 0, context);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new C16007b(state, 0, context);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31748a(state, context, (InterfaceC21233l) objMo31795A2, c25613qMo31819i);
            ModalBottomSheetState<PageViewContents, PageViewResult> modalState2 = state.getPageViewContext().getModalState();
            c25613qMo31819i.mo31810P(1849434622);
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C5067m(2);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            NavigableModalBottomSheetKt.NavigableModalBottomSheet(modalState2, (InterfaceC21222a) objMo31795A3, onClose, interfaceC4280i2, C1853i.m3073c(473549836, true, new C159945(state, interfaceC21237p2), c25613qMo31819i), c25613qMo31819i, ((i13 << 3) & 896) | 24624 | ((i13 >> 3) & 7168), 0);
            onClose = onClose;
            InterfaceC4280i interfaceC4280i4 = interfaceC4280i2;
            PageViewDialog(state, onClose, c25613qMo31819i, i13 & 126);
            c25613qMo31819i.mo31810P(-1633490746);
            zMo31797C3 = c25613qMo31819i.mo31797C(state) | c25613qMo31819i.mo31797C(context);
            objMo31795A4 = c25613qMo31819i.mo31795A();
            if (!zMo31797C3) {
                objMo31795A4 = new C14978z(state, 1, context);
                c25613qMo31819i.mo31830t(objMo31795A4);
            } else {
                objMo31795A4 = new C14978z(state, 1, context);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31750c(state, (InterfaceC21233l) objMo31795A4, c25613qMo31819i);
            pageViewStatePageView$lambda$10 = PageView$lambda$10(C0558f.m1089c(state.getPageViewContext().getNestedAuthPageViewState$AMSUIKit_release(), c25613qMo31819i));
            if (pageViewStatePageView$lambda$10 != null) {
                c25613qMo31819i.mo31810P(5004770);
                zMo31797C4 = c25613qMo31819i.mo31797C(state);
                objMo31795A5 = c25613qMo31819i.mo31795A();
                if (!zMo31797C4) {
                    objMo31795A5 = new C1288j(state, 7);
                    c25613qMo31819i.mo31830t(objMo31795A5);
                } else {
                    objMo31795A5 = new C1288j(state, 7);
                    c25613qMo31819i.mo31830t(objMo31795A5);
                }
                c25613qMo31819i.m31917Y(false);
                PageView(pageViewStatePageView$lambda$10, (InterfaceC21222a) objMo31795A5, null, c25613qMo31819i, 0, 4);
            }
            interfaceC4280i2 = interfaceC4280i4;
        } else {
            if (i14 != 0) {
                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            }
            jM32763getTintColor0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).m32763getTintColor0d7_KjU();
            context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            Unit unit3 = Unit.f64582a;
            c25613qMo31819i.mo31810P(-1633490746);
            zMo31797C = c25613qMo31819i.mo31797C(state) | c25613qMo31819i.mo31816f(jM32763getTintColor0d7_KjU);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (!zMo31797C) {
                objMo31795A = new PageViewKt$PageView$2$1(state, jM32763getTintColor0d7_KjU, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new PageViewKt$PageView$2$1(state, jM32763getTintColor0d7_KjU, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(unit3, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1633490746);
            zMo31797C2 = c25613qMo31819i.mo31797C(state) | c25613qMo31819i.mo31797C(context);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (!zMo31797C2) {
                objMo31795A2 = new C16007b(state, 0, context);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new C16007b(state, 0, context);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31748a(state, context, (InterfaceC21233l) objMo31795A2, c25613qMo31819i);
            ModalBottomSheetState<PageViewContents, PageViewResult> modalState3 = state.getPageViewContext().getModalState();
            c25613qMo31819i.mo31810P(1849434622);
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C5067m(2);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            NavigableModalBottomSheetKt.NavigableModalBottomSheet(modalState3, (InterfaceC21222a) objMo31795A3, onClose, interfaceC4280i2, C1853i.m3073c(473549836, true, new C159945(state, interfaceC21237p2), c25613qMo31819i), c25613qMo31819i, ((i13 << 3) & 896) | 24624 | ((i13 >> 3) & 7168), 0);
            onClose = onClose;
            InterfaceC4280i interfaceC4280i5 = interfaceC4280i2;
            PageViewDialog(state, onClose, c25613qMo31819i, i13 & 126);
            c25613qMo31819i.mo31810P(-1633490746);
            zMo31797C3 = c25613qMo31819i.mo31797C(state) | c25613qMo31819i.mo31797C(context);
            objMo31795A4 = c25613qMo31819i.mo31795A();
            if (!zMo31797C3) {
                objMo31795A4 = new C14978z(state, 1, context);
                c25613qMo31819i.mo31830t(objMo31795A4);
            } else {
                objMo31795A4 = new C14978z(state, 1, context);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31750c(state, (InterfaceC21233l) objMo31795A4, c25613qMo31819i);
            pageViewStatePageView$lambda$10 = PageView$lambda$10(C0558f.m1089c(state.getPageViewContext().getNestedAuthPageViewState$AMSUIKit_release(), c25613qMo31819i));
            if (pageViewStatePageView$lambda$10 != null) {
                c25613qMo31819i.mo31810P(5004770);
                zMo31797C4 = c25613qMo31819i.mo31797C(state);
                objMo31795A5 = c25613qMo31819i.mo31795A();
                if (!zMo31797C4) {
                    objMo31795A5 = new C1288j(state, 7);
                    c25613qMo31819i.mo31830t(objMo31795A5);
                } else {
                    objMo31795A5 = new C1288j(state, 7);
                    c25613qMo31819i.mo31830t(objMo31795A5);
                }
                c25613qMo31819i.m31917Y(false);
                PageView(pageViewStatePageView$lambda$10, (InterfaceC21222a) objMo31795A5, null, c25613qMo31819i, 0, 4);
            }
            interfaceC4280i2 = interfaceC4280i5;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.c
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PageViewState pageViewState = state;
                    InterfaceC21222a interfaceC21222a2 = onClose;
                    int i15 = i10;
                    int i16 = i11;
                    return PageViewKt.PageView$lambda$14(pageViewState, interfaceC21222a2, interfaceC21237p, interfaceC21237p2, interfaceC4280i2, i15, i16, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }
}
