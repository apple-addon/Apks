package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class k0 extends kotlin.jvm.internal.H {
    public k0() {
            r0 = this;
            r0.<init>()
            return
    }

    public static p503yi.E k(kotlin.jvm.internal.AbstractC5259c r1) {
            vi.f r1 = r1.getOwner()
            boolean r0 = r1 instanceof p503yi.E
            if (r0 == 0) goto Lb
            yi.E r1 = (p503yi.E) r1
            return r1
        Lb:
            yi.h r1 = p503yi.C6935h.f85739b
            return r1
    }

    @Override // kotlin.jvm.internal.H
    public final p445vi.g a(kotlin.jvm.internal.C5266j r7) {
            r6 = this;
            yi.H r0 = new yi.H
            yi.E r1 = k(r7)
            java.lang.String r2 = r7.getName()
            java.lang.String r3 = r7.getSignature()
            java.lang.Object r5 = r7.getBoundReceiver()
            java.lang.String r6 = "container"
            kotlin.jvm.internal.l.g(r1, r6)
            java.lang.String r6 = "name"
            kotlin.jvm.internal.l.g(r2, r6)
            java.lang.String r6 = "signature"
            kotlin.jvm.internal.l.g(r3, r6)
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // kotlin.jvm.internal.H
    public final p445vi.d b(java.lang.Class r1) {
            r0 = this;
            yi.y r0 = p503yi.C6934g.a(r1)
            return r0
    }

    @Override // kotlin.jvm.internal.H
    public final p445vi.f c(java.lang.Class r3) {
            r2 = this;
            ge.o r2 = p503yi.C6934g.f85737a
            java.lang.String r2 = "jClass"
            kotlin.jvm.internal.l.g(r3, r2)
            ge.o r2 = p503yi.C6934g.f85738b
            r2.getClass()
            java.lang.Object r0 = r2.f58793b
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r1 = r0.get(r3)
            if (r1 != 0) goto L26
            java.lang.Object r2 = r2.f58792a
            oi.l r2 = (p308oi.l) r2
            java.lang.Object r1 = r2.invoke(r3)
            java.lang.Object r2 = r0.putIfAbsent(r3, r1)
            if (r2 != 0) goto L25
            goto L26
        L25:
            r1 = r2
        L26:
            vi.f r1 = (p445vi.f) r1
            return r1
    }

    @Override // kotlin.jvm.internal.H
    public final p445vi.i d(kotlin.jvm.internal.o r4) {
            r3 = this;
            yi.J r3 = new yi.J
            yi.E r0 = k(r4)
            java.lang.String r1 = r4.getName()
            java.lang.String r2 = r4.getSignature()
            java.lang.Object r4 = r4.getBoundReceiver()
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    @Override // kotlin.jvm.internal.H
    public final p445vi.j e(kotlin.jvm.internal.q r4) {
            r3 = this;
            yi.L r3 = new yi.L
            yi.E r0 = k(r4)
            java.lang.String r1 = r4.getName()
            java.lang.String r2 = r4.getSignature()
            java.lang.Object r4 = r4.getBoundReceiver()
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    @Override // kotlin.jvm.internal.H
    public final p445vi.m f(kotlin.jvm.internal.u r4) {
            r3 = this;
            yi.X r3 = new yi.X
            yi.E r0 = k(r4)
            java.lang.String r1 = r4.getName()
            java.lang.String r2 = r4.getSignature()
            java.lang.Object r4 = r4.getBoundReceiver()
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    @Override // kotlin.jvm.internal.H
    public final p445vi.n g(kotlin.jvm.internal.w r4) {
            r3 = this;
            yi.Y r3 = new yi.Y
            yi.E r0 = k(r4)
            java.lang.String r1 = r4.getName()
            java.lang.String r2 = r4.getSignature()
            java.lang.Object r4 = r4.getBoundReceiver()
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    @Override // kotlin.jvm.internal.H
    public final p445vi.o h(kotlin.jvm.internal.y r3) {
            r2 = this;
            yi.Z r2 = new yi.Z
            yi.E r0 = k(r3)
            java.lang.String r1 = r3.getName()
            java.lang.String r3 = r3.getSignature()
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // kotlin.jvm.internal.H
    public final java.lang.String i(kotlin.jvm.internal.InterfaceC5265i r12) {
            r11 = this;
            java.lang.Class r0 = r12.getClass()
            java.lang.Class<kotlin.Metadata> r1 = kotlin.Metadata.class
            java.lang.annotation.Annotation r0 = r0.getAnnotation(r1)
            kotlin.Metadata r0 = (kotlin.Metadata) r0
            r1 = 0
            if (r0 != 0) goto L11
            goto L95
        L11:
            java.lang.String[] r2 = r0.d1()
            int r3 = r2.length
            if (r3 != 0) goto L19
            r2 = r1
        L19:
            if (r2 != 0) goto L1c
            goto L95
        L1c:
            java.lang.String[] r1 = r0.d2()
            ej.f r3 = p065cj.h.f37361a
            java.lang.String r3 = "strings"
            kotlin.jvm.internal.l.g(r1, r3)
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream
            byte[] r2 = p065cj.a.a(r2)
            r3.<init>(r2)
            kotlin.Pair r2 = new kotlin.Pair
            ej.f r4 = p065cj.h.f37361a
            cj.f r1 = p065cj.h.g(r3, r1)
            Yi.h$a r4 = Yi.h.f27161X
            ej.f r5 = p065cj.h.f37361a
            r4.getClass()
            ej.d r6 = new ej.d
            r6.<init>(r3)
            java.lang.Object r3 = r4.a(r6, r5)
            ej.p r3 = (p109ej.p) r3
            r4 = 0
            r6.a(r4)     // Catch: p109ej.j -> Le1
            p109ej.b.b(r3)
            Yi.h r3 = (Yi.h) r3
            r2.<init>(r1, r3)
            java.lang.Object r1 = r2.component1()
            r7 = r1
            cj.f r7 = (p065cj.f) r7
            java.lang.Object r1 = r2.component2()
            r6 = r1
            Yi.h r6 = (Yi.h) r6
            cj.e r9 = new cj.e
            int[] r1 = r0.mv()
            int r0 = r0.xi()
            r0 = r0 & 8
            if (r0 == 0) goto L73
            r4 = 1
        L73:
            r9.<init>(r1, r4)
            java.lang.Class r5 = r12.getClass()
            aj.g r8 = new aj.g
            Yi.s r0 = r6.f27164M
            java.lang.String r1 = "getTypeTable(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r8.<init>(r0)
            xi.c r10 = p483xi.c.f84137a
            Ei.a r0 = p503yi.p0.f(r5, r6, r7, r8, r9, r10)
            Ei.a0 r0 = (Ei.a0) r0
            yi.H r1 = new yi.H
            yi.h r2 = p503yi.C6935h.f85739b
            r1.<init>(r2, r0)
        L95:
            if (r1 == 0) goto Ldc
            yi.H r0 = p503yi.p0.b(r1)
            if (r0 == 0) goto Ldc
            fj.q r11 = p503yi.m0.f85768a
            Ei.v r11 = r0.x()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            p503yi.m0.a(r11, r1)
            java.util.List r12 = r11.g()
            java.lang.String r0 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r12, r0)
            r0 = r12
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            yi.l0 r5 = p503yi.l0.f85766a
            java.lang.String r4 = ")"
            r6 = 48
            java.lang.String r2 = ", "
            java.lang.String r3 = "("
            p042bi.v.h0(r0, r1, r2, r3, r4, r5, r6)
            java.lang.String r12 = " -> "
            r1.append(r12)
            uj.z r11 = r11.getReturnType()
            kotlin.jvm.internal.l.d(r11)
            java.lang.String r11 = p503yi.m0.d(r11)
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            return r11
        Ldc:
            java.lang.String r11 = super.i(r12)
            return r11
        Le1:
            r0 = move-exception
            r11 = r0
            r11.f57396a = r3
            throw r11
    }

    @Override // kotlin.jvm.internal.H
    public final java.lang.String j(kotlin.jvm.internal.n r1) {
            r0 = this;
            java.lang.String r0 = r0.i(r1)
            return r0
    }
}
