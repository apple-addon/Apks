package com.apple.mediaservices.amsuikit.modalbottomsheet;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2096b0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$makeSheetState$1$1", m24904f = "NavigableModalBottomSheet.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class NavigableModalBottomSheetKt$makeSheetState$1$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC25623t0<Boolean> $initialState$delegate;
    final /* synthetic */ C2096b0<Boolean> $sheetState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigableModalBottomSheetKt$makeSheetState$1$1(C2096b0<Boolean> c2096b0, InterfaceC25623t0<Boolean> interfaceC25623t0, Continuation<? super NavigableModalBottomSheetKt$makeSheetState$1$1> continuation) {
        super(2, continuation);
        this.$sheetState = c2096b0;
        this.$initialState$delegate = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NavigableModalBottomSheetKt$makeSheetState$1$1(this.$sheetState, this.$initialState$delegate, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((NavigableModalBottomSheetKt$makeSheetState$1$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        if (((Boolean) this.$sheetState.f6778c.getValue()).booleanValue()) {
            NavigableModalBottomSheetKt.makeSheetState$lambda$11(this.$initialState$delegate, true);
        }
        return Unit.f64582a;
    }
}
