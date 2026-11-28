package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.ModalBottomSheetDialogKt$ModalBottomSheetDialog$animateAndDismiss$1$1$1", f = "ModalBottomSheetDialog.kt", l = {115}, m = "invokeSuspend")
public final class M0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q<com.apple.android.music.ui.modal.EnumC4126u0> f50735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f50736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f50737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f50738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50739f;

    public M0(p482xh.Q<com.apple.android.music.ui.modal.EnumC4126u0> r1, boolean r2, p308oi.a<kotlin.Unit> r3, p308oi.a<kotlin.Unit> r4, p506z0.InterfaceC7000t0<java.lang.Boolean> r5, kotlin.coroutines.Continuation<? super com.apple.android.music.ui.modal.M0> r6) {
            r0 = this;
            r0.f50735b = r1
            r0.f50736c = r2
            r0.f50737d = r3
            r0.f50738e = r4
            r0.f50739f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.android.music.ui.modal.M0 r0 = new com.apple.android.music.ui.modal.M0
            oi.a<kotlin.Unit> r4 = r7.f50738e
            z0.t0<java.lang.Boolean> r5 = r7.f50739f
            xh.Q<com.apple.android.music.ui.modal.u0> r1 = r7.f50735b
            boolean r2 = r7.f50736c
            oi.a<kotlin.Unit> r3 = r7.f50737d
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.ui.modal.M0 r0 = (com.apple.android.music.ui.modal.M0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f50734a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L25
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            com.apple.android.music.ui.modal.u0 r4 = com.apple.android.music.ui.modal.EnumC4126u0.COLLAPSED
            r3.f50734a = r2
            xh.Q<com.apple.android.music.ui.modal.u0> r1 = r3.f50735b
            java.lang.Object r4 = p482xh.Q.a(r1, r4, r3)
            if (r4 != r0) goto L25
            return r0
        L25:
            z0.t0<java.lang.Boolean> r4 = r3.f50739f
            java.lang.Object r0 = r4.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L46
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r4.setValue(r0)
            oi.a<kotlin.Unit> r4 = r3.f50737d
            r4.invoke()
            boolean r4 = r3.f50736c
            if (r4 == 0) goto L46
            oi.a<kotlin.Unit> r3 = r3.f50738e
            r3.invoke()
        L46:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
