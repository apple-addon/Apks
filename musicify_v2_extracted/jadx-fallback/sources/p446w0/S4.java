package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1", f = "SnackbarHost.kt", l = {231}, m = "invokeSuspend")
public final class S4 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.N4 f78578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p312p1.InterfaceC5658g f78579c;

    public S4(p446w0.N4 r1, p312p1.InterfaceC5658g r2, kotlin.coroutines.Continuation<? super p446w0.S4> r3) {
            r0 = this;
            r0.f78578b = r1
            r0.f78579c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            w0.S4 r2 = new w0.S4
            w0.N4 r0 = r1.f78578b
            p1.g r1 = r1.f78579c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            w0.S4 r0 = (p446w0.S4) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f78577a
            w0.N4 r2 = r6.f78578b
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            p020ai.r.b(r7)
            goto L64
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L17:
            p020ai.r.b(r7)
            if (r2 == 0) goto L67
            w0.k5 r7 = r2.a()
            w0.O4 r7 = r7.getDuration()
            w0.k5 r1 = r2.a()
            java.lang.String r1 = r1.a()
            if (r1 == 0) goto L30
            r1 = r3
            goto L31
        L30:
            r1 = 0
        L31:
            int[] r4 = w0.T4.a.f78624a
            int r7 = r7.ordinal()
            r7 = r4[r7]
            if (r7 == r3) goto L4d
            r4 = 2
            if (r7 == r4) goto L4a
            r4 = 3
            if (r7 != r4) goto L44
            r4 = 4000(0xfa0, double:1.9763E-320)
            goto L52
        L44:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L4a:
            r4 = 10000(0x2710, double:4.9407E-320)
            goto L52
        L4d:
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L52:
            p1.g r7 = r6.f78579c
            if (r7 != 0) goto L57
            goto L5b
        L57:
            long r4 = r7.a(r4, r1)
        L5b:
            r6.f78577a = r3
            java.lang.Object r6 = Nj.S.b(r4, r6)
            if (r6 != r0) goto L64
            return r0
        L64:
            r2.dismiss()
        L67:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
