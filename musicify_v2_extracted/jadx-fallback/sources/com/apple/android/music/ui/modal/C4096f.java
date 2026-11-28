package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.AnthemBottomSheetKt$AnthemBottomSheetContent$2$1", f = "AnthemBottomSheet.kt", l = {}, m = "invokeSuspend")
public final class C4096f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M0.q<java.lang.Long> f50891a;

    public C4096f(M0.q<java.lang.Long> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.ui.modal.C4096f> r2) {
            r0 = this;
            r0.f50891a = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.ui.modal.f r1 = new com.apple.android.music.ui.modal.f
            M0.q<java.lang.Long> r0 = r0.f50891a
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.ui.modal.f r0 = (com.apple.android.music.ui.modal.C4096f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r3 = new java.lang.Long
            r3.<init>(r0)
            M0.q<java.lang.Long> r2 = r2.f50891a
            r2.add(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
