package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L extends X2.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public X2.s f27658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.widget.RemoteViews f27660f;

    public L() {
            r2 = this;
            r0 = 3
            r1 = 0
            r2.<init>(r1, r0)
            X2.s$a r0 = X2.s.a.f25535a
            r2.f27658d = r0
            r0 = -1
            r2.f27659e = r0
            return
    }

    @Override // X2.k
    public final X2.s a() {
            r0 = this;
            X2.s r0 = r0.f27658d
            return r0
    }

    @Override // X2.k
    public final X2.k b() {
            r4 = this;
            Z2.L r0 = new Z2.L
            r0.<init>()
            X2.s r1 = r4.f27658d
            r0.f27658d = r1
            android.widget.RemoteViews r1 = r4.f27660f
            if (r1 == 0) goto L19
            if (r1 == 0) goto L12
            r0.f27660f = r1
            goto L19
        L12:
            java.lang.String r4 = "remoteViews"
            kotlin.jvm.internal.l.m(r4)
            r4 = 0
            throw r4
        L19:
            int r1 = r4.f27659e
            r0.f27659e = r1
            java.util.ArrayList r1 = r0.f25531c
            java.util.ArrayList r4 = r4.f25531c
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r4, r3)
            r2.<init>(r3)
            java.util.Iterator r4 = r4.iterator()
        L30:
            boolean r3 = r4.hasNext()
            if (r3 == 0) goto L44
            java.lang.Object r3 = r4.next()
            X2.k r3 = (X2.k) r3
            X2.k r3 = r3.b()
            r2.add(r3)
            goto L30
        L44:
            r1.addAll(r2)
            return r0
    }

    @Override // X2.k
    public final void c(X2.s r1) {
            r0 = this;
            r0.f27658d = r1
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AndroidRemoteViews(modifier="
            r0.<init>(r1)
            X2.s r1 = r3.f27658d
            r0.append(r1)
            java.lang.String r1 = ", containerViewId="
            r0.append(r1)
            int r1 = r3.f27659e
            r0.append(r1)
            java.lang.String r1 = ", remoteViews="
            r0.append(r1)
            android.widget.RemoteViews r1 = r3.f27660f
            r2 = 0
            if (r1 == 0) goto L29
            if (r1 == 0) goto L23
            goto L2a
        L23:
            java.lang.String r3 = "remoteViews"
            kotlin.jvm.internal.l.m(r3)
            throw r2
        L29:
            r1 = r2
        L2a:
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
