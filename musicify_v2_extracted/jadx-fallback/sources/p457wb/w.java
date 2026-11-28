package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.protocolactions.ReAuthOn403ProtocolAction$SignInConsolidator$signIn$2", f = "ReAuthOn403ProtocolAction.kt", l = {87}, m = "invokeSuspend")
public final class w extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f82289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wb.v.b f82290c;

    public w(java.lang.String r1, wb.v.b r2, kotlin.coroutines.Continuation<? super p457wb.w> r3) {
            r0 = this;
            r0.f82289b = r1
            r0.f82290c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            wb.w r2 = new wb.w
            java.lang.String r0 = r1.f82289b
            wb.v$b r1 = r1.f82290c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            wb.w r0 = (p457wb.w) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f82288a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L29
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            lb.a r4 = Oc.c.h()
            nb.a r4 = r4.e()
            r3.f82288a = r2
            java.lang.Object r4 = r4.e(r3)
            if (r4 != r0) goto L29
            return r0
        L29:
            wb.v$b r3 = r3.f82290c
            java.util.concurrent.atomic.AtomicBoolean r3 = r3.f82287a
            r4 = 0
            r3.set(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
