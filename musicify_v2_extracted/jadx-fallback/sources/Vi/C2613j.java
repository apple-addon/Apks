package Vi;

/* JADX INFO: renamed from: Vi.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2613j extends p426uj.AbstractC6323o implements p426uj.InterfaceC6320l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p426uj.H f24320b;

    public C2613j(p426uj.H r2) {
            r1 = this;
            java.lang.String r0 = "delegate"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f24320b = r2
            return
    }

    @Override // p426uj.AbstractC6323o, p426uj.AbstractC6333z
    public final boolean I0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p426uj.H, p426uj.o0
    public final p426uj.o0 N0(p426uj.W r2) {
            r1 = this;
            java.lang.String r0 = "newAttributes"
            kotlin.jvm.internal.l.g(r2, r0)
            Vi.j r0 = new Vi.j
            uj.H r1 = r1.f24320b
            uj.H r1 = r1.P0(r2)
            r0.<init>(r1)
            return r0
    }

    @Override // p426uj.H
    public final p426uj.H O0(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L9
            r1 = 1
            uj.H r0 = r0.f24320b
            uj.H r0 = r0.O0(r1)
        L9:
            return r0
    }

    @Override // p426uj.H
    public final p426uj.H P0(p426uj.W r2) {
            r1 = this;
            java.lang.String r0 = "newAttributes"
            kotlin.jvm.internal.l.g(r2, r0)
            Vi.j r0 = new Vi.j
            uj.H r1 = r1.f24320b
            uj.H r1 = r1.P0(r2)
            r0.<init>(r1)
            return r0
    }

    @Override // p426uj.AbstractC6323o
    public final p426uj.H Q0() {
            r0 = this;
            uj.H r0 = r0.f24320b
            return r0
    }

    @Override // p426uj.AbstractC6323o
    public final p426uj.AbstractC6323o S0(p426uj.H r1) {
            r0 = this;
            Vi.j r0 = new Vi.j
            r0.<init>(r1)
            return r0
    }

    @Override // p426uj.InterfaceC6320l
    public final p426uj.o0 o(p426uj.AbstractC6333z r4) {
            r3 = this;
            java.lang.String r3 = "replacement"
            kotlin.jvm.internal.l.g(r4, r3)
            uj.o0 r3 = r4.K0()
            boolean r4 = p426uj.m0.f(r3)
            if (r4 != 0) goto L16
            boolean r4 = p426uj.m0.e(r3)
            if (r4 != 0) goto L16
            return r3
        L16:
            boolean r4 = r3 instanceof p426uj.H
            r0 = 0
            if (r4 == 0) goto L2e
            uj.H r3 = (p426uj.H) r3
            uj.H r4 = r3.O0(r0)
            boolean r3 = p426uj.m0.f(r3)
            if (r3 != 0) goto L28
            return r4
        L28:
            Vi.j r3 = new Vi.j
            r3.<init>(r4)
            return r3
        L2e:
            boolean r4 = r3 instanceof p426uj.AbstractC6327t
            if (r4 == 0) goto L68
            r4 = r3
            uj.t r4 = (p426uj.AbstractC6327t) r4
            uj.H r1 = r4.f77077b
            uj.H r2 = r1.O0(r0)
            boolean r1 = p426uj.m0.f(r1)
            if (r1 != 0) goto L42
            goto L48
        L42:
            Vi.j r1 = new Vi.j
            r1.<init>(r2)
            r2 = r1
        L48:
            uj.H r4 = r4.f77078c
            uj.H r0 = r4.O0(r0)
            boolean r4 = p426uj.m0.f(r4)
            if (r4 != 0) goto L55
            goto L5b
        L55:
            Vi.j r4 = new Vi.j
            r4.<init>(r0)
            r0 = r4
        L5b:
            uj.o0 r4 = p426uj.C.a(r2, r0)
            uj.z r3 = P0.o.j(r3)
            uj.o0 r3 = P0.o.p(r4, r3)
            return r3
        L68:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
    }

    @Override // p426uj.InterfaceC6320l
    public final boolean u() {
            r0 = this;
            r0 = 1
            return r0
    }
}
