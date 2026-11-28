package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.CpuLoggerKt$postDelayedAsync$1", f = "CpuLogger.kt", l = {119}, m = "invokeSuspend")
public final class I extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f51134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.C1260q0 f51135c;

    public I(I.C1260q0 r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f51135c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.utils.I r0 = new com.apple.android.music.utils.I
            I.q0 r1 = r1.f51135c
            r0.<init>(r1, r3)
            r0.f51134b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.utils.I r0 = (com.apple.android.music.utils.I) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f51133a
            I.q0 r2 = r5.f51135c
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 != r3) goto L13
            java.lang.Object r5 = r5.f51134b
            Nj.G r5 = (Nj.G) r5
            p020ai.r.b(r6)
            goto L30
        L13:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1b:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f51134b
            Nj.G r6 = (Nj.G) r6
            r5.f51134b = r6
            r5.f51133a = r3
            r3 = 8000(0x1f40, double:3.9525E-320)
            java.lang.Object r5 = Nj.S.b(r3, r5)
            if (r5 != r0) goto L2f
            return r0
        L2f:
            r5 = r6
        L30:
            boolean r5 = Nj.H.g(r5)
            if (r5 == 0) goto L39
            r2.invoke()
        L39:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
