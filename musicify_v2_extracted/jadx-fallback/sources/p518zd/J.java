package p518zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class J extends p518zd.T<java.sql.Time> {
    public J() {
            r1 = this;
            java.lang.Class<java.sql.Time> r0 = java.sql.Time.class
            r1.<init>(r0)
            return
    }

    @Override // p303od.l
    public final void f(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.sql.Time r1 = (java.sql.Time) r1
            java.lang.String r0 = r1.toString()
            r2.o0(r0)
            return
    }
}
