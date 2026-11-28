package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.SelectableChipElevation$animateElevation$2$1", f = "Chip.kt", l = {2562, 2564}, m = "invokeSuspend")
public final class X3 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<O1.f, I.C1255o> f78760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f78761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f78762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q.j f78763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<Q.j> f78764f;

    public X3(I.C1231c<O1.f, I.C1255o> r1, float r2, boolean r3, Q.j r4, p506z0.InterfaceC7000t0<Q.j> r5, kotlin.coroutines.Continuation<? super p446w0.X3> r6) {
            r0 = this;
            r0.f78760b = r1
            r0.f78761c = r2
            r0.f78762d = r3
            r0.f78763e = r4
            r0.f78764f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            w0.X3 r0 = new w0.X3
            Q.j r4 = r7.f78763e
            z0.t0<Q.j> r5 = r7.f78764f
            I.c<O1.f, I.o> r1 = r7.f78760b
            float r2 = r7.f78761c
            boolean r3 = r7.f78762d
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            w0.X3 r0 = (p446w0.X3) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f78759a
            Q.j r2 = r7.f78763e
            z0.t0<Q.j> r3 = r7.f78764f
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L1d
            if (r1 == r5) goto L19
            if (r1 != r4) goto L11
            goto L19
        L11:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L19:
            p020ai.r.b(r8)
            goto L55
        L1d:
            p020ai.r.b(r8)
            I.c<O1.f, I.o> r8 = r7.f78760b
            z0.C0 r1 = r8.f6719e
            java.lang.Object r1 = r1.getValue()
            O1.f r1 = (O1.f) r1
            float r1 = r1.f14397a
            float r6 = r7.f78761c
            boolean r1 = O1.f.e(r1, r6)
            if (r1 != 0) goto L58
            boolean r1 = r7.f78762d
            if (r1 != 0) goto L46
            O1.f r1 = new O1.f
            r1.<init>(r6)
            r7.f78759a = r5
            java.lang.Object r7 = r8.e(r1, r7)
            if (r7 != r0) goto L55
            goto L54
        L46:
            java.lang.Object r1 = r3.getValue()
            Q.j r1 = (Q.j) r1
            r7.f78759a = r4
            java.lang.Object r7 = p466x0.Z.a(r8, r6, r1, r2, r7)
            if (r7 != r0) goto L55
        L54:
            return r0
        L55:
            r3.setValue(r2)
        L58:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
