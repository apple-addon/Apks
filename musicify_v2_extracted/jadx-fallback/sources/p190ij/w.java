package p190ij;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends p190ij.r {
    public w(short r1) {
            r0 = this;
            java.lang.Short r1 = java.lang.Short.valueOf(r1)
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
            Bi.p r1 = Bi.p.SHORT
            uj.H r0 = r0.t(r1)
            return r0
    }

    @Override // p190ij.g
    public final java.lang.String toString() {
            r1 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            T r1 = r1.f59905a
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r0.append(r1)
            java.lang.String r1 = ".toShort()"
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }
}
