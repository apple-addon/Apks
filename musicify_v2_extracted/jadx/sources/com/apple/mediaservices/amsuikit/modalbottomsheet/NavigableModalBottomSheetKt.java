package com.apple.mediaservices.amsuikit.modalbottomsheet;

import I.C1230b0;
import J3.C1366x;
import Nj.K;
import S.C2062f1;
import S.C2076l;
import S.y1;
import V.b0;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import com.google.android.exoplayer2.C;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import p057cb.C3188t0;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u001a{\u0010\r\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\b2$\u0010\f\u001a \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aa\u0010\u0017\u001a\u00020\u0006\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0013\u001a\u00028\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a;\u0010\u0019\u001a\u00020\u0006\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u0013\u001a\u00028\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0015H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001d\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006!²\u0006\u000e\u0010\u001f\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010 \u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, d2 = {"PageState", "R", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "state", "Lkotlin/Function0;", "onModalDismiss", "", "onClose", "LO0/i;", "modifier", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;", "pageView", "NavigableModalBottomSheet", "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;Lz0/n;II)V", "", "LI/b0;", "", "sheetState", "currentPage", "onBackPressed", "Lkotlin/Function1;", "pageContent", "ModalBottomSheetNavigation", "(LI/b0;Ljava/lang/Comparable;LO0/i;Loi/a;Loi/q;Lz0/n;II)V", "NavigationSheet", "(Ljava/lang/Comparable;Loi/q;Lz0/n;I)V", "makeSheetState", "(Lz0/n;I)LI/b0;", "NavigableModalBottomSheetPreview", "(Lz0/n;I)V", "initialState", "isDone", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NavigableModalBottomSheetKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C42692 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ O0.i $modifier;
        final /* synthetic */ p308oi.a<Unit> $onClose;
        final /* synthetic */ p308oi.a<R> $onModalDismiss;
        final /* synthetic */ p308oi.r<ModalBottomSheetScope<PageState, R>, PageState, InterfaceC6988n, Integer, Unit> $pageView;
        final /* synthetic */ C1230b0<Boolean> $rootSheetState;
        final /* synthetic */ ModalBottomSheetState<PageState, R> $state;

        /* JADX WARN: Multi-variable type inference failed */
        public C42692(ModalBottomSheetState<PageState, R> modalBottomSheetState, C1230b0<Boolean> c1230b0, p308oi.a<Unit> aVar, O0.i iVar, p308oi.a<? extends R> aVar2, p308oi.r<? super ModalBottomSheetScope<PageState, R>, ? super PageState, ? super InterfaceC6988n, ? super Integer, Unit> rVar) {
            this.$state = modalBottomSheetState;
            this.$rootSheetState = c1230b0;
            this.$onClose = aVar;
            this.$modifier = iVar;
            this.$onModalDismiss = aVar2;
            this.$pageView = rVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(ModalBottomSheetState.Modal modal, ModalBottomSheetState modalBottomSheetState, p308oi.a aVar) {
            if (modal.getEnableBackButton() && (modal.getAllowDismiss() || !modalBottomSheetState.isLastPage())) {
                modalBottomSheetState.currentModal().popPage(aVar);
            }
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            Object obj;
            Object navigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((i10 & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
                return;
            }
            List modals = this.$state.getModals();
            C1230b0<Boolean> c1230b0 = this.$rootSheetState;
            final ModalBottomSheetState<PageState, R> modalBottomSheetState = this.$state;
            p308oi.a<Unit> aVar = this.$onClose;
            O0.i iVar = this.$modifier;
            final p308oi.a<R> aVar2 = this.$onModalDismiss;
            final p308oi.r rVar = this.$pageView;
            int i11 = 0;
            int i12 = 0;
            InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
            for (Object obj2 : modals) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                final ModalBottomSheetState.Modal modal = (ModalBottomSheetState.Modal) obj2;
                ModalBottomSheetState.PageWithState pageWithState = (ModalBottomSheetState.PageWithState) modal.getCurrentPage$AMSUIKit_release().getValue();
                interfaceC6988n3.P(-476968989);
                C1230b0<Boolean> c1230b0MakeSheetState = i12 == 0 ? c1230b0 : NavigableModalBottomSheetKt.makeSheetState(interfaceC6988n3, i11);
                interfaceC6988n3.J();
                Boolean value = modal.isClosing$AMSUIKit_release().getValue();
                T value2 = c1230b0MakeSheetState.f6713c.getValue();
                Object value3 = c1230b0MakeSheetState.f6712b.getValue();
                interfaceC6988n3.P(-1224400529);
                boolean zC = interfaceC6988n3.C(modal) | interfaceC6988n3.C(c1230b0MakeSheetState) | interfaceC6988n3.O(modalBottomSheetState) | interfaceC6988n3.O(aVar);
                Object objA = interfaceC6988n3.A();
                Object obj3 = InterfaceC6988n.a.f86081a;
                if (zC || objA == obj3) {
                    obj = value3;
                    navigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1 = new NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1(modal, c1230b0MakeSheetState, modalBottomSheetState, aVar, null);
                    interfaceC6988n3.t(navigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1);
                } else {
                    navigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1 = objA;
                    obj = value3;
                }
                interfaceC6988n3.J();
                V.e(value, value2, obj, (p308oi.p) navigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1, interfaceC6988n3);
                Boolean value4 = modal.isClosing$AMSUIKit_release().getValue();
                interfaceC6988n3.P(-1633490746);
                boolean zC2 = interfaceC6988n3.C(modal) | interfaceC6988n3.C(c1230b0MakeSheetState);
                Object objA2 = interfaceC6988n3.A();
                if (zC2 || objA2 == obj3) {
                    objA2 = new NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$2$1(modal, c1230b0MakeSheetState, null);
                    interfaceC6988n3.t(objA2);
                }
                interfaceC6988n3.J();
                V.g(value4, (p308oi.p) objA2, interfaceC6988n3);
                interfaceC6988n3.P(-1746271574);
                boolean zC3 = interfaceC6988n3.C(modal) | interfaceC6988n3.O(modalBottomSheetState) | interfaceC6988n3.O(aVar2);
                Object objA3 = interfaceC6988n3.A();
                if (zC3 || objA3 == obj3) {
                    objA3 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.m
                        @Override // p308oi.a
                        public final Object invoke() {
                            return NavigableModalBottomSheetKt.C42692.invoke$lambda$4$lambda$3$lambda$2(modal, modalBottomSheetState, aVar2);
                        }
                    };
                    interfaceC6988n3.t(objA3);
                }
                interfaceC6988n3.J();
                NavigableModalBottomSheetKt.ModalBottomSheetNavigation(c1230b0MakeSheetState, pageWithState, iVar, (p308oi.a) objA3, H0.i.c(-1997755541, true, new p308oi.q<ModalBottomSheetState.PageWithState<PageState>, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$4
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(Object obj4, InterfaceC6988n interfaceC6988n4, Integer num) {
                        invoke((ModalBottomSheetState.PageWithState) obj4, interfaceC6988n4, num.intValue());
                        return Unit.f62964a;
                    }

                    /* JADX WARN: Type inference incomplete: some casts might be missing */
                    public final void invoke(ModalBottomSheetState.PageWithState<PageState> page, InterfaceC6988n interfaceC6988n4, int i14) {
                        kotlin.jvm.internal.l.g(page, "page");
                        if ((i14 & 6) == 0) {
                            i14 |= (i14 & 8) == 0 ? interfaceC6988n4.O(page) : interfaceC6988n4.C(page) ? 4 : 2;
                        }
                        if ((i14 & 19) == 18 && interfaceC6988n4.j()) {
                            interfaceC6988n4.I();
                        } else {
                            rVar.invoke((ModalBottomSheetScope<PageState, R>) new ModalBottomSheetScope(modalBottomSheetState, modal), page.getState(), interfaceC6988n4, 0);
                        }
                    }
                }, interfaceC6988n3), interfaceC6988n3, 24576, 0);
                interfaceC6988n3 = interfaceC6988n;
                rVar = rVar;
                i11 = 0;
                i12 = i13;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        private static final boolean invoke$lambda$8$lambda$2(InterfaceC7000t0<Boolean> interfaceC7000t0) {
            return interfaceC7000t0.getValue().booleanValue();
        }

        private static final void invoke$lambda$8$lambda$3(InterfaceC7000t0<Boolean> interfaceC7000t0, boolean z10) {
            interfaceC7000t0.setValue(Boolean.valueOf(z10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7$lambda$6(InterfaceC7000t0 interfaceC7000t0) {
            invoke$lambda$8$lambda$3(interfaceC7000t0, true);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            int iB = interfaceC6988n.b();
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            O0.i.a aVar = O0.i.a.f14365a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n.m());
            J0 j0Q = interfaceC6988n.q();
            O0.i iVarC = O0.h.c(aVar, interfaceC6988n);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n.G();
            if (interfaceC6988n.g()) {
                interfaceC6988n.H(aVar2);
            } else {
                interfaceC6988n.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
            H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
            interfaceC6988n.P(1455915040);
            interfaceC6988n.P(1849434622);
            Object objA = interfaceC6988n.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                ModalBottomSheetState modalBottomSheetState = new ModalBottomSheetState(new State(1, 1), false, false, null, 14, null);
                interfaceC6988n.t(modalBottomSheetState);
                objA = modalBottomSheetState;
            }
            ModalBottomSheetState modalBottomSheetState2 = (ModalBottomSheetState) objA;
            Object objC = A.b.c(interfaceC6988n, 1849434622);
            if (objC == c0912a) {
                objC = C4.f.h(Boolean.FALSE);
                interfaceC6988n.t(objC);
            }
            final InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objC;
            interfaceC6988n.J();
            interfaceC6988n.P(1986630132);
            if (invoke$lambda$8$lambda$2(interfaceC7000t0)) {
                S5.b("Done", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 6, 0, 262142);
                interfaceC6988n.n(iB);
                return;
            }
            interfaceC6988n.J();
            O0.i iVarD = C2062f1.d(aVar, 1.0f);
            interfaceC6988n.P(1849434622);
            Object objA2 = interfaceC6988n.A();
            if (objA2 == c0912a) {
                objA2 = new n();
                interfaceC6988n.t(objA2);
            }
            p308oi.a aVar3 = (p308oi.a) objA2;
            Object objC2 = A.b.c(interfaceC6988n, 5004770);
            if (objC2 == c0912a) {
                objC2 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.o
                    @Override // p308oi.a
                    public final Object invoke() {
                        return NavigableModalBottomSheetKt.AnonymousClass1.invoke$lambda$8$lambda$7$lambda$6(interfaceC7000t0);
                    }
                };
                interfaceC6988n.t(objC2);
            }
            interfaceC6988n.J();
            NavigableModalBottomSheetKt.NavigableModalBottomSheet(modalBottomSheetState2, aVar3, (p308oi.a) objC2, iVarD, H0.i.c(-1287692348, true, new NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3(modalBottomSheetState2), interfaceC6988n), interfaceC6988n, 28086, 0);
            interfaceC6988n.J();
            interfaceC6988n.u();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\"\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"com/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State", "", "modalNumber", "", "pageNumber", "<init>", "(II)V", "getModalNumber", "()I", "getPageNumber", "component1", "component2", "copy", "(II)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State;", "equals", "", "other", "hashCode", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            return C1366x.d(sb2, this.pageNumber, ')');
        }
    }

    public static final <PageState extends Comparable<? super PageState>> void ModalBottomSheetNavigation(C1230b0<Boolean> sheetState, final PageState currentPage, O0.i iVar, final p308oi.a<Unit> onBackPressed, final p308oi.q<? super PageState, ? super InterfaceC6988n, ? super Integer, Unit> pageContent, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        final int i12;
        C1230b0<Boolean> c1230b0;
        kotlin.jvm.internal.l.g(sheetState, "sheetState");
        kotlin.jvm.internal.l.g(currentPage, "currentPage");
        kotlin.jvm.internal.l.g(onBackPressed, "onBackPressed");
        kotlin.jvm.internal.l.g(pageContent, "pageContent");
        C6994q c6994qI = interfaceC6988n.i(1661175869);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c6994qI.O(sheetState) : c6994qI.C(sheetState) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= (i10 & 64) == 0 ? c6994qI.O(currentPage) : c6994qI.C(currentPage) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(iVar) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c6994qI.C(onBackPressed) ? 2048 : 1024;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= c6994qI.C(pageContent) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            c1230b0 = sheetState;
        } else {
            if (i13 != 0) {
                iVar = O0.i.a.f14365a;
            }
            O0.i iVar2 = iVar;
            c6994qI.P(5004770);
            boolean z10 = (i12 & 7168) == 2048;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C3188t0(1, onBackPressed);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            c1230b0 = sheetState;
            ModalDialogForBottomSheetKt.BottomSheet(c1230b0, (p308oi.a) objA, iVar2, H0.i.c(1880972387, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.ModalBottomSheetNavigation.2
                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i14) {
                    if ((i14 & 3) == 2 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    Comparable comparable = currentPage;
                    final p308oi.q<PageState, InterfaceC6988n, Integer, Unit> qVar = pageContent;
                    final int i15 = i12;
                    NavigableModalBottomSheetKt.NavigationSheet(comparable, H0.i.c(-291819432, true, new p308oi.q<PageState, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.ModalBottomSheetNavigation.2.1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(Object obj, InterfaceC6988n interfaceC6988n3, Integer num) {
                            invoke((Comparable) obj, interfaceC6988n3, num.intValue());
                            return Unit.f62964a;
                        }

                        /* JADX WARN: Incorrect types in method signature: (TPageState;Lz0/n;I)V */
                        public final void invoke(Comparable page, InterfaceC6988n interfaceC6988n3, int i16) {
                            kotlin.jvm.internal.l.g(page, "page");
                            if ((i16 & 6) == 0) {
                                i16 |= (i16 & 8) == 0 ? interfaceC6988n3.O(page) : interfaceC6988n3.C(page) ? 4 : 2;
                            }
                            if ((i16 & 19) == 18 && interfaceC6988n3.j()) {
                                interfaceC6988n3.I();
                                return;
                            }
                            O0.i iVarC = y1.c(C2062f1.d(O0.i.a.f14365a, 1.0f), ModalDialogForBottomSheetKt.sheetImeOverlapInsets(interfaceC6988n3, 0));
                            p308oi.q<PageState, InterfaceC6988n, Integer, Unit> qVar2 = qVar;
                            int i17 = i15;
                            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                            int iHashCode = Long.hashCode(interfaceC6988n3.m());
                            J0 j0Q = interfaceC6988n3.q();
                            O0.i iVarC2 = O0.h.c(iVarC, interfaceC6988n3);
                            InterfaceC5563g.f66765I.getClass();
                            E.a aVar = InterfaceC5563g.a.f66767b;
                            if (interfaceC6988n3.k() == null) {
                                K.g();
                                throw null;
                            }
                            interfaceC6988n3.G();
                            if (interfaceC6988n3.g()) {
                                interfaceC6988n3.H(aVar);
                            } else {
                                interfaceC6988n3.r();
                            }
                            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n3);
                            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
                            H1.a(interfaceC6988n3, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                            H1.b(interfaceC6988n3, InterfaceC5563g.a.f66773h);
                            H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n3);
                            qVar2.invoke(page, interfaceC6988n3, Integer.valueOf(((i17 >> 3) & 8) | (i16 & 14)));
                            interfaceC6988n3.u();
                        }
                    }, interfaceC6988n2), interfaceC6988n2, ((i12 >> 3) & 8) | 48);
                }
            }, c6994qI), c6994qI, (i12 & 14) | 3072 | (i12 & 896), 0);
            iVar = iVar2;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final O0.i iVar3 = iVar;
            final C1230b0<Boolean> c1230b1 = c1230b0;
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.k
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    C1230b0 c1230b2 = c1230b1;
                    Comparable comparable = currentPage;
                    p308oi.a aVar = onBackPressed;
                    p308oi.q qVar = pageContent;
                    int i14 = i10;
                    int i15 = i11;
                    return NavigableModalBottomSheetKt.ModalBottomSheetNavigation$lambda$4(c1230b2, comparable, iVar3, aVar, qVar, i14, i15, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModalBottomSheetNavigation$lambda$3$lambda$2(p308oi.a aVar) {
        aVar.invoke();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModalBottomSheetNavigation$lambda$4(C1230b0 c1230b0, Comparable comparable, O0.i iVar, p308oi.a aVar, p308oi.q qVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        ModalBottomSheetNavigation(c1230b0, comparable, iVar, aVar, qVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    public static final <PageState, R> void NavigableModalBottomSheet(final ModalBottomSheetState<PageState, R> state, final p308oi.a<? extends R> onModalDismiss, final p308oi.a<Unit> onClose, O0.i iVar, final p308oi.r<? super ModalBottomSheetScope<PageState, R>, ? super PageState, ? super InterfaceC6988n, ? super Integer, Unit> pageView, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final O0.i iVar2;
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(onModalDismiss, "onModalDismiss");
        kotlin.jvm.internal.l.g(onClose, "onClose");
        kotlin.jvm.internal.l.g(pageView, "pageView");
        C6994q c6994qI = interfaceC6988n.i(894591851);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(state) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(onModalDismiss) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(onClose) ? 256 : 128;
        }
        int i13 = i11 & 8;
        if (i13 != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c6994qI.O(iVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= c6994qI.C(pageView) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            if (i13 != 0) {
                iVar = O0.i.a.f14365a;
            }
            iVar2 = iVar;
            if (state.getModals().isEmpty()) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.h
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            ModalBottomSheetState modalBottomSheetState = state;
                            p308oi.a aVar = onModalDismiss;
                            p308oi.a aVar2 = onClose;
                            p308oi.r rVar = pageView;
                            int i14 = i10;
                            int i15 = i11;
                            return NavigableModalBottomSheetKt.NavigableModalBottomSheet$lambda$0(modalBottomSheetState, aVar, aVar2, iVar2, rVar, i14, i15, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                    return;
                }
                return;
            }
            C1230b0<Boolean> c1230b0MakeSheetState = makeSheetState(c6994qI, 0);
            ModalDialogForBottomSheetKt.ModalDialogForBottomSheet(c1230b0MakeSheetState, H0.i.c(222967103, true, new C42692(state, c1230b0MakeSheetState, onClose, iVar2, onModalDismiss, pageView), c6994qI), c6994qI, 48);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.i
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    ModalBottomSheetState modalBottomSheetState = state;
                    p308oi.a aVar = onModalDismiss;
                    p308oi.a aVar2 = onClose;
                    p308oi.r rVar = pageView;
                    int i14 = i10;
                    int i15 = i11;
                    return NavigableModalBottomSheetKt.NavigableModalBottomSheet$lambda$1(modalBottomSheetState, aVar, aVar2, iVar2, rVar, i14, i15, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigableModalBottomSheet$lambda$0(ModalBottomSheetState modalBottomSheetState, p308oi.a aVar, p308oi.a aVar2, O0.i iVar, p308oi.r rVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        NavigableModalBottomSheet(modalBottomSheetState, aVar, aVar2, iVar, rVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigableModalBottomSheet$lambda$1(ModalBottomSheetState modalBottomSheetState, p308oi.a aVar, p308oi.a aVar2, O0.i iVar, p308oi.r rVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        NavigableModalBottomSheet(modalBottomSheetState, aVar, aVar2, iVar, rVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    private static final void NavigableModalBottomSheetPreview(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(1859277901);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, H0.i.c(315149329, false, AnonymousClass1.INSTANCE, c6994qI), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.j
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return NavigableModalBottomSheetKt.NavigableModalBottomSheetPreview$lambda$15(i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigableModalBottomSheetPreview$lambda$15(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        NavigableModalBottomSheetPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    public static final <PageState extends Comparable<? super PageState>> void NavigationSheet(PageState currentPage, final p308oi.q<? super PageState, ? super InterfaceC6988n, ? super Integer, Unit> pageContent, InterfaceC6988n interfaceC6988n, int i10) {
        final int i11;
        PageState pagestate;
        kotlin.jvm.internal.l.g(currentPage, "currentPage");
        kotlin.jvm.internal.l.g(pageContent, "pageContent");
        C6994q c6994qI = interfaceC6988n.i(-535615286);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c6994qI.O(currentPage) : c6994qI.C(currentPage) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(pageContent) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            pagestate = currentPage;
        } else {
            O0.i iVarD = C2062f1.d(O0.i.a.f14365a, 1.0f);
            c6994qI.P(1849434622);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new Q7.c(1);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            pagestate = currentPage;
            AnimatedPageContentKt.AnimatedPageContent(pagestate, iVarD, (p308oi.p) objA, null, H0.i.c(367391078, true, new p308oi.q<PageState, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigationSheet.2
                @Override // p308oi.q
                public /* bridge */ /* synthetic */ Unit invoke(Object obj, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke((Comparable) obj, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                /* JADX WARN: Incorrect types in method signature: (TPageState;Lz0/n;I)V */
                public final void invoke(Comparable page, InterfaceC6988n interfaceC6988n2, int i12) {
                    kotlin.jvm.internal.l.g(page, "page");
                    if ((i12 & 6) == 0) {
                        i12 |= (i12 & 8) == 0 ? interfaceC6988n2.O(page) : interfaceC6988n2.C(page) ? 4 : 2;
                    }
                    if ((i12 & 19) == 18 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                    } else {
                        pageContent.invoke(page, interfaceC6988n2, Integer.valueOf((i11 & 8) | (i12 & 14)));
                    }
                }
            }, c6994qI), c6994qI, (i11 & 8) | 25008 | (i11 & 14), 8);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new l(i10, 0, pagestate, pageContent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnimationSpec NavigationSheet$lambda$6$lambda$5(Comparable initialState, Comparable targetState) {
        kotlin.jvm.internal.l.g(initialState, "initialState");
        kotlin.jvm.internal.l.g(targetState, "targetState");
        return initialState.compareTo(targetState) < 0 ? AnimationSpec.Forward.INSTANCE : AnimationSpec.Back.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationSheet$lambda$7(Comparable comparable, p308oi.q qVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        NavigationSheet(comparable, qVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    public static final C1230b0<Boolean> makeSheetState(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1613607879);
        Object[] objArr = new Object[0];
        interfaceC6988n.P(1849434622);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = new b0(4);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, interfaceC6988n, 48);
        interfaceC6988n.P(1849434622);
        Object objA2 = interfaceC6988n.A();
        Object obj2 = objA2;
        if (objA2 == obj) {
            C1230b0 c1230b0 = new C1230b0(Boolean.valueOf(makeSheetState$lambda$10(interfaceC7000t0)));
            c1230b0.I(Boolean.TRUE);
            interfaceC6988n.t(c1230b0);
            obj2 = c1230b0;
        }
        C1230b0<Boolean> c1230b1 = (C1230b0) obj2;
        interfaceC6988n.J();
        T value = c1230b1.f6713c.getValue();
        interfaceC6988n.P(-1633490746);
        boolean zC = interfaceC6988n.C(c1230b1) | interfaceC6988n.O(interfaceC7000t0);
        Object objA3 = interfaceC6988n.A();
        if (zC || objA3 == obj) {
            objA3 = new NavigableModalBottomSheetKt$makeSheetState$1$1(c1230b1, interfaceC7000t0, null);
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        V.g(value, (p308oi.p) objA3, interfaceC6988n);
        interfaceC6988n.J();
        return c1230b1;
    }

    private static final boolean makeSheetState$lambda$10(InterfaceC7000t0<Boolean> interfaceC7000t0) {
        return interfaceC7000t0.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void makeSheetState$lambda$11(InterfaceC7000t0<Boolean> interfaceC7000t0, boolean z10) {
        interfaceC7000t0.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC7000t0 makeSheetState$lambda$9$lambda$8() {
        return C4.f.h(Boolean.FALSE);
    }
}
