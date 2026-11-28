package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A4 implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O.C1768p<java.lang.Object> f19331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.G f19332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Sb.C2248n4 f19333c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.SwipeToRevealKt$anchoredHorizontalDraggable$1$1", f = "SwipeToReveal.kt", l = {201, 204, 218}, m = "invokeSuspend")
    public static final class a extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.C f19334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public kotlin.jvm.internal.B f19335b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f19336c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f19337d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ O.C1768p<java.lang.Object> f19338e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Nj.G f19339f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Sb.C2248n4 f19340g;

        /* JADX INFO: renamed from: Sb.A4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.ui.component.SwipeToRevealKt$anchoredHorizontalDraggable$1$1$2", f = "SwipeToReveal.kt", l = {224}, m = "invokeSuspend")
        public static final class C0200a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f19341a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ O.C1768p<java.lang.Object> f19342b;

            public C0200a(O.C1768p<java.lang.Object> r1, kotlin.coroutines.Continuation<? super Sb.A4.a.C0200a> r2) {
                    r0 = this;
                    r0.f19342b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    Sb.A4$a$a r1 = new Sb.A4$a$a
                    O.p<java.lang.Object> r0 = r0.f19342b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Sb.A4$a$a r0 = (Sb.A4.a.C0200a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                    r10 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r10.f19341a
                    r2 = 1
                    if (r1 == 0) goto L16
                    if (r1 != r2) goto Le
                    p020ai.r.b(r11)
                    goto Ld3
                Le:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L16:
                    p020ai.r.b(r11)
                    r10.f19341a = r2
                    O.p<java.lang.Object> r11 = r10.f19342b
                    boolean r1 = r11.d()
                    if (r1 != 0) goto L28
                    java.lang.String r1 = "AnchoredDraggableState was configured through a constructor without providing positional and velocity threshold. This overload of settle has been deprecated. Please refer to AnchoredDraggableState#settle(animationSpec) for more information."
                    R.d.a(r1)
                L28:
                    z0.C0 r1 = r11.f14166g
                    java.lang.Object r1 = r1.getValue()
                    O.Y r3 = r11.c()
                    float r4 = r11.e()
                    Sb.k0 r5 = r11.f14161b
                    r6 = 0
                    if (r5 == 0) goto Le4
                    Sb.o4 r7 = r11.f14162c
                    if (r7 == 0) goto Lde
                    boolean r6 = java.lang.Float.isNaN(r4)
                    if (r6 != 0) goto Ld6
                    r6 = 0
                    float r8 = java.lang.Math.abs(r6)
                    int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                    if (r8 <= 0) goto Lb2
                    float r6 = java.lang.Math.abs(r6)
                    java.lang.Object r7 = r7.invoke()
                    java.lang.Number r7 = (java.lang.Number) r7
                    float r7 = r7.floatValue()
                    float r7 = java.lang.Math.abs(r7)
                    int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
                    r7 = 0
                    if (r6 < 0) goto L6d
                    java.lang.Object r2 = r3.a(r4, r7)
                    kotlin.jvm.internal.l.d(r2)
                    goto Lb9
                L6d:
                    java.lang.Object r6 = r3.a(r4, r7)
                    kotlin.jvm.internal.l.d(r6)
                    float r8 = r3.c(r6)
                    java.lang.Object r9 = r3.a(r4, r2)
                    kotlin.jvm.internal.l.d(r9)
                    float r3 = r3.c(r9)
                    float r8 = r8 - r3
                    float r8 = java.lang.Math.abs(r8)
                    java.lang.Float r8 = java.lang.Float.valueOf(r8)
                    java.lang.Object r5 = r5.invoke(r8)
                    java.lang.Number r5 = (java.lang.Number) r5
                    float r5 = r5.floatValue()
                    float r5 = java.lang.Math.abs(r5)
                    float r3 = r3 - r4
                    float r3 = java.lang.Math.abs(r3)
                    int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    if (r3 < 0) goto La4
                    r7 = r2
                La4:
                    if (r7 != r2) goto La8
                    r2 = r6
                    goto Lb9
                La8:
                    if (r7 != 0) goto Lac
                    r2 = r9
                    goto Lb9
                Lac:
                    ai.n r10 = new ai.n
                    r10.<init>()
                    throw r10
                Lb2:
                    java.lang.Object r2 = r3.b(r4)
                    kotlin.jvm.internal.l.d(r2)
                Lb9:
                    oi.l<? super T, java.lang.Boolean> r3 = r11.f14160a
                    java.lang.Object r3 = r3.invoke(r2)
                    java.lang.Boolean r3 = (java.lang.Boolean) r3
                    boolean r3 = r3.booleanValue()
                    if (r3 == 0) goto Lcc
                    java.lang.Object r10 = O.C1758k.e(r11, r2, r10)
                    goto Ld0
                Lcc:
                    java.lang.Object r10 = O.C1758k.e(r11, r1, r10)
                Ld0:
                    if (r10 != r0) goto Ld3
                    return r0
                Ld3:
                    kotlin.Unit r10 = kotlin.Unit.f62964a
                    return r10
                Ld6:
                    java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
                    java.lang.String r11 = "The offset provided to computeTarget must not be NaN."
                    r10.<init>(r11)
                    throw r10
                Lde:
                    java.lang.String r10 = "velocityThreshold"
                    kotlin.jvm.internal.l.m(r10)
                    throw r6
                Le4:
                    java.lang.String r10 = "positionalThreshold"
                    kotlin.jvm.internal.l.m(r10)
                    throw r6
            }
        }

        public a(O.C1768p<java.lang.Object> r1, Nj.G r2, Sb.C2248n4 r3, kotlin.coroutines.Continuation<? super Sb.A4.a> r4) {
                r0 = this;
                r0.f19338e = r1
                r0.f19339f = r2
                r0.f19340g = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                Sb.A4$a r0 = new Sb.A4$a
                Nj.G r1 = r3.f19339f
                Sb.n4 r2 = r3.f19340g
                O.p<java.lang.Object> r3 = r3.f19338e
                r0.<init>(r3, r1, r2, r5)
                r0.f19337d = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Sb.A4$a r0 = (Sb.A4.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f19336c
                r2 = 2
                r3 = 3
                r4 = 0
                r5 = 1
                O.p<java.lang.Object> r6 = r11.f19338e
                if (r1 == 0) goto L34
                if (r1 == r5) goto L2b
                if (r1 == r2) goto L1f
                if (r1 != r3) goto L17
                p020ai.r.b(r12)
                goto L92
            L17:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1f:
                kotlin.jvm.internal.B r1 = r11.f19335b
                kotlin.jvm.internal.C r2 = r11.f19334a
                java.lang.Object r5 = r11.f19337d
                i1.c r5 = (p173i1.InterfaceC5046c) r5
                p020ai.r.b(r12)
                goto L6e
            L2b:
                java.lang.Object r1 = r11.f19337d
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                p020ai.r.b(r12)
                r5 = r1
                goto L48
            L34:
                p020ai.r.b(r12)
                java.lang.Object r12 = r11.f19337d
                i1.c r12 = (p173i1.InterfaceC5046c) r12
                r11.f19337d = r12
                r11.f19336c = r5
                java.lang.Object r1 = O.n1.c(r12, r4, r11, r2)
                if (r1 != r0) goto L46
                goto L91
            L46:
                r5 = r12
                r12 = r1
            L48:
                i1.x r12 = (p173i1.x) r12
                kotlin.jvm.internal.C r1 = new kotlin.jvm.internal.C
                r1.<init>()
                kotlin.jvm.internal.B r7 = new kotlin.jvm.internal.B
                r7.<init>()
                long r8 = r12.f59531a
                Sb.z4 r12 = new Sb.z4
                Sb.n4 r10 = r11.f19340g
                r12.<init>(r7, r10, r1)
                r11.f19337d = r5
                r11.f19334a = r1
                r11.f19335b = r7
                r11.f19336c = r2
                java.lang.Object r12 = O.S.b(r5, r8, r12, r11)
                if (r12 != r0) goto L6c
                goto L91
            L6c:
                r2 = r1
                r1 = r7
            L6e:
                i1.x r12 = (p173i1.x) r12
                if (r12 == 0) goto L9c
                boolean r1 = r1.f62965a
                if (r1 == 0) goto L9c
                float r1 = r2.f62966a
                r6.b(r1)
                Gj.l r1 = new Gj.l
                r2 = 1
                r1.<init>(r6, r2)
                r11.f19337d = r4
                r11.f19334a = r4
                r11.f19335b = r4
                r11.f19336c = r3
                long r7 = r12.f59531a
                java.lang.Object r12 = O.S.g(r5, r7, r1, r11)
                if (r12 != r0) goto L92
            L91:
                return r0
            L92:
                Sb.A4$a$a r12 = new Sb.A4$a$a
                r12.<init>(r6, r4)
                Nj.G r11 = r11.f19339f
                Nj.C1699g.c(r11, r4, r4, r12, r3)
            L9c:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    public A4(O.C1768p<java.lang.Object> r1, Nj.G r2, Sb.C2248n4 r3) {
            r0 = this;
            r0.<init>()
            r0.f19331a = r1
            r0.f19332b = r2
            r0.f19333c = r3
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            Sb.A4$a r0 = new Sb.A4$a
            Sb.n4 r1 = r4.f19333c
            r2 = 0
            O.p<java.lang.Object> r3 = r4.f19331a
            Nj.G r4 = r4.f19332b
            r0.<init>(r3, r4, r1, r2)
            java.lang.Object r4 = O.C1755i0.b(r5, r0, r6)
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            if (r4 != r5) goto L15
            return r4
        L15:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
