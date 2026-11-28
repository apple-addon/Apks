package p428v0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material.ripple.StateLayer$handleInteraction$1", f = "Ripple.kt", l = {480}, m = "invokeSuspend", v = 1)
public final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p428v0.k f77133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f77134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I.R0 f77135d;

    public i(p428v0.k r1, float r2, I.R0 r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f77133b = r1
            r0.f77134c = r2
            r0.f77135d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            v0.i r3 = new v0.i
            v0.k r0 = r2.f77133b
            float r1 = r2.f77134c
            I.R0 r2 = r2.f77135d
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            v0.i r0 = (p428v0.i) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f77132a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r10)
            goto L32
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L15:
            p020ai.r.b(r10)
            v0.k r10 = r9.f77133b
            java.lang.Float r4 = new java.lang.Float
            float r1 = r9.f77134c
            r4.<init>(r1)
            r9.f77132a = r2
            r6 = 0
            r8 = 12
            I.c<java.lang.Float, I.o> r3 = r10.f77141c
            I.R0 r5 = r9.f77135d
            r7 = r9
            java.lang.Object r9 = I.C1231c.c(r3, r4, r5, r6, r7, r8)
            if (r9 != r0) goto L32
            return r0
        L32:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
