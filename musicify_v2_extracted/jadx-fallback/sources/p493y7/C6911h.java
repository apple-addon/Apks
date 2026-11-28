package p493y7;

/* JADX INFO: renamed from: y7.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6911h {
    public static final void a(O0.i.a r17, D7.n r18, D7.u r19, Sb.C2332z5 r20, boolean r21, boolean r22, p506z0.InterfaceC6988n r23, int r24) {
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r0 = -1596565397(0xffffffffa0d6586b, float:-3.631152E-19)
            r1 = r23
            z0.q r14 = r1.i(r0)
            r0 = r24 | 6
            boolean r1 = r14.O(r2)
            if (r1 == 0) goto L1e
            r1 = 32
            goto L20
        L1e:
            r1 = 16
        L20:
            r0 = r0 | r1
            boolean r1 = r14.O(r3)
            if (r1 == 0) goto L2a
            r1 = 256(0x100, float:3.59E-43)
            goto L2c
        L2a:
            r1 = 128(0x80, float:1.8E-43)
        L2c:
            r0 = r0 | r1
            boolean r1 = r14.O(r4)
            if (r1 == 0) goto L36
            r1 = 2048(0x800, float:2.87E-42)
            goto L38
        L36:
            r1 = 1024(0x400, float:1.435E-42)
        L38:
            r0 = r0 | r1
            boolean r1 = r14.c(r5)
            if (r1 == 0) goto L42
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L44
        L42:
            r1 = 8192(0x2000, float:1.148E-41)
        L44:
            r0 = r0 | r1
            boolean r1 = r14.c(r6)
            if (r1 == 0) goto L4e
            r1 = 131072(0x20000, float:1.83671E-40)
            goto L50
        L4e:
            r1 = 65536(0x10000, float:9.1835E-41)
        L50:
            r0 = r0 | r1
            r1 = 74899(0x12493, float:1.04956E-40)
            r0 = r0 & r1
            r1 = 74898(0x12492, float:1.04954E-40)
            if (r0 != r1) goto L68
            boolean r0 = r14.j()
            if (r0 != 0) goto L61
            goto L68
        L61:
            r14.I()
            r1 = r17
            goto L16a
        L68:
            O0.i$a r7 = O0.i.a.f14365a
            boolean r0 = r3 instanceof D7.u.a
            if (r0 == 0) goto L74
            r0 = r3
            D7.u$a r0 = (D7.u.a) r0
            boolean r0 = r0.f2749d
            goto L7d
        L74:
            D7.u$b r0 = D7.u.b.f2752a
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L17e
            r0 = 0
        L7d:
            float r8 = p493y7.G.f84918m
            float r13 = com.apple.android.music.utils.ExtensionsKt.h(r8, r14)
            z0.E1 r8 = Rb.n.f17008c
            java.lang.Object r8 = r14.y(r8)
            bc.l r8 = (p036bc.l) r8
            float r8 = r8.f35817b
            r10 = 0
            r11 = 0
            r9 = 0
            r12 = 14
            O0.i r8 = S.O0.j(r7, r8, r9, r10, r11, r12)
            java.lang.String r9 = "<this>"
            kotlin.jvm.internal.l.g(r8, r9)
            com.apple.android.music.utils.d0 r9 = new com.apple.android.music.utils.d0
            r9.<init>()
            O0.i r8 = p252m1.O.a(r8, r9)
            O0.e$b r9 = O0.c.a.f14349k
            S.e$k r10 = S.C2057e.f18731a
            r11 = 48
            S.a1 r9 = S.Y0.a(r10, r9, r14, r11)
            long r10 = r14.f86140T
            int r10 = java.lang.Long.hashCode(r10)
            z0.J0 r11 = r14.T()
            O0.i r8 = O0.h.c(r8, r14)
            o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
            r12.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            r14.G()
            boolean r15 = r14.f86139S
            if (r15 == 0) goto Lce
            r14.H(r12)
            goto Ld1
        Lce:
            r14.r()
        Ld1:
            o1.g$a$c r15 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r15, r14)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r9, r14)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r11 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r10, r11)
            o1.g$a$a r10 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r10)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r1, r14)
            O0.i r8 = S.C2062f1.s(r7, r13)
            O0.e r13 = O0.c.a.f14342d
            r3 = 0
            m1.a0 r13 = S.C2076l.d(r13, r3)
            r3 = r7
            long r6 = r14.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r14.T()
            O0.i r8 = O0.h.c(r8, r14)
            r14.G()
            r23 = r3
            boolean r3 = r14.f86139S
            if (r3 == 0) goto L115
            r14.H(r12)
            goto L118
        L115:
            r14.r()
        L118:
            p506z0.H1.c(r13, r15, r14)
            p506z0.H1.c(r7, r9, r14)
            J3.C1366x.f(r6, r14, r11, r14, r10)
            p506z0.H1.c(r8, r1, r14)
            if (r22 == 0) goto L13c
            r0 = -1786004887(0xffffffff958bba69, float:-5.6435756E-26)
            r14.P(r0)
            bc.s r0 = r4.f20615e
            long r0 = r0.a(r5)
            r3 = 0
            Sb.M0.a(r0, r14, r3)
            r14.Y(r3)
            r3 = r23
            goto L162
        L13c:
            r1 = -1785901440(0xffffffff958d4e80, float:-5.70733E-26)
            r14.P(r1)
            boolean r1 = r2.f2719i
            Sb.A3 r9 = Sb.C2330z3.d(r1, r0)
            bc.s r0 = r4.f20616f
            long r10 = r0.a(r5)
            bc.s r0 = r4.f20616f
            long r12 = r0.a(r5)
            r7 = 0
            r8 = 0
            r15 = 0
            r16 = 3
            r3 = r23
            Sb.C2330z3.c(r7, r8, r9, r10, r12, r14, r15, r16)
            r0 = 0
            r14.Y(r0)
        L162:
            r0 = 1
            r14.Y(r0)
            r14.Y(r0)
            r1 = r3
        L16a:
            z0.S0 r8 = r14.a0()
            if (r8 == 0) goto L17d
            y7.d r0 = new y7.d
            r3 = r19
            r6 = r22
            r7 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L17d:
            return
        L17e:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }

    public static final void b(O0.i r25, D7.u r26, p493y7.Q r27, p493y7.P r28, D7.h r29, Sb.C2332z5 r30, Sb.B5 r31, Sb.A5 r32, p308oi.l r33, p506z0.InterfaceC6988n r34, int r35) {
            r2 = r26
            r8 = r27
            r11 = r28
            r5 = r29
            r6 = r30
            r0 = r31
            r1 = r32
            r7 = r33
            java.lang.String r3 = "state"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "item"
            kotlin.jvm.internal.l.g(r5, r3)
            java.lang.String r3 = "colors"
            kotlin.jvm.internal.l.g(r6, r3)
            java.lang.String r3 = "layoutSpec"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "divider"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "onEvent"
            kotlin.jvm.internal.l.g(r7, r3)
            r3 = 571168651(0x220b578b, float:1.8884358E-18)
            r4 = r34
            z0.q r15 = r4.i(r3)
            r9 = r25
            boolean r3 = r15.O(r9)
            if (r3 == 0) goto L41
            r3 = 4
            goto L42
        L41:
            r3 = 2
        L42:
            r3 = r35 | r3
            boolean r4 = r15.O(r2)
            if (r4 == 0) goto L4d
            r4 = 32
            goto L4f
        L4d:
            r4 = 16
        L4f:
            r3 = r3 | r4
            boolean r4 = r15.O(r8)
            if (r4 == 0) goto L59
            r4 = 256(0x100, float:3.59E-43)
            goto L5b
        L59:
            r4 = 128(0x80, float:1.8E-43)
        L5b:
            r3 = r3 | r4
            boolean r4 = r15.O(r11)
            if (r4 == 0) goto L65
            r4 = 2048(0x800, float:2.87E-42)
            goto L67
        L65:
            r4 = 1024(0x400, float:1.435E-42)
        L67:
            r3 = r3 | r4
            boolean r4 = r15.O(r5)
            if (r4 == 0) goto L71
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L73
        L71:
            r4 = 8192(0x2000, float:1.148E-41)
        L73:
            r3 = r3 | r4
            boolean r4 = r15.O(r6)
            if (r4 == 0) goto L7d
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L7f
        L7d:
            r4 = 65536(0x10000, float:9.1835E-41)
        L7f:
            r3 = r3 | r4
            boolean r4 = r15.O(r0)
            if (r4 == 0) goto L89
            r4 = 1048576(0x100000, float:1.469368E-39)
            goto L8b
        L89:
            r4 = 524288(0x80000, float:7.34684E-40)
        L8b:
            r3 = r3 | r4
            boolean r4 = r15.O(r1)
            if (r4 == 0) goto L95
            r4 = 8388608(0x800000, float:1.1754944E-38)
            goto L97
        L95:
            r4 = 4194304(0x400000, float:5.877472E-39)
        L97:
            r3 = r3 | r4
            boolean r4 = r15.C(r7)
            if (r4 == 0) goto La1
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            goto La3
        La1:
            r4 = 33554432(0x2000000, float:9.403955E-38)
        La3:
            r3 = r3 | r4
            r4 = 38347923(0x2492493, float:1.4777644E-37)
            r4 = r4 & r3
            r10 = 38347922(0x2492492, float:1.4777643E-37)
            if (r4 != r10) goto Lbb
            boolean r4 = r15.j()
            if (r4 != 0) goto Lb4
            goto Lbb
        Lb4:
            r15.I()
            r21 = r15
            goto L183
        Lbb:
            boolean r4 = r11.f84938a
            r10 = 1
            r4 = r4 ^ r10
            D7.t r12 = r5.f2694d
            boolean r12 = r12 instanceof D7.t.a
            r13 = r3
            D7.n r3 = r5.f2693c
            if (r12 == 0) goto Lcd
            y7.a r14 = p493y7.EnumC6904a.Playlist
        Lca:
            r17 = r14
            goto Lde
        Lcd:
            java.lang.String r14 = r3.f2714d
            if (r14 == 0) goto Ldb
            int r14 = r14.length()
            if (r14 != 0) goto Ld8
            goto Ldb
        Ld8:
            y7.a r14 = p493y7.EnumC6904a.AlbumMultiArtist
            goto Lca
        Ldb:
            y7.a r14 = p493y7.EnumC6904a.AlbumOneArtist
            goto Lca
        Lde:
            r14 = 6
            Sb.B5$a r14 = Sb.B5.b.a(r15, r14)
            r16 = r13 & 14
            int r0 = r13 >> 3
            r10 = r0 & 896(0x380, float:1.256E-42)
            r10 = r16 | r10
            r1 = r0 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r10
            r10 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r0
            r1 = r1 | r10
            int r10 = r13 >> 9
            r13 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r13
            r16 = r1 | r10
            y7.F r10 = r8.f84941a
            r1 = r12
            r12 = r5
            r5 = r1
            r13 = r6
            r6 = r14
            r1 = 1
            r14 = r7
            O0.i r16 = p493y7.E.f(r9, r10, r11, r12, r13, r14, r15, r16)
            float r9 = r17.a()
            Sb.J5 r7 = r8.f84943c
            long r11 = r13.a(r7)
            float r7 = p493y7.G.f84907a
            if (r5 == 0) goto L118
            float r5 = p493y7.G.f84910d
            goto L11a
        L118:
            float r5 = p493y7.G.f84909c
        L11a:
            boolean r7 = com.apple.android.music.utils.ExtensionsKt.n(r15)
            if (r7 == 0) goto L123
            float r7 = p493y7.G.f84912f
            float r5 = r5 + r7
        L123:
            r14 = r5
            r5 = r0
            y7.e r0 = new y7.e
            boolean r7 = r8.f84942b
            r23 = r13
            r13 = r1
            r1 = r17
            r17 = r5
            r5 = r23
            r23 = r6
            r6 = r4
            r4 = r2
            r2 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r24 = r6
            r6 = r5
            r5 = r24
            r1 = 1394071516(0x5317d7dc, float:6.521616E11)
            H0.h r18 = H0.i.c(r1, r13, r0, r15)
            y7.f r0 = new y7.f
            r1 = r23
            r0.<init>(r3, r6, r5, r1)
            r1 = -2030074181(0xffffffff86ff86bb, float:-9.611831E-35)
            H0.h r19 = H0.i.c(r1, r13, r0, r15)
            y7.g r0 = new y7.g
            r2 = r26
            r1 = r29
            r7 = r33
            r4 = r6
            r3 = r10
            r6 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r6 = r4
            r1 = -1159252582(0xffffffffbae7359a, float:-0.0017639876)
            H0.h r20 = H0.i.c(r1, r13, r0, r15)
            r0 = 3670016(0x380000, float:5.142788E-39)
            r0 = r17 & r0
            r1 = 918552576(0x36c00000, float:5.722046E-6)
            r22 = r0 | r1
            r21 = r15
            r15 = r14
            long r13 = r6.f20619i
            r10 = r9
            r9 = r16
            r16 = 0
            r17 = r32
            Sb.I5.a(r9, r10, r11, r13, r15, r16, r17, r18, r19, r20, r21, r22)
        L183:
            z0.S0 r11 = r21.a0()
            if (r11 == 0) goto L1a1
            y7.c r0 = new y7.c
            r1 = r25
            r2 = r26
            r4 = r28
            r5 = r29
            r7 = r31
            r9 = r33
            r10 = r35
            r3 = r8
            r8 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L1a1:
            return
    }
}
