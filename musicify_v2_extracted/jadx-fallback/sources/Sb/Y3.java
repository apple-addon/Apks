package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Y3 implements p308oi.q<java.lang.String, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f19969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f19970b;

    public Y3(long r1, float r3) {
            r0 = this;
            r0.<init>()
            r0.f19969a = r3
            r0.f19970b = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(java.lang.String r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r8 = this;
            java.lang.String r9 = (java.lang.String) r9
            r5 = r10
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r11 = (java.lang.Number) r11
            int r10 = r11.intValue()
            java.lang.String r11 = "it"
            kotlin.jvm.internal.l.g(r9, r11)
            r9 = r10 & 17
            r10 = 16
            if (r9 != r10) goto L22
            boolean r9 = r5.j()
            if (r9 != 0) goto L1d
            goto L22
        L1d:
            r5.I()
            goto Lad
        L22:
            O0.i$a r9 = O0.i.a.f14365a
            r10 = 1065353216(0x3f800000, float:1.0)
            O0.i r10 = S.C2062f1.c(r9, r10)
            O0.e r11 = O0.c.a.f14339a
            r0 = 0
            m1.a0 r11 = S.C2076l.d(r11, r0)
            long r0 = r5.m()
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r5.q()
            O0.i r10 = O0.h.c(r10, r5)
            o1.g$a r2 = p291o1.InterfaceC5563g.f66765I
            r2.getClass()
            o1.E$a r2 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r3 = r5.k()
            if (r3 == 0) goto Lb0
            r5.G()
            boolean r3 = r5.g()
            if (r3 == 0) goto L5b
            r5.H(r2)
            goto L5e
        L5b:
            r5.r()
        L5e:
            o1.g$a$c r2 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r11, r2, r5)
            o1.g$a$e r11 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r1, r11, r5)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r11, r0)
            o1.g$a$a r11 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r11)
            o1.g$a$d r11 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r10, r11, r5)
            S.q r10 = S.C2086q.f18836a
            r11 = 2131231987(0x7f0804f3, float:1.808007E38)
            r0 = 54
            b1.d r1 = p411u1.f.b(r11, r5, r0)
            float r1 = r1.f34823c
            float r2 = r8.f19969a
            float r1 = r1 * r2
            O0.i r9 = S.C2062f1.n(r9, r1)
            O0.e r1 = O0.c.a.f14345g
            O0.i r9 = r10.a(r9, r1)
            float r10 = Sb.C2157a4.f20041c
            r1 = 0
            r2 = 1
            O0.i r2 = S.D0.c(r9, r1, r10, r2)
            b1.d r0 = p411u1.f.b(r11, r5, r0)
            r6 = 48
            r7 = 0
            r1 = 0
            long r3 = r8.f19970b
            p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
            r5.u()
        Lad:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lb0:
            Nj.K.g()
            r8 = 0
            throw r8
    }
}
