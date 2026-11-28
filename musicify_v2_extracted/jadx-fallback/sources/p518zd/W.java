package p518zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W extends p518zd.T<java.util.TimeZone> {
    @Override // p303od.l
    public final void f(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.util.TimeZone r1 = (java.util.TimeZone) r1
            java.lang.String r0 = r1.getID()
            r2.o0(r0)
            return
    }

    @Override // p518zd.T, p303od.l
    public final void g(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3, p440vd.d r4) throws java.io.IOException {
            r0 = this;
            java.util.TimeZone r1 = (java.util.TimeZone) r1
            com.fasterxml.jackson.core.k r0 = com.fasterxml.jackson.core.k.VALUE_STRING
            md.a r0 = r4.d(r1, r0)
            java.lang.Class<java.util.TimeZone> r3 = java.util.TimeZone.class
            r0.f65460b = r3
            md.a r0 = r4.e(r2, r0)
            java.lang.String r1 = r1.getID()
            r2.o0(r1)
            r4.f(r2, r0)
            return
    }
}
