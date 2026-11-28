package X2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25548a;

    public /* synthetic */ y(int r1) {
            r0 = this;
            r0.f25548a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            int r8 = r8.f25548a
            switch(r8) {
                case 0: goto L103;
                case 1: goto Lec;
                case 2: goto La7;
                default: goto L5;
            }
        L5:
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r8 = r10.intValue()
            r10 = r8 & 3
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r2 = 2
            r3 = 1
            if (r10 == r2) goto L19
            r0 = r3
        L19:
            r8 = r8 & r3
            boolean r8 = r9.s(r8, r0)
            if (r8 == 0) goto La1
            float r8 = p331q0.C5752c0.f69106a
            float r3 = p331q0.C5752c0.f69108c
            O0.i$a r2 = O0.i.a.f14365a
            r4 = 0
            r6 = 0
            r7 = 10
            r5 = r3
            O0.i r8 = S.O0.j(r2, r3, r4, r5, r6, r7)
            O0.e$b r10 = O0.c.a.f14349k
            S.e$k r0 = S.C2057e.f18731a
            r2 = 48
            S.a1 r10 = S.Y0.a(r0, r10, r9, r2)
            int r0 = r9.K()
            z0.J0 r2 = r9.q()
            O0.i r8 = O0.h.c(r8, r9)
            o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
            r3.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r4 = r9.k()
            if (r4 == 0) goto L9c
            r9.G()
            boolean r4 = r9.g()
            if (r4 == 0) goto L5f
            r9.H(r3)
            goto L62
        L5f:
            r9.r()
        L62:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r10, r3, r9)
            o1.g$a$e r10 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r10, r9)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            boolean r2 = r9.g()
            if (r2 != 0) goto L82
            java.lang.Object r2 = r9.A()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L85
        L82:
            F9.f.d(r0, r9, r0, r10)
        L85:
            o1.g$a$d r10 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r10, r9)
            r8 = 177573899(0xa95900b, float:1.4402361E-32)
            r9.P(r8)
            r9.J()
            H0.h r8 = L1.c.f11360a
            r8.invoke(r9, r1)
            r9.u()
            goto La4
        L9c:
            Nj.K.g()
            r8 = 0
            throw r8
        La1:
            r9.I()
        La4:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        La7:
            ei.e r9 = (p108ei.e) r9
            ei.e$a r10 = (ei.e.a) r10
            java.lang.String r8 = "acc"
            kotlin.jvm.internal.l.g(r9, r8)
            java.lang.String r8 = "element"
            kotlin.jvm.internal.l.g(r10, r8)
            ei.e$b r8 = r10.getKey()
            ei.e r8 = r9.minusKey(r8)
            ei.f r9 = p108ei.f.f57341a
            if (r8 != r9) goto Lc2
            goto Leb
        Lc2:
            ei.d$a r0 = ei.d.a.f57340a
            ei.e$a r1 = r8.get(r0)
            ei.d r1 = (p108ei.d) r1
            if (r1 != 0) goto Ld3
            ei.c r9 = new ei.c
            r9.<init>(r10, r8)
        Ld1:
            r10 = r9
            goto Leb
        Ld3:
            ei.e r8 = r8.minusKey(r0)
            if (r8 != r9) goto Le0
            ei.c r8 = new ei.c
            r8.<init>(r1, r10)
            r10 = r8
            goto Leb
        Le0:
            ei.c r9 = new ei.c
            ei.c r0 = new ei.c
            r0.<init>(r10, r8)
            r9.<init>(r1, r0)
            goto Ld1
        Leb:
            return r10
        Lec:
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.intValue()
            com.apple.android.music.library.model.LibrarySections r10 = (com.apple.android.music.library.model.LibrarySections) r10
            java.lang.String r8 = "librarySection"
            kotlin.jvm.internal.l.g(r10, r8)
            int r8 = r10.getTitleResourceId()
            java.lang.String r9 = "library-section-item-"
            java.lang.String r8 = F9.c.a(r8, r9)
            return r8
        L103:
            X2.n r9 = (X2.n) r9
            X2.s r10 = (X2.s) r10
            r9.f25523a = r10
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
