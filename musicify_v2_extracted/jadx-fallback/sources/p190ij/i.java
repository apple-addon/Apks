package p190ij;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends p190ij.g<java.lang.Double> {
    public i(double r1) {
            r0 = this;
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r0.<init>(r1)
            return
    }

    @Override // p190ij.g
    public final p426uj.AbstractC6333z a(Ei.D r1) {
            r0 = this;
            java.lang.String r0 = "module"
            kotlin.jvm.internal.l.g(r1, r0)
            Bi.m r0 = r1.j()
            r0.getClass()
            Bi.p r1 = Bi.p.DOUBLE
            uj.H r0 = r0.t(r1)
            return r0
    }

    @Override // p190ij.g
    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            T r3 = r3.f59905a
            java.lang.Number r3 = (java.lang.Number) r3
            double r1 = r3.doubleValue()
            r0.append(r1)
            java.lang.String r3 = ".toDouble()"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
