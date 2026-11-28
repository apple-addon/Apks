package Qj;

/* JADX INFO: renamed from: Qj.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1824b0 implements Qj.InterfaceC1832g<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f16069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16070b;

    /* JADX INFO: renamed from: Qj.b0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h f16071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f16072b;

        /* JADX INFO: renamed from: Qj.b0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {50, 51}, m = "emit")
        public static final class C0175a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f16073a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f16074b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Qj.C1824b0.a f16075c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public java.lang.Object f16076d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public Qj.InterfaceC1833h f16077e;

            public C0175a(Qj.C1824b0.a r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    r0.f16075c = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f16073a = r2
                    int r2 = r1.f16074b
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f16074b = r2
                    Qj.b0$a r2 = r1.f16075c
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(Qj.InterfaceC1833h r1, p308oi.p r2) {
                r0 = this;
                r0.<init>()
                r0.f16071a = r1
                gi.i r2 = (p150gi.i) r2
                r0.f16072b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(T r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                r5 = this;
                boolean r0 = r7 instanceof Qj.C1824b0.a.C0175a
                if (r0 == 0) goto L13
                r0 = r7
                Qj.b0$a$a r0 = (Qj.C1824b0.a.C0175a) r0
                int r1 = r0.f16074b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f16074b = r1
                goto L18
            L13:
                Qj.b0$a$a r0 = new Qj.b0$a$a
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.f16073a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f16074b
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3a
                if (r2 == r4) goto L32
                if (r2 != r3) goto L2a
                p020ai.r.b(r7)
                goto L5d
            L2a:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L32:
                Qj.h r5 = r0.f16077e
                java.lang.Object r6 = r0.f16076d
                p020ai.r.b(r7)
                goto L4f
            L3a:
                p020ai.r.b(r7)
                r0.f16076d = r6
                Qj.h r7 = r5.f16071a
                r0.f16077e = r7
                r0.f16074b = r4
                gi.i r5 = r5.f16072b
                java.lang.Object r5 = r5.invoke(r6, r0)
                if (r5 != r1) goto L4e
                goto L5c
            L4e:
                r5 = r7
            L4f:
                r7 = 0
                r0.f16076d = r7
                r0.f16077e = r7
                r0.f16074b = r3
                java.lang.Object r5 = r5.emit(r6, r0)
                if (r5 != r1) goto L5d
            L5c:
                return r1
            L5d:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public C1824b0(Qj.InterfaceC1832g r1, p308oi.p r2) {
            r0 = this;
            r0.<init>()
            r0.f16069a = r1
            gi.i r2 = (p150gi.i) r2
            r0.f16070b = r2
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r3, kotlin.coroutines.Continuation r4) {
            r2 = this;
            Qj.b0$a r0 = new Qj.b0$a
            gi.i r1 = r2.f16070b
            r0.<init>(r3, r1)
            Qj.g r2 = r2.f16069a
            java.lang.Object r2 = r2.collect(r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L12
            return r2
        L12:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
