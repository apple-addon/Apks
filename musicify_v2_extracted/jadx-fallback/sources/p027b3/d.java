package p027b3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends p027b3.e {
    public d() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1)
            X2.s$a r0 = X2.s.a.f25535a
            r2.f35005d = r0
            b3.g$b r0 = new b3.g$b
            r0.<init>(r1)
            r2.f35006e = r0
            return
    }

    @Override // X2.k
    public final X2.k b() {
            r4 = this;
            b3.d r0 = new b3.d
            r0.<init>()
            X2.s r1 = r4.f35005d
            r0.f35005d = r1
            b3.g$b r1 = r4.f35006e
            r0.f35006e = r1
            java.util.ArrayList r1 = r0.f25531c
            java.util.ArrayList r4 = r4.f25531c
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r4, r3)
            r2.<init>(r3)
            java.util.Iterator r4 = r4.iterator()
        L20:
            boolean r3 = r4.hasNext()
            if (r3 == 0) goto L34
            java.lang.Object r3 = r4.next()
            X2.k r3 = (X2.k) r3
            X2.k r3 = r3.b()
            r2.add(r3)
            goto L20
        L34:
            r1.addAll(r2)
            return r0
    }
}
