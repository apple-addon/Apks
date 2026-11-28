package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class I extends hk.AbstractC5020b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final gk.y f59274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p088dk.e f59275h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f59276j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f59277k;

    public /* synthetic */ I(gk.AbstractC5005c r2, gk.y r3, java.lang.String r4, int r5) {
            r1 = this;
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L6
            r4 = r0
        L6:
            r1.<init>(r2, r3, r4, r0)
            return
    }

    public I(gk.AbstractC5005c r2, gk.y r3, java.lang.String r4, p088dk.e r5) {
            r1 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3, r4)
            r1.f59274g = r3
            r1.f59275h = r5
            return
    }

    public gk.y F() {
            r0 = this;
            gk.y r0 = r0.f59274g
            return r0
    }

    @Override // hk.AbstractC5020b, ek.a, ek.b
    public void c(p088dk.e r4) {
            r3 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r4, r0)
            gk.c r0 = r3.f59334d
            boolean r1 = hk.B.c(r4, r0)
            if (r1 != 0) goto L9b
            dk.i r1 = r4.getKind()
            boolean r1 = r1 instanceof p088dk.c
            if (r1 == 0) goto L17
            goto L9b
        L17:
            hk.B.d(r4, r0)
            gk.i r1 = r3.f59336f
            boolean r1 = r1.f58929i
            if (r1 != 0) goto L25
            java.util.Set r4 = fk.C4956a0.a(r4)
            goto L45
        L25:
            java.util.Set r1 = fk.C4956a0.a(r4)
            hk.s$a<java.util.Map<java.lang.String, java.lang.Integer>> r2 = hk.B.f59264a
            hk.s r0 = r0.f58902c
            java.lang.Object r4 = r0.a(r4, r2)
            java.util.Map r4 = (java.util.Map) r4
            if (r4 == 0) goto L3a
            java.util.Set r4 = r4.keySet()
            goto L3b
        L3a:
            r4 = 0
        L3b:
            if (r4 != 0) goto L3f
            bi.z r4 = p042bi.z.f36260a
        L3f:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.LinkedHashSet r4 = p042bi.L.u(r1, r4)
        L45:
            gk.y r0 = r3.F()
            java.util.Map<java.lang.String, gk.l> r0 = r0.f58943a
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L53:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L9b
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = r4.contains(r1)
            if (r2 != 0) goto L53
            java.lang.String r2 = r3.f59335e
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 == 0) goto L6e
            goto L53
        L6e:
            java.lang.String r4 = "Encountered an unknown key '"
            java.lang.String r0 = "' at element: "
            java.lang.StringBuilder r4 = H.C1151a.h(r4, r1, r0)
            java.lang.String r0 = r3.w()
            r4.append(r0)
            java.lang.String r0 = "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: "
            r4.append(r0)
            gk.y r3 = r3.F()
            java.lang.String r3 = r3.toString()
            r0 = -1
            java.lang.CharSequence r3 = O1.q.o(r0, r3)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            hk.u r3 = O1.q.d(r0, r3)
            throw r3
        L9b:
            return
    }

    @Override // hk.AbstractC5020b, ek.c
    public final ek.a e(p088dk.e r5) {
            r4 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r5, r0)
            dk.e r0 = r4.f59275h
            if (r5 != r0) goto L6d
            hk.I r5 = new hk.I
            gk.l r1 = r4.y()
            java.lang.String r2 = r0.h()
            boolean r3 = r1 instanceof gk.y
            if (r3 == 0) goto L21
            gk.y r1 = (gk.y) r1
            gk.c r2 = r4.f59334d
            java.lang.String r4 = r4.f59335e
            r5.<init>(r2, r1, r4, r0)
            return r5
        L21:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Expected "
            r5.<init>(r0)
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<gk.y> r3 = gk.y.class
            vi.d r3 = r0.b(r3)
            java.lang.String r3 = r3.i()
            r5.append(r3)
            java.lang.String r3 = ", but had "
            r5.append(r3)
            java.lang.Class r3 = r1.getClass()
            vi.d r0 = r0.b(r3)
            java.lang.String r0 = r0.i()
            r5.append(r0)
            java.lang.String r0 = " as the serialized body of "
            r5.append(r0)
            r5.append(r2)
            java.lang.String r0 = " at element: "
            r5.append(r0)
            java.lang.String r4 = r4.w()
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = r1.toString()
            r0 = -1
            hk.u r4 = O1.q.e(r4, r5, r0)
            throw r4
        L6d:
            ek.a r4 = super.e(r5)
            return r4
    }

    @Override // Ei.q0
    public java.lang.String r(p088dk.e r7, int r8) {
            r6 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r7, r0)
            gk.c r0 = r6.f59334d
            hk.B.d(r7, r0)
            java.lang.String r1 = r7.e(r8)
            gk.i r2 = r6.f59336f
            boolean r2 = r2.f58929i
            if (r2 != 0) goto L16
            goto L8f
        L16:
            gk.y r2 = r6.F()
            java.util.Map<java.lang.String, gk.l> r2 = r2.f58943a
            java.util.Set r2 = r2.keySet()
            boolean r2 = r2.contains(r1)
            if (r2 == 0) goto L27
            goto L8f
        L27:
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r0, r2)
            hk.s$a<java.util.Map<java.lang.String, java.lang.Integer>> r2 = hk.B.f59264a
            G5.k r3 = new G5.k
            r4 = 5
            r3.<init>(r7, r4, r0)
            hk.s r0 = r0.f58902c
            r0.getClass()
            java.lang.Object r4 = r0.a(r7, r2)
            if (r4 == 0) goto L40
            goto L5a
        L40:
            java.lang.Object r4 = r3.invoke()
            java.util.concurrent.ConcurrentHashMap r0 = r0.f59371a
            java.lang.Object r3 = r0.get(r7)
            if (r3 != 0) goto L55
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r5 = 2
            r3.<init>(r5)
            r0.put(r7, r3)
        L55:
            java.util.Map r3 = (java.util.Map) r3
            r3.put(r2, r4)
        L5a:
            java.util.Map r4 = (java.util.Map) r4
            gk.y r6 = r6.F()
            java.util.Map<java.lang.String, gk.l> r6 = r6.f58943a
            java.util.Set r6 = r6.keySet()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L6c:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L89
            java.lang.Object r7 = r6.next()
            r0 = r7
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r0 = r4.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L82
            goto L6c
        L82:
            int r0 = r0.intValue()
            if (r0 != r8) goto L6c
            goto L8a
        L89:
            r7 = 0
        L8a:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L8f
            return r7
        L8f:
            return r1
    }

    @Override // hk.AbstractC5020b, ek.c
    public final boolean t0() {
            r1 = this;
            boolean r0 = r1.f59277k
            if (r0 != 0) goto Lc
            boolean r1 = super.t0()
            if (r1 == 0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // ek.a
    public int v0(p088dk.e r10) {
            r9 = this;
            r0 = 1
            java.lang.String r1 = "descriptor"
            kotlin.jvm.internal.l.g(r10, r1)
        L6:
            int r1 = r9.f59276j
            int r2 = r10.d()
            if (r1 >= r2) goto Lc8
            int r1 = r9.f59276j
            int r2 = r1 + 1
            r9.f59276j = r2
            java.lang.String r1 = r9.r(r10, r1)
            java.lang.String r2 = "nestedName"
            kotlin.jvm.internal.l.g(r1, r2)
            java.io.Serializable r2 = r9.f3470c
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.lang.Object r2 = p042bi.v.m0(r2)
            java.lang.String r2 = (java.lang.String) r2
            int r2 = r9.f59276j
            int r2 = r2 - r0
            r3 = 0
            r9.f59277k = r3
            gk.y r4 = r9.F()
            boolean r4 = r4.containsKey(r1)
            gk.c r5 = r9.f59334d
            if (r4 != 0) goto L56
            gk.i r4 = r5.f58900a
            boolean r4 = r4.f58925e
            if (r4 != 0) goto L51
            boolean r4 = r10.i(r2)
            if (r4 != 0) goto L51
            dk.e r4 = r10.g(r2)
            boolean r4 = r4.b()
            if (r4 == 0) goto L51
            r4 = r0
            goto L52
        L51:
            r4 = r3
        L52:
            r9.f59277k = r4
            if (r4 == 0) goto L6
        L56:
            gk.i r4 = r9.f59336f
            boolean r4 = r4.f58927g
            if (r4 == 0) goto Lc7
            boolean r4 = r10.i(r2)
            dk.e r6 = r10.g(r2)
            if (r4 == 0) goto L75
            boolean r7 = r6.b()
            if (r7 != 0) goto L75
            gk.l r7 = r9.x(r1)
            boolean r7 = r7 instanceof gk.w
            if (r7 == 0) goto L75
            goto L6
        L75:
            dk.i r7 = r6.getKind()
            dk.i$b r8 = dk.i.b.f56975a
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto Lc7
            boolean r7 = r6.b()
            if (r7 == 0) goto L90
            gk.l r7 = r9.x(r1)
            boolean r7 = r7 instanceof gk.w
            if (r7 == 0) goto L90
            goto Lc7
        L90:
            gk.l r1 = r9.x(r1)
            boolean r7 = r1 instanceof gk.B
            r8 = 0
            if (r7 == 0) goto L9c
            gk.B r1 = (gk.B) r1
            goto L9d
        L9c:
            r1 = r8
        L9d:
            if (r1 == 0) goto Laa
            fk.F r7 = gk.m.f58931a
            boolean r7 = r1 instanceof gk.w
            if (r7 == 0) goto La6
            goto Laa
        La6:
            java.lang.String r8 = r1.d()
        Laa:
            if (r8 != 0) goto Lad
            goto Lc7
        Lad:
            int r1 = hk.B.a(r6, r5, r8)
            gk.i r5 = r5.f58900a
            boolean r5 = r5.f58925e
            if (r5 != 0) goto Lbe
            boolean r5 = r6.b()
            if (r5 == 0) goto Lbe
            r3 = r0
        Lbe:
            r5 = -3
            if (r1 != r5) goto Lc7
            if (r4 != 0) goto L6
            if (r3 == 0) goto Lc7
            goto L6
        Lc7:
            return r2
        Lc8:
            r9 = -1
            return r9
    }

    @Override // hk.AbstractC5020b
    public gk.l x(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r2, r0)
            gk.y r1 = r1.F()
            java.lang.Object r1 = p042bi.H.q(r2, r1)
            gk.l r1 = (gk.l) r1
            return r1
    }

    @Override // hk.AbstractC5020b
    public /* bridge */ /* synthetic */ gk.l z() {
            r0 = this;
            gk.y r0 = r0.F()
            return r0
    }
}
