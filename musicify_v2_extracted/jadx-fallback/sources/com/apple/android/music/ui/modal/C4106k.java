package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.AnthemBottomSheetKt$AnthemBottomSheetContent$6$1$6$1", f = "AnthemBottomSheet.kt", l = {}, m = "invokeSuspend")
public final class C4106k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Integer, kotlin.Unit> f50933a;

    public C4106k(p308oi.l<? super java.lang.Integer, kotlin.Unit> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.ui.modal.C4106k> r2) {
            r0 = this;
            r0.f50933a = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.ui.modal.k r1 = new com.apple.android.music.ui.modal.k
            oi.l<java.lang.Integer, kotlin.Unit> r0 = r0.f50933a
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.ui.modal.k r0 = (com.apple.android.music.ui.modal.C4106k) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            java.lang.Integer r2 = new java.lang.Integer
            r0 = 0
            r2.<init>(r0)
            oi.l<java.lang.Integer, kotlin.Unit> r1 = r1.f50933a
            r1.invoke(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
