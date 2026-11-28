package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$cut$1", f = "TextFieldSelectionManager.kt", l = {966}, m = "invokeSuspend", v = 1)
public final class m0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p311p0.p0 f67642b;

    public m0(p311p0.p0 r1, kotlin.coroutines.Continuation<? super p311p0.m0> r2) {
            r0 = this;
            r0.f67642b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            p0.m0 r1 = new p0.m0
            p0.p0 r0 = r0.f67642b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            p0.m0 r0 = (p311p0.m0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f67641a
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            p020ai.r.b(r7)
            goto La9
        Le:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L16:
            p020ai.r.b(r7)
            p0.p0 r7 = r6.f67642b
            E1.L r1 = r7.n()
            long r3 = r1.f3072b
            boolean r1 = p507z1.W.d(r3)
            if (r1 != 0) goto L92
            boolean r1 = r7.j()
            if (r1 == 0) goto L92
            E1.Z r1 = r7.f67663f
            boolean r1 = r1 instanceof E1.D
            if (r1 != 0) goto L92
            E1.L r1 = r7.n()
            z1.c r1 = E1.M.h(r1)
            E1.L r3 = r7.n()
            E1.L r4 = r7.n()
            z1.c r4 = r4.f3071a
            java.lang.String r4 = r4.f86347b
            int r4 = r4.length()
            z1.c r3 = E1.M.j(r3, r4)
            E1.L r4 = r7.n()
            E1.L r5 = r7.n()
            z1.c r5 = r5.f3071a
            java.lang.String r5 = r5.f86347b
            int r5 = r5.length()
            z1.c r4 = E1.M.i(r4, r5)
            z1.c$b r5 = new z1.c$b
            r5.<init>(r3)
            r5.d(r4)
            z1.c r3 = r5.i()
            E1.L r4 = r7.n()
            long r4 = r4.f3072b
            int r4 = p507z1.W.g(r4)
            long r4 = Nj.C1727u0.d(r4, r4)
            E1.L r3 = p311p0.p0.e(r3, r4)
            oi.l<? super E1.L, kotlin.Unit> r4 = r7.f67660c
            r4.invoke(r3)
            b0.G0 r3 = p024b0.G0.None
            r7.q(r3)
            b0.Z1 r3 = r7.f67658a
            if (r3 == 0) goto L93
            r3.f34456f = r2
            goto L93
        L92:
            r1 = 0
        L93:
            if (r1 != 0) goto L98
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L98:
            p1.l0 r7 = r7.f67665h
            if (r7 == 0) goto La9
            p1.j0 r1 = R.a.a(r1)
            r6.f67641a = r2
            kotlin.Unit r6 = r7.a(r1)
            if (r6 != r0) goto La9
            return r0
        La9:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
