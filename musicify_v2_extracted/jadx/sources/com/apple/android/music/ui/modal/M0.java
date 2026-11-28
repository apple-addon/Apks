package com.apple.android.music.ui.modal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.ModalBottomSheetDialogKt$ModalBottomSheetDialog$animateAndDismiss$1$1$1", f = "ModalBottomSheetDialog.kt", l = {115}, m = "invokeSuspend")
public final class M0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q<EnumC4126u0> f50735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f50736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f50737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f50738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50739f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M0(p482xh.Q<EnumC4126u0> q2, boolean z10, p308oi.a<Unit> aVar, p308oi.a<Unit> aVar2, InterfaceC7000t0<Boolean> interfaceC7000t0, Continuation<? super M0> continuation) {
        super(2, continuation);
        this.f50735b = q2;
        this.f50736c = z10;
        this.f50737d = aVar;
        this.f50738e = aVar2;
        this.f50739f = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new M0(this.f50735b, this.f50736c, this.f50737d, this.f50738e, this.f50739f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((M0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f50734a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            EnumC4126u0 enumC4126u0 = EnumC4126u0.COLLAPSED;
            this.f50734a = 1;
            if (p482xh.Q.a(this.f50735b, enumC4126u0, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f50739f;
        if (!interfaceC7000t0.getValue().booleanValue()) {
            interfaceC7000t0.setValue(Boolean.TRUE);
            this.f50737d.invoke();
            if (this.f50736c) {
                this.f50738e.invoke();
            }
        }
        return Unit.f62964a;
    }
}
