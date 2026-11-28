package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$maybeSuggestSelection$1", f = "TextFieldSelectionManager.kt", l = {567}, m = "invokeSuspend", v = 1)
public final class o0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p311p0.InterfaceC5635s f67646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f67647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f67648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p507z1.W f67649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p311p0.p0 f67650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ E1.B f67651g;

    public o0(p311p0.InterfaceC5635s r1, java.lang.String r2, long r3, p507z1.W r5, p311p0.p0 r6, E1.B r7, kotlin.coroutines.Continuation<? super p311p0.o0> r8) {
            r0 = this;
            r0.f67646b = r1
            r0.f67647c = r2
            r0.f67648d = r3
            r0.f67649e = r5
            r0.f67650f = r6
            r0.f67651g = r7
            r1 = 2
            r0.<init>(r1, r8)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
            r9 = this;
            p0.o0 r0 = new p0.o0
            p0.p0 r6 = r9.f67650f
            E1.B r7 = r9.f67651g
            p0.s r1 = r9.f67646b
            java.lang.String r2 = r9.f67647c
            long r3 = r9.f67648d
            z1.W r5 = r9.f67649e
            r8 = r11
            r0.<init>(r1, r2, r3, r5, r6, r7, r8)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            p0.o0 r0 = (p311p0.o0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f67645a
            java.lang.String r2 = r6.f67647c
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            p020ai.r.b(r7)
            goto L27
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L17:
            p020ai.r.b(r7)
            r6.f67645a = r3
            p0.s r7 = r6.f67646b
            long r3 = r6.f67648d
            java.lang.Object r7 = r7.b(r2, r3, r6)
            if (r7 != r0) goto L27
            return r0
        L27:
            z1.W r7 = (p507z1.W) r7
            if (r7 == 0) goto L7c
            long r0 = r7.f86329a
            r7 = 32
            long r3 = r0 >> r7
            int r7 = (int) r3
            E1.B r3 = r6.f67651g
            int r7 = r3.a(r7)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            int r0 = (int) r0
            int r0 = r3.a(r0)
            long r0 = Nj.C1727u0.d(r7, r0)
            z1.W r7 = r6.f67649e
            boolean r7 = p507z1.W.b(r0, r7)
            if (r7 != 0) goto L79
            p0.p0 r6 = r6.f67650f
            E1.L r7 = r6.n()
            z1.c r7 = r7.f3071a
            java.lang.String r7 = r7.f86347b
            boolean r7 = kotlin.jvm.internal.l.c(r7, r2)
            if (r7 == 0) goto L79
            E1.B r7 = r6.f67659b
            if (r3 != r7) goto L79
            oi.l<? super E1.L, kotlin.Unit> r7 = r6.f67660c
            E1.L r2 = r6.n()
            z1.c r2 = r2.f3071a
            E1.L r2 = p311p0.p0.e(r2, r0)
            r7.invoke(r2)
            z1.W r7 = new z1.W
            r7.<init>(r0)
            r6.f67679x = r7
        L79:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L7c:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
