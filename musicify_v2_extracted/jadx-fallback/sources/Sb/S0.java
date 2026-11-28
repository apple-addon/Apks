package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class S0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U.L f19774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nj.G f19775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.p<java.lang.Integer, java.lang.Integer, kotlin.Unit> f19776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.l<java.lang.Integer, kotlin.Unit> f19777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.l<java.lang.Integer, kotlin.Unit> f19778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.C0 f19779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Pj.c f19780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.C7012z0 f19781h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p506z0.A0 f19782i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p506z0.C0 f19783j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final I.C1231c<java.lang.Float, I.C1255o> f19784k;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.DragDropState$onDragInterrupted$1", f = "ComposeDragAndDrop.kt", l = {139, 140}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Sb.S0 f19786b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f19787c;

        public a(Sb.S0 r1, float r2, kotlin.coroutines.Continuation<? super Sb.S0.a> r3) {
                r0 = this;
                r0.f19786b = r1
                r0.f19787c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Sb.S0$a r2 = new Sb.S0$a
                Sb.S0 r0 = r1.f19786b
                float r1 = r1.f19787c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Sb.S0$a r0 = (Sb.S0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f19785a
                r2 = 2
                Sb.S0 r3 = r11.f19786b
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r2) goto L12
                p020ai.r.b(r12)
                goto L55
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                p020ai.r.b(r12)
                goto L33
            L1e:
                p020ai.r.b(r12)
                I.c<java.lang.Float, I.o> r12 = r3.f19784k
                java.lang.Float r1 = new java.lang.Float
                float r5 = r11.f19787c
                r1.<init>(r5)
                r11.f19785a = r4
                java.lang.Object r12 = r12.e(r1, r11)
                if (r12 != r0) goto L33
                goto L54
            L33:
                I.c<java.lang.Float, I.o> r5 = r3.f19784k
                java.lang.Float r6 = new java.lang.Float
                r12 = 0
                r6.<init>(r12)
                java.lang.Float r1 = new java.lang.Float
                r7 = 1065353216(0x3f800000, float:1.0)
                r1.<init>(r7)
                r7 = 1137180672(0x43c80000, float:400.0)
                I.l0 r7 = I.C1251m.e(r12, r7, r1, r4)
                r11.f19785a = r2
                r8 = 0
                r10 = 12
                r9 = r11
                java.lang.Object r11 = I.C1231c.c(r5, r6, r7, r8, r9, r10)
                if (r11 != r0) goto L55
            L54:
                return r0
            L55:
                z0.C0 r11 = r3.f19783j
                r12 = 0
                r11.setValue(r12)
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    public S0(U.L r2, Nj.G r3, p308oi.p r4, p308oi.l r5, p308oi.l r6) {
            r1 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f19774a = r2
            r1.f19775b = r3
            r1.f19776c = r4
            r1.f19777d = r5
            r1.f19778e = r6
            r2 = 0
            z0.C0 r3 = C4.f.h(r2)
            r1.f19779f = r3
            r3 = 0
            r4 = 7
            Pj.c r4 = Pj.k.a(r3, r4, r2)
            r1.f19780g = r4
            z0.z0 r4 = new z0.z0
            r5 = 0
            r4.<init>(r5)
            r1.f19781h = r4
            z0.A0 r4 = new z0.A0
            r4.<init>(r3)
            r1.f19782i = r4
            z0.C0 r2 = C4.f.h(r2)
            r1.f19783j = r2
            I.c r2 = I.C1235e.a(r5)
            r1.f19784k = r2
            return
    }

    public final java.lang.Integer a() {
            r0 = this;
            z0.C0 r0 = r0.f19779f
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            return r0
    }

    public final U.InterfaceC2412l b() {
            r4 = this;
            U.L r0 = r4.f19774a
            U.w r0 = r0.j()
            java.util.List r0 = r0.h()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r0.next()
            r2 = r1
            U.l r2 = (U.InterfaceC2412l) r2
            int r2 = r2.getIndex()
            java.lang.Integer r3 = r4.a()
            if (r3 != 0) goto L28
            goto L10
        L28:
            int r3 = r3.intValue()
            if (r2 != r3) goto L10
            goto L30
        L2f:
            r1 = 0
        L30:
            U.l r1 = (U.InterfaceC2412l) r1
            return r1
    }

    public final float c() {
            r2 = this;
            U.l r0 = r2.b()
            if (r0 == 0) goto L1b
            z0.A0 r1 = r2.f19782i
            int r1 = r1.p()
            float r1 = (float) r1
            z0.z0 r2 = r2.f19781h
            float r2 = r2.a()
            float r2 = r2 + r1
            int r0 = r0.a()
            float r0 = (float) r0
            float r2 = r2 - r0
            return r2
        L1b:
            r2 = 0
            return r2
    }

    public final void d() {
            r4 = this;
            java.lang.Integer r0 = r4.a()
            r1 = 0
            if (r0 == 0) goto L1f
            java.lang.Integer r0 = r4.a()
            z0.C0 r2 = r4.f19783j
            r2.setValue(r0)
            float r0 = r4.c()
            Sb.S0$a r2 = new Sb.S0$a
            r2.<init>(r4, r0, r1)
            r0 = 3
            Nj.G r3 = r4.f19775b
            Nj.C1699g.c(r3, r1, r1, r2, r0)
        L1f:
            oi.l<java.lang.Integer, kotlin.Unit> r0 = r4.f19778e
            java.lang.Integer r2 = r4.a()
            r0.invoke(r2)
            z0.z0 r0 = r4.f19781h
            r2 = 0
            r0.o(r2)
            z0.C0 r0 = r4.f19779f
            r0.setValue(r1)
            z0.A0 r4 = r4.f19782i
            r0 = 0
            r4.f(r0)
            return
    }
}
