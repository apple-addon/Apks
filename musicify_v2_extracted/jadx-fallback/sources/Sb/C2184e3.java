package Sb;

/* JADX INFO: renamed from: Sb.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2184e3 implements p308oi.q<p446w0.M4, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f20137a;

    public C2184e3(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f20137a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p446w0.M4 r29, p506z0.InterfaceC6988n r30, java.lang.Integer r31) {
            r28 = this;
            r1 = r29
            w0.M4 r1 = (p446w0.M4) r1
            r9 = r30
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            r0 = r31
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.String r2 = "sliderState"
            kotlin.jvm.internal.l.g(r1, r2)
            r2 = r0 & 6
            if (r2 != 0) goto L2c
            r2 = r0 & 8
            if (r2 != 0) goto L22
            boolean r2 = r9.O(r1)
            goto L26
        L22:
            boolean r2 = r9.C(r1)
        L26:
            if (r2 == 0) goto L2a
            r2 = 4
            goto L2b
        L2a:
            r2 = 2
        L2b:
            r0 = r0 | r2
        L2c:
            r2 = r0 & 19
            r3 = 18
            if (r2 != r3) goto L38
            boolean r2 = r9.j()
            if (r2 != 0) goto L3b
        L38:
            r24 = r0
            goto L40
        L3b:
            r9.I()
            goto Ld5
        L40:
            w0.y4 r0 = p446w0.C6537y4.f79999a
            O0.i$a r2 = O0.i.a.f14365a
            r3 = 3
            float r3 = (float) r3
            O0.i r25 = S.C2062f1.f(r2, r3)
            r2 = 0
            float r2 = (float) r2
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r4 = r9.y(r3)
            bc.a r4 = (p036bc.a) r4
            long r4 = r4.f35623J
            java.lang.Object r6 = r9.y(r3)
            bc.a r6 = (p036bc.a) r6
            long r6 = r6.f35623J
            java.lang.Object r8 = r9.y(r3)
            bc.a r8 = (p036bc.a) r8
            long r10 = r8.f35623J
            r8 = 1053609165(0x3ecccccd, float:0.4)
            long r10 = V0.C2558y.b(r10, r8)
            r12 = r4
            r4 = r6
            long r6 = V0.C2558y.f23310h
            java.lang.Object r8 = r9.y(r3)
            bc.a r8 = (p036bc.a) r8
            long r14 = r8.f35616C
            java.lang.Object r3 = r9.y(r3)
            bc.a r3 = (p036bc.a) r3
            r30 = r0
            r29 = r1
            long r0 = r3.f35618E
            r16 = 0
            r23 = 640(0x280, float:8.97E-43)
            r20 = 0
            r22 = r9
            r8 = r10
            r10 = r6
            r18 = r2
            r2 = r12
            r12 = r6
            r26 = r0
            r0 = r18
            r18 = r26
            w0.r4 r4 = p446w0.C6537y4.e(r2, r4, r6, r8, r10, r12, r14, r16, r18, r20, r22, r23)
            r9 = r22
            r1 = 681223746(0x289aa642, float:1.7169537E-14)
            r9.P(r1)
            java.lang.Object r1 = r9.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto Lb6
            Sb.d3 r1 = new Sb.d3
            r2 = 0
            r1.<init>(r2)
            r9.t(r1)
        Lb6:
            r5 = r1
            oi.p r5 = (p308oi.p) r5
            r9.J()
            r1 = r24 & 14
            r2 = 102260792(0x6186038, float:2.8658713E-35)
            r10 = r2 | r1
            r1 = r28
            boolean r3 = r1.f20137a
            r11 = 160(0xa0, float:2.24E-43)
            r6 = 0
            r8 = 0
            r1 = r29
            r7 = r0
            r2 = r25
            r0 = r30
            r0.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        Ld5:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
