package com.apple.android.music.p586ui.modal;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p253M0.C3584q;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.modal.AnthemBottomSheetKt$AnthemBottomSheetContent$2$1", m24904f = "AnthemBottomSheet.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15427f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3584q<Long> f52267a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15427f(C3584q<Long> c3584q, Continuation<? super C15427f> continuation) {
        super(2, continuation);
        this.f52267a = c3584q;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15427f(this.f52267a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15427f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        this.f52267a.add(new Long(System.currentTimeMillis()));
        return Unit.f64582a;
    }
}
