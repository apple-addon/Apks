package p322pc;

/* JADX INFO: renamed from: pc.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5717v {
    public static final void a(p263mc.InterfaceC5482a r17, p506z0.InterfaceC6988n r18, int r19) {
            r0 = r17
            r1 = r19
            float r2 = p302oc.b.f67355z
            java.lang.String r3 = "entity"
            kotlin.jvm.internal.l.g(r0, r3)
            r3 = -892900821(0xffffffffcac76a2b, float:-6534421.5)
            r4 = r18
            z0.q r8 = r4.i(r3)
            r3 = r1 & 6
            r4 = 4
            r5 = 2
            if (r3 != 0) goto L2e
            r3 = r1 & 8
            if (r3 != 0) goto L23
            boolean r3 = r8.O(r0)
            goto L27
        L23:
            boolean r3 = r8.C(r0)
        L27:
            if (r3 == 0) goto L2b
            r3 = r4
            goto L2c
        L2b:
            r3 = r5
        L2c:
            r3 = r3 | r1
            goto L2f
        L2e:
            r3 = r1
        L2f:
            r6 = r1 & 48
            if (r6 != 0) goto L3f
            boolean r6 = r8.d(r2)
            if (r6 == 0) goto L3c
            r6 = 32
            goto L3e
        L3c:
            r6 = 16
        L3e:
            r3 = r3 | r6
        L3f:
            r6 = r3 & 19
            r7 = 18
            if (r6 != r7) goto L51
            boolean r6 = r8.j()
            if (r6 != 0) goto L4c
            goto L51
        L4c:
            r8.I()
            goto L19e
        L51:
            z0.E1 r6 = X2.j.f25517b
            java.lang.Object r6 = r8.y(r6)
            android.content.Context r6 = (android.content.Context) r6
            android.content.res.Resources r6 = r6.getResources()
            android.content.res.Configuration r6 = r6.getConfiguration()
            float r6 = r6.fontScale
            z0.E1 r7 = X2.j.f25516a
            java.lang.Object r7 = r8.y(r7)
            O1.h r7 = (O1.h) r7
            long r9 = r7.f14399a
            float r7 = O1.h.c(r9)
            float r9 = p302oc.b.f67340i
            int r7 = O1.f.a(r7, r9)
            r9 = 0
            r10 = 1
            if (r7 > 0) goto L7d
            r7 = r10
            goto L7e
        L7d:
            r7 = r9
        L7e:
            double r11 = (double) r6
            r13 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            int r13 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r13 < 0) goto L88
            if (r7 == 0) goto L88
            goto L9a
        L88:
            r13 = 4607857958744122982(0x3ff2666666666666, double:1.15)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 <= 0) goto L96
            if (r7 == 0) goto L96
            float r2 = p302oc.b.f67353x
            goto L9a
        L96:
            if (r11 <= 0) goto L9a
            float r2 = p302oc.b.f67354y
        L9a:
            mc.O r7 = p263mc.O.f65263a
            r7.getClass()
            Qj.l0 r7 = p263mc.O.f65274m
            z0.t0 r7 = C4.f.c(r7, r8)
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto Lb9
            boolean r7 = r0.isActive()
            if (r7 == 0) goto Lb9
            r7 = r10
            goto Lba
        Lb9:
            r7 = r9
        Lba:
            boolean r11 = r0 instanceof p263mc.F
            r12 = 0
            if (r11 == 0) goto Lc3
            r13 = r0
            mc.F r13 = (p263mc.F) r13
            goto Lc4
        Lc3:
            r13 = r12
        Lc4:
            if (r13 == 0) goto Lc9
            java.lang.Integer r13 = r13.f65221h
            goto Lca
        Lc9:
            r13 = r12
        Lca:
            if (r13 == 0) goto Ld5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            boolean r5 = r13.equals(r5)
            goto Ld6
        Ld5:
            r5 = r9
        Ld6:
            if (r13 == 0) goto Le1
            java.lang.Integer r14 = java.lang.Integer.valueOf(r10)
            boolean r14 = r13.equals(r14)
            goto Le2
        Le1:
            r14 = r9
        Le2:
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 == 0) goto L10f
            r3 = 1614067478(0x6034b716, float:5.2087604E19)
            r8.P(r3)
            r3 = -779216779(0xffffffffd18e1875, float:-7.628696E10)
            r8.P(r3)
            java.lang.Object r3 = r8.A()
            if (r3 != r15) goto L101
            Sa.i r3 = new Sa.i
            r4 = 5
            r3.<init>(r4)
            r8.t(r3)
        L101:
            oi.a r3 = (p308oi.a) r3
            r8.Y(r9)
            Y2.e r3 = E1.C1059s.c(r3, r8)
            r8.Y(r9)
            goto L175
        L10f:
            if (r13 == 0) goto L136
            if (r14 != 0) goto L136
            if (r5 == 0) goto L116
            goto L136
        L116:
            r3 = 1614507182(0x603b6cae, float:5.4021443E19)
            r8.P(r3)
            r8.Y(r9)
            r3 = r0
            mc.F r3 = (p263mc.F) r3
            if (r11 == 0) goto L126
            r4 = r3
            goto L127
        L126:
            r4 = r12
        L127:
            if (r4 == 0) goto L12b
            java.lang.String r12 = r4.f65222i
        L12b:
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f65217d
            android.content.Intent r3 = p263mc.O.e(r3, r12)
            a3.m r3 = p005a3.n.a(r3)
            goto L175
        L136:
            r7 = 1614295917(0x6038336d, float:5.309229E19)
            r8.P(r7)
            r7 = -779209410(0xffffffffd18e353e, float:-7.634733E10)
            r8.P(r7)
            r7 = r3 & 14
            if (r7 == r4) goto L153
            r3 = r3 & 8
            if (r3 == 0) goto L151
            boolean r3 = r8.C(r0)
            if (r3 == 0) goto L151
            goto L153
        L151:
            r3 = r9
            goto L154
        L153:
            r3 = r10
        L154:
            boolean r4 = r8.c(r5)
            r3 = r3 | r4
            java.lang.Object r4 = r8.A()
            if (r3 != 0) goto L161
            if (r4 != r15) goto L169
        L161:
            pc.p r4 = new pc.p
            r4.<init>(r0, r5)
            r8.t(r4)
        L169:
            oi.a r4 = (p308oi.a) r4
            r8.Y(r9)
            Y2.e r3 = E1.C1059s.c(r4, r8)
            r8.Y(r9)
        L175:
            X2.s$a r4 = X2.s.a.f25535a
            X2.s r4 = p135g3.B.c(r4)
            X2.s r11 = p135g3.B.g(r4)
            float r12 = p302oc.b.f67343m
            r13 = 0
            r15 = 0
            r16 = 10
            r14 = r12
            X2.s r4 = p135g3.t.d(r11, r12, r13, r14, r15, r16)
            pc.u r5 = new pc.u
            r5.<init>(r3, r2, r0, r6)
            r2 = -46727609(0xfffffffffd36fe47, float:-1.5202486E37)
            H0.h r7 = H0.i.c(r2, r10, r5, r8)
            r5 = 0
            r6 = 0
            r9 = 3072(0xc00, float:4.305E-42)
            r10 = 6
            p135g3.y.a(r4, r5, r6, r7, r8, r9, r10)
        L19e:
            z0.S0 r2 = r8.a0()
            if (r2 == 0) goto L1ab
            pc.q r3 = new pc.q
            r3.<init>(r0, r1)
            r2.f85921d = r3
        L1ab:
            return
    }
}
