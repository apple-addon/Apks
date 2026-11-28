package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", f = "ChannelFlow.kt", l = {119}, m = "invokeSuspend")
public final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f18468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h<java.lang.Object> f18469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Rj.g<java.lang.Object> f18470d;

    public e(Qj.InterfaceC1833h<java.lang.Object> r1, Rj.g<java.lang.Object> r2, kotlin.coroutines.Continuation<? super Rj.e> r3) {
            r0 = this;
            r0.f18469c = r1
            r0.f18470d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Rj.e r0 = new Rj.e
            Qj.h<java.lang.Object> r1 = r2.f18469c
            Rj.g<java.lang.Object> r2 = r2.f18470d
            r0.<init>(r1, r2, r4)
            r0.f18468b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Rj.e r0 = (Rj.e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f18467a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L32
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.f18468b
            Nj.G r4 = (Nj.G) r4
            Rj.g<java.lang.Object> r1 = r3.f18470d
            Pj.v r4 = r1.j(r4)
            r3.f18467a = r2
            Qj.h<java.lang.Object> r1 = r3.f18469c
            java.lang.Object r3 = Qj.C1836k.a(r1, r4, r2, r3)
            if (r3 != r0) goto L2d
            goto L2f
        L2d:
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L2f:
            if (r3 != r0) goto L32
            return r0
        L32:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
