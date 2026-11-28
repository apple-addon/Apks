package p518zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class X extends p518zd.U<java.lang.Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p518zd.X f87389c = null;

    static {
            zd.X r0 = new zd.X
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            r0.<init>(r1)
            p518zd.X.f87389c = r0
            return
    }

    @Override // p303od.l
    public final boolean d(java.lang.Object r1, p303od.w r2) {
            r0 = this;
            java.lang.String r0 = r1.toString()
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // p303od.l
    public final void f(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.lang.String r0 = r1.toString()
            r2.o0(r0)
            return
    }

    @Override // p303od.l
    public final void g(java.lang.Object r2, com.fasterxml.jackson.core.f r3, p303od.w r4, p440vd.d r5) throws java.io.IOException {
            r1 = this;
            com.fasterxml.jackson.core.k r0 = com.fasterxml.jackson.core.k.VALUE_STRING
            md.a r0 = r5.d(r2, r0)
            md.a r0 = r5.e(r3, r0)
            r1.f(r2, r3, r4)
            r5.f(r3, r0)
            return
    }
}
