package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.AnthemBottomSheetKt$AnthemBottomSheetContent$3$1", f = "AnthemBottomSheet.kt", l = {196}, m = "invokeSuspend")
public final class C4100h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f50907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f50908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M0.q<java.lang.Long> f50909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Integer, kotlin.Unit> f50910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50911e;

    public C4100h(M0.q r1, p308oi.l r2, p506z0.InterfaceC7000t0 r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f50909c = r1
            r0.f50910d = r2
            r0.f50911e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.ui.modal.h r3 = new com.apple.android.music.ui.modal.h
            z0.t0 r0 = r2.f50911e
            M0.q<java.lang.Long> r1 = r2.f50909c
            oi.l<java.lang.Integer, kotlin.Unit> r2 = r2.f50910d
            r3.<init>(r1, r2, r0, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.ui.modal.h r0 = (com.apple.android.music.ui.modal.C4100h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f50908b
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            long r3 = r9.f50907a
            p020ai.r.b(r10)
            goto L33
        Lf:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L17:
            p020ai.r.b(r10)
        L1a:
            z0.t0 r10 = r9.f50911e
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r10 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r10
            com.apple.android.music.collection.mediaapi.viewmodel.j r1 = com.apple.android.music.collection.mediaapi.viewmodel.j.INPUT
            if (r10 != r1) goto L5e
            r3 = 500(0x1f4, double:2.47E-321)
            r9.f50907a = r3
            r9.f50908b = r2
            java.lang.Object r10 = Nj.S.b(r3, r9)
            if (r10 != r0) goto L33
            return r0
        L33:
            long r5 = java.lang.System.currentTimeMillis()
            r10 = 2000(0x7d0, float:2.803E-42)
            long r7 = (long) r10
            long r5 = r5 - r7
            com.apple.android.music.ui.modal.g r10 = new com.apple.android.music.ui.modal.g
            r10.<init>(r5)
            M0.q<java.lang.Long> r1 = r9.f50909c
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.l.g(r1, r5)
            r5 = 0
            p042bi.s.I(r1, r10, r5)
            int r10 = r1.size()
            long r5 = (long) r10
            long r7 = r7 / r3
            long r5 = r5 / r7
            int r10 = (int) r5
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r10)
            oi.l<java.lang.Integer, kotlin.Unit> r10 = r9.f50910d
            r10.invoke(r1)
            goto L1a
        L5e:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
