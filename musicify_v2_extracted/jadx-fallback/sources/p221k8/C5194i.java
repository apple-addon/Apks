package p221k8;

/* JADX INFO: renamed from: k8.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5194i {
    public static final void a(com.apple.android.music.concerts.c r20, p308oi.q r21, p308oi.q r22, java.lang.Object r23, p506z0.InterfaceC6988n r24, int r25) {
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            java.lang.String r0 = "uiState"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "onLockupClicked"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "onLockupLongClicked"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 1757154581(0x68bc0d15, float:7.10437E24)
            r5 = r24
            z0.q r14 = r5.i(r0)
            boolean r0 = r14.O(r1)
            r5 = 2
            if (r0 == 0) goto L29
            r0 = 4
            goto L2a
        L29:
            r0 = r5
        L2a:
            r0 = r25 | r0
            boolean r7 = r14.C(r2)
            if (r7 == 0) goto L35
            r7 = 32
            goto L37
        L35:
            r7 = 16
        L37:
            r0 = r0 | r7
            boolean r7 = r14.C(r3)
            if (r7 == 0) goto L41
            r7 = 256(0x100, float:3.59E-43)
            goto L43
        L41:
            r7 = 128(0x80, float:1.8E-43)
        L43:
            r0 = r0 | r7
            boolean r7 = r14.C(r4)
            if (r7 == 0) goto L4d
            r7 = 2048(0x800, float:2.87E-42)
            goto L4f
        L4d:
            r7 = 1024(0x400, float:1.435E-42)
        L4f:
            r0 = r0 | r7
            r7 = r0 & 1171(0x493, float:1.641E-42)
            r10 = 1170(0x492, float:1.64E-42)
            if (r7 != r10) goto L62
            boolean r7 = r14.j()
            if (r7 != 0) goto L5d
            goto L62
        L5d:
            r14.I()
            goto L1b1
        L62:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            r10 = -1178125418(0xffffffffb9c73b96, float:-3.8000633E-4)
            r14.P(r10)
            boolean r10 = r14.C(r4)
            java.lang.Object r11 = r14.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != 0) goto L78
            if (r11 != r12) goto L82
        L78:
            b9.m r11 = new b9.m
            r10 = 8
            r11.<init>(r4, r10)
            r14.t(r11)
        L82:
            oi.l r11 = (p308oi.l) r11
            r10 = 0
            r14.Y(r10)
            p506z0.V.c(r7, r11, r14)
            O0.i$a r7 = O0.i.a.f14365a
            O0.e r11 = O0.c.a.f14339a
            m1.a0 r11 = S.C2076l.d(r11, r10)
            long r8 = r14.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r14.T()
            O0.i r15 = O0.h.c(r7, r14)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r14.G()
            boolean r6 = r14.f86139S
            if (r6 == 0) goto Lb3
            r14.H(r13)
            goto Lb6
        Lb3:
            r14.r()
        Lb6:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r11, r6, r14)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r6, r14)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r6, r8)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r6)
            o1.g$a$d r6 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r15, r6, r14)
            mh.w r6 = Gj.f.m(r14)
            boolean r8 = r1 instanceof com.apple.android.music.concerts.c.b
            r9 = 1
            r11 = 0
            if (r8 == 0) goto Led
            r0 = -2142030107(0xffffffff805336e5, float:-7.642039E-39)
            r14.P(r0)
            Sb.E1.a(r11, r14, r10, r9)
            r14.Y(r10)
        Le9:
            r19 = r6
            goto L19e
        Led:
            boolean r8 = r1 instanceof com.apple.android.music.concerts.c.a
            if (r8 == 0) goto L103
            r0 = -2141923591(0xffffffff8054d6f9, float:-7.7913E-39)
            r14.P(r0)
            r0 = r1
            com.apple.android.music.concerts.c$a r0 = (com.apple.android.music.concerts.c.a) r0
            java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f42875a
            Sb.C2189f1.d(r0, r11, r14, r10, r5)
            r14.Y(r10)
            goto Le9
        L103:
            boolean r5 = r1 instanceof com.apple.android.music.concerts.c.C0512c
            if (r5 == 0) goto L1c1
            r5 = -2141699399(0xffffffff805842b9, float:-8.105459E-39)
            r14.P(r5)
            r5 = 3
            U.L r8 = U.O.a(r10, r14, r5)
            Sb.v r11 = Sb.C2298v.f20504a
            r11.getClass()
            r11 = 0
            r13 = 384(0x180, float:5.38E-43)
            S.T0 r5 = Sb.C2298v.e(r10, r11, r14, r13, r5)
            r13 = 6
            O0.i r7 = Gj.f.k(r7, r6, r11, r13)
            java.lang.String r11 = "artist_concert_room_screen"
            O0.i r7 = com.apple.android.music.utils.ExtensionsKt.b(r7, r11, r14)
            float r11 = p221k8.C5197j.f62388a
            float r13 = r5.f18671c
            float r13 = r13 + r11
            z0.E1 r11 = Rb.n.f17008c
            java.lang.Object r15 = r14.y(r11)
            bc.l r15 = (p036bc.l) r15
            float r15 = r15.f35817b
            java.lang.Object r11 = r14.y(r11)
            bc.l r11 = (p036bc.l) r11
            float r11 = r11.f35817b
            r18 = r7
            S.T0 r7 = new S.T0
            float r5 = r5.f18673e
            r7.<init>(r15, r13, r11, r5)
            r5 = -1731620574(0xffffffff98c99122, float:-5.210383E-24)
            r14.P(r5)
            r5 = r0 & 14
            r11 = 4
            if (r5 == r11) goto L156
            r5 = r10
            goto L157
        L156:
            r5 = r9
        L157:
            r11 = r0 & 112(0x70, float:1.57E-43)
            r13 = 32
            if (r11 != r13) goto L15f
            r11 = r9
            goto L160
        L15f:
            r11 = r10
        L160:
            r5 = r5 | r11
            r0 = r0 & 896(0x380, float:1.256E-42)
            r13 = 256(0x100, float:3.59E-43)
            if (r0 != r13) goto L169
            r0 = r9
            goto L16a
        L169:
            r0 = r10
        L16a:
            r0 = r0 | r5
            java.lang.Object r5 = r14.A()
            if (r0 != 0) goto L173
            if (r5 != r12) goto L17c
        L173:
            com.apple.android.music.collection.mediaapi.viewmodel.B r5 = new com.apple.android.music.collection.mediaapi.viewmodel.B
            r0 = 1
            r5.<init>(r1, r2, r3, r0)
            r14.t(r5)
        L17c:
            r13 = r5
            oi.l r13 = (p308oi.l) r13
            r14.Y(r10)
            r11 = 0
            r12 = 0
            r0 = r6
            r6 = r8
            r8 = 0
            r5 = r9
            r9 = 0
            r15 = r10
            r10 = 0
            r16 = r15
            r15 = 0
            r17 = r16
            r16 = 504(0x1f8, float:7.06E-43)
            r19 = r0
            r0 = r17
            r5 = r18
            U.C2403c.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r14.Y(r0)
        L19e:
            z0.E1 r0 = Rb.n.f17007b
            r5 = r19
            z0.P0 r0 = r0.b(r5)
            H0.h r5 = p221k8.C5200k.f62401b
            r6 = 56
            p506z0.F.a(r0, r5, r14, r6)
            r5 = 1
            r14.Y(r5)
        L1b1:
            z0.S0 r6 = r14.a0()
            if (r6 == 0) goto L1c0
            k8.d r0 = new k8.d
            r5 = r25
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L1c0:
            return
        L1c1:
            r0 = r10
            r1 = -1731664229(0xffffffff98c8e69b, float:-5.193164E-24)
            ai.n r0 = J3.A.a(r1, r14, r0)
            throw r0
    }
}
