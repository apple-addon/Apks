package com.apple.android.music.ui.modal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p312p1.InterfaceC5645a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.PinDialogKt$PinDialog$1$1", f = "PinDialog.kt", l = {}, m = "invokeSuspend")
public final class R0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T0.A f50765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5645a1 f50766b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R0(T0.A a10, InterfaceC5645a1 interfaceC5645a1, Continuation<? super R0> continuation) {
        super(2, continuation);
        this.f50765a = a10;
        this.f50766b = interfaceC5645a1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new R0(this.f50765a, this.f50766b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((R0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        T0.A.a(this.f50765a);
        InterfaceC5645a1 interfaceC5645a1 = this.f50766b;
        if (interfaceC5645a1 != null) {
            interfaceC5645a1.a();
        }
        return Unit.f62964a;
    }
}
