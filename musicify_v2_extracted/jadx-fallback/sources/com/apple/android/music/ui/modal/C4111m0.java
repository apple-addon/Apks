package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberPlaylistEditBottomSheetState$3$1", f = "CustomBottomSheet.kt", l = {275}, m = "invokeSuspend")
public final class C4111m0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q<com.apple.android.music.ui.modal.EnumC4126u0> f50966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50968d;

    public C4111m0(p482xh.Q r1, p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC7000t0 r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f50966b = r1
            r0.f50967c = r2
            r0.f50968d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.ui.modal.m0 r3 = new com.apple.android.music.ui.modal.m0
            z0.t0 r0 = r2.f50968d
            xh.Q<com.apple.android.music.ui.modal.u0> r1 = r2.f50966b
            z0.t0<java.lang.Boolean> r2 = r2.f50967c
            r3.<init>(r1, r2, r0, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.ui.modal.m0 r0 = (com.apple.android.music.ui.modal.C4111m0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f50965a
            z0.t0<java.lang.Boolean> r2 = r5.f50967c
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            p020ai.r.b(r6)
            goto L4a
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L17:
            p020ai.r.b(r6)
            float r6 = com.apple.android.music.ui.modal.C4117p0.f50993a
            z0.t0 r6 = r5.f50968d
            java.lang.Object r1 = r6.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r1 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r1
            com.apple.android.music.collection.mediaapi.viewmodel.j r4 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING
            if (r1 == r4) goto L32
            java.lang.Object r6 = r6.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r6 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r6
            com.apple.android.music.collection.mediaapi.viewmodel.j r1 = com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING
            if (r6 != r1) goto L4f
        L32:
            xh.Q<com.apple.android.music.ui.modal.u0> r6 = r5.f50966b
            java.lang.Object r1 = r6.b()
            com.apple.android.music.ui.modal.u0 r4 = com.apple.android.music.ui.modal.EnumC4126u0.COLLAPSED
            if (r1 == r4) goto L4f
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r2.setValue(r1)
            r5.f50965a = r3
            java.lang.Object r5 = p482xh.Q.a(r6, r4, r5)
            if (r5 != r0) goto L4a
            return r0
        L4a:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r2.setValue(r5)
        L4f:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
