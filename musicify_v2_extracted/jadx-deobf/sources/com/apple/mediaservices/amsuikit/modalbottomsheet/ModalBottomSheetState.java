package com.apple.mediaservices.amsuikit.modalbottomsheet;

import bi.C10073l;
import bi.C10075n;
import bi.C10083v;
import com.apple.android.music.figarometrics.events.Event;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0101g;
import p048C4.C0558f;
import p064Ck.C0706o;
import p170I.C2094a1;
import p195J3.C2533x;
import p253M0.C3584q;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p361R4.C5012i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0003%&'B;\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\u00052\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015JK\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u0016\u001a\u00028\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0017\u0010\u0018J]\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u0016\u001a\u00028\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u0017\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r¢\u0006\u0004\b\u0017\u0010\u001dR&\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R#\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r0!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006("}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "PageState", "R", "", "initialPage", "", "allowDismiss", "enableBackButton", "Lkotlin/Function1;", "", "onClose", "<init>", "(Ljava/lang/Object;ZZLoi/l;)V", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "modal", "remove$AMSUIKit_release", "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)Z", "remove", "isLastPage", "()Z", "currentModal", "()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", Event.PAGE, "addModal", "(Ljava/lang/Object;ZZLoi/l;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;", "beforeModalClose", "createModal", "(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)V", "LM0/q;", "_modals", "LM0/q;", "", "getModals", "()Ljava/util/List;", "modals", "PageWithState", "BeforeModalClose", "Modal", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ModalBottomSheetState<PageState, R> {
    public static final int $stable = 0;
    private final C3584q<Modal<PageState, R>> _modals;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0001\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR3\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;", "R", "", "LNj/G;", "scope", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "action", "<init>", "(LNj/G;Loi/p;)V", "LNj/G;", "getScope", "()LNj/G;", "Loi/p;", "getAction", "()Loi/p;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class BeforeModalClose<R> {
        public static final int $stable = 8;
        private final InterfaceC21237p<R, Continuation<? super Unit>, Object> action;
        private final InterfaceC4052G scope;

        /* JADX WARN: Multi-variable type inference failed */
        public BeforeModalClose(InterfaceC4052G scope, InterfaceC21237p<? super R, ? super Continuation<? super Unit>, ? extends Object> action) {
            C19981l.m26525g(scope, "scope");
            C19981l.m26525g(action, "action");
            this.scope = scope;
            this.action = action;
        }

        public final InterfaceC21237p<R, Continuation<? super Unit>, Object> getAction() {
            return this.action;
        }

        public final InterfaceC4052G getScope() {
            return this.scope;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u0000*\u0004\b\u0002\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00000\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u0000H\u0096\u0002J\u000e\u0010\r\u001a\u00028\u0002HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÂ\u0003J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0002¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;", "PageState", "", "state", "pageNumber", "", "<init>", "(Ljava/lang/Object;I)V", "getState", "()Ljava/lang/Object;", "Ljava/lang/Object;", "compareTo", "other", "component1", "component2", "copy", "(Ljava/lang/Object;I)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;", "equals", "", "", "hashCode", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class PageWithState<PageState> implements Comparable<PageWithState<PageState>> {
        public static final int $stable = 0;
        private final int pageNumber;
        private final PageState state;

        public PageWithState(PageState pagestate, int i10) {
            this.state = pagestate;
            this.pageNumber = i10;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final int getPageNumber() {
            return this.pageNumber;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PageWithState copy$default(PageWithState pageWithState, Object obj, int i10, int i11, Object obj2) {
            if ((i11 & 1) != 0) {
                obj = pageWithState.state;
            }
            if ((i11 & 2) != 0) {
                i10 = pageWithState.pageNumber;
            }
            return pageWithState.copy(obj, i10);
        }

        public final PageState component1() {
            return this.state;
        }

        public final PageWithState<PageState> copy(PageState state, int pageNumber) {
            return new PageWithState<>(state, pageNumber);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PageWithState)) {
                return false;
            }
            PageWithState pageWithState = (PageWithState) other;
            return C19981l.m26521c(this.state, pageWithState.state) && this.pageNumber == pageWithState.pageNumber;
        }

        public final PageState getState() {
            return this.state;
        }

        public int hashCode() {
            PageState pagestate = this.state;
            return Integer.hashCode(this.pageNumber) + ((pagestate == null ? 0 : pagestate.hashCode()) * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("PageWithState(state=");
            sb2.append(this.state);
            sb2.append(", pageNumber=");
            return C2533x.m4043d(sb2, this.pageNumber, ')');
        }

        @Override // java.lang.Comparable
        public int compareTo(PageWithState<PageState> other) {
            C19981l.m26525g(other, "other");
            return this.pageNumber - other.pageNumber;
        }
    }

    public ModalBottomSheetState(PageState pagestate, boolean z10, boolean z11, InterfaceC21233l<? super R, Unit> onClose) {
        C3584q<Modal<PageState, R>> c3584q;
        C19981l.m26525g(onClose, "onClose");
        if (pagestate == null) {
            c3584q = new C3584q<>();
        } else {
            Modal[] modalArr = {new Modal(pagestate, z10, z11, onClose, null, 16, null)};
            C3584q<Modal<PageState, R>> c3584q2 = new C3584q<>();
            c3584q2.addAll(C10075n.m14379m0(modalArr));
            c3584q = c3584q2;
        }
        this._modals = c3584q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(Object obj) {
        return Unit.f64582a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Modal addModal$default(ModalBottomSheetState modalBottomSheetState, Object obj, boolean z10, boolean z11, InterfaceC21233l interfaceC21233l, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        if ((i10 & 8) != 0) {
            interfaceC21233l = new C0101g(6);
        }
        return modalBottomSheetState.addModal(obj, z10, z11, interfaceC21233l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addModal$lambda$2(Object obj) {
        return Unit.f64582a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Modal createModal$default(ModalBottomSheetState modalBottomSheetState, Object obj, boolean z10, boolean z11, InterfaceC21233l interfaceC21233l, BeforeModalClose beforeModalClose, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        if ((i10 & 8) != 0) {
            interfaceC21233l = new C2094a1(7);
        }
        if ((i10 & 16) != 0) {
            beforeModalClose = null;
        }
        return modalBottomSheetState.createModal(obj, z10, z11, interfaceC21233l, beforeModalClose);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createModal$lambda$3(Object obj) {
        return Unit.f64582a;
    }

    public final Modal<PageState, R> addModal(PageState page, boolean allowDismiss, boolean enableBackButton, InterfaceC21233l<? super R, Unit> onClose) {
        C19981l.m26525g(onClose, "onClose");
        Modal<PageState, R> modal = new Modal<>(page, allowDismiss, enableBackButton, onClose, null, 16, null);
        this._modals.add(modal);
        return modal;
    }

    public final Modal<PageState, R> createModal(PageState page, boolean allowDismiss, boolean enableBackButton, InterfaceC21233l<? super R, Unit> onClose, BeforeModalClose<R> beforeModalClose) {
        C19981l.m26525g(onClose, "onClose");
        return new Modal<>(page, allowDismiss, enableBackButton, onClose, beforeModalClose);
    }

    public final Modal<PageState, R> currentModal() {
        return (Modal) C10083v.m14456l0(this._modals);
    }

    public final List<Modal<PageState, R>> getModals() {
        return this._modals;
    }

    public final boolean isLastPage() {
        if (this._modals.size() <= 0) {
            return true;
        }
        return this._modals.size() <= 1 && this._modals.get(0).getNumberOfPages() <= 1;
    }

    public final boolean remove$AMSUIKit_release(Modal<PageState, R> modal) {
        C19981l.m26525g(modal, "modal");
        if (this._modals.size() <= 1) {
            return C19981l.m26521c(this._modals.get(0), modal);
        }
        this._modals.remove(modal);
        return false;
    }

    public final void addModal(Modal<PageState, R> modal) {
        C19981l.m26525g(modal, "modal");
        this._modals.add(modal);
    }

    public /* synthetic */ ModalBottomSheetState(Object obj, boolean z10, boolean z11, InterfaceC21233l interfaceC21233l, int i10, C19976g c19976g) {
        this(obj, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? true : z11, (i10 & 8) != 0 ? new C0706o(5) : interfaceC21233l);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003BG\b\u0000\u0012\u0006\u0010\u0004\u001a\u00028\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\t0\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00028\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00028\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00028\u0002¢\u0006\u0004\b\u0014\u0010\u0011J\u001b\u0010\u0017\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00030\u0015¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001aR+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R+\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u001dR\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\u001dR \u00100\u001a\b\u0012\u0004\u0012\u00020\u00050/8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010\u001dR \u00105\u001a\b\u0012\u0004\u0012\u00020\u00050/8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b6\u00103R \u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020)0/8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b7\u00103R\u0011\u0010<\u001a\u0002098F¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "PageState", "R", "", Event.PAGE, "", "allowDismiss", "enableBackButton", "Lkotlin/Function1;", "", "onClose", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;", "beforeModalClose", "<init>", "(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;)V", "result", "startClosing", "(Ljava/lang/Object;)V", "requestClose$AMSUIKit_release", "requestClose", "addPage", "Lkotlin/Function0;", "onModalDismiss", "popPage", "(Loi/a;)V", "Loi/l;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;", "<set-?>", "allowDismiss$delegate", "Lz0/t0;", "getAllowDismiss", "()Z", "setAllowDismiss", "(Z)V", "enableBackButton$delegate", "getEnableBackButton", "setEnableBackButton", "Lbi/l;", "backStack", "Lbi/l;", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;", "_currentPage", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closeRequested", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_isCloseRequested", "Lz0/D1;", "isCloseRequested", "Lz0/D1;", "isCloseRequested$AMSUIKit_release", "()Lz0/D1;", "_isClosing", "isClosing", "isClosing$AMSUIKit_release", "getCurrentPage$AMSUIKit_release", "currentPage", "", "getNumberOfPages", "()I", "numberOfPages", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Modal<PageState, R> {
        public static final int $stable = 8;
        private final InterfaceC25623t0<PageWithState<PageState>> _currentPage;
        private final InterfaceC25623t0<Boolean> _isCloseRequested;
        private final InterfaceC25623t0<Boolean> _isClosing;

        /* JADX INFO: renamed from: allowDismiss$delegate, reason: from kotlin metadata */
        private final InterfaceC25623t0 allowDismiss;
        private final C10073l<PageState> backStack;
        private final BeforeModalClose<R> beforeModalClose;
        private final AtomicBoolean closeRequested;

        /* JADX INFO: renamed from: enableBackButton$delegate, reason: from kotlin metadata */
        private final InterfaceC25623t0 enableBackButton;
        private final InterfaceC25516D1<Boolean> isCloseRequested;
        private final InterfaceC25516D1<Boolean> isClosing;
        private final InterfaceC21233l<R, Unit> onClose;

        /* JADX WARN: Multi-variable type inference failed */
        public Modal(PageState pagestate, boolean z10, boolean z11, InterfaceC21233l<? super R, Unit> onClose, BeforeModalClose<R> beforeModalClose) {
            C19981l.m26525g(onClose, "onClose");
            this.onClose = onClose;
            this.beforeModalClose = beforeModalClose;
            this.allowDismiss = C0558f.m1093h(Boolean.valueOf(z10));
            this.enableBackButton = C0558f.m1093h(Boolean.valueOf(z11));
            C10073l<PageState> c10073l = new C10073l<>();
            c10073l.addLast(pagestate);
            this.backStack = c10073l;
            this._currentPage = C0558f.m1093h(new PageWithState(pagestate, 0));
            this.closeRequested = new AtomicBoolean(false);
            Boolean bool = Boolean.FALSE;
            C25512C0 c25512c0M1093h = C0558f.m1093h(bool);
            this._isCloseRequested = c25512c0M1093h;
            this.isCloseRequested = c25512c0M1093h;
            C25512C0 c25512c0M1093h2 = C0558f.m1093h(bool);
            this._isClosing = c25512c0M1093h2;
            this.isClosing = c25512c0M1093h2;
        }

        private final void startClosing(R result) {
            BeforeModalClose<R> beforeModalClose = this.beforeModalClose;
            if (beforeModalClose == null) {
                this._isClosing.setValue(Boolean.TRUE);
            } else {
                C4101g.m6221c(beforeModalClose.getScope(), null, null, new ModalBottomSheetState$Modal$startClosing$1(beforeModalClose, result, null), 3).mo6129G(new C5012i(this, 10));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit startClosing$lambda$1(Modal modal, Throwable th2) {
            modal._isClosing.setValue(Boolean.TRUE);
            return Unit.f64582a;
        }

        public final void addPage(PageState page) {
            PageWithState<PageState> pageWithState = new PageWithState<>(page, this.backStack.mo1339d());
            this.backStack.addLast(page);
            this._currentPage.setValue(pageWithState);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean getAllowDismiss() {
            return ((Boolean) this.allowDismiss.getValue()).booleanValue();
        }

        public final InterfaceC25516D1<PageWithState<PageState>> getCurrentPage$AMSUIKit_release() {
            return this._currentPage;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean getEnableBackButton() {
            return ((Boolean) this.enableBackButton.getValue()).booleanValue();
        }

        public final int getNumberOfPages() {
            return this.backStack.mo1339d();
        }

        public final InterfaceC25516D1<Boolean> isCloseRequested$AMSUIKit_release() {
            return this.isCloseRequested;
        }

        public final InterfaceC25516D1<Boolean> isClosing$AMSUIKit_release() {
            return this.isClosing;
        }

        public final void popPage(InterfaceC21222a<? extends R> onModalDismiss) {
            C19981l.m26525g(onModalDismiss, "onModalDismiss");
            if (this.backStack.mo1339d() <= 1) {
                requestClose$AMSUIKit_release(onModalDismiss.invoke());
            } else {
                this.backStack.removeLast();
                this._currentPage.setValue(new PageWithState<>(this.backStack.last(), this.backStack.mo1339d() - 1));
            }
        }

        public final void requestClose$AMSUIKit_release(R result) {
            if (this.closeRequested.getAndSet(true)) {
                Objects.toString(result);
                return;
            }
            this._isCloseRequested.setValue(Boolean.TRUE);
            Objects.toString(result);
            try {
                this.onClose.invoke(result);
            } finally {
                startClosing(result);
            }
        }

        public final void setAllowDismiss(boolean z10) {
            this.allowDismiss.setValue(Boolean.valueOf(z10));
        }

        public final void setEnableBackButton(boolean z10) {
            this.enableBackButton.setValue(Boolean.valueOf(z10));
        }

        public /* synthetic */ Modal(Object obj, boolean z10, boolean z11, InterfaceC21233l interfaceC21233l, BeforeModalClose beforeModalClose, int i10, C19976g c19976g) {
            this(obj, z10, z11, interfaceC21233l, (i10 & 16) != 0 ? null : beforeModalClose);
        }
    }
}
