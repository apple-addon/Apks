package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2$1", f = "SelectionMagnifier.kt", l = {96}, m = "invokeSuspend", v = 1)
public final class V extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<U0.c, I.C1257p> f67560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f67561c;

    public V(I.C1231c<U0.c, I.C1257p> r1, long r2, kotlin.coroutines.Continuation<? super p311p0.V> r4) {
            r0 = this;
            r0.f67560b = r1
            r0.f67561c = r2
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            p0.V r4 = new p0.V
            I.c<U0.c, I.p> r0 = r3.f67560b
            long r1 = r3.f67561c
            r4.<init>(r0, r1, r5)
            return r4
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            p0.V r0 = (p311p0.V) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f67559a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            goto L31
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            r8 = r2
            U0.c r2 = new U0.c
            long r3 = r7.f67561c
            r2.<init>(r3)
            I.l0<U0.c> r3 = p311p0.X.f67571d
            r7.f67559a = r8
            r4 = 0
            r6 = 12
            I.c<U0.c, I.p> r1 = r7.f67560b
            r5 = r7
            java.lang.Object r7 = I.C1231c.c(r1, r2, r3, r4, r5, r6)
            if (r7 != r0) goto L31
            return r0
        L31:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
