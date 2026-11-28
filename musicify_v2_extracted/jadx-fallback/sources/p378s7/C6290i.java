package p378s7;

/* JADX INFO: renamed from: s7.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6290i implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f75378b;

    public C6290i(int r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f75377a = r1
            r0.f75378b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r12 = this;
            r5 = r13
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r14 = (java.lang.Number) r14
            int r13 = r14.intValue()
            r14 = 3
            r13 = r13 & r14
            r0 = 2
            if (r13 != r0) goto L19
            boolean r13 = r5.j()
            if (r13 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L8f
        L19:
            O0.e r13 = O0.c.a.f14347i
            O0.i$a r6 = O0.i.a.f14365a
            float r8 = p378s7.n.f75404b
            r7 = 0
            r11 = 13
            r9 = 0
            r10 = 0
            O0.i r0 = S.O0.j(r6, r7, r8, r9, r10, r11)
            r1 = 0
            O0.i r14 = S.C2062f1.v(r0, r1, r14)
            r0 = 0
            m1.a0 r13 = S.C2076l.d(r13, r0)
            long r2 = r5.m()
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r5.q()
            O0.i r14 = O0.h.c(r14, r5)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r6 = r5.k()
            if (r6 == 0) goto L92
            r5.G()
            boolean r1 = r5.g()
            if (r1 == 0) goto L5c
            r5.H(r4)
            goto L5f
        L5c:
            r5.r()
        L5f:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r13, r1, r5)
            o1.g$a$e r13 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r13, r5)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r13, r1)
            o1.g$a$a r13 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r13)
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r14, r13, r5)
            int r13 = r12.f75377a
            Z0.c r0 = p411u1.c.a(r13, r5, r0)
            r6 = 56
            r7 = 4
            r1 = 0
            r2 = 0
            long r3 = r12.f75378b
            p446w0.R1.b(r0, r1, r2, r3, r5, r6, r7)
            r5.u()
        L8f:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L92:
            Nj.K.g()
            throw r1
    }
}
