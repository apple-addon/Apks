package com.apple.mediaservices.amsuikit.modalbottomsheet;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B1\b\u0000\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;", "PageState", "R", "", "state", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "modal", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "<init>", "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)V", "getModal$AMSUIKit_release", "()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ModalBottomSheetScope<PageState, R> {
    public static final int $stable = 8;
    private final ModalBottomSheetState.Modal<PageState, R> modal;
    private final ModalBottomSheetState<PageState, R> state;

    public ModalBottomSheetScope(ModalBottomSheetState<PageState, R> state, ModalBottomSheetState.Modal<PageState, R> modal) {
        C19981l.m26525g(state, "state");
        C19981l.m26525g(modal, "modal");
        this.state = state;
        this.modal = modal;
    }

    public final ModalBottomSheetState.Modal<PageState, R> getModal$AMSUIKit_release() {
        return this.modal;
    }
}
