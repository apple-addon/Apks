package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.PinDialogKt$PinDialog$1$1", f = "PinDialog.kt", l = {}, m = "invokeSuspend")
public final class R0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T0.A f50765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p312p1.InterfaceC5645a1 f50766b;

    public R0(T0.A r1, p312p1.InterfaceC5645a1 r2, kotlin.coroutines.Continuation<? super com.apple.android.music.ui.modal.R0> r3) {
            r0 = this;
            r0.f50765a = r1
            r0.f50766b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.ui.modal.R0 r2 = new com.apple.android.music.ui.modal.R0
            T0.A r0 = r1.f50765a
            p1.a1 r1 = r1.f50766b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.ui.modal.R0 r0 = (com.apple.android.music.ui.modal.R0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            T0.A r2 = r1.f50765a
            T0.A.a(r2)
            p1.a1 r1 = r1.f50766b
            if (r1 == 0) goto L11
            r1.a()
        L11:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
