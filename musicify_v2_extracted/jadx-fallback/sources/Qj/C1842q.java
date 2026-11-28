package Qj;

/* JADX INFO: renamed from: Qj.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$1", f = "Delay.kt", l = {307, 309, 310}, m = "invokeSuspend")
public final class C1842q extends p150gi.i implements p308oi.p<Pj.t<? super kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f16185b;

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Qj.q r1 = new Qj.q
            r0 = 2
            r1.<init>(r0, r3)
            r1.f16185b = r2
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Pj.t<? super kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Pj.t r1 = (Pj.t) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Qj.q r0 = (Qj.C1842q) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f16184a
            r2 = 50
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L2a
            if (r1 == r6) goto L22
            if (r1 == r5) goto L1a
            if (r1 != r4) goto L12
            goto L22
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            java.lang.Object r1 = r7.f16185b
            Pj.t r1 = (Pj.t) r1
            p020ai.r.b(r8)
            goto L50
        L22:
            java.lang.Object r1 = r7.f16185b
            Pj.t r1 = (Pj.t) r1
            p020ai.r.b(r8)
            goto L3d
        L2a:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f16185b
            r1 = r8
            Pj.t r1 = (Pj.t) r1
            r7.f16185b = r1
            r7.f16184a = r6
            java.lang.Object r8 = Nj.S.b(r2, r7)
            if (r8 != r0) goto L3d
            goto L5a
        L3d:
            Pj.s r8 = r1.j()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            r7.f16185b = r1
            r7.f16184a = r5
            Pj.c r8 = r8.f15544d
            java.lang.Object r8 = r8.I(r6, r7)
            if (r8 != r0) goto L50
            goto L5a
        L50:
            r7.f16185b = r1
            r7.f16184a = r4
            java.lang.Object r8 = Nj.S.b(r2, r7)
            if (r8 != r0) goto L3d
        L5a:
            return r0
    }
}
