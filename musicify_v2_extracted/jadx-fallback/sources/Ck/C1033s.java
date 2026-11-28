package Ck;

/* JADX INFO: renamed from: Ck.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.ReorderableCollectionItemScopeImpl$draggableHandle$1$2$1$1", f = "ReorderableLazyCollection.kt", l = {760}, m = "invokeSuspend")
public final class C1033s extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ck.C1034t f2397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<U0.c> f2398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<O1.l> f2399d;

    public C1033s(Ck.C1034t r1, p506z0.InterfaceC7000t0<U0.c> r2, p506z0.InterfaceC7000t0<O1.l> r3, kotlin.coroutines.Continuation<? super Ck.C1033s> r4) {
            r0 = this;
            r0.f2397b = r1
            r0.f2398c = r2
            r0.f2399d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Ck.s r3 = new Ck.s
            z0.t0<U0.c> r0 = r2.f2398c
            z0.t0<O1.l> r1 = r2.f2399d
            Ck.t r2 = r2.f2397b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Ck.s r0 = (Ck.C1033s) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f2396a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r12)
            goto L7e
        Ld:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L15:
            p020ai.r.b(r12)
            z0.t0<U0.c> r12 = r11.f2398c
            java.lang.Object r12 = r12.getValue()
            U0.c r12 = (U0.c) r12
            long r3 = r12.f21743a
            Ck.t r12 = r11.f2397b
            Ck.w r1 = r12.f2404c
            java.lang.Object r1 = r1.invoke()
            U0.c r1 = (U0.c) r1
            long r5 = r1.f21743a
            long r3 = U0.c.e(r3, r5)
            r1 = 32
            long r5 = r3 >> r1
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            z0.t0<O1.l> r6 = r11.f2399d
            java.lang.Object r7 = r6.getValue()
            O1.l r7 = (O1.l) r7
            long r7 = r7.f14406a
            long r7 = r7 >> r1
            int r7 = (int) r7
            float r7 = (float) r7
            r8 = 1073741824(0x40000000, float:2.0)
            float r7 = r7 / r8
            float r7 = r7 + r5
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r9
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            java.lang.Object r4 = r6.getValue()
            O1.l r4 = (O1.l) r4
            long r4 = r4.f14406a
            long r4 = r4 & r9
            int r4 = (int) r4
            float r4 = (float) r4
            float r4 = r4 / r8
            float r4 = r4 + r3
            int r3 = java.lang.Float.floatToRawIntBits(r7)
            long r5 = (long) r3
            int r3 = java.lang.Float.floatToRawIntBits(r4)
            long r3 = (long) r3
            long r5 = r5 << r1
            long r3 = r3 & r9
            long r3 = r3 | r5
            java.lang.Object r1 = r12.f2403b
            r11.f2396a = r2
            Ck.K<?> r12 = r12.f2402a
            java.lang.Object r11 = r12.g(r1, r3, r11)
            if (r11 != r0) goto L7e
            return r0
        L7e:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
