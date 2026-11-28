package N5;

/* JADX INFO: renamed from: N5.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1", f = "UnfinishedWorkListener.kt", l = {59}, m = "invokeSuspend")
public final class C1673y extends p150gi.i implements p308oi.r<Qj.InterfaceC1833h<? super java.lang.Boolean>, java.lang.Throwable, java.lang.Long, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f13128b;

    @Override // p308oi.r
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.lang.Boolean> r1, java.lang.Throwable r2, java.lang.Long r3, kotlin.coroutines.Continuation<? super java.lang.Boolean> r4) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.Number r3 = (java.lang.Number) r3
            long r0 = r3.longValue()
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            N5.y r2 = new N5.y
            r3 = 4
            r2.<init>(r3, r4)
            r2.f13128b = r0
            kotlin.Unit r0 = kotlin.Unit.f62964a
            java.lang.Object r0 = r2.invokeSuspend(r0)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f13127a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            goto L36
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            long r3 = r7.f13128b
            M5.r r8 = M5.r.a()
            int r1 = N5.A.f12974b
            r8.getClass()
            r8 = 30000(0x7530, float:4.2039E-41)
            long r5 = (long) r8
            long r3 = r3 * r5
            long r5 = N5.A.f12973a
            long r3 = java.lang.Math.min(r3, r5)
            r7.f13127a = r2
            java.lang.Object r7 = Nj.S.b(r3, r7)
            if (r7 != r0) goto L36
            return r0
        L36:
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            return r7
    }
}
