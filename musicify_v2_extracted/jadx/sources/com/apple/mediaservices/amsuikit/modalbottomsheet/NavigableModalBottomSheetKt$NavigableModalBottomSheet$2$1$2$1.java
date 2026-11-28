package com.apple.mediaservices.amsuikit.modalbottomsheet;

import I.C1230b0;
import Nj.G;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$2$1", f = "NavigableModalBottomSheet.kt", l = {}, m = "invokeSuspend")
public final class NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$2$1 extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {
    final /* synthetic */ ModalBottomSheetState.Modal<PageState, R> $modal;
    final /* synthetic */ C1230b0<Boolean> $sheetState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$2$1(ModalBottomSheetState.Modal<PageState, R> modal, C1230b0<Boolean> c1230b0, Continuation<? super NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$2$1> continuation) {
        super(2, continuation);
        this.$modal = modal;
        this.$sheetState = c1230b0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$2$1(this.$modal, this.$sheetState, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$2$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        if (this.$modal.isClosing$AMSUIKit_release().getValue().booleanValue()) {
            this.$sheetState.I(Boolean.FALSE);
        }
        return Unit.f62964a;
    }
}
