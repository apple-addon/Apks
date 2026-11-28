package K;

/* JADX INFO: renamed from: K.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1540j implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K.C1542k f9700a;

    /* JADX INFO: renamed from: K.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1", f = "AndroidOverscroll.android.kt", l = {783, 787}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f9702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ K.C1542k f9703c;

        public a(K.C1542k r1, kotlin.coroutines.Continuation<? super K.C1540j.a> r2) {
                r0 = this;
                r0.f9703c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                K.j$a r0 = new K.j$a
                K.k r1 = r1.f9703c
                r0.<init>(r1, r3)
                r0.f9702b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K.j$a r0 = (K.C1540j.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f9701a
                r2 = 0
                r3 = 2
                r4 = 1
                K.k r5 = r12.f9703c
                if (r1 == 0) goto L27
                if (r1 == r4) goto L1f
                if (r1 != r3) goto L17
                java.lang.Object r1 = r12.f9702b
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                p020ai.r.b(r13)
                goto L51
            L17:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1f:
                java.lang.Object r1 = r12.f9702b
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                p020ai.r.b(r13)
                goto L3a
            L27:
                p020ai.r.b(r13)
                java.lang.Object r13 = r12.f9702b
                r1 = r13
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                r12.f9702b = r1
                r12.f9701a = r4
                java.lang.Object r13 = O.n1.c(r1, r2, r12, r3)
                if (r13 != r0) goto L3a
                goto L50
            L3a:
                i1.x r13 = (p173i1.x) r13
                long r6 = r13.f59531a
                r5.f9718h = r6
                long r6 = r13.f59533c
                r5.f9712b = r6
            L44:
                r12.f9702b = r1
                r12.f9701a = r3
                i1.p r13 = p173i1.EnumC5059p.Main
                java.lang.Object r13 = r1.H1(r13, r12)
                if (r13 != r0) goto L51
            L50:
                return r0
            L51:
                i1.o r13 = (p173i1.C5058o) r13
                java.lang.Object r13 = r13.f59518a
                java.util.ArrayList r4 = new java.util.ArrayList
                int r6 = r13.size()
                r4.<init>(r6)
                r6 = r13
                java.util.Collection r6 = (java.util.Collection) r6
                int r6 = r6.size()
                r7 = 0
                r8 = r7
            L67:
                if (r8 >= r6) goto L7a
                java.lang.Object r9 = r13.get(r8)
                r10 = r9
                i1.x r10 = (p173i1.x) r10
                boolean r10 = r10.f59534d
                if (r10 == 0) goto L77
                r4.add(r9)
            L77:
                int r8 = r8 + 1
                goto L67
            L7a:
                int r13 = r4.size()
            L7e:
                if (r7 >= r13) goto L95
                java.lang.Object r6 = r4.get(r7)
                r8 = r6
                i1.x r8 = (p173i1.x) r8
                long r8 = r8.f59531a
                long r10 = r5.f9718h
                boolean r8 = p173i1.w.a(r8, r10)
                if (r8 == 0) goto L92
                goto L96
            L92:
                int r7 = r7 + 1
                goto L7e
            L95:
                r6 = r2
            L96:
                i1.x r6 = (p173i1.x) r6
                if (r6 != 0) goto La1
                java.lang.Object r13 = p042bi.v.d0(r4)
                r6 = r13
                i1.x r6 = (p173i1.x) r6
            La1:
                if (r6 == 0) goto Lab
                long r7 = r6.f59531a
                r5.f9718h = r7
                long r6 = r6.f59533c
                r5.f9712b = r6
            Lab:
                boolean r13 = r4.isEmpty()
                if (r13 == 0) goto L44
                r12 = -1
                r5.f9718h = r12
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    public C1540j(K.C1542k r1) {
            r0 = this;
            r0.<init>()
            r0.f9700a = r1
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            K.j$a r0 = new K.j$a
            K.k r2 = r2.f9700a
            r1 = 0
            r0.<init>(r2, r1)
            java.lang.Object r2 = O.C1755i0.b(r3, r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L11
            return r2
        L11:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
