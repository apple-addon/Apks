package com.apple.android.music.p586ui.modal;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p398T0.C6219A;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21430a1;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.modal.PinDialogKt$PinDialog$1$1", m24904f = "PinDialog.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15395R0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6219A f52140a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21430a1 f52141b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15395R0(C6219A c6219a, InterfaceC21430a1 interfaceC21430a1, Continuation<? super C15395R0> continuation) {
        super(2, continuation);
        this.f52140a = c6219a;
        this.f52141b = interfaceC21430a1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15395R0(this.f52140a, this.f52141b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15395R0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C6219A.m8502a(this.f52140a);
        InterfaceC21430a1 interfaceC21430a1 = this.f52141b;
        if (interfaceC21430a1 != null) {
            interfaceC21430a1.mo28177a();
        }
        return Unit.f64582a;
    }
}
