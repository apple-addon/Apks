package com.apple.android.music.ui.modal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.ModalBottomSheetDialogKt$ModalBottomSheetDialog$3$1", f = "ModalBottomSheetDialog.kt", l = {110}, m = "invokeSuspend")
public final class I0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q<EnumC4126u0> f50702b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I0(p482xh.Q<EnumC4126u0> q2, Continuation<? super I0> continuation) {
        super(2, continuation);
        this.f50702b = q2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new I0(this.f50702b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((I0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f50701a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            EnumC4126u0 enumC4126u0 = EnumC4126u0.EXPANDED;
            this.f50701a = 1;
            if (p482xh.Q.a(this.f50702b, enumC4126u0, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
