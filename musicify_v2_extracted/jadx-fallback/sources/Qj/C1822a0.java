package Qj;

/* JADX INFO: renamed from: Qj.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1822a0 implements Qj.InterfaceC1832g<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f16059a;

    /* JADX INFO: renamed from: Qj.a0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h f16060a;

        /* JADX INFO: renamed from: Qj.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {50}, m = "emit")
        public static final class C0174a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f16061a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f16062b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Qj.C1822a0.a f16063c;

            public C0174a(Qj.C1822a0.a r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    r0.f16063c = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f16061a = r2
                    int r2 = r1.f16062b
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f16062b = r2
                    Qj.a0$a r2 = r1.f16063c
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(Qj.InterfaceC1833h r1) {
                r0 = this;
                r0.<init>()
                r0.f16060a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                r4 = this;
                boolean r0 = r6 instanceof Qj.C1822a0.a.C0174a
                if (r0 == 0) goto L13
                r0 = r6
                Qj.a0$a$a r0 = (Qj.C1822a0.a.C0174a) r0
                int r1 = r0.f16062b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f16062b = r1
                goto L18
            L13:
                Qj.a0$a$a r0 = new Qj.a0$a$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f16061a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f16062b
                r3 = 1
                if (r2 == 0) goto L2f
                if (r2 != r3) goto L27
                p020ai.r.b(r6)
                goto L3f
            L27:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L2f:
                p020ai.r.b(r6)
                if (r5 == 0) goto L3f
                r0.f16062b = r3
                Qj.h r4 = r4.f16060a
                java.lang.Object r4 = r4.emit(r5, r0)
                if (r4 != r1) goto L3f
                return r1
            L3f:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public C1822a0(Qj.InterfaceC1832g r1) {
            r0 = this;
            r0.<init>()
            r0.f16059a = r1
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r2, kotlin.coroutines.Continuation r3) {
            r1 = this;
            Qj.a0$a r0 = new Qj.a0$a
            r0.<init>(r2)
            Qj.g r1 = r1.f16059a
            java.lang.Object r1 = r1.collect(r0, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L10
            return r1
        L10:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
