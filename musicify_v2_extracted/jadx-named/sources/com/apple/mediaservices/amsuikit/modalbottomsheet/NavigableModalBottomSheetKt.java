package com.apple.mediaservices.amsuikit.modalbottomsheet;

import bi.C10076o;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p048C4.C0558f;
import p151H0.C1853i;
import p170I.C2096b0;
import p195J3.C2533x;
import p234L0.C3411d;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p343Q7.C4744c;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5646y1;
import p437V.C6928b0;
import p581cb.C10270t0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u001a{\u0010\r\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\b2$\u0010\f\u001a \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aa\u0010\u0017\u001a\u00020\u0006\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0013\u001a\u00028\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a;\u0010\u0019\u001a\u00020\u0006\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u0013\u001a\u00028\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0015H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001d\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006!²\u0006\u000e\u0010\u001f\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010 \u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"PageState", "R", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "state", "Lkotlin/Function0;", "onModalDismiss", "", "onClose", "LO0/i;", "modifier", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;", "pageView", "NavigableModalBottomSheet", "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;Lz0/n;II)V", "", "LI/b0;", "", "sheetState", "currentPage", "onBackPressed", "Lkotlin/Function1;", "pageContent", "ModalBottomSheetNavigation", "(LI/b0;Ljava/lang/Comparable;LO0/i;Loi/a;Loi/q;Lz0/n;II)V", "NavigationSheet", "(Ljava/lang/Comparable;Loi/q;Lz0/n;I)V", "makeSheetState", "(Lz0/n;I)LI/b0;", "NavigableModalBottomSheetPreview", "(Lz0/n;I)V", "initialState", "isDone", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NavigableModalBottomSheetKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C159612 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ InterfaceC4280i $modifier;
        final /* synthetic */ InterfaceC21222a<Unit> $onClose;
        final /* synthetic */ InterfaceC21222a<R> $onModalDismiss;
        final /* synthetic */ InterfaceC21239r<ModalBottomSheetScope<PageState, R>, PageState, InterfaceC25604n, Integer, Unit> $pageView;
        final /* synthetic */ C2096b0<Boolean> $rootSheetState;
        final /* synthetic */ ModalBottomSheetState<PageState, R> $state;

        /* JADX WARN: Multi-variable type inference failed */
        public C159612(ModalBottomSheetState<PageState, R> modalBottomSheetState, C2096b0<Boolean> c2096b0, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC4280i interfaceC4280i, InterfaceC21222a<? extends R> interfaceC21222a2, InterfaceC21239r<? super ModalBottomSheetScope<PageState, R>, ? super PageState, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r) {
            this.$state = modalBottomSheetState;
            this.$rootSheetState = c2096b0;
            this.$onClose = interfaceC21222a;
            this.$modifier = interfaceC4280i;
            this.$onModalDismiss = interfaceC21222a2;
            this.$pageView = interfaceC21239r;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(ModalBottomSheetState.Modal modal, ModalBottomSheetState modalBottomSheetState, InterfaceC21222a interfaceC21222a) {
            if (modal.getEnableBackButton() && (modal.getAllowDismiss() || !modalBottomSheetState.isLastPage())) {
                modalBottomSheetState.currentModal().popPage(interfaceC21222a);
            }
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            Object obj;
            Object navigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((i10 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
                return;
            }
            List modals = this.$state.getModals();
            C2096b0<Boolean> c2096b0 = this.$rootSheetState;
            final ModalBottomSheetState<PageState, R> modalBottomSheetState = this.$state;
            InterfaceC21222a<Unit> interfaceC21222a = this.$onClose;
            InterfaceC4280i interfaceC4280i = this.$modifier;
            final InterfaceC21222a<R> interfaceC21222a2 = this.$onModalDismiss;
            final InterfaceC21239r interfaceC21239r = this.$pageView;
            int i11 = 0;
            int i12 = 0;
            InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
            for (Object obj2 : modals) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                final ModalBottomSheetState.Modal modal = (ModalBottomSheetState.Modal) obj2;
                ModalBottomSheetState.PageWithState pageWithState = (ModalBottomSheetState.PageWithState) modal.getCurrentPage$AMSUIKit_release().getValue();
                interfaceC25604n3.mo31810P(-476968989);
                C2096b0<Boolean> c2096b0MakeSheetState = i12 == 0 ? c2096b0 : NavigableModalBottomSheetKt.makeSheetState(interfaceC25604n3, i11);
                interfaceC25604n3.mo31804J();
                Boolean value = modal.isClosing$AMSUIKit_release().getValue();
                T value2 = c2096b0MakeSheetState.f6778c.getValue();
                Object value3 = c2096b0MakeSheetState.f6777b.getValue();
                interfaceC25604n3.mo31810P(-1224400529);
                boolean zMo31797C = interfaceC25604n3.mo31797C(modal) | interfaceC25604n3.mo31797C(c2096b0MakeSheetState) | interfaceC25604n3.mo31809O(modalBottomSheetState) | interfaceC25604n3.mo31809O(interfaceC21222a);
                Object objMo31795A = interfaceC25604n3.mo31795A();
                Object obj3 = InterfaceC25604n.a.f87992a;
                if (zMo31797C || objMo31795A == obj3) {
                    obj = value3;
                    navigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1 = new NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1(modal, c2096b0MakeSheetState, modalBottomSheetState, interfaceC21222a, null);
                    interfaceC25604n3.mo31830t(navigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1);
                } else {
                    navigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1 = objMo31795A;
                    obj = value3;
                }
                interfaceC25604n3.mo31804J();
                C25555V.m31752e(value, value2, obj, (InterfaceC21237p) navigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1, interfaceC25604n3);
                Boolean value4 = modal.isClosing$AMSUIKit_release().getValue();
                interfaceC25604n3.mo31810P(-1633490746);
                boolean zMo31797C2 = interfaceC25604n3.mo31797C(modal) | interfaceC25604n3.mo31797C(c2096b0MakeSheetState);
                Object objMo31795A2 = interfaceC25604n3.mo31795A();
                if (zMo31797C2 || objMo31795A2 == obj3) {
                    objMo31795A2 = new NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$2$1(modal, c2096b0MakeSheetState, null);
                    interfaceC25604n3.mo31830t(objMo31795A2);
                }
                interfaceC25604n3.mo31804J();
                C25555V.m31754g(value4, (InterfaceC21237p) objMo31795A2, interfaceC25604n3);
                interfaceC25604n3.mo31810P(-1746271574);
                boolean zMo31797C3 = interfaceC25604n3.mo31797C(modal) | interfaceC25604n3.mo31809O(modalBottomSheetState) | interfaceC25604n3.mo31809O(interfaceC21222a2);
                Object objMo31795A3 = interfaceC25604n3.mo31795A();
                if (zMo31797C3 || objMo31795A3 == obj3) {
                    objMo31795A3 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.m
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            return NavigableModalBottomSheetKt.C159612.invoke$lambda$4$lambda$3$lambda$2(modal, modalBottomSheetState, interfaceC21222a2);
                        }
                    };
                    interfaceC25604n3.mo31830t(objMo31795A3);
                }
                interfaceC25604n3.mo31804J();
                NavigableModalBottomSheetKt.ModalBottomSheetNavigation(c2096b0MakeSheetState, pageWithState, interfaceC4280i, (InterfaceC21222a) objMo31795A3, C1853i.m3073c(-1997755541, true, new InterfaceC21238q<ModalBottomSheetState.PageWithState<PageState>, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$4
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(Object obj4, InterfaceC25604n interfaceC25604n4, Integer num) {
                        invoke((ModalBottomSheetState.PageWithState) obj4, interfaceC25604n4, num.intValue());
                        return Unit.f64582a;
                    }

                    /* JADX WARN: Type inference incomplete: some casts might be missing */
                    public final void invoke(ModalBottomSheetState.PageWithState<PageState> page, InterfaceC25604n interfaceC25604n4, int i14) {
                        C19981l.m26525g(page, "page");
                        if ((i14 & 6) == 0) {
                            i14 |= (i14 & 8) == 0 ? interfaceC25604n4.mo31809O(page) : interfaceC25604n4.mo31797C(page) ? 4 : 2;
                        }
                        if ((i14 & 19) == 18 && interfaceC25604n4.mo31820j()) {
                            interfaceC25604n4.mo31803I();
                        } else {
                            interfaceC21239r.invoke((ModalBottomSheetScope<PageState, R>) new ModalBottomSheetScope(modalBottomSheetState, modal), page.getState(), interfaceC25604n4, 0);
                        }
                    }
                }, interfaceC25604n3), interfaceC25604n3, 24576, 0);
                interfaceC25604n3 = interfaceC25604n;
                interfaceC21239r = interfaceC21239r;
                i11 = 0;
                i12 = i13;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C159621 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public static final C159621 INSTANCE = new C159621();

        private static final boolean invoke$lambda$8$lambda$2(InterfaceC25623t0<Boolean> interfaceC25623t0) {
            return interfaceC25623t0.getValue().booleanValue();
        }

        private static final void invoke$lambda$8$lambda$3(InterfaceC25623t0<Boolean> interfaceC25623t0, boolean z10) {
            interfaceC25623t0.setValue(Boolean.valueOf(z10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7$lambda$6(InterfaceC25623t0 interfaceC25623t0) {
            invoke$lambda$8$lambda$3(interfaceC25623t0, true);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            int iMo31812b = interfaceC25604n.mo31812b();
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n.mo31801G();
            if (interfaceC25604n.mo31817g()) {
                interfaceC25604n.mo31802H(aVar2);
            } else {
                interfaceC25604n.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
            C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
            interfaceC25604n.mo31810P(1455915040);
            interfaceC25604n.mo31810P(1849434622);
            Object objMo31795A = interfaceC25604n.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                ModalBottomSheetState modalBottomSheetState = new ModalBottomSheetState(new State(1, 1), false, false, null, 14, null);
                interfaceC25604n.mo31830t(modalBottomSheetState);
                objMo31795A = modalBottomSheetState;
            }
            ModalBottomSheetState modalBottomSheetState2 = (ModalBottomSheetState) objMo31795A;
            Object objM3c = C0001b.m3c(interfaceC25604n, 1849434622);
            if (objM3c == c26305a) {
                objM3c = C0558f.m1093h(Boolean.FALSE);
                interfaceC25604n.mo31830t(objM3c);
            }
            final InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objM3c;
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31810P(1986630132);
            if (invoke$lambda$8$lambda$2(interfaceC25623t0)) {
                C23995S5.m30325b("Done", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 6, 0, 262142);
                interfaceC25604n.mo31824n(iMo31812b);
                return;
            }
            interfaceC25604n.mo31804J();
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            interfaceC25604n.mo31810P(1849434622);
            Object objMo31795A2 = interfaceC25604n.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C15978n();
                interfaceC25604n.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
            Object objM3c2 = C0001b.m3c(interfaceC25604n, 5004770);
            if (objM3c2 == c26305a) {
                objM3c2 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.o
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return NavigableModalBottomSheetKt.C159621.invoke$lambda$8$lambda$7$lambda$6(interfaceC25623t0);
                    }
                };
                interfaceC25604n.mo31830t(objM3c2);
            }
            interfaceC25604n.mo31804J();
            NavigableModalBottomSheetKt.NavigableModalBottomSheet(modalBottomSheetState2, interfaceC21222a, (InterfaceC21222a) objM3c2, interfaceC4280iM8193d, C1853i.m3073c(-1287692348, true, new C15963xd4fac3c8(modalBottomSheetState2), interfaceC25604n), interfaceC25604n, 28086, 0);
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31831u();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000!\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\"\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m26487d2 = {"com/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State", "", "modalNumber", "", "pageNumber", "<init>", "(II)V", "getModalNumber", "()I", "getPageNumber", "component1", "component2", "copy", "(II)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State;", "equals", "", "other", "hashCode", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class State {
        private final int modalNumber;
        private final int pageNumber;

        public State(int i10, int i11) {
            this.modalNumber = i10;
            this.pageNumber = i11;
        }

        public static /* synthetic */ State copy$default(State state, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = state.modalNumber;
            }
            if ((i12 & 2) != 0) {
                i11 = state.pageNumber;
            }
            return state.copy(i10, i11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getModalNumber() {
            return this.modalNumber;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPageNumber() {
            return this.pageNumber;
        }

        public final State copy(int modalNumber, int pageNumber) {
            return new State(modalNumber, pageNumber);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.modalNumber == state.modalNumber && this.pageNumber == state.pageNumber;
        }

        public final int getModalNumber() {
            return this.modalNumber;
        }

        public final int getPageNumber() {
            return this.pageNumber;
        }

        public int hashCode() {
            return Integer.hashCode(this.pageNumber) + (Integer.hashCode(this.modalNumber) * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("State(modalNumber=");
            sb2.append(this.modalNumber);
            sb2.append(", pageNumber=");
            return C2533x.m4043d(sb2, this.pageNumber, ')');
        }
    }

    public static final <PageState extends Comparable<? super PageState>> void ModalBottomSheetNavigation(C2096b0<Boolean> sheetState, final PageState currentPage, InterfaceC4280i interfaceC4280i, final InterfaceC21222a<Unit> onBackPressed, final InterfaceC21238q<? super PageState, ? super InterfaceC25604n, ? super Integer, Unit> pageContent, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        final int i12;
        C2096b0<Boolean> c2096b0;
        C19981l.m26525g(sheetState, "sheetState");
        C19981l.m26525g(currentPage, "currentPage");
        C19981l.m26525g(onBackPressed, "onBackPressed");
        C19981l.m26525g(pageContent, "pageContent");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1661175869);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(sheetState) : c25613qMo31819i.mo31797C(sheetState) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= (i10 & 64) == 0 ? c25613qMo31819i.mo31809O(currentPage) : c25613qMo31819i.mo31797C(currentPage) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onBackPressed) ? 2048 : 1024;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(pageContent) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c2096b0 = sheetState;
        } else {
            if (i13 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
            c25613qMo31819i.mo31810P(5004770);
            boolean z10 = (i12 & 7168) == 2048;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C10270t0(1, onBackPressed);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            c2096b0 = sheetState;
            ModalDialogForBottomSheetKt.BottomSheet(c2096b0, (InterfaceC21222a) objMo31795A, interfaceC4280i2, C1853i.m3073c(1880972387, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.ModalBottomSheetNavigation.2
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i14) {
                    if ((i14 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    Comparable comparable = currentPage;
                    final InterfaceC21238q<PageState, InterfaceC25604n, Integer, Unit> interfaceC21238q = pageContent;
                    final int i15 = i12;
                    NavigableModalBottomSheetKt.NavigationSheet(comparable, C1853i.m3073c(-291819432, true, new InterfaceC21238q<PageState, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.ModalBottomSheetNavigation.2.1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(Object obj, InterfaceC25604n interfaceC25604n3, Integer num) {
                            invoke((Comparable) obj, interfaceC25604n3, num.intValue());
                            return Unit.f64582a;
                        }

                        /* JADX WARN: Incorrect types in method signature: (TPageState;Lz0/n;I)V */
                        public final void invoke(Comparable page, InterfaceC25604n interfaceC25604n3, int i16) {
                            C19981l.m26525g(page, "page");
                            if ((i16 & 6) == 0) {
                                i16 |= (i16 & 8) == 0 ? interfaceC25604n3.mo31809O(page) : interfaceC25604n3.mo31797C(page) ? 4 : 2;
                            }
                            if ((i16 & 19) == 18 && interfaceC25604n3.mo31820j()) {
                                interfaceC25604n3.mo31803I();
                                return;
                            }
                            InterfaceC4280i interfaceC4280iM8249c = C5646y1.m8249c(C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f), ModalDialogForBottomSheetKt.sheetImeOverlapInsets(interfaceC25604n3, 0));
                            InterfaceC21238q<PageState, InterfaceC25604n, Integer, Unit> interfaceC21238q2 = interfaceC21238q;
                            int i17 = i15;
                            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                            int iHashCode = Long.hashCode(interfaceC25604n3.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n3.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8249c, interfaceC25604n3);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n3.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n3.mo31801G();
                            if (interfaceC25604n3.mo31817g()) {
                                interfaceC25604n3.mo31802H(aVar);
                            } else {
                                interfaceC25604n3.mo31828r();
                            }
                            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n3);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n3);
                            C25528H1.m31690a(interfaceC25604n3, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(interfaceC25604n3, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n3);
                            interfaceC21238q2.invoke(page, interfaceC25604n3, Integer.valueOf(((i17 >> 3) & 8) | (i16 & 14)));
                            interfaceC25604n3.mo31831u();
                        }
                    }, interfaceC25604n2), interfaceC25604n2, ((i12 >> 3) & 8) | 48);
                }
            }, c25613qMo31819i), c25613qMo31819i, (i12 & 14) | 3072 | (i12 & 896), 0);
            interfaceC4280i = interfaceC4280i2;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC4280i interfaceC4280i3 = interfaceC4280i;
            final C2096b0<Boolean> c2096b1 = c2096b0;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.k
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    C2096b0 c2096b2 = c2096b1;
                    Comparable comparable = currentPage;
                    InterfaceC21222a interfaceC21222a = onBackPressed;
                    InterfaceC21238q interfaceC21238q = pageContent;
                    int i14 = i10;
                    int i15 = i11;
                    return NavigableModalBottomSheetKt.ModalBottomSheetNavigation$lambda$4(c2096b2, comparable, interfaceC4280i3, interfaceC21222a, interfaceC21238q, i14, i15, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModalBottomSheetNavigation$lambda$3$lambda$2(InterfaceC21222a interfaceC21222a) {
        interfaceC21222a.invoke();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModalBottomSheetNavigation$lambda$4(C2096b0 c2096b0, Comparable comparable, InterfaceC4280i interfaceC4280i, InterfaceC21222a interfaceC21222a, InterfaceC21238q interfaceC21238q, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        ModalBottomSheetNavigation(c2096b0, comparable, interfaceC4280i, interfaceC21222a, interfaceC21238q, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    public static final <PageState, R> void NavigableModalBottomSheet(final ModalBottomSheetState<PageState, R> state, final InterfaceC21222a<? extends R> onModalDismiss, final InterfaceC21222a<Unit> onClose, InterfaceC4280i interfaceC4280i, final InterfaceC21239r<? super ModalBottomSheetScope<PageState, R>, ? super PageState, ? super InterfaceC25604n, ? super Integer, Unit> pageView, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final InterfaceC4280i interfaceC4280i2;
        C19981l.m26525g(state, "state");
        C19981l.m26525g(onModalDismiss, "onModalDismiss");
        C19981l.m26525g(onClose, "onClose");
        C19981l.m26525g(pageView, "pageView");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(894591851);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(state) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onModalDismiss) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onClose) ? 256 : 128;
        }
        int i13 = i11 & 8;
        if (i13 != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(pageView) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
        } else {
            if (i13 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            interfaceC4280i2 = interfaceC4280i;
            if (state.getModals().isEmpty()) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.h
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            ModalBottomSheetState modalBottomSheetState = state;
                            InterfaceC21222a interfaceC21222a = onModalDismiss;
                            InterfaceC21222a interfaceC21222a2 = onClose;
                            InterfaceC21239r interfaceC21239r = pageView;
                            int i14 = i10;
                            int i15 = i11;
                            return NavigableModalBottomSheetKt.NavigableModalBottomSheet$lambda$0(modalBottomSheetState, interfaceC21222a, interfaceC21222a2, interfaceC4280i2, interfaceC21239r, i14, i15, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                    return;
                }
                return;
            }
            C2096b0<Boolean> c2096b0MakeSheetState = makeSheetState(c25613qMo31819i, 0);
            ModalDialogForBottomSheetKt.ModalDialogForBottomSheet(c2096b0MakeSheetState, C1853i.m3073c(222967103, true, new C159612(state, c2096b0MakeSheetState, onClose, interfaceC4280i2, onModalDismiss, pageView), c25613qMo31819i), c25613qMo31819i, 48);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.i
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    ModalBottomSheetState modalBottomSheetState = state;
                    InterfaceC21222a interfaceC21222a = onModalDismiss;
                    InterfaceC21222a interfaceC21222a2 = onClose;
                    InterfaceC21239r interfaceC21239r = pageView;
                    int i14 = i10;
                    int i15 = i11;
                    return NavigableModalBottomSheetKt.NavigableModalBottomSheet$lambda$1(modalBottomSheetState, interfaceC21222a, interfaceC21222a2, interfaceC4280i2, interfaceC21239r, i14, i15, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigableModalBottomSheet$lambda$0(ModalBottomSheetState modalBottomSheetState, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, InterfaceC4280i interfaceC4280i, InterfaceC21239r interfaceC21239r, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        NavigableModalBottomSheet(modalBottomSheetState, interfaceC21222a, interfaceC21222a2, interfaceC4280i, interfaceC21239r, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigableModalBottomSheet$lambda$1(ModalBottomSheetState modalBottomSheetState, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, InterfaceC4280i interfaceC4280i, InterfaceC21239r interfaceC21239r, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        NavigableModalBottomSheet(modalBottomSheetState, interfaceC21222a, interfaceC21222a2, interfaceC4280i, interfaceC21239r, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    private static final void NavigableModalBottomSheetPreview(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1859277901);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, C1853i.m3073c(315149329, false, C159621.INSTANCE, c25613qMo31819i), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.j
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview$lambda$15(i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigableModalBottomSheetPreview$lambda$15(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        NavigableModalBottomSheetPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    public static final <PageState extends Comparable<? super PageState>> void NavigationSheet(PageState currentPage, final InterfaceC21238q<? super PageState, ? super InterfaceC25604n, ? super Integer, Unit> pageContent, InterfaceC25604n interfaceC25604n, int i10) {
        final int i11;
        PageState pagestate;
        C19981l.m26525g(currentPage, "currentPage");
        C19981l.m26525g(pageContent, "pageContent");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-535615286);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(currentPage) : c25613qMo31819i.mo31797C(currentPage) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(pageContent) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            pagestate = currentPage;
        } else {
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f);
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C4744c(1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            pagestate = currentPage;
            AnimatedPageContentKt.AnimatedPageContent(pagestate, interfaceC4280iM8193d, (InterfaceC21237p) objMo31795A, null, C1853i.m3073c(367391078, true, new InterfaceC21238q<PageState, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigationSheet.2
                @Override // p803oi.InterfaceC21238q
                public /* bridge */ /* synthetic */ Unit invoke(Object obj, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke((Comparable) obj, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                /* JADX WARN: Incorrect types in method signature: (TPageState;Lz0/n;I)V */
                public final void invoke(Comparable page, InterfaceC25604n interfaceC25604n2, int i12) {
                    C19981l.m26525g(page, "page");
                    if ((i12 & 6) == 0) {
                        i12 |= (i12 & 8) == 0 ? interfaceC25604n2.mo31809O(page) : interfaceC25604n2.mo31797C(page) ? 4 : 2;
                    }
                    if ((i12 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                    } else {
                        pageContent.invoke(page, interfaceC25604n2, Integer.valueOf((i11 & 8) | (i12 & 14)));
                    }
                }
            }, c25613qMo31819i), c25613qMo31819i, (i11 & 8) | 25008 | (i11 & 14), 8);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C15976l(i10, 0, pagestate, pageContent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnimationSpec NavigationSheet$lambda$6$lambda$5(Comparable initialState, Comparable targetState) {
        C19981l.m26525g(initialState, "initialState");
        C19981l.m26525g(targetState, "targetState");
        return initialState.compareTo(targetState) < 0 ? AnimationSpec.Forward.INSTANCE : AnimationSpec.Back.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationSheet$lambda$7(Comparable comparable, InterfaceC21238q interfaceC21238q, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        NavigationSheet(comparable, interfaceC21238q, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    public static final C2096b0<Boolean> makeSheetState(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1613607879);
        Object[] objArr = new Object[0];
        interfaceC25604n.mo31810P(1849434622);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = new C6928b0(4);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, interfaceC25604n, 48);
        interfaceC25604n.mo31810P(1849434622);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        Object obj2 = objMo31795A2;
        if (objMo31795A2 == obj) {
            C2096b0 c2096b0 = new C2096b0(Boolean.valueOf(makeSheetState$lambda$10(interfaceC25623t0)));
            c2096b0.m3477I(Boolean.TRUE);
            interfaceC25604n.mo31830t(c2096b0);
            obj2 = c2096b0;
        }
        C2096b0<Boolean> c2096b1 = (C2096b0) obj2;
        interfaceC25604n.mo31804J();
        T value = c2096b1.f6778c.getValue();
        interfaceC25604n.mo31810P(-1633490746);
        boolean zMo31797C = interfaceC25604n.mo31797C(c2096b1) | interfaceC25604n.mo31809O(interfaceC25623t0);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A3 == obj) {
            objMo31795A3 = new NavigableModalBottomSheetKt$makeSheetState$1$1(c2096b1, interfaceC25623t0, null);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(value, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
        interfaceC25604n.mo31804J();
        return c2096b1;
    }

    private static final boolean makeSheetState$lambda$10(InterfaceC25623t0<Boolean> interfaceC25623t0) {
        return interfaceC25623t0.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void makeSheetState$lambda$11(InterfaceC25623t0<Boolean> interfaceC25623t0, boolean z10) {
        interfaceC25623t0.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC25623t0 makeSheetState$lambda$9$lambda$8() {
        return C0558f.m1093h(Boolean.FALSE);
    }
}
