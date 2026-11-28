package Qj;

/* JADX INFO: renamed from: Qj.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1830e0 implements Qj.InterfaceC1832g<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g[] f16102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16103b;

    /* JADX INFO: renamed from: Qj.e0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2$2", f = "Zip.kt", l = {259, 258}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<java.lang.Object>, java.lang.Object[], kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f16105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object[] f16106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f16107d;

        public a(kotlin.coroutines.Continuation r1, p308oi.s r2) {
                r0 = this;
                gi.i r2 = (p150gi.i) r2
                r0.f16107d = r2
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
                Qj.e0$a r0 = new Qj.e0$a
                gi.i r1 = r1.f16107d
                r0.<init>(r4, r1)
                r0.f16105b = r2
                r0.f16106c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f16104a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r12)
                goto L4a
            L10:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L18:
                Qj.h r1 = r11.f16105b
                p020ai.r.b(r12)
                r10 = r11
                goto L3e
            L1f:
                p020ai.r.b(r12)
                Qj.h r1 = r11.f16105b
                java.lang.Object[] r12 = r11.f16106c
                r4 = 0
                r6 = r12[r4]
                r7 = r12[r3]
                r8 = r12[r2]
                r4 = 3
                r9 = r12[r4]
                r11.f16105b = r1
                r11.f16104a = r3
                gi.i r5 = r11.f16107d
                r10 = r11
                java.lang.Object r12 = r5.k(r6, r7, r8, r9, r10)
                if (r12 != r0) goto L3e
                goto L49
            L3e:
                r11 = 0
                r10.f16105b = r11
                r10.f16104a = r2
                java.lang.Object r11 = r1.emit(r12, r10)
                if (r11 != r0) goto L4a
            L49:
                return r0
            L4a:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    public C1830e0(Qj.InterfaceC1832g[] r1, p308oi.s r2) {
            r0 = this;
            r0.<init>()
            r0.f16102a = r1
            gi.i r2 = (p150gi.i) r2
            r0.f16103b = r2
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r5, kotlin.coroutines.Continuation r6) {
            r4 = this;
            Qj.h0 r0 = Qj.h0.f16116a
            Qj.e0$a r1 = new Qj.e0$a
            gi.i r2 = r4.f16103b
            r3 = 0
            r1.<init>(r3, r2)
            Qj.g[] r4 = r4.f16102a
            java.lang.Object r4 = Rj.n.a(r5, r6, r0, r1, r4)
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            if (r4 != r5) goto L15
            return r4
        L15:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
