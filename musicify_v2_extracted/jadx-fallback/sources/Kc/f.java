package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Ic.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.f f10778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.f f10779c;

    public f(Ic.f r1, Ic.f r2) {
            r0 = this;
            r0.<init>()
            r0.f10778b = r1
            r0.f10779c = r2
            return
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r2) {
            r1 = this;
            Ic.f r0 = r1.f10778b
            r0.b(r2)
            Ic.f r1 = r1.f10779c
            r1.b(r2)
            return
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof Kc.f
            r1 = 0
            if (r0 == 0) goto L1d
            Kc.f r4 = (Kc.f) r4
            Ic.f r0 = r4.f10778b
            Ic.f r2 = r3.f10778b
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1d
            Ic.f r3 = r3.f10779c
            Ic.f r4 = r4.f10779c
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L1d
            r3 = 1
            return r3
        L1d:
            return r1
    }

    @Override // Ic.f
    public final int hashCode() {
            r1 = this;
            Ic.f r0 = r1.f10778b
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            Ic.f r1 = r1.f10779c
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DataCacheKey{sourceKey="
            r0.<init>(r1)
            Ic.f r1 = r2.f10778b
            r0.append(r1)
            java.lang.String r1 = ", signature="
            r0.append(r1)
            Ic.f r2 = r2.f10779c
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
