package S9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements p044bk.c<java.util.List<? extends S9.e>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S9.a f19186a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.C4961d f19187b = null;

    static {
            S9.a r0 = new S9.a
            r0.<init>()
            S9.a.f19186a = r0
            r0 = 0
            dk.e[] r0 = new p088dk.e[r0]
            I.W0 r1 = new I.W0
            r2 = 1
            r1.<init>(r2)
            java.lang.String r4 = "appList"
            boolean r2 = Gj.A.Q(r4)
            if (r2 != 0) goto L39
            dk.a r8 = new dk.a
            r8.<init>(r4)
            r1.invoke(r8)
            dk.f r3 = new dk.f
            dk.j$a r5 = dk.j.a.f56976a
            java.util.ArrayList r1 = r8.f56942c
            int r6 = r1.size()
            java.util.List r7 = p042bi.n.m0(r0)
            r3.<init>(r4, r5, r6, r7, r8)
            fk.d r0 = new fk.d
            r0.<init>(r3)
            S9.a.f19187b = r0
            return
        L39:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Blank serial names are prohibited"
            r0.<init>(r1)
            throw r0
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r10) {
            r9 = this;
            java.lang.String r9 = "decoder"
            kotlin.jvm.internal.l.g(r10, r9)
            boolean r9 = r10 instanceof gk.k
            r0 = 0
            if (r9 == 0) goto Ld
            gk.k r10 = (gk.k) r10
            goto Le
        Ld:
            r10 = r0
        Le:
            if (r10 == 0) goto Lc3
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            gk.l r10 = r10.A()
            boolean r1 = r10 instanceof gk.C5006d
            if (r1 != 0) goto L1f
            goto Lc2
        L1f:
            gk.d r10 = (gk.C5006d) r10
            java.util.List<gk.l> r10 = r10.f58903a
            java.util.Iterator r10 = r10.iterator()
        L27:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto Lc2
            java.lang.Object r1 = r10.next()
            gk.l r1 = (gk.l) r1
            boolean r2 = r1 instanceof gk.y
            if (r2 == 0) goto L27
            java.util.Map r1 = (java.util.Map) r1
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
            r2 = r0
            r3 = r2
            r4 = r3
        L44:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto Lb0
            java.lang.Object r5 = r1.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getKey()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r5.getValue()
            gk.l r5 = (gk.l) r5
            int r7 = r6.hashCode()
            r8 = 3355(0xd1b, float:4.701E-42)
            if (r7 == r8) goto L99
            r8 = 3373707(0x337a8b, float:4.72757E-39)
            if (r7 == r8) goto L81
            r8 = 1028554472(0x3d4e7ee8, float:0.050413996)
            if (r7 == r8) goto L6f
            goto L44
        L6f:
            java.lang.String r7 = "created"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L78
            goto L44
        L78:
            gk.B r4 = gk.m.l(r5)
            java.lang.Long r4 = gk.m.n(r4)
            goto L44
        L81:
            java.lang.String r7 = "name"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L8a
            goto L44
        L8a:
            gk.B r3 = gk.m.l(r5)
            boolean r5 = r3 instanceof gk.w
            if (r5 == 0) goto L94
            r3 = r0
            goto L44
        L94:
            java.lang.String r3 = r3.d()
            goto L44
        L99:
            java.lang.String r7 = "id"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L44
            gk.B r2 = gk.m.l(r5)
            boolean r5 = r2 instanceof gk.w
            if (r5 == 0) goto Lab
            r2 = r0
            goto L44
        Lab:
            java.lang.String r2 = r2.d()
            goto L44
        Lb0:
            java.util.ArrayList r1 = S9.f.f19203a
            boolean r1 = r1.contains(r2)
            if (r1 != 0) goto L27
            S9.e r1 = new S9.e
            r1.<init>(r2, r3, r4)
            r9.add(r1)
            goto L27
        Lc2:
            return r9
        Lc3:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Error with deserialization of AppPermissionsData"
            r9.<init>(r10)
            throw r9
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.d r0 = S9.a.f19187b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r5, java.lang.Object r6) {
            r4 = this;
            java.util.List r6 = (java.util.List) r6
            java.lang.String r4 = "encoder"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "value"
            kotlin.jvm.internal.l.g(r6, r4)
            boolean r4 = r5 instanceof gk.p
            if (r4 == 0) goto L13
            gk.p r5 = (gk.p) r5
            goto L14
        L13:
            r5 = 0
        L14:
            if (r5 == 0) goto L71
            gk.e r4 = new gk.e
            r4.<init>()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L21:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r0 = r6.next()
            S9.e r0 = (S9.e) r0
            gk.z r1 = new gk.z
            r1.<init>()
            java.lang.String r2 = r0.f19200a
            if (r2 == 0) goto L3f
            java.lang.String r3 = "id"
            gk.B r2 = gk.m.c(r2)
            r1.b(r2, r3)
        L3f:
            java.lang.String r2 = r0.f19201b
            if (r2 == 0) goto L4c
            java.lang.String r3 = "name"
            gk.B r2 = gk.m.c(r2)
            r1.b(r2, r3)
        L4c:
            java.lang.Long r0 = r0.f19202c
            if (r0 == 0) goto L61
            long r2 = r0.longValue()
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            gk.B r0 = gk.m.b(r0)
            java.lang.String r2 = "created"
            r1.b(r0, r2)
        L61:
            gk.y r0 = r1.a()
            r4.a(r0)
            goto L21
        L69:
            gk.d r4 = r4.b()
            r5.E(r4)
            return
        L71:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Error with serialization of AppPermissionsData"
            r4.<init>(r5)
            throw r4
    }
}
