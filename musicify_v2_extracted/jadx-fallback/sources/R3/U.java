package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U extends p509z3.B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uf.E<Z3.J> f16699c;

    public U(java.lang.String r4, Uf.l0 r5) {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r4, r1, r2, r0)
            Uf.E r4 = Uf.E.y(r5)
            r3.f16699c = r4
            return
    }

    @Override // p509z3.B, java.lang.Throwable
    public final java.lang.String getMessage() {
            r2 = this;
            java.lang.String r0 = super.getMessage()
            Uf.E<Z3.J> r2 = r2.f16699c
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto Ld
            return r0
        Ld:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "\nsniff failures: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            return r2
    }
}
