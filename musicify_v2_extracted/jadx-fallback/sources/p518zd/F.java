package p518zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F<T> extends p518zd.U<T> {
    @Override // p303od.l
    public final void f(T r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.lang.String r0 = r1.toString()
            r2.d0(r0)
            return
    }

    @Override // p303od.l
    public final void g(T r2, com.fasterxml.jackson.core.f r3, p303od.w r4, p440vd.d r5) throws java.io.IOException {
            r1 = this;
            com.fasterxml.jackson.core.k r0 = com.fasterxml.jackson.core.k.VALUE_EMBEDDED_OBJECT
            md.a r0 = r5.d(r2, r0)
            md.a r0 = r5.e(r3, r0)
            r1.f(r2, r3, r4)
            r5.f(r3, r0)
            return
    }
}
