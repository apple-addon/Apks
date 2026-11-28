package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S extends X2.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f27680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Z2.k1 f27681e;

    public S() {
            r2 = this;
            r0 = 3
            r1 = 0
            r2.<init>(r1, r0)
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r2.f27680d = r0
            Z2.k1$c r0 = Z2.k1.c.f27795a
            r2.f27681e = r0
            return
    }

    @Override // X2.k
    public final X2.s a() {
            r0 = this;
            java.util.ArrayList r0 = r0.f25531c
            java.lang.Object r0 = p042bi.v.B0(r0)
            X2.k r0 = (X2.k) r0
            if (r0 == 0) goto L12
            X2.s r0 = r0.a()
            if (r0 != 0) goto L11
            goto L12
        L11:
            return r0
        L12:
            X2.s$a r0 = X2.s.a.f25535a
            X2.s r0 = p135g3.B.b(r0)
            return r0
    }

    @Override // X2.k
    public final X2.k b() {
            r4 = this;
            Z2.S r0 = new Z2.S
            r0.<init>()
            long r1 = r4.f27680d
            r0.f27680d = r1
            Z2.k1 r1 = r4.f27681e
            r0.f27681e = r1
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
            java.lang.IllegalAccessError r0 = new java.lang.IllegalAccessError
            java.lang.String r1 = "You cannot set the modifier of an EmittableSizeBox"
            r0.<init>(r1)
            throw r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EmittableSizeBox(size="
            r0.<init>(r1)
            long r1 = r3.f27680d
            java.lang.String r1 = O1.h.d(r1)
            r0.append(r1)
            java.lang.String r1 = ", sizeMode="
            r0.append(r1)
            Z2.k1 r1 = r3.f27681e
            r0.append(r1)
            java.lang.String r1 = ", children=[\n"
            r0.append(r1)
            java.lang.String r3 = r3.d()
            r0.append(r3)
            java.lang.String r3 = "\n])"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
