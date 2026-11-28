package p027b3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends p027b3.b {
    public a() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1)
            X2.s$a r1 = X2.s.a.f25535a
            r2.f35001d = r1
            r2.f35002e = r0
            return
    }

    @Override // X2.k
    public final X2.k b() {
            r4 = this;
            b3.a r0 = new b3.a
            r0.<init>()
            X2.s r1 = r4.f35001d
            r0.f35001d = r1
            int r1 = r4.f35002e
            r0.f35002e = r1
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
