package com.apple.mediaservices.amsuikit.modalbottomsheet;

import I.C1230b0;
import Nj.G;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$makeSheetState$1$1", f = "NavigableModalBottomSheet.kt", l = {}, m = "invokeSuspend")
public final class NavigableModalBottomSheetKt$makeSheetState$1$1 extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC7000t0<Boolean> $initialState$delegate;
    final /* synthetic */ C1230b0<Boolean> $sheetState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigableModalBottomSheetKt$makeSheetState$1$1(C1230b0<Boolean> c1230b0, InterfaceC7000t0<Boolean> interfaceC7000t0, Continuation<? super NavigableModalBottomSheetKt$makeSheetState$1$1> continuation) {
        super(2, continuation);
        this.$sheetState = c1230b0;
        this.$initialState$delegate = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NavigableModalBottomSheetKt$makeSheetState$1$1(this.$sheetState, this.$initialState$delegate, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((NavigableModalBottomSheetKt$makeSheetState$1$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        if (((Boolean) this.$sheetState.f6713c.getValue()).booleanValue()) {
            NavigableModalBottomSheetKt.makeSheetState$lambda$11(this.$initialState$delegate, true);
        }
        return Unit.f62964a;
    }
}
