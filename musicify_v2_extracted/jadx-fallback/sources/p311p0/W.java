package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1", f = "SelectionMagnifier.kt", l = {83}, m = "invokeSuspend", v = 1)
public final class W extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f67563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.D1<U0.c> f67564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<U0.c, I.C1257p> f67565d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<U0.c, I.C1257p> f67566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Nj.G f67567b;

        public a(I.C1231c<U0.c, I.C1257p> r1, Nj.G r2) {
                r0 = this;
                r0.<init>()
                r0.f67566a = r1
                r0.f67567b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                r8 = this;
                U0.c r9 = (U0.c) r9
                long r0 = r9.f21743a
                I.c<U0.c, I.p> r9 = r8.f67566a
                java.lang.Object r2 = r9.d()
                U0.c r2 = (U0.c) r2
                long r2 = r2.f21743a
                r4 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
                long r2 = r2 & r4
                r6 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
                int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r2 == 0) goto L51
                long r2 = r0 & r4
                int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r2 == 0) goto L51
                java.lang.Object r2 = r9.d()
                U0.c r2 = (U0.c) r2
                long r2 = r2.f21743a
                r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r2 = r2 & r4
                int r2 = (int) r2
                float r2 = java.lang.Float.intBitsToFloat(r2)
                long r3 = r0 & r4
                int r3 = (int) r3
                float r3 = java.lang.Float.intBitsToFloat(r3)
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 != 0) goto L42
                goto L51
            L42:
                p0.V r10 = new p0.V
                r2 = 0
                r10.<init>(r9, r0, r2)
                Nj.G r8 = r8.f67567b
                r9 = 3
                Nj.C1699g.c(r8, r2, r2, r10, r9)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            L51:
                U0.c r8 = new U0.c
                r8.<init>(r0)
                java.lang.Object r8 = r9.e(r8, r10)
                fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
                if (r8 != r9) goto L5f
                return r8
            L5f:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    public W(p506z0.D1<U0.c> r1, I.C1231c<U0.c, I.C1257p> r2, kotlin.coroutines.Continuation<? super p311p0.W> r3) {
            r0 = this;
            r0.f67564c = r1
            r0.f67565d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            p0.W r0 = new p0.W
            z0.D1<U0.c> r1 = r2.f67564c
            I.c<U0.c, I.p> r2 = r2.f67565d
            r0.<init>(r1, r2, r4)
            r0.f67563b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            p0.W r0 = (p311p0.W) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f67562a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L39
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f67563b
            Nj.G r6 = (Nj.G) r6
            Sb.w1 r1 = new Sb.w1
            z0.D1<U0.c> r3 = r5.f67564c
            r4 = 12
            r1.<init>(r3, r4)
            Qj.m0 r1 = C4.f.l(r1)
            p0.W$a r3 = new p0.W$a
            I.c<U0.c, I.p> r4 = r5.f67565d
            r3.<init>(r4, r6)
            r5.f67562a = r2
            java.lang.Object r5 = r1.collect(r3, r5)
            if (r5 != r0) goto L39
            return r0
        L39:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
