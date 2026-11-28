package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$copy$1", f = "TextFieldSelectionManager.kt", l = {886}, m = "invokeSuspend", v = 1)
public final class k0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p311p0.p0 f67635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f67636c;

    public k0(p311p0.p0 r1, boolean r2, kotlin.coroutines.Continuation<? super p311p0.k0> r3) {
            r0 = this;
            r0.f67635b = r1
            r0.f67636c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            p0.k0 r2 = new p0.k0
            p0.p0 r0 = r1.f67635b
            boolean r1 = r1.f67636c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            p0.k0 r0 = (p311p0.k0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f67634a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            goto L73
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            p0.p0 r8 = r7.f67635b
            E1.L r1 = r8.n()
            long r3 = r1.f3072b
            boolean r1 = p507z1.W.d(r3)
            if (r1 != 0) goto L5c
            E1.Z r1 = r8.f67663f
            boolean r1 = r1 instanceof E1.D
            if (r1 != 0) goto L5c
            E1.L r1 = r8.n()
            z1.c r1 = E1.M.h(r1)
            boolean r3 = r7.f67636c
            if (r3 != 0) goto L39
            goto L5d
        L39:
            E1.L r3 = r8.n()
            long r3 = r3.f3072b
            int r3 = p507z1.W.f(r3)
            E1.L r4 = r8.n()
            z1.c r4 = r4.f3071a
            long r5 = Nj.C1727u0.d(r3, r3)
            E1.L r3 = p311p0.p0.e(r4, r5)
            oi.l<? super E1.L, kotlin.Unit> r4 = r8.f67660c
            r4.invoke(r3)
            b0.G0 r3 = p024b0.G0.None
            r8.q(r3)
            goto L5d
        L5c:
            r1 = 0
        L5d:
            if (r1 != 0) goto L62
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L62:
            p1.l0 r8 = r8.f67665h
            if (r8 == 0) goto L73
            p1.j0 r1 = R.a.a(r1)
            r7.f67634a = r2
            kotlin.Unit r7 = r8.a(r1)
            if (r7 != r0) goto L73
            return r0
        L73:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
