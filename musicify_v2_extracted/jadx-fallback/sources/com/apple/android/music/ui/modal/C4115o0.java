package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberPlaylistEditBottomSheetState$5$1", f = "CustomBottomSheet.kt", l = {300}, m = "invokeSuspend")
public final class C4115o0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f50988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50989c;

    public C4115o0(boolean r1, p506z0.InterfaceC7000t0 r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f50988b = r1
            r0.f50989c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.ui.modal.o0 r2 = new com.apple.android.music.ui.modal.o0
            z0.t0 r0 = r1.f50989c
            boolean r1 = r1.f50988b
            r2.<init>(r1, r0, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.ui.modal.o0 r0 = (com.apple.android.music.ui.modal.C4115o0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f50987a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L41
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            z0.t0 r5 = r4.f50989c
            boolean r1 = r4.f50988b
            if (r1 != 0) goto L2e
            float r1 = com.apple.android.music.ui.modal.C4117p0.f50993a
            java.lang.Object r1 = r5.getValue()
            xh.Q r1 = (p482xh.Q) r1
            java.lang.Object r1 = r1.b()
            com.apple.android.music.ui.modal.u0 r3 = com.apple.android.music.ui.modal.EnumC4126u0.COLLAPSED
            if (r1 != r3) goto L41
        L2e:
            float r1 = com.apple.android.music.ui.modal.C4117p0.f50993a
            java.lang.Object r5 = r5.getValue()
            xh.Q r5 = (p482xh.Q) r5
            com.apple.android.music.ui.modal.u0 r1 = com.apple.android.music.ui.modal.EnumC4126u0.COLLAPSED
            r4.f50987a = r2
            java.lang.Object r4 = p482xh.Q.a(r5, r1, r4)
            if (r4 != r0) goto L41
            return r0
        L41:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
