package com.apple.android.music.ui.modal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.AnthemBottomSheetKt$AnthemBottomSheetContent$2$1", f = "AnthemBottomSheet.kt", l = {}, m = "invokeSuspend")
public final class C4096f extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M0.q<Long> f50891a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4096f(M0.q<Long> qVar, Continuation<? super C4096f> continuation) {
        super(2, continuation);
        this.f50891a = qVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4096f(this.f50891a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C4096f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        this.f50891a.add(new Long(System.currentTimeMillis()));
        return Unit.f62964a;
    }
}
