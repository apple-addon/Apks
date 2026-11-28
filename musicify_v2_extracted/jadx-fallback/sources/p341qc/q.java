package p341qc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements p308oi.q<p135g3.z, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mc.O.c f74249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f74250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f74251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f74252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f74253e;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f74254a = null;

        static {
                mc.O$c[] r0 = mc.O.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                mc.O$c r1 = mc.O.c.SEEKABLE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                mc.O$c r1 = mc.O.c.LIVE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                mc.O$c r1 = mc.O.c.DEFAULT     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                qc.q.a.f74254a = r0
                return
        }
    }

    public q(mc.O.c r1, boolean r2, boolean r3, boolean r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f74249a = r1
            r0.f74250b = r2
            r0.f74251c = r3
            r0.f74252d = r4
            r0.f74253e = r5
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p135g3.z r25, p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
            r24 = this;
            r0 = r24
            r1 = r25
            g3.z r1 = (p135g3.z) r1
            r5 = r26
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            r2 = r27
            java.lang.Number r2 = (java.lang.Number) r2
            r2.intValue()
            java.lang.String r2 = "$this$Row"
            kotlin.jvm.internal.l.g(r1, r2)
            z0.E1 r2 = X2.j.f25517b
            java.lang.Object r2 = r5.y(r2)
            r8 = r2
            android.content.Context r8 = (android.content.Context) r8
            float r9 = p341qc.s.f74263i
            z0.E1 r2 = X2.j.f25520e
            java.lang.Object r2 = r5.y(r2)
            f3.a r2 = (p114f3.a) r2
            m3.a r2 = r2.f57849e
            X2.f r10 = new X2.f
            X2.F r3 = new X2.F
            r3.<init>(r2)
            r10.<init>(r3)
            X2.s$a r11 = X2.s.a.f25535a
            X2.s r2 = r1.a(r11)
            r12 = 0
            p135g3.D.a(r2, r5, r12)
            int[] r13 = qc.q.a.f74254a
            mc.O$c r14 = r0.f74249a
            int r2 = r14.ordinal()
            r2 = r13[r2]
            boolean r3 = r0.f74250b
            r15 = 3
            r4 = 2
            r6 = 1
            if (r2 == r6) goto L63
            r7 = 2131232272(0x7f080610, float:1.8080649E38)
            if (r2 == r4) goto L66
            if (r2 != r15) goto L5d
            if (r3 == 0) goto L66
            r7 = 2131232273(0x7f080611, float:1.808065E38)
            goto L66
        L5d:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L63:
            r7 = 2131232270(0x7f08060e, float:1.8080645E38)
        L66:
            boolean r2 = r0.f74251c
            if (r2 == 0) goto L76
            mc.O$c r15 = mc.O.c.SEEKABLE
            if (r14 == r15) goto L74
            mc.O$c r15 = mc.O.c.DEFAULT
            if (r14 != r15) goto L76
            if (r3 == 0) goto L76
        L74:
            r3 = r6
            goto L77
        L76:
            r3 = r12
        L77:
            X2.s r15 = p135g3.B.e(r11, r9)
            float r12 = (float) r4
            float r12 = r9 / r12
            X2.s r15 = Z2.H.a(r15, r12)
            r4 = 1456760530(0x56d466d2, float:1.1676904E14)
            r5.P(r4)
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            java.lang.Class<com.apple.android.music.player.MediaPlaybackService> r6 = com.apple.android.music.player.MediaPlaybackService.class
            r17 = r13
            java.lang.String r13 = "setData(...)"
            r18 = r12
            java.lang.String r12 = "context"
            if (r3 != 0) goto L9a
            r19 = r2
            r2 = 0
            goto Le9
        L9a:
            mc.O$c r3 = mc.O.c.SEEKABLE
            if (r14 != r3) goto Lc2
            r3 = 1456763413(0x56d47215, float:1.1679322E14)
            r5.P(r3)
            java.lang.Object r3 = r5.A()
            if (r3 != r4) goto Lb6
            V.b0 r3 = new V.b0
            r19 = r2
            r2 = 5
            r3.<init>(r2)
            r5.t(r3)
            goto Lb8
        Lb6:
            r19 = r2
        Lb8:
            oi.a r3 = (p308oi.a) r3
            r5.J()
            Y2.e r2 = E1.C1059s.c(r3, r5)
            goto Le9
        Lc2:
            r19 = r2
            mc.O r2 = p263mc.O.f65263a
            r2.getClass()
            kotlin.jvm.internal.l.g(r8, r12)
            r2 = 7
            int r2 = J4.l4.c(r2)
            r3 = 0
            android.content.Intent r2 = J4.l4.a(r8, r2, r3, r3, r6)
            java.lang.String r3 = "widget://playback/skip-previous"
            android.net.Uri r3 = android.net.Uri.parse(r3)
            android.content.Intent r2 = r2.setData(r3)
            kotlin.jvm.internal.l.f(r2, r13)
            a3.r r3 = new a3.r
            r3.<init>(r2)
            r2 = r3
        Le9:
            r5.J()
            if (r2 == 0) goto Lf2
            X2.s r15 = G4.L.b(r15, r2)
        Lf2:
            r2 = r15
            g3.a r3 = p135g3.C4987a.f58549f
            qc.n r15 = new qc.n
            r15.<init>(r7, r8, r10)
            r7 = -41756942(0xfffffffffd82d6f2, float:-2.1739462E37)
            r20 = r2
            r2 = 1
            H0.h r7 = H0.i.c(r7, r2, r15, r5)
            r15 = r4
            r4 = r7
            r7 = 0
            r16 = r6
            r6 = 384(0x180, float:5.38E-43)
            r21 = r15
            r15 = r16
            r16 = r2
            r2 = r20
            p135g3.f.a(r2, r3, r4, r5, r6, r7)
            X2.s r2 = r1.a(r11)
            r4 = 0
            p135g3.D.a(r2, r5, r4)
            X2.s r2 = r1.a(r11)
            p135g3.D.a(r2, r5, r4)
            mc.O$c r2 = mc.O.c.LIVE
            boolean r4 = r0.f74252d
            if (r14 != r2) goto L131
            if (r4 == 0) goto L131
            r2 = 2131232275(0x7f080613, float:1.8080655E38)
            goto L13a
        L131:
            if (r4 == 0) goto L137
            r2 = 2131232265(0x7f080609, float:1.8080634E38)
            goto L13a
        L137:
            r2 = 2131232267(0x7f08060b, float:1.8080638E38)
        L13a:
            X2.s r7 = p135g3.B.e(r11, r9)
            r6 = r18
            X2.s r7 = Z2.H.a(r7, r6)
            if (r19 == 0) goto L172
            mc.O r18 = p263mc.O.f65263a
            r18.getClass()
            kotlin.jvm.internal.l.g(r8, r12)
            r18 = r3
            int r3 = J4.l4.c(r16)
            r20 = r6
            r6 = 0
            android.content.Intent r3 = J4.l4.a(r8, r3, r6, r6, r15)
            java.lang.String r6 = "widget://playback/play-pause"
            android.net.Uri r6 = android.net.Uri.parse(r6)
            android.content.Intent r3 = r3.setData(r6)
            kotlin.jvm.internal.l.f(r3, r13)
            a3.r r6 = new a3.r
            r6.<init>(r3)
            X2.s r7 = G4.L.b(r7, r6)
            goto L176
        L172:
            r18 = r3
            r20 = r6
        L176:
            qc.o r3 = new qc.o
            r3.<init>(r2, r8, r4, r10)
            r2 = 1894974683(0x70f304db, float:6.016858E29)
            r4 = r16
            H0.h r2 = H0.i.c(r2, r4, r3, r5)
            r4 = r2
            r2 = r7
            r7 = 0
            r22 = r10
            r10 = r16
            r3 = r18
            r23 = r20
            r6 = 384(0x180, float:5.38E-43)
            p135g3.f.a(r2, r3, r4, r5, r6, r7)
            X2.s r2 = r1.a(r11)
            r4 = 0
            p135g3.D.a(r2, r5, r4)
            X2.s r2 = r1.a(r11)
            p135g3.D.a(r2, r5, r4)
            int r2 = r14.ordinal()
            r2 = r17[r2]
            boolean r0 = r0.f74253e
            if (r2 == r10) goto L1c2
            r4 = 2131232262(0x7f080606, float:1.8080628E38)
            r7 = 2
            if (r2 == r7) goto L1c5
            r7 = 3
            if (r2 != r7) goto L1bc
            if (r0 == 0) goto L1c5
            r4 = 2131232263(0x7f080607, float:1.808063E38)
            goto L1c5
        L1bc:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L1c2:
            r4 = 2131232260(0x7f080604, float:1.8080624E38)
        L1c5:
            if (r19 == 0) goto L1d3
            mc.O$c r2 = mc.O.c.SEEKABLE
            if (r14 == r2) goto L1d1
            mc.O$c r2 = mc.O.c.DEFAULT
            if (r14 != r2) goto L1d3
            if (r0 == 0) goto L1d3
        L1d1:
            r0 = 1
            goto L1d4
        L1d3:
            r0 = 0
        L1d4:
            X2.s r2 = p135g3.B.e(r11, r9)
            r9 = r23
            X2.s r2 = Z2.H.a(r2, r9)
            r7 = 1456851466(0x56d5ca0a, float:1.1753186E14)
            r5.P(r7)
            if (r0 != 0) goto L1e8
            r13 = 0
            goto L232
        L1e8:
            mc.O$c r0 = mc.O.c.SEEKABLE
            if (r14 != r0) goto L20d
            r0 = 1456854353(0x56d5d551, float:1.1755608E14)
            r5.P(r0)
            java.lang.Object r0 = r5.A()
            r15 = r21
            if (r0 != r15) goto L203
            Xa.t r0 = new Xa.t
            r7 = 1
            r0.<init>(r7)
            r5.t(r0)
        L203:
            oi.a r0 = (p308oi.a) r0
            r5.J()
            Y2.e r13 = E1.C1059s.c(r0, r5)
            goto L232
        L20d:
            mc.O r0 = p263mc.O.f65263a
            r0.getClass()
            kotlin.jvm.internal.l.g(r8, r12)
            r0 = 9
            int r0 = J4.l4.c(r0)
            r7 = 0
            android.content.Intent r0 = J4.l4.a(r8, r0, r7, r7, r15)
            java.lang.String r7 = "widget://playback/skip-next"
            android.net.Uri r7 = android.net.Uri.parse(r7)
            android.content.Intent r0 = r0.setData(r7)
            kotlin.jvm.internal.l.f(r0, r13)
            a3.r r13 = new a3.r
            r13.<init>(r0)
        L232:
            r5.J()
            if (r13 == 0) goto L23b
            X2.s r2 = G4.L.b(r2, r13)
        L23b:
            qc.p r0 = new qc.p
            r7 = r22
            r0.<init>(r4, r8, r7)
            r4 = -688714246(0xffffffffd6f30dfa, float:-1.3362068E14)
            r10 = 1
            H0.h r4 = H0.i.c(r4, r10, r0, r5)
            r7 = 0
            p135g3.f.a(r2, r3, r4, r5, r6, r7)
            X2.s r0 = r1.a(r11)
            r4 = 0
            p135g3.D.a(r0, r5, r4)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
