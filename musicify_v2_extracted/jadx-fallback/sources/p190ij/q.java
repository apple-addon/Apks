package p190ij;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements p426uj.Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Set<p426uj.AbstractC6333z> f59912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f59913b;

    public q() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public q(java.util.Set r6) {
            r5 = this;
            r5.<init>()
            uj.W$a r0 = p426uj.W.f77019b
            r0.getClass()
            uj.W r0 = p426uj.W.f77020c
            java.lang.String r1 = "attributes"
            kotlin.jvm.internal.l.g(r0, r1)
            bi.x r1 = p042bi.x.f36258a
            wj.h r2 = wj.h.INTEGER_LITERAL_TYPE_SCOPE
            java.lang.String r3 = "unknown integer literal type"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r4 = 1
            wj.g r2 = wj.l.a(r2, r4, r3)
            r3 = 0
            p426uj.C.d(r1, r2, r0, r5, r3)
            Fi.j r0 = new Fi.j
            r1 = 1
            r0.<init>(r5, r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f59913b = r0
            r5.f59912a = r6
            return
    }

    @Override // p426uj.Y
    public final java.util.Collection<p426uj.AbstractC6333z> b() {
            r0 = this;
            ai.t r0 = r0.f59913b
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }

    @Override // p426uj.Y
    public final Ei.InterfaceC1075h d() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p426uj.Y
    public final boolean e() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p426uj.Y
    public final java.util.List<Ei.g0> getParameters() {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // p426uj.Y
    public final Bi.m j() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public final java.lang.String toString() {
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IntegerLiteralType"
            r0.<init>(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "["
            r1.<init>(r2)
            java.util.Set<uj.z> r8 = r8.f59912a
            r2 = r8
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            ij.n r6 = p190ij.n.f59910a
            r5 = 0
            r7 = 30
            java.lang.String r3 = ","
            r4 = 0
            java.lang.String r8 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            r1.append(r8)
            r8 = 93
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            return r8
    }
}
