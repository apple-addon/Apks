package p402td;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p518zd.T<java.nio.file.Path> {
    private static final long serialVersionUID = 1;

    @Override // p303od.l
    public final void f(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.nio.file.Path r1 = (java.nio.file.Path) r1
            java.net.URI r0 = r1.toUri()
            java.lang.String r0 = r0.toString()
            r2.o0(r0)
            return
    }

    @Override // p518zd.T, p303od.l
    public final void g(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3, p440vd.d r4) throws java.io.IOException {
            r0 = this;
            java.nio.file.Path r1 = (java.nio.file.Path) r1
            com.fasterxml.jackson.core.k r0 = com.fasterxml.jackson.core.k.VALUE_STRING
            md.a r0 = r4.d(r1, r0)
            java.lang.Class<java.nio.file.Path> r3 = java.nio.file.Path.class
            r0.f65460b = r3
            md.a r0 = r4.e(r2, r0)
            java.net.URI r1 = r1.toUri()
            java.lang.String r1 = r1.toString()
            r2.o0(r1)
            r4.f(r2, r0)
            return
    }
}
