package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<p263mc.InterfaceC5482a, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f68352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f68353b;

        public a(float r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f68352a = r1
                r0.f68353b = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(p263mc.InterfaceC5482a r3, p506z0.InterfaceC6988n r4, java.lang.Integer r5) {
                r2 = this;
                mc.a r3 = (p263mc.InterfaceC5482a) r3
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r5 = (java.lang.Number) r5
                int r5 = r5.intValue()
                java.lang.String r0 = "item"
                kotlin.jvm.internal.l.g(r3, r0)
                r0 = r5 & 6
                if (r0 != 0) goto L26
                r0 = r5 & 8
                if (r0 != 0) goto L1c
                boolean r0 = r4.O(r3)
                goto L20
            L1c:
                boolean r0 = r4.C(r3)
            L20:
                if (r0 == 0) goto L24
                r0 = 4
                goto L25
            L24:
                r0 = 2
            L25:
                r5 = r5 | r0
            L26:
                r0 = r5 & 19
                r1 = 18
                if (r0 != r1) goto L37
                boolean r0 = r4.j()
                if (r0 != 0) goto L33
                goto L37
            L33:
                r4.I()
                goto L40
            L37:
                r5 = r5 & 14
                float r0 = r2.f68352a
                boolean r2 = r2.f68353b
                p322pc.A.a(r3, r0, r2, r4, r5)
            L40:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public static final void a(boolean r16, java.lang.String r17, java.util.ArrayList r18, java.lang.String r19, p506z0.InterfaceC6988n r20, int r21, int r22) {
            r3 = r18
            r5 = r21
            r0 = 1579171371(0x5e203e2b, float:2.8866784E18)
            r1 = r20
            z0.q r13 = r1.i(r0)
            r1 = r16
            boolean r0 = r13.c(r1)
            if (r0 == 0) goto L17
            r0 = 4
            goto L18
        L17:
            r0 = 2
        L18:
            r0 = r0 | r5
            r2 = r17
            boolean r4 = r13.O(r2)
            if (r4 == 0) goto L24
            r4 = 32
            goto L26
        L24:
            r4 = 16
        L26:
            r0 = r0 | r4
            r4 = r5 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L37
            boolean r4 = r13.C(r3)
            if (r4 == 0) goto L34
            r4 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r4 = 128(0x80, float:1.8E-43)
        L36:
            r0 = r0 | r4
        L37:
            r4 = r22 & 8
            if (r4 == 0) goto L40
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r6 = r19
            goto L4e
        L40:
            r6 = r19
            boolean r7 = r13.O(r6)
            if (r7 == 0) goto L4b
            r7 = 2048(0x800, float:2.87E-42)
            goto L4d
        L4b:
            r7 = 1024(0x400, float:1.435E-42)
        L4d:
            r0 = r0 | r7
        L4e:
            r7 = r0 & 1171(0x493, float:1.641E-42)
            r8 = 1170(0x492, float:1.64E-42)
            if (r7 != r8) goto L60
            boolean r7 = r13.j()
            if (r7 != 0) goto L5b
            goto L60
        L5b:
            r13.I()
            r4 = r6
            goto L8d
        L60:
            if (r4 == 0) goto L65
            r4 = 0
            r11 = r4
            goto L66
        L65:
            r11 = r6
        L66:
            pc.D r4 = new pc.D
            r4.<init>(r11, r3)
            r6 = -1543023376(0xffffffffa40754f0, float:-2.9345404E-17)
            r7 = 1
            H0.h r12 = H0.i.c(r6, r7, r4, r13)
            r4 = r0 & 14
            r6 = 1572864(0x180000, float:2.204052E-39)
            r4 = r4 | r6
            r6 = r0 & 112(0x70, float:1.57E-43)
            r4 = r4 | r6
            int r0 = r0 << 6
            r6 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r6
            r14 = r4 | r0
            r9 = 0
            r10 = 0
            r8 = 0
            r15 = 28
            r6 = r1
            r7 = r2
            p322pc.C5708l.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r4 = r11
        L8d:
            z0.S0 r7 = r13.a0()
            if (r7 == 0) goto La0
            pc.B r0 = new pc.B
            r1 = r16
            r2 = r17
            r6 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        La0:
            return
    }

    public static final void b(java.util.List<? extends p263mc.InterfaceC5482a> r10, float r11, boolean r12, java.lang.Integer r13, p506z0.InterfaceC6988n r14, int r15, int r16) {
            r0 = 31938652(0x1e7585c, float:8.498279E-38)
            z0.q r8 = r14.i(r0)
            boolean r0 = r8.C(r10)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r15
            r2 = r16 & 8
            if (r2 == 0) goto L18
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L24
        L18:
            boolean r4 = r8.O(r13)
            if (r4 == 0) goto L21
            r4 = 2048(0x800, float:2.87E-42)
            goto L23
        L21:
            r4 = 1024(0x400, float:1.435E-42)
        L23:
            r0 = r0 | r4
        L24:
            r4 = r0 & 1171(0x493, float:1.641E-42)
            r5 = 1170(0x492, float:1.64E-42)
            if (r4 != r5) goto L36
            boolean r4 = r8.j()
            if (r4 != 0) goto L31
            goto L36
        L31:
            r8.I()
            r4 = r13
            goto L60
        L36:
            if (r2 == 0) goto L3b
            r2 = 0
            r5 = r2
            goto L3c
        L3b:
            r5 = r13
        L3c:
            pc.E$a r2 = new pc.E$a
            r2.<init>(r11, r12)
            r4 = 1280400942(0x4c515e2e, float:5.4884536E7)
            r6 = 1
            H0.h r7 = H0.i.c(r4, r6, r2, r8)
            r2 = r0 & 14
            r4 = 1572912(0x180030, float:2.204119E-39)
            r2 = r2 | r4
            int r0 = r0 << 3
            r4 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r4
            r9 = r2 | r0
            r4 = 0
            r6 = 0
            r3 = 0
            r1 = r10
            r2 = r11
            p322pc.W.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r4 = r5
        L60:
            z0.S0 r7 = r8.a0()
            if (r7 == 0) goto L73
            pc.C r0 = new pc.C
            r1 = r10
            r2 = r11
            r3 = r12
            r5 = r15
            r6 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L73:
            return
    }

    public static final void c(java.util.ArrayList r7, p506z0.InterfaceC6988n r8, int r9) {
            r0 = -72860409(0xfffffffffba83d07, float:-1.7470873E36)
            z0.q r5 = r8.i(r0)
            boolean r8 = r5.C(r7)
            r0 = 2
            if (r8 == 0) goto L10
            r8 = 4
            goto L11
        L10:
            r8 = r0
        L11:
            r8 = r8 | r9
            r1 = r8 & 3
            if (r1 != r0) goto L21
            boolean r0 = r5.j()
            if (r0 != 0) goto L1d
            goto L21
        L1d:
            r5.I()
            goto L67
        L21:
            r0 = 0
            if (r7 == 0) goto L41
            boolean r1 = r7.isEmpty()
            if (r1 == 0) goto L2b
            goto L41
        L2b:
            r1 = -1346396031(0xffffffffafbfa081, float:-3.4856742E-10)
            r5.P(r1)
            H0.h r4 = p322pc.C5697a.f68461b
            r8 = r8 & 14
            r6 = r8 | 24576(0x6000, float:3.4438E-41)
            r2 = 0
            r3 = 0
            r1 = r7
            p322pc.c0.a(r1, r2, r3, r4, r5, r6)
            r5.Y(r0)
            goto L67
        L41:
            r8 = -1346584759(0xffffffffafbcbf49, float:-3.4332917E-10)
            r5.P(r8)
            java.util.ArrayList r1 = new java.util.ArrayList
            r8 = 8
            r1.<init>(r8)
            r2 = r0
        L4f:
            if (r2 >= r8) goto L5b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r1.add(r3)
            int r2 = r2 + 1
            goto L4f
        L5b:
            H0.h r4 = p322pc.C5697a.f68460a
            r2 = 0
            r3 = 0
            r6 = 24576(0x6000, float:3.4438E-41)
            p322pc.c0.a(r1, r2, r3, r4, r5, r6)
            r5.Y(r0)
        L67:
            z0.S0 r8 = r5.a0()
            if (r8 == 0) goto L75
            com.apple.android.music.collection2.fragment.i r0 = new com.apple.android.music.collection2.fragment.i
            r1 = 2
            r0.<init>(r9, r1, r7)
            r8.f85921d = r0
        L75:
            return
    }
}
