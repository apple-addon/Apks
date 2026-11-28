package p151gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p082de.AbstractC4927f {
    public static final void h1(Ei.InterfaceC1072e r5, java.util.LinkedHashSet<Ei.InterfaceC1072e> r6, p288nj.l r7, boolean r8) {
            nj.d r0 = p288nj.d.f66111o
            r1 = 2
            java.util.Collection r0 = nj.o.a.a(r7, r0, r1)
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L87
            java.lang.Object r1 = r0.next()
            Ei.k r1 = (Ei.InterfaceC1078k) r1
            boolean r2 = r1 instanceof Ei.InterfaceC1072e
            if (r2 == 0) goto Lb
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            boolean r2 = r1.h0()
            r3 = 0
            if (r2 == 0) goto L46
            dj.f r1 = r1.getName()
            java.lang.String r2 = "getName(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            Mi.c r2 = Mi.c.WHEN_GET_ALL_DESCRIPTORS
            Ei.h r1 = r7.g(r1, r2)
            boolean r2 = r1 instanceof Ei.InterfaceC1072e
            if (r2 == 0) goto L3a
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            goto L46
        L3a:
            boolean r2 = r1 instanceof Ei.f0
            if (r2 == 0) goto L45
            Ei.f0 r1 = (Ei.f0) r1
            Ei.e r1 = r1.r()
            goto L46
        L45:
            r1 = r3
        L46:
            if (r1 != 0) goto L49
            goto Lb
        L49:
            if (r5 == 0) goto L81
            int r2 = p151gj.h.f58874a
            uj.Y r2 = r1.i()
            java.util.Collection r2 = r2.b()
            java.util.Iterator r2 = r2.iterator()
        L59:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L72
            java.lang.Object r3 = r2.next()
            uj.z r3 = (p426uj.AbstractC6333z) r3
            Ei.e r4 = r5.a()
            boolean r3 = p151gj.h.p(r3, r4)
            if (r3 == 0) goto L59
            r6.add(r1)
        L72:
            if (r8 == 0) goto Lb
            nj.l r1 = r1.S()
            java.lang.String r2 = "getUnsubstitutedInnerClassesScope(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            h1(r5, r6, r1, r8)
            goto Lb
        L81:
            r5 = 27
            p151gj.h.a(r5)
            throw r3
        L87:
            return
    }
}
