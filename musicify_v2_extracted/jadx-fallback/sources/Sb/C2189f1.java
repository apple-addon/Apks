package Sb;

/* JADX INFO: renamed from: Sb.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2189f1 {

    /* JADX INFO: renamed from: Sb.f1$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20152a = null;

        static {
                Sb.h1[] r0 = Sb.EnumC2203h1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Sb.h1 r1 = Sb.EnumC2203h1.FAIL_RETRY_SUGGESTED     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Sb.h1 r1 = Sb.EnumC2203h1.NETWORK_FAIL     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Sb.C2189f1.a.f20152a = r0
                return
        }
    }

    public static final void a(O0.i r32, java.lang.String r33, java.lang.String r34, p308oi.a r35, p506z0.InterfaceC6988n r36, int r37) {
            r1 = r32
            r2 = r33
            r0 = r34
            r3 = r35
            r4 = r37
            r6 = 48
            r7 = 1097148585(0x416528a9, float:14.322427)
            r8 = r36
            z0.q r12 = r8.i(r7)
            r7 = r4 & 6
            if (r7 != 0) goto L24
            boolean r7 = r12.O(r1)
            if (r7 == 0) goto L21
            r7 = 4
            goto L22
        L21:
            r7 = 2
        L22:
            r7 = r7 | r4
            goto L25
        L24:
            r7 = r4
        L25:
            r8 = r4 & 48
            if (r8 != 0) goto L35
            boolean r8 = r12.O(r2)
            if (r8 == 0) goto L32
            r8 = 32
            goto L34
        L32:
            r8 = 16
        L34:
            r7 = r7 | r8
        L35:
            r8 = r4 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L45
            boolean r8 = r12.O(r0)
            if (r8 == 0) goto L42
            r8 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r8 = 128(0x80, float:1.8E-43)
        L44:
            r7 = r7 | r8
        L45:
            r8 = r4 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L55
            boolean r8 = r12.C(r3)
            if (r8 == 0) goto L52
            r8 = 2048(0x800, float:2.87E-42)
            goto L54
        L52:
            r8 = 1024(0x400, float:1.435E-42)
        L54:
            r7 = r7 | r8
        L55:
            r8 = r7 & 1171(0x493, float:1.641E-42)
            r9 = 1170(0x492, float:1.64E-42)
            if (r8 != r9) goto L67
            boolean r8 = r12.j()
            if (r8 != 0) goto L62
            goto L67
        L62:
            r12.I()
            goto L228
        L67:
            r8 = 1065353216(0x3f800000, float:1.0)
            O0.i r8 = S.C2062f1.e(r1, r8)
            O0.e r9 = O0.c.a.f14343e
            r10 = 0
            m1.a0 r9 = S.C2076l.d(r9, r10)
            long r13 = r12.f86140T
            int r11 = java.lang.Long.hashCode(r13)
            z0.J0 r13 = r12.T()
            O0.i r8 = O0.h.c(r8, r12)
            o1.g$a r14 = p291o1.InterfaceC5563g.f66765I
            r14.getClass()
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r12.G()
            boolean r15 = r12.f86139S
            if (r15 == 0) goto L94
            r12.H(r14)
            goto L97
        L94:
            r12.r()
        L97:
            o1.g$a$c r15 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r15, r12)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r13, r9, r12)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            o1.g$a$b r13 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r12, r11, r13)
            o1.g$a$a r11 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r12, r11)
            o1.g$a$d r10 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r10, r12)
            O0.e$a r8 = O0.c.a.f14351n
            r16 = r7
            O0.i$a r7 = O0.i.a.f14365a
            S.e$l r5 = S.C2057e.f18733c
            S.z r5 = S.C2099x.a(r5, r8, r12, r6)
            r8 = r6
            r18 = r7
            long r6 = r12.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r12.T()
            r19 = r8
            r8 = r18
            O0.i r0 = O0.h.c(r8, r12)
            r12.G()
            boolean r1 = r12.f86139S
            if (r1 == 0) goto Le0
            r12.H(r14)
            goto Le3
        Le0:
            r12.r()
        Le3:
            p506z0.H1.c(r5, r15, r12)
            p506z0.H1.c(r7, r9, r12)
            J3.C1366x.f(r6, r12, r13, r12, r11)
            p506z0.H1.c(r0, r10, r12)
            r0 = 581938935(0x22afaef7, float:4.7619096E-18)
            r12.P(r0)
            r0 = 1060320051(0x3f333333, float:0.7)
            if (r2 == 0) goto L168
            float r1 = Sb.C2196g1.f20169a
            O0.i r20 = S.C2062f1.e(r8, r0)
            float r24 = Sb.C2196g1.f20169a
            r22 = 0
            r23 = 0
            r21 = 0
            r25 = 7
            O0.i r1 = S.O0.j(r20, r21, r22, r23, r24, r25)
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r12.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35667z
            z0.E1 r7 = Rb.n.f17010e
            java.lang.Object r7 = r12.y(r7)
            bc.g r7 = (p036bc.g) r7
            g8.a r7 = r7.f35703f
            z1.X r22 = r7.d(r12)
            K1.h r14 = new K1.h
            r7 = 3
            r14.<init>(r7)
            int r9 = r16 >> 3
            r9 = r9 & 14
            r24 = r9 | 48
            r20 = 0
            r21 = 0
            r4 = r5
            r17 = r7
            r6 = 0
            r18 = r8
            r8 = 0
            r9 = 0
            r10 = 0
            r23 = r12
            r11 = 0
            r13 = 0
            r25 = r16
            r15 = 0
            r26 = r17
            r17 = 0
            r27 = r18
            r18 = 0
            r28 = r19
            r19 = 0
            r29 = r25
            r25 = 0
            r30 = r26
            r26 = 130040(0x1fbf8, float:1.82225E-40)
            r3 = r1
            r31 = r27
            r1 = 0
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r12 = r23
            goto L16f
        L168:
            r31 = r8
            r29 = r16
            r28 = r19
            r1 = 0
        L16f:
            r12.Y(r1)
            r2 = 581955106(0x22afee22, float:4.768598E-18)
            r12.P(r2)
            if (r34 == 0) goto L1cb
            float r2 = Sb.C2196g1.f20169a
            r2 = r31
            O0.i r3 = S.C2062f1.e(r2, r0)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r12.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r4 = r0.f35614A
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r12.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35716t
            z1.X r22 = r0.d(r12)
            K1.h r14 = new K1.h
            r7 = 3
            r14.<init>(r7)
            int r0 = r29 >> 6
            r0 = r0 & 14
            r24 = r0 | 48
            r20 = 0
            r21 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r23 = r12
            r11 = 0
            r13 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r25 = 0
            r26 = 130040(0x1fbf8, float:1.82225E-40)
            r27 = r2
            r2 = r34
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r12 = r23
            goto L1cd
        L1cb:
            r27 = r31
        L1cd:
            r12.Y(r1)
            r0 = 581969984(0x22b02840, float:4.774751E-18)
            r12.P(r0)
            if (r35 == 0) goto L224
            float r18 = Sb.C2196g1.f20170b
            r19 = 0
            r20 = 0
            r17 = 0
            r21 = 13
            r16 = r27
            O0.i r3 = S.O0.j(r16, r17, r18, r19, r20, r21)
            z0.E1 r0 = Rb.n.f17011f
            java.lang.Object r0 = r12.y(r0)
            bc.f r0 = (p036bc.f) r0
            a0.g r5 = r0.f35683h
            S.T0 r0 = p446w0.C.f78010a
            r0 = 2131100729(0x7f060439, float:1.7813848E38)
            long r8 = p411u1.a.a(r12, r0)
            r23 = r12
            r12 = 0
            r14 = 0
            r10 = 0
            r17 = 14
            r16 = r23
            w0.B r6 = p446w0.C.a(r8, r10, r12, r14, r16, r17)
            H0.h r11 = Sb.C2188f0.f20150a
            int r0 = r29 >> 9
            r0 = r0 & 14
            r2 = 805306416(0x30000030, float:4.6566395E-10)
            r13 = r0 | r2
            r9 = 0
            r10 = 0
            r4 = 0
            r7 = 0
            r8 = 0
            r14 = 484(0x1e4, float:6.78E-43)
            r2 = r35
            r12 = r23
            p446w0.L.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L224:
            r0 = 1
            F9.k.g(r12, r1, r0, r0)
        L228:
            z0.S0 r7 = r12.a0()
            if (r7 == 0) goto L240
            Sb.d1 r0 = new Sb.d1
            r6 = 0
            r1 = r32
            r2 = r33
            r3 = r34
            r4 = r35
            r5 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L240:
            return
    }

    public static final void b(O0.i r11, java.util.List r12, p308oi.a r13, p506z0.InterfaceC6988n r14, int r15) {
            r0 = 2064695471(0x7b10c0af, float:7.515988E35)
            z0.q r5 = r14.i(r0)
            r14 = r15 & 6
            r0 = 2
            if (r14 != 0) goto L17
            boolean r14 = r5.O(r11)
            if (r14 == 0) goto L14
            r14 = 4
            goto L15
        L14:
            r14 = r0
        L15:
            r14 = r14 | r15
            goto L18
        L17:
            r14 = r15
        L18:
            r1 = r15 & 48
            if (r1 != 0) goto L28
            boolean r1 = r5.C(r12)
            if (r1 == 0) goto L25
            r1 = 32
            goto L27
        L25:
            r1 = 16
        L27:
            r14 = r14 | r1
        L28:
            r1 = r15 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L38
            boolean r1 = r5.C(r13)
            if (r1 == 0) goto L35
            r1 = 256(0x100, float:3.59E-43)
            goto L37
        L35:
            r1 = 128(0x80, float:1.8E-43)
        L37:
            r14 = r14 | r1
        L38:
            r1 = r14 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L4b
            boolean r1 = r5.j()
            if (r1 != 0) goto L45
            goto L4b
        L45:
            r5.I()
            r1 = r11
            goto L1b5
        L4b:
            r1 = 0
            if (r12 == 0) goto L55
            java.lang.Object r2 = p042bi.v.d0(r12)
            com.apple.android.music.mediaapi.models.Error r2 = (com.apple.android.music.mediaapi.models.Error) r2
            goto L56
        L55:
            r2 = r1
        L56:
            if (r2 == 0) goto L5d
            java.lang.Integer r2 = r2.getStatus()
            goto L5e
        L5d:
            r2 = r1
        L5e:
            if (r2 != 0) goto L61
            goto L69
        L61:
            int r3 = r2.intValue()
            r4 = 500(0x1f4, float:7.0E-43)
            if (r3 == r4) goto Lb4
        L69:
            if (r2 != 0) goto L6c
            goto L74
        L6c:
            int r3 = r2.intValue()
            r4 = 408(0x198, float:5.72E-43)
            if (r3 == r4) goto Lb4
        L74:
            if (r2 != 0) goto L77
            goto L80
        L77:
            int r2 = r2.intValue()
            r3 = 504(0x1f8, float:7.06E-43)
            if (r2 != r3) goto L80
            goto Lb4
        L80:
            gc.d r2 = p144gc.d.d()
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            r2.getClass()
            boolean r2 = p144gc.d.f(r3)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r3 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r3 = r3.getUseCellularData(r4)
            if (r2 == 0) goto Lb1
            if (r3 != 0) goto Lae
            gc.d r2 = p144gc.d.d()
            r2.getClass()
            boolean r2 = p144gc.d.g()
            if (r2 == 0) goto Lb1
        Lae:
            Sb.h1 r2 = Sb.EnumC2203h1.FAIL_RETRY_SUGGESTED
            goto Lb6
        Lb1:
            Sb.h1 r2 = Sb.EnumC2203h1.NETWORK_FAIL
            goto Lb6
        Lb4:
            Sb.h1 r2 = Sb.EnumC2203h1.FAIL_RETRY_SUGGESTED
        Lb6:
            Sb.h1 r3 = Sb.EnumC2203h1.FAIL_RETRY_SUGGESTED
            r4 = 0
            r6 = 1
            if (r2 != r3) goto Lbe
            r3 = r6
            goto Lbf
        Lbe:
            r3 = r4
        Lbf:
            r7 = -2001705800(0xffffffff88b064b8, float:-1.0616294E-33)
            r5.P(r7)
            int[] r7 = Sb.C2189f1.a.f20152a
            int r8 = r2.ordinal()
            r8 = r7[r8]
            if (r8 == r6) goto L128
            if (r8 != r0) goto L120
            r8 = -1914242771(0xffffffff8de6f92d, float:-1.4234831E-30)
            r5.P(r8)
            r8 = -200296733(0xfffffffff40fb6e3, float:-4.554491E31)
            r5.P(r8)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r8 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            z0.E1 r9 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r10 = r5.y(r9)
            android.content.Context r10 = (android.content.Context) r10
            boolean r8 = r8.getUseCellularData(r10)
            if (r8 != 0) goto L104
            gc.d r8 = p144gc.d.d()
            java.lang.Object r9 = r5.y(r9)
            android.content.Context r9 = (android.content.Context) r9
            r8.getClass()
            boolean r8 = p144gc.d.e(r9)
            if (r8 == 0) goto L104
            r8 = r6
            goto L105
        L104:
            r8 = r4
        L105:
            r5.Y(r4)
            if (r8 == 0) goto L115
            r8 = -1914065048(0xffffffff8de9af68, float:-1.4401961E-30)
            r9 = 2132017897(0x7f1402e9, float:1.9674085E38)
        L110:
            java.lang.String r8 = I.W.c(r5, r8, r9, r5, r4)
            goto L11c
        L115:
            r8 = -1913965383(0xffffffff8deb34b9, float:-1.4495686E-30)
            r9 = 2132018056(0x7f140388, float:1.9674408E38)
            goto L110
        L11c:
            r5.Y(r4)
            goto L132
        L120:
            r11 = -200301836(0xfffffffff40fa2f4, float:-4.5520235E31)
            ai.n r11 = J3.A.a(r11, r5, r4)
            throw r11
        L128:
            r8 = -200299961(0xfffffffff40faa47, float:-4.55293E31)
            r9 = 2132019075(0x7f140783, float:1.9676475E38)
            java.lang.String r8 = I.W.c(r5, r8, r9, r5, r4)
        L132:
            r5.Y(r4)
            r9 = 675742358(0x28470296, float:1.104728E-14)
            r5.P(r9)
            int r2 = r2.ordinal()
            r2 = r7[r2]
            if (r2 == r6) goto L19b
            if (r2 != r0) goto L193
            r0 = -131840628(0xfffffffff824458c, float:-1.3327301E34)
            r5.P(r0)
            r0 = 1658315421(0x62d7e29d, float:1.9911896E21)
            r5.P(r0)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            z0.E1 r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r7 = r5.y(r2)
            android.content.Context r7 = (android.content.Context) r7
            boolean r0 = r0.getUseCellularData(r7)
            if (r0 != 0) goto L177
            gc.d r0 = p144gc.d.d()
            java.lang.Object r2 = r5.y(r2)
            android.content.Context r2 = (android.content.Context) r2
            r0.getClass()
            boolean r0 = p144gc.d.e(r2)
            if (r0 == 0) goto L177
            goto L178
        L177:
            r6 = r4
        L178:
            r5.Y(r4)
            if (r6 == 0) goto L188
            r0 = -131663060(0xfffffffff826fb2c, float:-1.354712E34)
            r2 = 2132017896(0x7f1402e8, float:1.9674083E38)
        L183:
            java.lang.String r0 = I.W.c(r5, r0, r2, r5, r4)
            goto L18f
        L188:
            r0 = -131561287(0xfffffffff82888b9, float:-1.3673108E34)
            r2 = 2132018054(0x7f140386, float:1.9674404E38)
            goto L183
        L18f:
            r5.Y(r4)
            goto L1a5
        L193:
            r11 = 1658310139(0x62d7cdfb, float:1.9904462E21)
            ai.n r11 = J3.A.a(r11, r5, r4)
            throw r11
        L19b:
            r0 = 1658312007(0x62d7d547, float:1.9907091E21)
            r2 = 2132019073(0x7f140781, float:1.967647E38)
            java.lang.String r0 = I.W.c(r5, r0, r2, r5, r4)
        L1a5:
            r5.Y(r4)
            if (r3 == 0) goto L1ac
            r4 = r13
            goto L1ad
        L1ac:
            r4 = r1
        L1ad:
            r6 = r14 & 14
            r1 = r11
            r3 = r0
            r2 = r8
            a(r1, r2, r3, r4, r5, r6)
        L1b5:
            z0.S0 r11 = r5.a0()
            if (r11 == 0) goto L1c2
            Sb.e1 r14 = new Sb.e1
            r14.<init>(r1, r12, r13, r15)
            r11.f85921d = r14
        L1c2:
            return
    }

    public static final void c(java.lang.String r7, java.lang.String r8, p308oi.a<kotlin.Unit> r9, p506z0.InterfaceC6988n r10, int r11, int r12) {
            r0 = -802999557(0xffffffffd02332fb, float:-1.0952109E10)
            z0.q r5 = r10.i(r0)
            r10 = r12 & 1
            if (r10 == 0) goto Le
            r0 = r11 | 6
            goto L18
        Le:
            boolean r0 = r5.O(r7)
            if (r0 == 0) goto L16
            r0 = 4
            goto L17
        L16:
            r0 = 2
        L17:
            r0 = r0 | r11
        L18:
            r1 = r12 & 2
            if (r1 == 0) goto L1f
            r0 = r0 | 48
            goto L2b
        L1f:
            boolean r2 = r5.O(r8)
            if (r2 == 0) goto L28
            r2 = 32
            goto L2a
        L28:
            r2 = 16
        L2a:
            r0 = r0 | r2
        L2b:
            r2 = r12 & 4
            if (r2 == 0) goto L32
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L3e
        L32:
            boolean r3 = r5.C(r9)
            if (r3 == 0) goto L3b
            r3 = 256(0x100, float:3.59E-43)
            goto L3d
        L3b:
            r3 = 128(0x80, float:1.8E-43)
        L3d:
            r0 = r0 | r3
        L3e:
            r3 = r0 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r3 != r4) goto L52
            boolean r3 = r5.j()
            if (r3 != 0) goto L4b
            goto L52
        L4b:
            r5.I()
            r10 = r9
            r9 = r8
            r8 = r7
            goto L7b
        L52:
            r3 = 0
            if (r10 == 0) goto L56
            r7 = r3
        L56:
            if (r1 == 0) goto L59
            r8 = r3
        L59:
            if (r2 == 0) goto L5d
            r4 = r3
            goto L5e
        L5d:
            r4 = r9
        L5e:
            O0.i$a r9 = O0.i.a.f14365a
            r10 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.d(r9, r10)
            int r9 = r0 << 3
            r10 = r9 & 112(0x70, float:1.57E-43)
            r10 = r10 | 6
            r0 = r9 & 896(0x380, float:1.256E-42)
            r10 = r10 | r0
            r9 = r9 & 7168(0x1c00, float:1.0045E-41)
            r6 = r10 | r9
            r2 = r7
            r3 = r8
            a(r1, r2, r3, r4, r5, r6)
            r8 = r2
            r9 = r3
            r10 = r4
        L7b:
            z0.S0 r0 = r5.a0()
            if (r0 == 0) goto L88
            Sb.c1 r7 = new Sb.c1
            r7.<init>(r8, r9, r10, r11, r12)
            r0.f85921d = r7
        L88:
            return
    }

    public static final void d(java.util.List<com.apple.android.music.mediaapi.models.Error> r4, p308oi.a<kotlin.Unit> r5, p506z0.InterfaceC6988n r6, int r7, int r8) {
            r0 = 519598621(0x1ef8721d, float:2.6305218E-20)
            z0.q r6 = r6.i(r0)
            r0 = r7 & 6
            if (r0 != 0) goto L16
            boolean r0 = r6.C(r4)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r7
            goto L17
        L16:
            r0 = r7
        L17:
            r1 = r8 & 2
            if (r1 == 0) goto L1e
            r0 = r0 | 48
            goto L2e
        L1e:
            r2 = r7 & 48
            if (r2 != 0) goto L2e
            boolean r2 = r6.C(r5)
            if (r2 == 0) goto L2b
            r2 = 32
            goto L2d
        L2b:
            r2 = 16
        L2d:
            r0 = r0 | r2
        L2e:
            r2 = r0 & 19
            r3 = 18
            if (r2 != r3) goto L3f
            boolean r2 = r6.j()
            if (r2 != 0) goto L3b
            goto L3f
        L3b:
            r6.I()
            goto L56
        L3f:
            if (r1 == 0) goto L42
            r5 = 0
        L42:
            O0.i$a r1 = O0.i.a.f14365a
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.d(r1, r2)
            int r0 = r0 << 3
            r2 = r0 & 112(0x70, float:1.57E-43)
            r2 = r2 | 6
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | r2
            b(r1, r4, r5, r6, r0)
        L56:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L63
            Sb.b1 r0 = new Sb.b1
            r0.<init>(r4, r5, r7, r8)
            r6.f85921d = r0
        L63:
            return
    }
}
