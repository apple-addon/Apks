package Z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends Z1.a implements a2.e {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final Z1.f f27592k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final Z1.f.d f27593l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final java.util.ArrayList<java.lang.Object> f27594m0;

    public d(Z1.f r2, Z1.f.d r3) {
            r1 = this;
            r1.<init>(r2)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f27594m0 = r0
            r1.f27592k0 = r2
            r1.f27593l0 = r3
            return
    }

    @Override // Z1.a, Z1.e
    public void apply() {
            r0 = this;
            return
    }

    @Override // Z1.a, Z1.e
    public final p048c2.e b() {
            r0 = this;
            c2.j r0 = r0.s()
            return r0
    }

    public final void q(java.lang.Object... r1) {
            r0 = this;
            java.util.ArrayList<java.lang.Object> r0 = r0.f27594m0
            java.util.Collections.addAll(r0, r1)
            return
    }

    public final void r() {
            r0 = this;
            super.apply()
            return
    }

    public p048c2.j s() {
            r0 = this;
            r0 = 0
            return r0
    }
}
