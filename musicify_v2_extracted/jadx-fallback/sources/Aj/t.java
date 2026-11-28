package Aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Aj.t f535a = null;

    static {
            Aj.t r0 = new Aj.t
            r0.<init>()
            Aj.t.f535a = r0
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            Ei.v r8 = (Ei.InterfaceC1088v) r8
            Aj.v r7 = Aj.v.f537a
            java.lang.String r7 = "$this$Checks"
            kotlin.jvm.internal.l.g(r8, r7)
            Ei.k r7 = r8.d()
            java.lang.String r0 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.l.f(r7, r0)
            boolean r1 = r7 instanceof Ei.InterfaceC1072e
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L26
            Ei.e r7 = (Ei.InterfaceC1072e) r7
            dj.f r1 = Bi.m.f1460e
            dj.d r1 = Bi.s.a.f1519a
            boolean r7 = Bi.m.b(r7, r1)
            if (r7 == 0) goto L26
            r7 = r3
            goto L27
        L26:
            r7 = r2
        L27:
            r1 = 0
            if (r7 != 0) goto L134
            java.util.Collection r7 = r8.k()
            java.lang.String r4 = "getOverriddenDescriptors(...)"
            kotlin.jvm.internal.l.f(r7, r4)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            r4 = r7
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L3f
            goto L67
        L3f:
            java.util.Iterator r7 = r7.iterator()
        L43:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L67
            java.lang.Object r4 = r7.next()
            Ei.v r4 = (Ei.InterfaceC1088v) r4
            Ei.k r4 = r4.d()
            kotlin.jvm.internal.l.f(r4, r0)
            boolean r5 = r4 instanceof Ei.InterfaceC1072e
            if (r5 == 0) goto L43
            Ei.e r4 = (Ei.InterfaceC1072e) r4
            dj.f r5 = Bi.m.f1460e
            dj.d r5 = Bi.s.a.f1519a
            boolean r4 = Bi.m.b(r4, r5)
            if (r4 == 0) goto L43
            return r1
        L67:
            Ei.k r7 = r8.d()
            boolean r4 = r7 instanceof Ei.InterfaceC1072e
            if (r4 == 0) goto L72
            Ei.e r7 = (Ei.InterfaceC1072e) r7
            goto L73
        L72:
            r7 = r1
        L73:
            if (r7 == 0) goto Le7
            boolean r4 = p151gj.j.f(r7)
            if (r4 == 0) goto L7c
            goto L7d
        L7c:
            r7 = r1
        L7d:
            if (r7 == 0) goto Le7
            uj.H r7 = r7.m()
            if (r7 == 0) goto Le7
            uj.o0 r7 = D1.c.v(r7)
            if (r7 != 0) goto L8c
            goto Le7
        L8c:
            uj.z r4 = r8.getReturnType()
            if (r4 != 0) goto L93
            goto Le7
        L93:
            dj.f r5 = r8.getName()
            dj.f r6 = Aj.w.f544d
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto Le7
            dj.f r5 = Bi.m.f1460e
            dj.d r5 = Bi.s.a.f1530h
            boolean r5 = Bi.m.C(r4, r5)
            if (r5 != 0) goto Laf
            boolean r4 = Bi.m.F(r4)
            if (r4 == 0) goto Le7
        Laf:
            java.util.List r4 = r8.g()
            int r4 = r4.size()
            if (r4 != r3) goto Le7
            java.util.List r3 = r8.g()
            java.lang.Object r2 = r3.get(r2)
            Ei.n0 r2 = (Ei.n0) r2
            uj.z r2 = r2.getType()
            java.lang.String r3 = "getType(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            uj.o0 r2 = D1.c.v(r2)
            boolean r7 = kotlin.jvm.internal.l.c(r2, r7)
            if (r7 == 0) goto Le7
            java.util.List r7 = r8.w0()
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto Le7
            Ei.X r7 = r8.O()
            if (r7 != 0) goto Le7
            goto L134
        Le7:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r1 = "must override ''equals()'' in Any"
            r7.<init>(r1)
            Ei.k r1 = r8.d()
            kotlin.jvm.internal.l.f(r1, r0)
            boolean r0 = p151gj.j.f(r1)
            if (r0 == 0) goto L12f
            fj.q r0 = p130fj.n.f58190b
            Ei.k r8 = r8.d()
            java.lang.String r1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.l.e(r8, r1)
            Ei.e r8 = (Ei.InterfaceC1072e) r8
            uj.H r8 = r8.m()
            java.lang.String r1 = "getDefaultType(...)"
            kotlin.jvm.internal.l.f(r8, r1)
            uj.o0 r8 = D1.c.v(r8)
            java.lang.String r8 = r0.Y(r8)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = " or define ''equals(other: "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r8 = "): Boolean''"
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.append(r8)
        L12f:
            java.lang.String r7 = r7.toString()
            return r7
        L134:
            return r1
    }
}
