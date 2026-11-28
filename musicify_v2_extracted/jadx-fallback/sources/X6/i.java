package X6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f25882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p496yb.b, kotlin.Unit> f25883b;

    public i(java.util.ArrayList r1, p308oi.l r2) {
            r0 = this;
            r0.<init>()
            r0.f25882a = r1
            r0.f25883b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r10, p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r9 = this;
            S.A r10 = (S.A) r10
            r6 = r11
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r12 = (java.lang.Number) r12
            int r11 = r12.intValue()
            java.lang.String r12 = "$this$AppleAlertDialog"
            kotlin.jvm.internal.l.g(r10, r12)
            r10 = r11 & 17
            r11 = 16
            if (r10 != r11) goto L22
            boolean r10 = r6.j()
            if (r10 != 0) goto L1d
            goto L22
        L1d:
            r6.I()
            goto Le8
        L22:
            O0.i$a r10 = O0.i.a.f14365a
            r11 = 1065353216(0x3f800000, float:1.0)
            O0.i r10 = S.C2062f1.e(r10, r11)
            S.e$k r11 = S.C2057e.f18731a
            float r11 = p014ac.c.f28977d
            S.e$j r12 = new S.e$j
            S.c r0 = new S.c
            r1 = 0
            r0.<init>(r1)
            r1 = 1
            r12.<init>(r11, r1, r0)
            O0.e$b r11 = O0.c.a.f14348j
            r0 = 6
            S.a1 r11 = S.Y0.a(r12, r11, r6, r0)
            long r0 = r6.m()
            int r12 = java.lang.Long.hashCode(r0)
            z0.J0 r0 = r6.q()
            O0.i r10 = O0.h.c(r10, r6)
            o1.g$a r1 = p291o1.InterfaceC5563g.f66765I
            r1.getClass()
            o1.E$a r1 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r2 = r6.k()
            if (r2 == 0) goto Leb
            r6.G()
            boolean r2 = r6.g()
            if (r2 == 0) goto L6b
            r6.H(r1)
            goto L6e
        L6b:
            r6.r()
        L6e:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r11, r1, r6)
            o1.g$a$e r11 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r0, r11, r6)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r12)
            o1.g$a$b r12 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r11, r12)
            o1.g$a$a r11 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r11)
            o1.g$a$d r11 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r10, r11, r6)
            r10 = 815776636(0x309fc37c, float:1.1624333E-9)
            r6.P(r10)
            java.util.ArrayList r10 = r9.f25882a
            if (r10 != 0) goto L96
            goto Le2
        L96:
            java.util.Iterator r10 = r10.iterator()
        L9a:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto Le2
            java.lang.Object r11 = r10.next()
            yb.b r11 = (p496yb.b) r11
            java.lang.String r12 = r11.f85187a
            if (r12 != 0) goto Lac
            java.lang.String r12 = ""
        Lac:
            r0 = r12
            r12 = -126769524(0xfffffffff871a68c, float:-1.9605024E34)
            r6.P(r12)
            oi.l<yb.b, kotlin.Unit> r12 = r9.f25883b
            boolean r1 = r6.O(r12)
            boolean r2 = r6.C(r11)
            r1 = r1 | r2
            java.lang.Object r2 = r6.A()
            if (r1 != 0) goto Lc8
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto Ld1
        Lc8:
            G5.k r2 = new G5.k
            r1 = 2
            r2.<init>(r12, r1, r11)
            r6.t(r2)
        Ld1:
            r1 = r2
            oi.a r1 = (p308oi.a) r1
            r6.J()
            r7 = 0
            r8 = 28
            r2 = 0
            r3 = 0
            r5 = 0
            p014ac.b.a(r0, r1, r2, r3, r5, r6, r7, r8)
            goto L9a
        Le2:
            r6.J()
            r6.u()
        Le8:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Leb:
            Nj.K.g()
            r9 = 0
            throw r9
    }
}
