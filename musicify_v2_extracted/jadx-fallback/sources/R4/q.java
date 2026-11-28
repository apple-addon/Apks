package R4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O4.H f16924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.c0<O4.G> f16925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f16927d;

    public q(O4.H r2) {
            r1 = this;
            java.lang.String r0 = "graph"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f16924a = r2
            F.c0 r2 = new F.c0
            r0 = 0
            r2.<init>(r0)
            r1.f16925b = r2
            return
    }

    public final void a(O4.G r7) {
            r6 = this;
            java.lang.String r0 = "node"
            kotlin.jvm.internal.l.g(r7, r0)
            R4.o r0 = r7.f14633b
            int r1 = r0.f16919e
            java.lang.String r2 = r0.f16920f
            if (r1 != 0) goto L18
            if (r2 == 0) goto L10
            goto L18
        L10:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML."
            r6.<init>(r7)
            throw r6
        L18:
            O4.H r3 = r6.f16924a
            R4.o r4 = r3.f14633b
            java.lang.String r4 = r4.f16920f
            java.lang.String r5 = "Destination "
            if (r4 == 0) goto L47
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 != 0) goto L29
            goto L47
        L29:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r5)
            r6.append(r7)
            java.lang.String r7 = " cannot have the same route as graph "
            r6.append(r7)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        L47:
            R4.o r2 = r3.f14633b
            int r2 = r2.f16919e
            if (r1 == r2) goto L71
            F.c0<O4.G> r6 = r6.f16925b
            java.lang.Object r1 = r6.e(r1)
            O4.G r1 = (O4.G) r1
            if (r1 != r7) goto L58
            return
        L58:
            O4.H r2 = r7.f14634c
            if (r2 != 0) goto L69
            if (r1 == 0) goto L61
            r2 = 0
            r1.f14634c = r2
        L61:
            r7.f14634c = r3
            int r0 = r0.f16919e
            r6.g(r0, r7)
            return
        L69:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Destination already has a parent set. Call NavGraph.remove() to remove the previous parent."
            r6.<init>(r7)
            throw r6
        L71:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r5)
            r6.append(r7)
            java.lang.String r7 = " cannot have the same id as graph "
            r6.append(r7)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }

    public final O4.G b(int r6, O4.G r7, O4.G r8, boolean r9) {
            r5 = this;
            F.c0<O4.G> r0 = r5.f16925b
            java.lang.Object r1 = r0.e(r6)
            O4.G r1 = (O4.G) r1
            r2 = 0
            if (r8 == 0) goto L1e
            boolean r3 = kotlin.jvm.internal.l.c(r1, r8)
            if (r3 == 0) goto L1c
            O4.H r3 = r1.f14634c
            O4.H r4 = r8.f14634c
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L1c
            return r1
        L1c:
            r1 = r2
            goto L21
        L1e:
            if (r1 == 0) goto L21
            return r1
        L21:
            O4.H r5 = r5.f16924a
            if (r9 == 0) goto L59
            F.f0 r1 = new F.f0
            r1.<init>(r0)
            Fj.i r0 = Fj.p.t(r1)
            Fj.a r0 = (Fj.a) r0
            java.util.Iterator r0 = r0.iterator()
        L34:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L58
            java.lang.Object r1 = r0.next()
            O4.G r1 = (O4.G) r1
            boolean r3 = r1 instanceof O4.H
            if (r3 == 0) goto L54
            boolean r3 = kotlin.jvm.internal.l.c(r1, r7)
            if (r3 != 0) goto L54
            O4.H r1 = (O4.H) r1
            R4.q r1 = r1.f14644g
            r3 = 1
            O4.G r1 = r1.b(r6, r5, r8, r3)
            goto L55
        L54:
            r1 = r2
        L55:
            if (r1 == 0) goto L34
            goto L59
        L58:
            r1 = r2
        L59:
            if (r1 != 0) goto L72
            O4.H r0 = r5.f14634c
            if (r0 == 0) goto L71
            boolean r7 = r0.equals(r7)
            if (r7 != 0) goto L71
            O4.H r7 = r5.f14634c
            kotlin.jvm.internal.l.d(r7)
            R4.q r7 = r7.f14644g
            O4.G r5 = r7.b(r6, r5, r8, r9)
            return r5
        L71:
            return r2
        L72:
            return r1
    }

    public final O4.G.b c(O4.G.b r6, Ei.S r7, boolean r8, O4.G r9) {
            r5 = this;
            java.lang.String r0 = "lastVisited"
            kotlin.jvm.internal.l.g(r9, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            O4.H r5 = r5.f16924a
            java.util.Iterator r1 = r5.iterator()
        L10:
            r2 = r1
            R4.p r2 = (R4.p) r2
            boolean r3 = r2.hasNext()
            r4 = 0
            if (r3 == 0) goto L30
            java.lang.Object r2 = r2.next()
            O4.G r2 = (O4.G) r2
            boolean r3 = kotlin.jvm.internal.l.c(r2, r9)
            if (r3 != 0) goto L2a
            O4.G$b r4 = r2.q(r7)
        L2a:
            if (r4 == 0) goto L10
            r0.add(r4)
            goto L10
        L30:
            java.lang.Comparable r0 = p042bi.v.n0(r0)
            O4.G$b r0 = (O4.G.b) r0
            O4.H r1 = r5.f14634c
            if (r1 == 0) goto L46
            if (r8 == 0) goto L46
            boolean r8 = r1.equals(r9)
            if (r8 != 0) goto L46
            O4.G$b r4 = r1.A(r7, r5)
        L46:
            O4.G$b[] r5 = new O4.G.b[]{r6, r0, r4}
            java.util.List r5 = p042bi.n.P(r5)
            java.lang.Comparable r5 = p042bi.v.n0(r5)
            O4.G$b r5 = (O4.G.b) r5
            return r5
    }

    public final void d(int r3) {
            r2 = this;
            O4.H r0 = r2.f16924a
            R4.o r1 = r0.f14633b
            int r1 = r1.f16919e
            if (r3 == r1) goto Le
            r2.f16926c = r3
            r3 = 0
            r2.f16927d = r3
            return
        Le:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r1 = "Start destination "
            r2.<init>(r1)
            r2.append(r3)
            java.lang.String r3 = " cannot use the same id as the graph "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }
}
