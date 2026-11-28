package p081dd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Ic.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f56744b;

    public d(java.lang.Object r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r2, r0)
            r1.f56744b = r2
            return
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r2) {
            r1 = this;
            java.lang.Object r1 = r1.f56744b
            java.lang.String r1 = r1.toString()
            java.nio.charset.Charset r0 = Ic.f.f7587a
            byte[] r1 = r1.getBytes(r0)
            r2.update(r1)
            return
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p081dd.d
            if (r0 == 0) goto Lf
            dd.d r2 = (p081dd.d) r2
            java.lang.Object r1 = r1.f56744b
            java.lang.Object r2 = r2.f56744b
            boolean r1 = r1.equals(r2)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // Ic.f
    public final int hashCode() {
            r0 = this;
            java.lang.Object r0 = r0.f56744b
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ObjectKey{object="
            r0.<init>(r1)
            java.lang.Object r2 = r2.f56744b
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
