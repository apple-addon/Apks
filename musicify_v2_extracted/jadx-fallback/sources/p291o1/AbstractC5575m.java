package p291o1;

/* JADX INFO: renamed from: o1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5575m extends O0.i.c {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f66781L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public O0.i.c f66782M;

    public AbstractC5575m() {
            r1 = this;
            r1.<init>()
            int r0 = p291o1.C5566h0.e(r1)
            r1.f66781L = r0
            return
    }

    @Override // O0.i.c
    public final void h2() {
            r2 = this;
            super.h2()
            O0.i$c r0 = r2.f66782M
        L5:
            if (r0 == 0) goto L16
            o1.d0 r1 = r2.f14374h
            r0.q2(r1)
            boolean r1 = r0.f14366H
            if (r1 != 0) goto L13
            r0.h2()
        L13:
            O0.i$c r0 = r0.f14372f
            goto L5
        L16:
            return
    }

    @Override // O0.i.c
    public final void i2() {
            r1 = this;
            O0.i$c r0 = r1.f66782M
        L2:
            if (r0 == 0) goto La
            r0.i2()
            O0.i$c r0 = r0.f14372f
            goto L2
        La:
            super.i2()
            return
    }

    @Override // O0.i.c
    public final void m2() {
            r0 = this;
            super.m2()
            O0.i$c r0 = r0.f66782M
        L5:
            if (r0 == 0) goto Ld
            r0.m2()
            O0.i$c r0 = r0.f14372f
            goto L5
        Ld:
            return
    }

    @Override // O0.i.c
    public final void n2() {
            r1 = this;
            O0.i$c r0 = r1.f66782M
        L2:
            if (r0 == 0) goto La
            r0.n2()
            O0.i$c r0 = r0.f14372f
            goto L2
        La:
            super.n2()
            return
    }

    @Override // O0.i.c
    public final void o2() {
            r0 = this;
            super.o2()
            O0.i$c r0 = r0.f66782M
        L5:
            if (r0 == 0) goto Ld
            r0.o2()
            O0.i$c r0 = r0.f14372f
            goto L5
        Ld:
            return
    }

    @Override // O0.i.c
    public final void p2(O0.i.c r1) {
            r0 = this;
            r0.f14367a = r1
            O0.i$c r0 = r0.f66782M
        L4:
            if (r0 == 0) goto Lc
            r0.p2(r1)
            O0.i$c r0 = r0.f14372f
            goto L4
        Lc:
            return
    }

    @Override // O0.i.c
    public final void q2(p291o1.AbstractC5558d0 r1) {
            r0 = this;
            r0.f14374h = r1
            O0.i$c r0 = r0.f66782M
        L4:
            if (r0 == 0) goto Lc
            r0.q2(r1)
            O0.i$c r0 = r0.f14372f
            goto L4
        Lc:
            return
    }

    public final <T extends p291o1.InterfaceC5569j> T r2(T r8) {
            r7 = this;
            O0.i$c r0 = r8.g()
            r1 = 0
            if (r0 == r8) goto L28
            boolean r2 = r8 instanceof O0.i.c
            if (r2 == 0) goto Lf
            r2 = r8
            O0.i$c r2 = (O0.i.c) r2
            goto L10
        Lf:
            r2 = r1
        L10:
            if (r2 == 0) goto L14
            O0.i$c r1 = r2.f14371e
        L14:
            O0.i$c r2 = r7.f14367a
            if (r0 != r2) goto L20
            boolean r7 = kotlin.jvm.internal.l.c(r1, r7)
            if (r7 == 0) goto L20
            goto La7
        L20:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Cannot delegate to an already delegated node"
            r7.<init>(r8)
            throw r7
        L28:
            boolean r2 = r0.f14366H
            if (r2 == 0) goto L31
            java.lang.String r2 = "Cannot delegate to an already attached node"
            p234l1.a.b(r2)
        L31:
            O0.i$c r2 = r7.f14367a
            r0.p2(r2)
            int r2 = r7.f14369c
            int r3 = p291o1.C5566h0.f(r0)
            r0.f14369c = r3
            int r4 = r7.f14369c
            r5 = r3 & 2
            if (r5 == 0) goto L65
            r4 = r4 & 2
            if (r4 == 0) goto L65
            boolean r4 = r7 instanceof p291o1.B
            if (r4 != 0) goto L65
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: "
            r4.<init>(r6)
            r4.append(r7)
            java.lang.String r6 = "\nDelegate Node: "
            r4.append(r6)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            p234l1.a.b(r4)
        L65:
            O0.i$c r4 = r7.f66782M
            r0.f14372f = r4
            r7.f66782M = r0
            r0.f14371e = r7
            int r4 = r7.f14369c
            r3 = r3 | r4
            r4 = 0
            r7.t2(r3, r4)
            boolean r3 = r7.f14366H
            if (r3 == 0) goto La7
            if (r5 == 0) goto L8e
            r2 = r2 & 2
            if (r2 == 0) goto L7f
            goto L8e
        L7f:
            o1.E r2 = p291o1.C5571k.g(r7)
            o1.b0 r2 = r2.f66494i0
            O0.i$c r7 = r7.f14367a
            r7.q2(r1)
            r2.g()
            goto L93
        L8e:
            o1.d0 r1 = r7.f14374h
            r7.q2(r1)
        L93:
            r0.h2()
            r0.n2()
            boolean r7 = r0.f14366H
            if (r7 != 0) goto La2
            java.lang.String r7 = "autoInvalidateInsertedNode called on unattached node"
            p234l1.a.b(r7)
        La2:
            r7 = -1
            r1 = 1
            p291o1.C5566h0.a(r0, r7, r1)
        La7:
            return r8
    }

    public final void s2(p291o1.InterfaceC5569j r7) {
            r6 = this;
            O0.i$c r0 = r6.f66782M
            r1 = 0
            r2 = r1
        L4:
            if (r0 == 0) goto L60
            if (r0 != r7) goto L5a
            boolean r7 = r0.f14366H
            r3 = 2
            if (r7 == 0) goto L20
            F.G<java.lang.Object> r4 = p291o1.C5566h0.f66780a
            if (r7 != 0) goto L16
            java.lang.String r7 = "autoInvalidateRemovedNode called on unattached node"
            p234l1.a.b(r7)
        L16:
            r7 = -1
            p291o1.C5566h0.a(r0, r7, r3)
            r0.o2()
            r0.i2()
        L20:
            r0.p2(r0)
            r7 = 0
            r0.f14370d = r7
            if (r2 != 0) goto L2d
            O0.i$c r7 = r0.f14372f
            r6.f66782M = r7
            goto L31
        L2d:
            O0.i$c r7 = r0.f14372f
            r2.f14372f = r7
        L31:
            r0.f14372f = r1
            r0.f14371e = r1
            int r7 = r6.f14369c
            int r0 = p291o1.C5566h0.f(r6)
            r2 = 1
            r6.t2(r0, r2)
            boolean r2 = r6.f14366H
            if (r2 == 0) goto L59
            r7 = r7 & r3
            if (r7 == 0) goto L59
            r7 = r0 & 2
            if (r7 == 0) goto L4b
            goto L59
        L4b:
            o1.E r7 = p291o1.C5571k.g(r6)
            o1.b0 r7 = r7.f66494i0
            O0.i$c r6 = r6.f14367a
            r6.q2(r1)
            r7.g()
        L59:
            return
        L5a:
            O0.i$c r2 = r0.f14372f
            r5 = r2
            r2 = r0
            r0 = r5
            goto L4
        L60:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Could not find delegate: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
    }

    public final void t2(int r3, boolean r4) {
            r2 = this;
            int r0 = r2.f14369c
            r2.f14369c = r3
            if (r0 == r3) goto L3b
            O0.i$c r0 = r2.f14367a
            if (r0 != r2) goto Lc
            r2.f14370d = r3
        Lc:
            boolean r1 = r2.f14366H
            if (r1 == 0) goto L3b
        L10:
            if (r2 == 0) goto L1c
            int r1 = r2.f14369c
            r3 = r3 | r1
            r2.f14369c = r3
            if (r2 == r0) goto L1c
            O0.i$c r2 = r2.f14371e
            goto L10
        L1c:
            if (r4 == 0) goto L26
            if (r2 != r0) goto L26
            int r3 = p291o1.C5566h0.f(r0)
            r0.f14369c = r3
        L26:
            if (r2 == 0) goto L2f
            O0.i$c r4 = r2.f14372f
            if (r4 == 0) goto L2f
            int r4 = r4.f14370d
            goto L30
        L2f:
            r4 = 0
        L30:
            r3 = r3 | r4
        L31:
            if (r2 == 0) goto L3b
            int r4 = r2.f14369c
            r3 = r3 | r4
            r2.f14370d = r3
            O0.i$c r2 = r2.f14371e
            goto L31
        L3b:
            return
    }
}
