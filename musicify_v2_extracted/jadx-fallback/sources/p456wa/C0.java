package p456wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.replayinapp.ReplayUtil$transformTopBackgroundShaderOnListScroll$1$1", f = "ReplayUtil.kt", l = {247}, m = "invokeSuspend")
public final class C0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f81866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U.L f81867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6996r0 f81868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6995q0 f81869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6995q0 f81870e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6995q0 f81871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6995q0 f81872b;

        public a(p506z0.InterfaceC6995q0 r1, p506z0.InterfaceC6995q0 r2) {
                r0 = this;
                r0.<init>()
                r0.f81871a = r1
                r0.f81872b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                kotlin.Pair r2 = (kotlin.Pair) r2
                java.lang.Object r3 = r2.component1()
                java.lang.Number r3 = (java.lang.Number) r3
                float r3 = r3.floatValue()
                java.lang.Object r2 = r2.component2()
                java.lang.Number r2 = (java.lang.Number) r2
                float r2 = r2.floatValue()
                r0 = 1065353216(0x3f800000, float:1.0)
                float r0 = r0 - r3
                z0.q0 r3 = r1.f81871a
                r3.o(r0)
                r3 = -1
                float r3 = (float) r3
                float r3 = r3 * r2
                z0.q0 r1 = r1.f81872b
                r1.o(r3)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public C0(U.L r1, p506z0.InterfaceC6996r0 r2, p506z0.InterfaceC6995q0 r3, p506z0.InterfaceC6995q0 r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f81867b = r1
            r0.f81868c = r2
            r0.f81869d = r3
            r0.f81870e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            wa.C0 r0 = new wa.C0
            z0.q0 r3 = r6.f81869d
            z0.q0 r4 = r6.f81870e
            U.L r1 = r6.f81867b
            z0.r0 r2 = r6.f81868c
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            wa.C0 r0 = (p456wa.C0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f81866a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L42
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            b9.e0 r6 = new b9.e0
            U.L r1 = r5.f81867b
            z0.r0 r3 = r5.f81868c
            r4 = 1
            r6.<init>(r1, r3, r4)
            Qj.m0 r6 = C4.f.l(r6)
            wa.C0$a r1 = new wa.C0$a
            z0.q0 r3 = r5.f81869d
            z0.q0 r4 = r5.f81870e
            r1.<init>(r3, r4)
            r5.f81866a = r2
            wa.D0 r2 = new wa.D0
            r2.<init>(r1)
            java.lang.Object r5 = r6.collect(r2, r5)
            if (r5 != r0) goto L3d
            goto L3f
        L3d:
            kotlin.Unit r5 = kotlin.Unit.f62964a
        L3f:
            if (r5 != r0) goto L42
            return r0
        L42:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
