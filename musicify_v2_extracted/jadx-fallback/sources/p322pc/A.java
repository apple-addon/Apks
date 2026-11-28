package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A {
    public static final void a(p263mc.InterfaceC5482a r16, float r17, boolean r18, p506z0.InterfaceC6988n r19, int r20) {
            r3 = r16
            r1 = r17
            r2 = r18
            r6 = r20
            r0 = -1799330489(0xffffffff94c06547, float:-1.9426992E-26)
            r4 = r19
            z0.q r11 = r4.i(r0)
            r0 = r6 & 6
            r4 = 4
            r5 = 2
            if (r0 != 0) goto L2b
            r0 = r6 & 8
            if (r0 != 0) goto L20
            boolean r0 = r11.O(r3)
            goto L24
        L20:
            boolean r0 = r11.C(r3)
        L24:
            if (r0 == 0) goto L28
            r0 = r4
            goto L29
        L28:
            r0 = r5
        L29:
            r0 = r0 | r6
            goto L2c
        L2b:
            r0 = r6
        L2c:
            r7 = r6 & 48
            if (r7 != 0) goto L3c
            boolean r7 = r11.d(r1)
            if (r7 == 0) goto L39
            r7 = 32
            goto L3b
        L39:
            r7 = 16
        L3b:
            r0 = r0 | r7
        L3c:
            r7 = r6 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L4c
            boolean r7 = r11.c(r2)
            if (r7 == 0) goto L49
            r7 = 256(0x100, float:3.59E-43)
            goto L4b
        L49:
            r7 = 128(0x80, float:1.8E-43)
        L4b:
            r0 = r0 | r7
        L4c:
            r7 = r0 & 147(0x93, float:2.06E-43)
            r8 = 146(0x92, float:2.05E-43)
            if (r7 != r8) goto L5e
            boolean r7 = r11.j()
            if (r7 != 0) goto L59
            goto L5e
        L59:
            r11.I()
            goto L196
        L5e:
            mc.O r7 = p263mc.O.f65263a
            r7.getClass()
            Qj.l0 r7 = p263mc.O.f65274m
            z0.t0 r7 = C4.f.c(r7, r11)
            z0.E1 r8 = X2.j.f25517b
            java.lang.Object r8 = r11.y(r8)
            android.content.Context r8 = (android.content.Context) r8
            android.content.res.Resources r8 = r8.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            float r8 = r8.fontScale
            r14 = 0
            if (r3 == 0) goto L18a
            r9 = 453239836(0x1b03e41c, float:1.0909772E-22)
            r11.P(r9)
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r9 = 1
            if (r7 == 0) goto L99
            boolean r7 = r3.isActive()
            if (r7 == 0) goto L99
            r7 = r9
            goto L9a
        L99:
            r7 = r14
        L9a:
            boolean r10 = r3 instanceof p263mc.F
            if (r10 == 0) goto La2
            r13 = r3
            mc.F r13 = (p263mc.F) r13
            goto La3
        La2:
            r13 = 0
        La3:
            if (r13 == 0) goto La8
            java.lang.Integer r13 = r13.f65221h
            goto La9
        La8:
            r13 = 0
        La9:
            if (r13 == 0) goto Lb4
            java.lang.Integer r15 = java.lang.Integer.valueOf(r5)
            boolean r15 = r13.equals(r15)
            goto Lb5
        Lb4:
            r15 = r14
        Lb5:
            if (r13 == 0) goto Lc0
            java.lang.Integer r12 = java.lang.Integer.valueOf(r9)
            boolean r12 = r13.equals(r12)
            goto Lc1
        Lc0:
            r12 = r14
        Lc1:
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 == 0) goto Lee
            r0 = 453440592(0x1b06f450, float:1.1163162E-22)
            r11.P(r0)
            r0 = -1925034893(0xffffffff8d424c73, float:-5.987289E-31)
            r11.P(r0)
            java.lang.Object r0 = r11.A()
            if (r0 != r9) goto Le0
            L0.m r0 = new L0.m
            r4 = 7
            r0.<init>(r4)
            r11.t(r0)
        Le0:
            oi.a r0 = (p308oi.a) r0
            r11.Y(r14)
            Y2.e r0 = E1.C1059s.c(r0, r11)
            r11.Y(r14)
            goto L156
        Lee:
            if (r13 == 0) goto L117
            if (r12 != 0) goto L117
            if (r15 == 0) goto Lf5
            goto L117
        Lf5:
            r0 = 453898493(0x1b0df0fd, float:1.1741114E-22)
            r11.P(r0)
            r11.Y(r14)
            r0 = r3
            mc.F r0 = (p263mc.F) r0
            if (r10 == 0) goto L105
            r4 = r0
            goto L106
        L105:
            r4 = 0
        L106:
            if (r4 == 0) goto L10b
            java.lang.String r12 = r4.f65222i
            goto L10c
        L10b:
            r12 = 0
        L10c:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f65217d
            android.content.Intent r0 = p263mc.O.e(r0, r12)
            a3.m r0 = p005a3.n.a(r0)
            goto L156
        L117:
            r7 = 453677959(0x1b0a9387, float:1.1462761E-22)
            r11.P(r7)
            r7 = -1925027236(0xffffffff8d426a5c, float:-5.990889E-31)
            r11.P(r7)
            r7 = r0 & 14
            if (r7 == r4) goto L134
            r0 = r0 & 8
            if (r0 == 0) goto L132
            boolean r0 = r11.C(r3)
            if (r0 == 0) goto L132
            goto L134
        L132:
            r0 = r14
            goto L135
        L134:
            r0 = 1
        L135:
            boolean r4 = r11.c(r15)
            r0 = r0 | r4
            java.lang.Object r4 = r11.A()
            if (r0 != 0) goto L142
            if (r4 != r9) goto L14a
        L142:
            pc.w r4 = new pc.w
            r4.<init>(r3, r15)
            r11.t(r4)
        L14a:
            oi.a r4 = (p308oi.a) r4
            r11.Y(r14)
            Y2.e r0 = E1.C1059s.c(r4, r11)
            r11.Y(r14)
        L156:
            X2.s$a r4 = X2.s.a.f25535a
            float r7 = p302oc.b.f67343m
            float r5 = (float) r5
            float r5 = r5 * r7
            float r5 = r5 + r1
            X2.s r4 = p135g3.B.f(r4, r5)
            X2.s r4 = p135g3.t.b(r4, r7)
            float r5 = p302oc.b.f67342k
            X2.s r4 = Z2.H.a(r4, r5)
            X2.s r7 = G4.L.b(r4, r0)
            pc.z r0 = new pc.z
            r4 = r8
            r5 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            r4 = 701371606(0x29ce14d6, float:9.151852E-14)
            r5 = 1
            H0.h r10 = H0.i.c(r4, r5, r0, r11)
            r8 = 0
            r9 = 0
            r12 = 3072(0xc00, float:4.305E-42)
            r13 = 6
            p135g3.j.a(r7, r8, r9, r10, r11, r12, r13)
            r11.Y(r14)
            goto L196
        L18a:
            r0 = 456818693(0x1b3a8005, float:1.5426925E-22)
            r11.P(r0)
            p322pc.C5709m.a(r11, r14)
            r11.Y(r14)
        L196:
            z0.S0 r0 = r11.a0()
            if (r0 == 0) goto L1a3
            pc.x r4 = new pc.x
            r4.<init>(r3, r1, r2, r6)
            r0.f85921d = r4
        L1a3:
            return
    }
}
