package p024b0;

/* JADX INFO: renamed from: b0.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1", f = "CoreTextField.kt", l = {350}, m = "invokeSuspend", v = 1)
public final class C3055x0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y.a f34751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E1.L f34752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p024b0.U0 f34753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p024b0.O1 f34754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ E1.B f34755f;

    public C3055x0(Y.a r1, E1.L r2, p024b0.U0 r3, p024b0.O1 r4, E1.B r5, kotlin.coroutines.Continuation<? super p024b0.C3055x0> r6) {
            r0 = this;
            r0.f34751b = r1
            r0.f34752c = r2
            r0.f34753d = r3
            r0.f34754e = r4
            r0.f34755f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            b0.x0 r0 = new b0.x0
            b0.O1 r4 = r7.f34754e
            E1.B r5 = r7.f34755f
            Y.a r1 = r7.f34751b
            E1.L r2 = r7.f34752c
            b0.U0 r3 = r7.f34753d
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
            b0.x0 r0 = (p024b0.C3055x0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f34750a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L71
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            b0.U0 r6 = r5.f34753d
            b0.k1 r6 = r6.f34390a
            b0.O1 r1 = r5.f34754e
            z1.Q r1 = r1.f34333a
            r5.f34750a = r2
            E1.L r3 = r5.f34752c
            long r3 = r3.f3072b
            int r3 = p507z1.W.f(r3)
            E1.B r4 = r5.f34755f
            int r3 = r4.b(r3)
            z1.P r4 = r1.f86313a
            z1.c r4 = r4.f86303a
            java.lang.String r4 = r4.f86347b
            int r4 = r4.length()
            if (r3 >= r4) goto L41
            U0.d r6 = r1.b(r3)
            goto L63
        L41:
            if (r3 == 0) goto L49
            int r3 = r3 - r2
            U0.d r6 = r1.b(r3)
            goto L63
        L49:
            O1.c r1 = r6.f34572g
            D1.f$a r2 = r6.f34573h
            z1.X r6 = r6.f34567b
            long r1 = p024b0.C3047u1.b(r6, r1, r2)
            U0.d r6 = new U0.d
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            float r1 = (float) r1
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            r6.<init>(r2, r2, r3, r1)
        L63:
            Y.a r1 = r5.f34751b
            java.lang.Object r5 = r1.a(r6, r5)
            if (r5 != r0) goto L6c
            goto L6e
        L6c:
            kotlin.Unit r5 = kotlin.Unit.f62964a
        L6e:
            if (r5 != r0) goto L71
            return r0
        L71:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
