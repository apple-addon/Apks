package p135g3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends X2.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public X2.s f58572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p135g3.C4987a f58573e;

    public n() {
            r2 = this;
            r0 = 3
            r1 = 0
            r2.<init>(r1, r0)
            X2.s$a r0 = X2.s.a.f25535a
            r2.f58572d = r0
            g3.a r0 = p135g3.C4987a.f58546c
            r2.f58573e = r0
            return
    }

    @Override // X2.k
    public final X2.s a() {
            r0 = this;
            X2.s r0 = r0.f58572d
            return r0
    }

    @Override // X2.k
    public final X2.k b() {
            r4 = this;
            g3.n r0 = new g3.n
            r0.<init>()
            X2.s r1 = r4.f58572d
            r0.f58572d = r1
            g3.a r1 = r4.f58573e
            r0.f58573e = r1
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

    @Override // X2.k
    public final void c(X2.s r1) {
            r0 = this;
            r0.f58572d = r1
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EmittableBox(modifier="
            r0.<init>(r1)
            X2.s r1 = r2.f58572d
            r0.append(r1)
            java.lang.String r1 = ", contentAlignment="
            r0.append(r1)
            g3.a r1 = r2.f58573e
            r0.append(r1)
            java.lang.String r1 = "children=[\n"
            r0.append(r1)
            java.lang.String r2 = r2.d()
            r0.append(r2)
            java.lang.String r2 = "\n])"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
