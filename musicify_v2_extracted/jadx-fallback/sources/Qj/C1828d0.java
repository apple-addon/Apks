package Qj;

/* JADX INFO: renamed from: Qj.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1828d0 implements Qj.InterfaceC1832g<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g[] f16087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16088b;

    /* JADX INFO: renamed from: Qj.d0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2", f = "Zip.kt", l = {259, 258}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<java.lang.Object>, java.lang.Object[], kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f16090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object[] f16091c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f16092d;

        public a(kotlin.coroutines.Continuation r1, p308oi.r r2) {
                r0 = this;
                gi.i r2 = (p150gi.i) r2
                r0.f16092d = r2
                r2 = 3
                r0.<init>(r2, r1)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<java.lang.Object> r2, java.lang.Object[] r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                java.lang.Object[] r3 = (java.lang.Object[]) r3
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                Qj.d0$a r0 = new Qj.d0$a
                gi.i r1 = r1.f16092d
                r0.<init>(r4, r1)
                r0.f16090b = r2
                r0.f16091c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f16089a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r7)
                goto L45
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L18:
                Qj.h r1 = r6.f16090b
                p020ai.r.b(r7)
                goto L39
            L1e:
                p020ai.r.b(r7)
                Qj.h r1 = r6.f16090b
                java.lang.Object[] r7 = r6.f16091c
                r4 = 0
                r4 = r7[r4]
                r5 = r7[r3]
                r7 = r7[r2]
                r6.f16090b = r1
                r6.f16089a = r3
                gi.i r3 = r6.f16092d
                java.lang.Object r7 = r3.invoke(r4, r5, r7, r6)
                if (r7 != r0) goto L39
                goto L44
            L39:
                r3 = 0
                r6.f16090b = r3
                r6.f16089a = r2
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L45
            L44:
                return r0
            L45:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public C1828d0(Qj.InterfaceC1832g[] r1, p308oi.r r2) {
            r0 = this;
            r0.<init>()
            r0.f16087a = r1
            gi.i r2 = (p150gi.i) r2
            r0.f16088b = r2
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r5, kotlin.coroutines.Continuation r6) {
            r4 = this;
            Qj.h0 r0 = Qj.h0.f16116a
            Qj.d0$a r1 = new Qj.d0$a
            gi.i r2 = r4.f16088b
            r3 = 0
            r1.<init>(r3, r2)
            Qj.g[] r4 = r4.f16087a
            java.lang.Object r4 = Rj.n.a(r5, r6, r0, r1, r4)
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            if (r4 != r5) goto L15
            return r4
        L15:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
