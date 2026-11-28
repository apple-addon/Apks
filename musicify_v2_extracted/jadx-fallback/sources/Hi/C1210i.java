package Hi;

/* JADX INFO: renamed from: Hi.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1210i implements p426uj.Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Hi.AbstractC1211j f6503a;

    public C1210i(Hi.AbstractC1211j r1) {
            r0 = this;
            r0.<init>()
            r0.f6503a = r1
            return
    }

    @Override // p426uj.Y
    public final java.util.Collection<p426uj.AbstractC6333z> b() {
            r1 = this;
            Hi.j r1 = r1.f6503a
            sj.w r1 = (p388sj.w) r1
            uj.H r1 = r1.s0()
            uj.Y r1 = r1.n0()
            java.util.Collection r1 = r1.b()
            java.lang.String r0 = "getSupertypes(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // p426uj.Y
    public final Ei.InterfaceC1075h d() {
            r0 = this;
            Hi.j r0 = r0.f6503a
            return r0
    }

    @Override // p426uj.Y
    public final boolean e() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p426uj.Y
    public final java.util.List<Ei.g0> getParameters() {
            r0 = this;
            Hi.j r0 = r0.f6503a
            java.util.List r0 = r0.M0()
            return r0
    }

    @Override // p426uj.Y
    public final Bi.m j() {
            r0 = this;
            Hi.j r0 = r0.f6503a
            Bi.m r0 = p232kj.d.e(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[typealias "
            r0.<init>(r1)
            Hi.j r2 = r2.f6503a
            dj.f r2 = r2.getName()
            java.lang.String r2 = r2.e()
            r0.append(r2)
            r2 = 93
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
