package p453w7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f80492a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            java.lang.Class<w7.i0$a> r0 = w7.i0.a.class
            java.lang.reflect.Method r0 = r0.getEnclosingMethod()
            if (r0 == 0) goto Lb
            r0.getName()
        Lb:
            return
    }

    public static final void a(O0.i r18, p277n7.a.C0776a r19, boolean r20, p308oi.a r21, p506z0.InterfaceC6988n r22, int r23) {
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            java.lang.String r0 = "modifier"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "onClickCamera"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 1472374915(0x57c2a883, float:4.28058E14)
            r5 = r22
            z0.q r10 = r5.i(r0)
            boolean r0 = r10.O(r1)
            if (r0 == 0) goto L23
            r0 = 4
            goto L24
        L23:
            r0 = 2
        L24:
            r0 = r23 | r0
            boolean r5 = r10.C(r2)
            if (r5 == 0) goto L2f
            r5 = 32
            goto L31
        L2f:
            r5 = 16
        L31:
            r0 = r0 | r5
            boolean r5 = r10.c(r3)
            if (r5 == 0) goto L3b
            r5 = 256(0x100, float:3.59E-43)
            goto L3d
        L3b:
            r5 = 128(0x80, float:1.8E-43)
        L3d:
            r0 = r0 | r5
            boolean r5 = r10.C(r4)
            r13 = 2048(0x800, float:2.87E-42)
            if (r5 == 0) goto L48
            r5 = r13
            goto L4a
        L48:
            r5 = 1024(0x400, float:1.435E-42)
        L4a:
            r0 = r0 | r5
            r5 = r0 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            if (r5 != r6) goto L5d
            boolean r5 = r10.j()
            if (r5 != 0) goto L58
            goto L5d
        L58:
            r10.I()
            goto L171
        L5d:
            z0.E1 r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r5 = r10.y(r5)
            android.content.Context r5 = (android.content.Context) r5
            O0.i$a r14 = O0.i.a.f14365a
            O0.e r6 = O0.c.a.f14339a
            r15 = 0
            m1.a0 r6 = S.C2076l.d(r6, r15)
            long r7 = r10.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r10.T()
            O0.i r9 = O0.h.c(r14, r10)
            o1.g$a r11 = p291o1.InterfaceC5563g.f66765I
            r11.getClass()
            o1.E$a r11 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            boolean r12 = r10.f86139S
            if (r12 == 0) goto L8e
            r10.H(r11)
            goto L91
        L8e:
            r10.r()
        L91:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r11, r10)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r6, r10)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r6, r7)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r6)
            o1.g$a$d r6 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r6, r10)
            S.q r6 = S.C2086q.f18836a
            r7 = -1475126154(0xffffffffa8135c76, float:-8.1801885E-15)
            r10.P(r7)
            java.util.List<java.lang.String> r7 = r2.f65772i
            r8 = 1
            if (r7 != 0) goto Lbe
        Lbb:
            r0 = r15
            goto L16a
        Lbe:
            int r9 = r7.size()
            if (r9 <= r8) goto Ld3
            r5 = -476208150(0xffffffffe39da3ea, float:-5.8159E21)
            r10.P(r5)
            r0 = r0 & 14
            p453w7.Z.b(r0, r1, r7, r10)
            r10.Y(r15)
            goto Lbb
        Ld3:
            r9 = -476080554(0xffffffffe39f9656, float:-5.8877303E21)
            r10.P(r9)
            r9 = 180(0xb4, float:2.52E-43)
            float r9 = (float) r9
            O0.i r9 = S.C2062f1.n(r1, r9)
            i6.g$a r11 = new i6.g$a
            r11.<init>(r5)
            java.lang.Object r5 = r7.get(r15)
            r11.f59616c = r5
            i6.g r5 = r11.a()
            r7 = r9
            r9 = 0
            r11 = 48
            r12 = r6
            r6 = 0
            r16 = r8
            r8 = 0
            r17 = r12
            r12 = 4088(0xff8, float:5.729E-42)
            r15 = r17
            Y5.r.b(r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 != 0) goto L166
            boolean r5 = r2.f65773j
            if (r5 == 0) goto L166
            a0.g r5 = p003a0.h.f28635a
            O0.i r5 = Kf.f.f(r14, r5)
            r6 = 64
            float r6 = (float) r6
            O0.i r5 = S.C2062f1.n(r5, r6)
            z0.E1 r6 = Rb.n.f17009d
            java.lang.Object r6 = r10.y(r6)
            bc.a r6 = (p036bc.a) r6
            long r6 = r6.l
            r8 = 1045220557(0x3e4ccccd, float:0.2)
            long r6 = V0.C2558y.b(r6, r8)
            V0.a0$a r8 = V0.a0.f23213a
            O0.i r5 = K.C1565w.b(r5, r6, r8)
            O0.e r6 = O0.c.a.f14343e
            O0.i r6 = r15.a(r5, r6)
            r5 = 1370136141(0x51aa9e4d, float:9.1600036E10)
            r10.P(r5)
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            if (r0 != r13) goto L13d
            r8 = 1
            goto L13e
        L13d:
            r8 = 0
        L13e:
            java.lang.Object r0 = r10.A()
            if (r8 != 0) goto L148
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r5) goto L151
        L148:
            w0.t2 r0 = new w0.t2
            r5 = 1
            r0.<init>(r5, r4)
            r10.t(r0)
        L151:
            r5 = r0
            oi.a r5 = (p308oi.a) r5
            r0 = 0
            r10.Y(r0)
            r11 = r10
            H0.h r10 = p453w7.C6567d.f80470a
            r8 = 0
            r9 = 0
            r7 = 0
            r12 = 1572864(0x180000, float:2.204052E-39)
            r13 = 60
            p446w0.N1.b(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r10 = r11
        L166:
            r0 = 0
            r10.Y(r0)
        L16a:
            r10.Y(r0)
            r0 = 1
            r10.Y(r0)
        L171:
            z0.S0 r6 = r10.a0()
            if (r6 == 0) goto L180
            w7.h0 r0 = new w7.h0
            r5 = r23
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L180:
            return
    }
}
