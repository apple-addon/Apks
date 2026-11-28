package Sb;

/* JADX INFO: renamed from: Sb.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2273r2 {

    /* JADX INFO: renamed from: Sb.r2$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.PreferenceViewKt$PreferenceView$1$1$1", f = "PreferenceView.kt", l = {46}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f20428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p202ja.E0 f20429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.b.AbstractC0601b f20430c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f20431d;

        public a(p202ja.E0 r1, com.apple.android.music.settings2.model.b.AbstractC0601b r2, boolean r3, kotlin.coroutines.Continuation<? super Sb.C2273r2.a> r4) {
                r0 = this;
                r0.f20429b = r1
                r0.f20430c = r2
                r0.f20431d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                Sb.r2$a r3 = new Sb.r2$a
                com.apple.android.music.settings2.model.b$b r0 = r2.f20430c
                boolean r1 = r2.f20431d
                ja.E0 r2 = r2.f20429b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Sb.r2$a r0 = (Sb.C2273r2.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f20428a
                boolean r2 = r6.f20431d
                r3 = 1
                com.apple.android.music.settings2.model.b$b r4 = r6.f20430c
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                p020ai.r.b(r7)     // Catch: java.lang.Exception -> L3f java.util.concurrent.CancellationException -> L4a
                goto L32
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L19:
                p020ai.r.b(r7)
                ja.E0 r7 = r6.f20429b     // Catch: java.lang.Exception -> L3f java.util.concurrent.CancellationException -> L4a
                r1 = r4
                com.apple.android.music.settings2.model.b$b$i r1 = (com.apple.android.music.settings2.model.b.AbstractC0601b.i) r1     // Catch: java.lang.Exception -> L3f java.util.concurrent.CancellationException -> L4a
                Sa.N<java.lang.Boolean> r1 = r1.f49994b     // Catch: java.lang.Exception -> L3f java.util.concurrent.CancellationException -> L4a
                O2.e$a<T> r1 = r1.f19221a     // Catch: java.lang.Exception -> L3f java.util.concurrent.CancellationException -> L4a
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Exception -> L3f java.util.concurrent.CancellationException -> L4a
                r6.f20428a = r3     // Catch: java.lang.Exception -> L3f java.util.concurrent.CancellationException -> L4a
                java.lang.Object r6 = r7.g(r1, r5, r6)     // Catch: java.lang.Exception -> L3f java.util.concurrent.CancellationException -> L4a
                if (r6 != r0) goto L32
                return r0
            L32:
                r6 = r4
                com.apple.android.music.settings2.model.b$b$i r6 = (com.apple.android.music.settings2.model.b.AbstractC0601b.i) r6     // Catch: java.lang.Exception -> L3f java.util.concurrent.CancellationException -> L4a
                oi.l<java.lang.Boolean, kotlin.Unit> r6 = r6.f49998f     // Catch: java.lang.Exception -> L3f java.util.concurrent.CancellationException -> L4a
                java.lang.Boolean r7 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Exception -> L3f java.util.concurrent.CancellationException -> L4a
                r6.invoke(r7)     // Catch: java.lang.Exception -> L3f java.util.concurrent.CancellationException -> L4a
                goto L47
            L3f:
                com.apple.android.music.settings2.model.b$b$i r4 = (com.apple.android.music.settings2.model.b.AbstractC0601b.i) r4
                Sa.N<java.lang.Boolean> r6 = r4.f49994b
                O2.e$a<T> r6 = r6.f19221a
                java.lang.String r6 = r6.f14422a
            L47:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L4a:
                r6 = move-exception
                throw r6
        }
    }

    /* JADX INFO: renamed from: Sb.r2$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f20432a;

        public b(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f20432a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
                r25 = this;
                r0 = r26
                z0.n r0 = (p506z0.InterfaceC6988n) r0
                r1 = r27
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r1 = r1 & 3
                r2 = 2
                if (r1 != r2) goto L1c
                boolean r1 = r0.j()
                if (r1 != 0) goto L18
                goto L1c
            L18:
                r0.I()
                goto L5a
            L1c:
                z0.E1 r1 = Rb.n.f17010e
                java.lang.Object r1 = r0.y(r1)
                bc.g r1 = (p036bc.g) r1
                g8.a r1 = r1.l
                z1.X r20 = r1.d(r0)
                z0.E1 r1 = Rb.n.f17009d
                java.lang.Object r1 = r0.y(r1)
                bc.a r1 = (p036bc.a) r1
                long r2 = r1.f35614A
                r23 = 0
                r24 = 131066(0x1fffa, float:1.83663E-40)
                r1 = r25
                java.lang.String r1 = r1.f20432a
                r21 = r0
                r0 = r1
                r1 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r22 = 0
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            L5a:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: Sb.r2$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Sa.M f20433a;

        public c(Sa.M r1) {
                r0 = this;
                r0.<init>()
                r0.f20433a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r1 = this;
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                r3 = r3 & 3
                r0 = 2
                if (r3 != r0) goto L18
                boolean r3 = r2.j()
                if (r3 != 0) goto L14
                goto L18
            L14:
                r2.I()
                goto L1f
            L18:
                Sa.M r1 = r1.f20433a
                r3 = 0
                r0 = 0
                Sb.C2162b2.a(r1, r3, r2, r0)
            L1f:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: Sb.r2$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Sa.M f20434a;

        public d(Sa.M r1) {
                r0 = this;
                r0.<init>()
                r0.f20434a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r1 = this;
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                r3 = r3 & 3
                r0 = 2
                if (r3 != r0) goto L18
                boolean r3 = r2.j()
                if (r3 != 0) goto L14
                goto L18
            L14:
                r2.I()
                goto L1f
            L18:
                Sa.M r1 = r1.f20434a
                r3 = 0
                r0 = 0
                Sb.C2162b2.a(r1, r3, r2, r0)
            L1f:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: Sb.r2$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f20435a;

        public e(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f20435a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
                r25 = this;
                r0 = r26
                z0.n r0 = (p506z0.InterfaceC6988n) r0
                r1 = r27
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r1 = r1 & 3
                r2 = 2
                if (r1 != r2) goto L1c
                boolean r1 = r0.j()
                if (r1 != 0) goto L18
                goto L1c
            L18:
                r0.I()
                goto L5a
            L1c:
                z0.E1 r1 = Rb.n.f17010e
                java.lang.Object r1 = r0.y(r1)
                bc.g r1 = (p036bc.g) r1
                g8.a r1 = r1.l
                z1.X r20 = r1.d(r0)
                z0.E1 r1 = Rb.n.f17009d
                java.lang.Object r1 = r0.y(r1)
                bc.a r1 = (p036bc.a) r1
                long r2 = r1.f35614A
                r23 = 0
                r24 = 131066(0x1fffa, float:1.83663E-40)
                r1 = r25
                java.lang.String r1 = r1.f20435a
                r21 = r0
                r0 = r1
                r1 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r22 = 0
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            L5a:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: Sb.r2$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f20436a;

        public f(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f20436a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
                r25 = this;
                r0 = r26
                z0.n r0 = (p506z0.InterfaceC6988n) r0
                r1 = r27
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r1 = r1 & 3
                r2 = 2
                if (r1 != r2) goto L1c
                boolean r1 = r0.j()
                if (r1 != 0) goto L18
                goto L1c
            L18:
                r0.I()
                goto L5a
            L1c:
                z0.E1 r1 = Rb.n.f17010e
                java.lang.Object r1 = r0.y(r1)
                bc.g r1 = (p036bc.g) r1
                g8.a r1 = r1.l
                z1.X r20 = r1.d(r0)
                z0.E1 r1 = Rb.n.f17009d
                java.lang.Object r1 = r0.y(r1)
                bc.a r1 = (p036bc.a) r1
                long r2 = r1.f35623J
                r23 = 0
                r24 = 131066(0x1fffa, float:1.83663E-40)
                r1 = r25
                java.lang.String r1 = r1.f20436a
                r21 = r0
                r0 = r1
                r1 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r22 = 0
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            L5a:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: Sb.r2$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.b.AbstractC0601b f20437a;

        public g(com.apple.android.music.settings2.model.b.AbstractC0601b r1) {
                r0 = this;
                r0.<init>()
                r0.f20437a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
                r6 = this;
                r4 = r7
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r8 = (java.lang.Number) r8
                int r7 = r8.intValue()
                r7 = r7 & 3
                r8 = 2
                if (r7 != r8) goto L19
                boolean r7 = r4.j()
                if (r7 != 0) goto L15
                goto L19
            L15:
                r4.I()
                goto L30
            L19:
                com.apple.android.music.settings2.model.b$b r6 = r6.f20437a
                com.apple.android.music.settings2.model.b$b$a r6 = (com.apple.android.music.settings2.model.b.AbstractC0601b.a) r6
                java.lang.String r0 = r6.f49945e
                z0.E1 r7 = Rb.n.f17008c
                java.lang.Object r7 = r4.y(r7)
                bc.l r7 = (p036bc.l) r7
                float r2 = r7.f35813E
                r3 = 0
                r5 = 0
                java.lang.String r1 = r6.f49946f
                Sb.C2301v2.a(r0, r1, r2, r3, r4, r5)
            L30:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public static final void a(com.apple.android.music.settings2.model.b.AbstractC0601b r20, O2.e r21, p202ja.E0 r22, O0.i r23, p506z0.InterfaceC6988n r24, int r25, int r26) {
            r1 = r20
            r2 = r21
            r3 = r22
            r5 = r25
            r0 = 0
            r4 = 1
            java.lang.String r6 = "preference"
            kotlin.jvm.internal.l.g(r1, r6)
            java.lang.String r6 = "preferencesManager"
            kotlin.jvm.internal.l.g(r3, r6)
            r6 = 1416595280(0x546f8750, float:4.1150694E12)
            r7 = r24
            z0.q r13 = r7.i(r6)
            r6 = r5 & 6
            r7 = 4
            if (r6 != 0) goto L2d
            boolean r6 = r13.O(r1)
            if (r6 == 0) goto L2a
            r6 = r7
            goto L2b
        L2a:
            r6 = 2
        L2b:
            r6 = r6 | r5
            goto L2e
        L2d:
            r6 = r5
        L2e:
            r8 = r5 & 48
            if (r8 != 0) goto L3e
            boolean r8 = r13.C(r2)
            if (r8 == 0) goto L3b
            r8 = 32
            goto L3d
        L3b:
            r8 = 16
        L3d:
            r6 = r6 | r8
        L3e:
            r8 = r5 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L4e
            boolean r8 = r13.C(r3)
            if (r8 == 0) goto L4b
            r8 = 256(0x100, float:3.59E-43)
            goto L4d
        L4b:
            r8 = 128(0x80, float:1.8E-43)
        L4d:
            r6 = r6 | r8
        L4e:
            r8 = r26 & 8
            if (r8 == 0) goto L57
            r6 = r6 | 3072(0xc00, float:4.305E-42)
        L54:
            r9 = r23
            goto L69
        L57:
            r9 = r5 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L54
            r9 = r23
            boolean r10 = r13.O(r9)
            if (r10 == 0) goto L66
            r10 = 2048(0x800, float:2.87E-42)
            goto L68
        L66:
            r10 = 1024(0x400, float:1.435E-42)
        L68:
            r6 = r6 | r10
        L69:
            r10 = r6 & 1171(0x493, float:1.641E-42)
            r11 = 1170(0x492, float:1.64E-42)
            if (r10 != r11) goto L7c
            boolean r10 = r13.j()
            if (r10 != 0) goto L76
            goto L7c
        L76:
            r13.I()
            r4 = r9
            goto L33d
        L7c:
            if (r8 == 0) goto L81
            O0.i$a r8 = O0.i.a.f14365a
            r9 = r8
        L81:
            java.lang.Object r8 = r13.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r10) goto L93
            z0.S r8 = p506z0.V.f85954a
            ei.e r8 = r13.p()
            z0.e1 r8 = I.B0.f(r8, r13)
        L93:
            Nj.G r8 = (Nj.G) r8
            boolean r11 = r1 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.i
            if (r11 == 0) goto Lff
            r11 = -164886916(0xfffffffff62c067c, float:-8.7227205E32)
            r13.P(r11)
            r11 = r1
            com.apple.android.music.settings2.model.b$b$i r11 = (com.apple.android.music.settings2.model.b.AbstractC0601b.i) r11
            Sa.N<java.lang.Boolean> r12 = r11.f49994b
            if (r2 == 0) goto Lb5
            O2.e$a<T> r14 = r12.f19221a
            java.lang.Object r14 = r2.c(r14)
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            if (r14 == 0) goto Lb5
            boolean r12 = r14.booleanValue()
            goto Lbb
        Lb5:
            java.lang.Boolean r12 = r12.f19222b
            boolean r12 = r12.booleanValue()
        Lbb:
            r14 = -1252234655(0xffffffffb55c6a61, float:-8.211119E-7)
            r13.P(r14)
            boolean r14 = r13.C(r8)
            boolean r15 = r13.C(r3)
            r14 = r14 | r15
            r15 = r6 & 14
            if (r15 != r7) goto Lcf
            goto Ld0
        Lcf:
            r4 = r0
        Ld0:
            r4 = r4 | r14
            java.lang.Object r7 = r13.A()
            if (r4 != 0) goto Ld9
            if (r7 != r10) goto Le1
        Ld9:
            Sb.p2 r7 = new Sb.p2
            r7.<init>(r8, r3, r1, r0)
            r13.t(r7)
        Le1:
            oi.l r7 = (p308oi.l) r7
            r13.Y(r0)
            int r4 = r6 >> 9
            r14 = r4 & 14
            java.lang.String r10 = r11.f49996d
            boolean r4 = r11.f49997e
            java.lang.String r6 = r11.f49995c
            r11 = r4
            r8 = r12
            r12 = r7
            r7 = r9
            r9 = r6
            Sb.N4.a(r7, r8, r9, r10, r11, r12, r13, r14)
            r9 = r7
            r13.Y(r0)
        Lfc:
            r7 = r9
            goto L33c
        Lff:
            boolean r8 = r1 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.e
            if (r8 == 0) goto L146
            r8 = -163360011(0xfffffffff64352f5, float:-9.904106E32)
            r13.P(r8)
            r8 = r1
            com.apple.android.music.settings2.model.b$b$e r8 = (com.apple.android.music.settings2.model.b.AbstractC0601b.e) r8
            r11 = -1252186919(0xffffffffb55d24d9, float:-8.2382536E-7)
            r13.P(r11)
            r11 = r6 & 14
            if (r11 != r7) goto L118
            r7 = r4
            goto L119
        L118:
            r7 = r0
        L119:
            java.lang.Object r11 = r13.A()
            if (r7 != 0) goto L121
            if (r11 != r10) goto L129
        L121:
            R4.i r11 = new R4.i
            r11.<init>(r1, r4)
            r13.t(r11)
        L129:
            r12 = r11
            oi.l r12 = (p308oi.l) r12
            r13.Y(r0)
            int r4 = r6 >> 9
            r14 = r4 & 14
            java.lang.String r10 = r8.f49975d
            boolean r11 = r8.f49976e
            boolean r4 = r8.f49973b
            java.lang.String r6 = r8.f49974c
            r8 = r4
            r7 = r9
            r9 = r6
            Sb.N4.a(r7, r8, r9, r10, r11, r12, r13, r14)
            r9 = r7
            r13.Y(r0)
            goto Lfc
        L146:
            boolean r8 = r1 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b
            r11 = 0
            if (r8 == 0) goto L1b1
            r7 = -162891601(0xfffffffff64a78af, float:-1.0266521E33)
            r13.P(r7)
            r7 = r1
            com.apple.android.music.settings2.model.b$b$b r7 = (com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b) r7
            r8 = -1252165416(0xffffffffb55d78d8, float:-8.2504766E-7)
            r13.P(r8)
            java.lang.String r8 = r7.f49953e
            if (r8 != 0) goto L161
            r16 = r11
            goto L16f
        L161:
            Sb.r2$b r10 = new Sb.r2$b
            r10.<init>(r8)
            r8 = -1627357195(0xffffffff9f007ff5, float:-2.7210898E-20)
            H0.h r8 = H0.i.c(r8, r4, r10, r13)
            r16 = r8
        L16f:
            r13.Y(r0)
            r8 = -1252153147(0xffffffffb55da8c5, float:-8.257451E-7)
            r13.P(r8)
            Sa.M r8 = r7.f49954f
            if (r8 != 0) goto L17e
        L17c:
            r15 = r11
            goto L18b
        L17e:
            Sb.r2$c r10 = new Sb.r2$c
            r10.<init>(r8)
            r8 = 147034444(0x8c3914c, float:1.1770295E-33)
            H0.h r11 = H0.i.c(r8, r4, r10, r13)
            goto L17c
        L18b:
            r13.Y(r0)
            int r4 = r6 >> 9
            r18 = r4 & 14
            r17 = r13
            boolean r13 = r7.f49955g
            oi.a<kotlin.Unit> r14 = r7.f49958j
            java.lang.String r8 = r7.f49950b
            r4 = r9
            java.lang.String r9 = r7.f49951c
            boolean r10 = r7.f49952d
            boolean r11 = r7.f49956h
            boolean r12 = r7.f49957i
            r19 = 0
            r7 = r4
            Sb.S4.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r9 = r7
            r13 = r17
            r13.Y(r0)
            goto Lfc
        L1b1:
            boolean r8 = r1 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.c
            if (r8 == 0) goto L215
            r7 = -161831308(0xfffffffff65aa674, float:-1.1086883E33)
            r13.P(r7)
            r7 = r1
            com.apple.android.music.settings2.model.b$b$c r7 = (com.apple.android.music.settings2.model.b.AbstractC0601b.c) r7
            r8 = -1252135515(0xffffffffb55deda5, float:-8.2674734E-7)
            r13.P(r8)
            Sa.M r8 = r7.f49963f
            if (r8 != 0) goto L1ca
            r8 = r11
            goto L1d6
        L1ca:
            Sb.r2$d r10 = new Sb.r2$d
            r10.<init>(r8)
            r8 = -995970859(0xffffffffc4a2b0d5, float:-1301.526)
            H0.h r8 = H0.i.c(r8, r4, r10, r13)
        L1d6:
            r13.Y(r0)
            r10 = -1252130216(0xffffffffb55e0258, float:-8.2704855E-7)
            r13.P(r10)
            java.lang.String r10 = r7.f49962e
            if (r10 != 0) goto L1e5
        L1e3:
            r14 = r11
            goto L1f2
        L1e5:
            Sb.r2$e r11 = new Sb.r2$e
            r11.<init>(r10)
            r10 = -1849752811(0xffffffff91bf0315, float:-3.0136386E-28)
            H0.h r11 = H0.i.c(r10, r4, r11, r13)
            goto L1e3
        L1f2:
            r13.Y(r0)
            int r4 = r6 >> 9
            r17 = r4 & 14
            java.lang.String r12 = r7.f49960c
            oi.l<java.lang.Boolean, kotlin.Unit> r15 = r7.f49966i
            r16 = r13
            r13 = r8
            java.lang.String r8 = r7.f49959b
            r4 = r9
            boolean r9 = r7.f49964g
            boolean r10 = r7.f49965h
            boolean r11 = r7.f49961d
            r7 = r4
            Sb.C2153a0.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r9 = r7
            r13 = r16
            r13.Y(r0)
            goto Lfc
        L215:
            boolean r8 = r1 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.g
            if (r8 == 0) goto L23a
            r4 = -160860202(0xfffffffff66977d6, float:-1.18382395E33)
            r13.P(r4)
            r4 = r1
            com.apple.android.music.settings2.model.b$b$g r4 = (com.apple.android.music.settings2.model.b.AbstractC0601b.g) r4
            int r6 = r6 >> 9
            r14 = r6 & 14
            boolean r11 = r4.f49981e
            oi.a<kotlin.Unit> r12 = r4.f49983g
            java.lang.String r8 = r4.f49978b
            r7 = r9
            java.lang.String r9 = r4.f49980d
            boolean r10 = r4.f49979c
            Sb.C2.a(r7, r8, r9, r10, r11, r12, r13, r14)
            r9 = r7
            r13.Y(r0)
            goto Lfc
        L23a:
            boolean r8 = r1 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.h
            if (r8 == 0) goto L26d
            r4 = -160464890(0xfffffffff66f8006, float:-1.21440974E33)
            r13.P(r4)
            r4 = r1
            com.apple.android.music.settings2.model.b$b$h r4 = (com.apple.android.music.settings2.model.b.AbstractC0601b.h) r4
            int r6 = r6 >> 9
            r18 = r6 & 14
            boolean r15 = r4.f49986d
            oi.l<java.lang.Integer, kotlin.Unit> r6 = r4.f49993k
            int r8 = r4.f49984b
            r7 = r9
            ui.f r9 = r4.f49988f
            java.lang.String r10 = r4.f49985c
            java.lang.String r11 = r4.f49989g
            java.lang.String r12 = r4.f49990h
            r17 = r13
            java.lang.String r13 = r4.f49991i
            java.lang.String r14 = r4.f49992j
            r16 = r6
            Sb.C2191f3.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r9 = r7
            r13 = r17
            r13.Y(r0)
            goto Lfc
        L26d:
            boolean r8 = r1 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.a
            if (r8 == 0) goto L2c8
            r7 = -159759888(0xfffffffff67a41f0, float:-1.2689566E33)
            r13.P(r7)
            r7 = r1
            com.apple.android.music.settings2.model.b$b$a r7 = (com.apple.android.music.settings2.model.b.AbstractC0601b.a) r7
            r8 = -1252054542(0xffffffffb55f29f2, float:-8.313501E-7)
            r13.P(r8)
            java.lang.String r8 = r7.f49947g
            if (r8 != 0) goto L287
        L284:
            r16 = r11
            goto L294
        L287:
            Sb.r2$f r10 = new Sb.r2$f
            r10.<init>(r8)
            r8 = -367800900(0xffffffffea13cdbc, float:-4.467091E25)
            H0.h r11 = H0.i.c(r8, r4, r10, r13)
            goto L284
        L294:
            r13.Y(r0)
            Sb.r2$g r8 = new Sb.r2$g
            r8.<init>(r1)
            r10 = -2034124398(0xffffffff86c1b992, float:-7.28712E-35)
            H0.h r15 = H0.i.c(r10, r4, r8, r13)
            int r4 = r6 >> 9
            r4 = r4 & 14
            r6 = 100663296(0x6000000, float:2.4074124E-35)
            r18 = r4 | r6
            r17 = r13
            r13 = 0
            oi.a<kotlin.Unit> r14 = r7.f49949i
            java.lang.String r8 = r7.f49942b
            r4 = r9
            java.lang.String r9 = r7.f49943c
            boolean r10 = r7.f49944d
            boolean r11 = r7.f49948h
            r12 = 0
            r19 = 0
            r7 = r4
            Sb.S4.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r9 = r7
            r13 = r17
            r13.Y(r0)
            goto Lfc
        L2c8:
            boolean r8 = r1 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.f
            if (r8 != 0) goto L34d
            boolean r8 = r1 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.d
            if (r8 == 0) goto L31a
            r8 = -157528663(0xfffffffff69c4da9, float:-1.5851044E33)
            r13.P(r8)
            r8 = r1
            com.apple.android.music.settings2.model.b$b$d r8 = (com.apple.android.music.settings2.model.b.AbstractC0601b.d) r8
            r11 = -1251997447(0xffffffffb56008f9, float:-8.345956E-7)
            r13.P(r11)
            r11 = r6 & 14
            if (r11 != r7) goto L2e5
            r7 = r4
            goto L2e6
        L2e5:
            r7 = r0
        L2e6:
            java.lang.Object r11 = r13.A()
            if (r7 != 0) goto L2ee
            if (r11 != r10) goto L2f6
        L2ee:
            L0.g r11 = new L0.g
            r11.<init>(r1, r4)
            r13.t(r11)
        L2f6:
            oi.l r11 = (p308oi.l) r11
            r13.Y(r0)
            int r4 = r6 >> 9
            r15 = r4 & 14
            r17 = r13
            r13 = r11
            boolean r11 = r8.f49970e
            java.util.List<Sa.Q> r12 = r8.f49971f
            int r4 = r8.f49967b
            r7 = r9
            java.lang.String r9 = r8.f49968c
            java.lang.String r10 = r8.f49969d
            r16 = 0
            r8 = r4
            r14 = r17
            Sb.C2328z1.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r13 = r14
            r13.Y(r0)
            goto L33c
        L31a:
            r7 = r9
            boolean r4 = r1 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.j
            if (r4 == 0) goto L333
            r4 = -157045559(0xfffffffff6a3acc9, float:-1.6598611E33)
            r13.P(r4)
            r4 = r1
            com.apple.android.music.settings2.model.b$b$j r4 = (com.apple.android.music.settings2.model.b.AbstractC0601b.j) r4
            java.lang.String r6 = r4.f49999b
            java.lang.String r4 = r4.f50000c
            Sb.X2.a(r11, r6, r4, r13, r0)
            r13.Y(r0)
            goto L33c
        L333:
            r4 = -156880577(0xfffffffff6a6313f, float:-1.6853908E33)
            r13.P(r4)
            r13.Y(r0)
        L33c:
            r4 = r7
        L33d:
            z0.S0 r7 = r13.a0()
            if (r7 == 0) goto L34c
            Sb.q2 r0 = new Sb.q2
            r6 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L34c:
            return
        L34d:
            r0 = -158550423(0xfffffffff68cb669, float:-1.4269947E33)
            r13.P(r0)
            r0 = r20
            com.apple.android.music.settings2.model.b$b$f r0 = (com.apple.android.music.settings2.model.b.AbstractC0601b.f) r0
            r21.getClass()
            throw r11
    }
}
