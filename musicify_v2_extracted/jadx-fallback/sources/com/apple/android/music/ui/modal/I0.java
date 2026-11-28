package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.ModalBottomSheetDialogKt$ModalBottomSheetDialog$3$1", f = "ModalBottomSheetDialog.kt", l = {110}, m = "invokeSuspend")
public final class I0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q<com.apple.android.music.ui.modal.EnumC4126u0> f50702b;

    public I0(p482xh.Q<com.apple.android.music.ui.modal.EnumC4126u0> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.ui.modal.I0> r2) {
            r0 = this;
            r0.f50702b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.ui.modal.I0 r1 = new com.apple.android.music.ui.modal.I0
            xh.Q<com.apple.android.music.ui.modal.u0> r0 = r0.f50702b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.ui.modal.I0 r0 = (com.apple.android.music.ui.modal.I0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f50701a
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
            com.apple.android.music.ui.modal.u0 r4 = com.apple.android.music.ui.modal.EnumC4126u0.EXPANDED
            r3.f50701a = r2
            xh.Q<com.apple.android.music.ui.modal.u0> r1 = r3.f50702b
            java.lang.Object r3 = p482xh.Q.a(r1, r4, r3)
            if (r3 != r0) goto L25
            return r0
        L25:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
