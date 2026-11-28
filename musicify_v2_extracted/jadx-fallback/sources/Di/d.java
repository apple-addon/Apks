package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    static {
            return
    }

    public static Ei.InterfaceC1072e a(Ei.InterfaceC1072e r3) {
            dj.d r0 = p151gj.h.g(r3)
            java.lang.String r1 = Di.c.f2901a
            java.util.HashMap<dj.d, dj.c> r1 = Di.c.f2911k
            java.lang.Object r0 = r1.get(r0)
            dj.c r0 = (p087dj.c) r0
            if (r0 == 0) goto L19
            Bi.m r3 = p232kj.d.e(r3)
            Ei.e r3 = r3.j(r0)
            return r3
        L19:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Given class "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = " is not a read-only collection"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static Ei.InterfaceC1072e b(p087dj.c r1, Bi.m r2) {
            java.lang.String r0 = "builtIns"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = Di.c.f2901a
            java.util.HashMap<dj.d, dj.b> r0 = Di.c.f2908h
            dj.d r1 = r1.f56897a
            java.lang.Object r1 = r0.get(r1)
            dj.b r1 = (p087dj.b) r1
            if (r1 == 0) goto L1c
            dj.c r1 = r1.a()
            Ei.e r1 = r2.j(r1)
            return r1
        L1c:
            r1 = 0
            return r1
    }
}
