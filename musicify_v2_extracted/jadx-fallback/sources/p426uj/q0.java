package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q0 extends p426uj.AbstractC6333z {
    public q0() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p426uj.AbstractC6333z
    public final boolean I0() {
            r0 = this;
            uj.z r0 = r0.L0()
            boolean r0 = r0.I0()
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final p426uj.o0 K0() {
            r1 = this;
            uj.z r1 = r1.L0()
        L4:
            boolean r0 = r1 instanceof p426uj.q0
            if (r0 == 0) goto Lf
            uj.q0 r1 = (p426uj.q0) r1
            uj.z r1 = r1.L0()
            goto L4
        Lf:
            java.lang.String r0 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType"
            kotlin.jvm.internal.l.e(r1, r0)
            uj.o0 r1 = (p426uj.o0) r1
            return r1
    }

    public abstract p426uj.AbstractC6333z L0();

    public boolean M0() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final p426uj.W U() {
            r0 = this;
            uj.z r0 = r0.L0()
            uj.W r0 = r0.U()
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final p288nj.l l() {
            r0 = this;
            uj.z r0 = r0.L0()
            nj.l r0 = r0.l()
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final p426uj.Y n0() {
            r0 = this;
            uj.z r0 = r0.L0()
            uj.Y r0 = r0.n0()
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            boolean r0 = r1.M0()
            if (r0 == 0) goto Lf
            uj.z r1 = r1.L0()
            java.lang.String r1 = r1.toString()
            return r1
        Lf:
            java.lang.String r1 = "<Not computed yet>"
            return r1
    }

    @Override // p426uj.AbstractC6333z
    public final java.util.List<p426uj.d0> y() {
            r0 = this;
            uj.z r0 = r0.L0()
            java.util.List r0 = r0.y()
            return r0
    }
}
