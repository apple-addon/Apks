package p057cb;

/* JADX INFO: renamed from: cb.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3164h implements p308oi.q<p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit>, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q.k f37001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f37002b;

    public C3164h(Q.k r1, p506z0.InterfaceC7000t0<java.lang.String> r2) {
            r0 = this;
            r0.<init>()
            r0.f37001a = r1
            r0.f37002b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit> r45, p506z0.InterfaceC6988n r46, java.lang.Integer r47) {
            r44 = this;
            r0 = r44
            r2 = r45
            oi.p r2 = (p308oi.p) r2
            r1 = r46
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r3 = r47
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "innerTextField"
            kotlin.jvm.internal.l.g(r2, r4)
            r4 = r3 & 6
            if (r4 != 0) goto L25
            boolean r4 = r1.C(r2)
            if (r4 == 0) goto L23
            r4 = 4
            goto L24
        L23:
            r4 = 2
        L24:
            r3 = r3 | r4
        L25:
            r40 = r3
            r3 = r40 & 19
            r4 = 18
            if (r3 != r4) goto L39
            boolean r3 = r1.j()
            if (r3 != 0) goto L34
            goto L39
        L34:
            r1.I()
            goto Lb5
        L39:
            w0.B5 r41 = p446w0.B5.f78004a
            z0.t0<java.lang.String> r3 = r0.f37002b
            java.lang.Object r3 = r3.getValue()
            r42 = r3
            java.lang.String r42 = (java.lang.String) r42
            A.c r43 = E1.Z.a.f3106a
            long r7 = V0.C2558y.f23310h
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r4 = r1.y(r3)
            bc.a r4 = (p036bc.a) r4
            long r4 = r4.f35623J
            java.lang.Object r3 = r1.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r9 = r3.f35620G
            r38 = 2147477455(0x7fffe7cf, float:NaN)
            r39 = 4095(0xfff, float:5.738E-42)
            r17 = r4
            r3 = 0
            r5 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r21 = 0
            r23 = 0
            r25 = 0
            r27 = 0
            r29 = 0
            r31 = 0
            r33 = 0
            r35 = 0
            r19 = r9
            r9 = r7
            r37 = r1
            w0.u5 r14 = p446w0.B5.d(r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r38, r39)
            r17 = r37
            r1 = 0
            float r1 = (float) r1
            r3 = 8
            float r3 = (float) r3
            S.T0 r15 = new S.T0
            r15.<init>(r1, r3, r1, r3)
            int r1 = r40 << 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            r3 = 224640(0x36d80, float:3.14788E-40)
            r18 = r1 | r3
            r19 = 100663296(0x6000000, float:2.4074124E-35)
            r20 = 163776(0x27fc0, float:2.29499E-40)
            r3 = 1
            r4 = 1
            Q.k r6 = r0.f37001a
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r16 = 0
            r0 = r41
            r1 = r42
            r5 = r43
            r0.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
        Lb5:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
