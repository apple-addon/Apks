package com.apple.mediaservices.amsuikit.modalbottomsheet;

import Ck.C1030o;
import I.a1;
import J3.C1366x;
import Nj.C1699g;
import Nj.G;
import com.apple.android.music.figarometrics.events.Event;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p042bi.C3148l;
import p506z0.C0;
import p506z0.D1;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0003%&'B;\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\u00052\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015JK\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u0016\u001a\u00028\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0017\u0010\u0018J]\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u0016\u001a\u00028\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u0017\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r¢\u0006\u0004\b\u0017\u0010\u001dR&\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R#\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r0!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "PageState", "R", "", "initialPage", "", "allowDismiss", "enableBackButton", "Lkotlin/Function1;", "", "onClose", "<init>", "(Ljava/lang/Object;ZZLoi/l;)V", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "modal", "remove$AMSUIKit_release", "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)Z", "remove", "isLastPage", "()Z", "currentModal", "()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", Event.PAGE, "addModal", "(Ljava/lang/Object;ZZLoi/l;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;", "beforeModalClose", "createModal", "(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)V", "LM0/q;", "_modals", "LM0/q;", "", "getModals", "()Ljava/util/List;", "modals", "PageWithState", "BeforeModalClose", "Modal", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModalBottomSheetState<PageState, R> {
    public static final int $stable = 0;
    private final M0.q<Modal<PageState, R>> _modals;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0001\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR3\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;", "R", "", "LNj/G;", "scope", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "action", "<init>", "(LNj/G;Loi/p;)V", "LNj/G;", "getScope", "()LNj/G;", "Loi/p;", "getAction", "()Loi/p;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BeforeModalClose<R> {
        public static final int $stable = 8;
        private final p308oi.p<R, Continuation<? super Unit>, Object> action;
        private final G scope;

        /* JADX WARN: Multi-variable type inference failed */
        public BeforeModalClose(G scope, p308oi.p<? super R, ? super Continuation<? super Unit>, ? extends Object> action) {
            kotlin.jvm.internal.l.g(scope, "scope");
            kotlin.jvm.internal.l.g(action, "action");
            this.scope = scope;
            this.action = action;
        }

        public final p308oi.p<R, Continuation<? super Unit>, Object> getAction() {
            return this.action;
        }

        public final G getScope() {
            return this.scope;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u0000*\u0004\b\u0002\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00000\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u0000H\u0096\u0002J\u000e\u0010\r\u001a\u00028\u0002HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÂ\u0003J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0002¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;", "PageState", "", "state", "pageNumber", "", "<init>", "(Ljava/lang/Object;I)V", "getState", "()Ljava/lang/Object;", "Ljava/lang/Object;", "compareTo", "other", "component1", "component2", "copy", "(Ljava/lang/Object;I)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;", "equals", "", "", "hashCode", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            return kotlin.jvm.internal.l.c(this.state, pageWithState.state) && this.pageNumber == pageWithState.pageNumber;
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
            return C1366x.d(sb2, this.pageNumber, ')');
        }

        @Override // java.lang.Comparable
        public int compareTo(PageWithState<PageState> other) {
            kotlin.jvm.internal.l.g(other, "other");
            return this.pageNumber - other.pageNumber;
        }
    }

    public ModalBottomSheetState(PageState pagestate, boolean z10, boolean z11, p308oi.l<? super R, Unit> onClose) {
        M0.q<Modal<PageState, R>> qVar;
        kotlin.jvm.internal.l.g(onClose, "onClose");
        if (pagestate == null) {
            qVar = new M0.q<>();
        } else {
            Modal[] modalArr = {new Modal(pagestate, z10, z11, onClose, null, 16, null)};
            M0.q<Modal<PageState, R>> qVar2 = new M0.q<>();
            qVar2.addAll(p042bi.n.m0(modalArr));
            qVar = qVar2;
        }
        this._modals = qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(Object obj) {
        return Unit.f62964a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Modal addModal$default(ModalBottomSheetState modalBottomSheetState, Object obj, boolean z10, boolean z11, p308oi.l lVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        if ((i10 & 8) != 0) {
            lVar = new Aa.g(6);
        }
        return modalBottomSheetState.addModal(obj, z10, z11, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addModal$lambda$2(Object obj) {
        return Unit.f62964a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Modal createModal$default(ModalBottomSheetState modalBottomSheetState, Object obj, boolean z10, boolean z11, p308oi.l lVar, BeforeModalClose beforeModalClose, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        if ((i10 & 8) != 0) {
            lVar = new a1(7);
        }
        if ((i10 & 16) != 0) {
            beforeModalClose = null;
        }
        return modalBottomSheetState.createModal(obj, z10, z11, lVar, beforeModalClose);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createModal$lambda$3(Object obj) {
        return Unit.f62964a;
    }

    public final Modal<PageState, R> addModal(PageState page, boolean allowDismiss, boolean enableBackButton, p308oi.l<? super R, Unit> onClose) {
        kotlin.jvm.internal.l.g(onClose, "onClose");
        Modal<PageState, R> modal = new Modal<>(page, allowDismiss, enableBackButton, onClose, null, 16, null);
        this._modals.add(modal);
        return modal;
    }

    public final Modal<PageState, R> createModal(PageState page, boolean allowDismiss, boolean enableBackButton, p308oi.l<? super R, Unit> onClose, BeforeModalClose<R> beforeModalClose) {
        kotlin.jvm.internal.l.g(onClose, "onClose");
        return new Modal<>(page, allowDismiss, enableBackButton, onClose, beforeModalClose);
    }

    public final Modal<PageState, R> currentModal() {
        return (Modal) p042bi.v.l0(this._modals);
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
        kotlin.jvm.internal.l.g(modal, "modal");
        if (this._modals.size() <= 1) {
            return kotlin.jvm.internal.l.c(this._modals.get(0), modal);
        }
        this._modals.remove(modal);
        return false;
    }

    public final void addModal(Modal<PageState, R> modal) {
        kotlin.jvm.internal.l.g(modal, "modal");
        this._modals.add(modal);
    }

    public /* synthetic */ ModalBottomSheetState(Object obj, boolean z10, boolean z11, p308oi.l lVar, int i10, C5263g c5263g) {
        this(obj, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? true : z11, (i10 & 8) != 0 ? new C1030o(5) : lVar);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003BG\b\u0000\u0012\u0006\u0010\u0004\u001a\u00028\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\t0\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00028\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00028\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00028\u0002¢\u0006\u0004\b\u0014\u0010\u0011J\u001b\u0010\u0017\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00030\u0015¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001aR+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R+\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u001dR\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\u001dR \u00100\u001a\b\u0012\u0004\u0012\u00020\u00050/8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010\u001dR \u00105\u001a\b\u0012\u0004\u0012\u00020\u00050/8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b6\u00103R \u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020)0/8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b7\u00103R\u0011\u0010<\u001a\u0002098F¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "PageState", "R", "", Event.PAGE, "", "allowDismiss", "enableBackButton", "Lkotlin/Function1;", "", "onClose", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;", "beforeModalClose", "<init>", "(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;)V", "result", "startClosing", "(Ljava/lang/Object;)V", "requestClose$AMSUIKit_release", "requestClose", "addPage", "Lkotlin/Function0;", "onModalDismiss", "popPage", "(Loi/a;)V", "Loi/l;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;", "<set-?>", "allowDismiss$delegate", "Lz0/t0;", "getAllowDismiss", "()Z", "setAllowDismiss", "(Z)V", "enableBackButton$delegate", "getEnableBackButton", "setEnableBackButton", "Lbi/l;", "backStack", "Lbi/l;", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;", "_currentPage", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closeRequested", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_isCloseRequested", "Lz0/D1;", "isCloseRequested", "Lz0/D1;", "isCloseRequested$AMSUIKit_release", "()Lz0/D1;", "_isClosing", "isClosing", "isClosing$AMSUIKit_release", "getCurrentPage$AMSUIKit_release", "currentPage", "", "getNumberOfPages", "()I", "numberOfPages", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Modal<PageState, R> {
        public static final int $stable = 8;
        private final InterfaceC7000t0<PageWithState<PageState>> _currentPage;
        private final InterfaceC7000t0<Boolean> _isCloseRequested;
        private final InterfaceC7000t0<Boolean> _isClosing;

        /* JADX INFO: renamed from: allowDismiss$delegate, reason: from kotlin metadata */
        private final InterfaceC7000t0 allowDismiss;
        private final C3148l<PageState> backStack;
        private final BeforeModalClose<R> beforeModalClose;
        private final AtomicBoolean closeRequested;

        /* JADX INFO: renamed from: enableBackButton$delegate, reason: from kotlin metadata */
        private final InterfaceC7000t0 enableBackButton;
        private final D1<Boolean> isCloseRequested;
        private final D1<Boolean> isClosing;
        private final p308oi.l<R, Unit> onClose;

        /* JADX WARN: Multi-variable type inference failed */
        public Modal(PageState pagestate, boolean z10, boolean z11, p308oi.l<? super R, Unit> onClose, BeforeModalClose<R> beforeModalClose) {
            kotlin.jvm.internal.l.g(onClose, "onClose");
            this.onClose = onClose;
            this.beforeModalClose = beforeModalClose;
            this.allowDismiss = C4.f.h(Boolean.valueOf(z10));
            this.enableBackButton = C4.f.h(Boolean.valueOf(z11));
            C3148l<PageState> c3148l = new C3148l<>();
            c3148l.addLast(pagestate);
            this.backStack = c3148l;
            this._currentPage = C4.f.h(new PageWithState(pagestate, 0));
            this.closeRequested = new AtomicBoolean(false);
            Boolean bool = Boolean.FALSE;
            C0 c0H = C4.f.h(bool);
            this._isCloseRequested = c0H;
            this.isCloseRequested = c0H;
            C0 c0H2 = C4.f.h(bool);
            this._isClosing = c0H2;
            this.isClosing = c0H2;
        }

        private final void startClosing(R result) {
            BeforeModalClose<R> beforeModalClose = this.beforeModalClose;
            if (beforeModalClose == null) {
                this._isClosing.setValue(Boolean.TRUE);
            } else {
                C1699g.c(beforeModalClose.getScope(), null, null, new ModalBottomSheetState$Modal$startClosing$1(beforeModalClose, result, null), 3).G(new R4.i(this, 10));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit startClosing$lambda$1(Modal modal, Throwable th2) {
            modal._isClosing.setValue(Boolean.TRUE);
            return Unit.f62964a;
        }

        public final void addPage(PageState page) {
            PageWithState<PageState> pageWithState = new PageWithState<>(page, this.backStack.d());
            this.backStack.addLast(page);
            this._currentPage.setValue(pageWithState);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean getAllowDismiss() {
            return ((Boolean) this.allowDismiss.getValue()).booleanValue();
        }

        public final D1<PageWithState<PageState>> getCurrentPage$AMSUIKit_release() {
            return this._currentPage;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean getEnableBackButton() {
            return ((Boolean) this.enableBackButton.getValue()).booleanValue();
        }

        public final int getNumberOfPages() {
            return this.backStack.d();
        }

        public final D1<Boolean> isCloseRequested$AMSUIKit_release() {
            return this.isCloseRequested;
        }

        public final D1<Boolean> isClosing$AMSUIKit_release() {
            return this.isClosing;
        }

        public final void popPage(p308oi.a<? extends R> onModalDismiss) {
            kotlin.jvm.internal.l.g(onModalDismiss, "onModalDismiss");
            if (this.backStack.d() <= 1) {
                requestClose$AMSUIKit_release(onModalDismiss.invoke());
            } else {
                this.backStack.removeLast();
                this._currentPage.setValue(new PageWithState<>(this.backStack.last(), this.backStack.d() - 1));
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

        public /* synthetic */ Modal(Object obj, boolean z10, boolean z11, p308oi.l lVar, BeforeModalClose beforeModalClose, int i10, C5263g c5263g) {
            this(obj, z10, z11, lVar, (i10 & 16) != 0 ? null : beforeModalClose);
        }
    }
}
