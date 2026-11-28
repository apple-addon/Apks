package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z {
    public static final p426uj.Z a(Ei.InterfaceC1072e r4, Ei.InterfaceC1072e r5) {
            java.lang.String r0 = "from"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "to"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.List r0 = r4.n()
            r0.size()
            java.util.List r0 = r5.n()
            r0.size()
            uj.a0$a r0 = p426uj.a0.f77035b
            java.util.List r4 = r4.n()
            java.lang.String r0 = "getDeclaredTypeParameters(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r3 = p042bi.p.A(r4, r2)
            r1.<init>(r3)
            java.util.Iterator r4 = r4.iterator()
        L34:
            boolean r3 = r4.hasNext()
            if (r3 == 0) goto L48
            java.lang.Object r3 = r4.next()
            Ei.g0 r3 = (Ei.g0) r3
            uj.Y r3 = r3.i()
            r1.add(r3)
            goto L34
        L48:
            java.util.List r4 = r5.n()
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            int r0 = p042bi.p.A(r4, r2)
            r5.<init>(r0)
            java.util.Iterator r4 = r4.iterator()
        L5e:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r4.next()
            Ei.g0 r0 = (Ei.g0) r0
            uj.H r0 = r0.m()
            java.lang.String r2 = "getDefaultType(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            uj.f0 r0 = D1.c.d(r0)
            r5.add(r0)
            goto L5e
        L7b:
            java.util.ArrayList r4 = p042bi.v.U0(r1, r5)
            java.util.Map r4 = p042bi.H.y(r4)
            uj.Z r5 = new uj.Z
            r5.<init>(r4)
            return r5
    }
}
