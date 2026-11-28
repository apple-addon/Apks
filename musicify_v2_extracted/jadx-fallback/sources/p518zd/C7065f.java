package p518zd;

/* JADX INFO: renamed from: zd.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class C7065f extends p518zd.U<byte[]> {
    private static final long serialVersionUID = 1;

    @Override // p303od.l
    public final boolean d(java.lang.Object r1, p303od.w r2) {
            r0 = this;
            byte[] r1 = (byte[]) r1
            int r0 = r1.length
            if (r0 != 0) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // p303od.l
    public final void f(java.lang.Object r2, com.fasterxml.jackson.core.f r3, p303od.w r4) throws java.io.IOException {
            r1 = this;
            byte[] r2 = (byte[]) r2
            od.u r1 = r4.f67407a
            qd.a r1 = r1.f74283b
            com.fasterxml.jackson.core.a r1 = r1.f74274f
            int r4 = r2.length
            r0 = 0
            r3.j(r1, r2, r0, r4)
            return
    }

    @Override // p303od.l
    public final void g(java.lang.Object r3, com.fasterxml.jackson.core.f r4, p303od.w r5, p440vd.d r6) throws java.io.IOException {
            r2 = this;
            byte[] r3 = (byte[]) r3
            com.fasterxml.jackson.core.k r2 = com.fasterxml.jackson.core.k.VALUE_EMBEDDED_OBJECT
            md.a r2 = r6.d(r3, r2)
            md.a r2 = r6.e(r4, r2)
            od.u r5 = r5.f67407a
            qd.a r5 = r5.f74283b
            com.fasterxml.jackson.core.a r5 = r5.f74274f
            int r0 = r3.length
            r1 = 0
            r4.j(r5, r3, r1, r0)
            r6.f(r4, r2)
            return
    }
}
