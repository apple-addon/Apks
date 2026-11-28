package p148gg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    static {
            r0 = 0
            gg.c$a r1 = new gg.c$a
            java.lang.Class<bg.k> r2 = p040bg.k.class
            r1.<init>(r2)
            r2 = 1
            bg.f$b[] r2 = new bg.f.b[r2]
            r2[r0] = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r3 = r2[r0]
            java.lang.Class<PrimitiveT> r4 = r3.f36131a
            boolean r4 = r1.containsKey(r4)
            java.lang.Class<PrimitiveT> r5 = r3.f36131a
            if (r4 != 0) goto L35
            r1.put(r5, r3)
            r0 = r2[r0]
            java.lang.Class<PrimitiveT> r0 = r0.f36131a
            java.util.Collections.unmodifiableMap(r1)
            int r0 = p187ig.J.CONFIG_NAME_FIELD_NUMBER
            a()     // Catch: java.security.GeneralSecurityException -> L2e
            return
        L2e:
            r0 = move-exception
            java.lang.ExceptionInInitializerError r1 = new java.lang.ExceptionInInitializerError
            r1.<init>(r0)
            throw r1
        L35:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "KeyTypeManager constructed with duplicate factories for primitive "
            r1.<init>(r2)
            java.lang.String r1 = H.C1151a.d(r5, r1)
            r0.<init>(r1)
            throw r0
    }

    public static void a() throws java.security.GeneralSecurityException {
            r0 = 0
            java.lang.Class<bg.k> r1 = p040bg.k.class
            r2 = 1
            gg.c r3 = new gg.c
            gg.c$a r4 = new gg.c$a
            r4.<init>(r1)
            bg.f$b[] r5 = new bg.f.b[r2]
            r5[r0] = r4
            java.lang.Class<ig.v> r4 = p187ig.v.class
            r3.<init>(r4, r5)
            p040bg.p.f(r3, r2)
            gg.b r3 = new gg.b
            gg.a r4 = new gg.a
            r4.<init>(r1)
            bg.f$b[] r1 = new bg.f.b[r2]
            r1[r0] = r4
            java.lang.Class<ig.a> r0 = p187ig.C5066a.class
            r3.<init>(r0, r1)
            p040bg.p.f(r3, r2)
            gg.e r0 = new gg.e
            r0.<init>()
            p040bg.p.g(r0)
            return
    }
}
