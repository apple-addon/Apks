package p062cg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    static {
            r0 = 0
            r1 = 1
            cg.c r2 = new cg.c
            java.lang.Class<bg.a> r3 = p040bg.a.class
            r2.<init>(r3)
            bg.f$b[] r4 = new bg.f.b[r1]
            r4[r0] = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r5 = r0
        L13:
            java.lang.String r6 = "KeyTypeManager constructed with duplicate factories for primitive "
            if (r5 >= r1) goto L37
            r7 = r4[r5]
            java.lang.Class<PrimitiveT> r8 = r7.f36131a
            boolean r8 = r2.containsKey(r8)
            java.lang.Class<PrimitiveT> r9 = r7.f36131a
            if (r8 != 0) goto L28
            r2.put(r9, r7)
            int r5 = r5 + r1
            goto L13
        L28:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            java.lang.String r1 = H.C1151a.d(r9, r1)
            r0.<init>(r1)
            throw r0
        L37:
            r4 = r4[r0]
            java.lang.Class<PrimitiveT> r4 = r4.f36131a
            java.util.Collections.unmodifiableMap(r2)
            cg.h r2 = new cg.h
            r2.<init>(r3)
            bg.f$b[] r4 = new bg.f.b[r1]
            r4[r0] = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r5 = r4[r0]
            java.lang.Class<PrimitiveT> r7 = r5.f36131a
            boolean r7 = r2.containsKey(r7)
            java.lang.Class<PrimitiveT> r8 = r5.f36131a
            if (r7 != 0) goto L1a1
            r2.put(r8, r5)
            r4 = r4[r0]
            java.lang.Class<PrimitiveT> r4 = r4.f36131a
            java.util.Collections.unmodifiableMap(r2)
            cg.j r2 = new cg.j
            r2.<init>(r3)
            bg.f$b[] r4 = new bg.f.b[r1]
            r4[r0] = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r5 = r4[r0]
            java.lang.Class<PrimitiveT> r7 = r5.f36131a
            boolean r7 = r2.containsKey(r7)
            java.lang.Class<PrimitiveT> r8 = r5.f36131a
            if (r7 != 0) goto L192
            r2.put(r8, r5)
            r4 = r4[r0]
            java.lang.Class<PrimitiveT> r4 = r4.f36131a
            java.util.Collections.unmodifiableMap(r2)
            cg.f r2 = new cg.f
            r2.<init>(r3)
            bg.f$b[] r4 = new bg.f.b[r1]
            r4[r0] = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r5 = r4[r0]
            java.lang.Class<PrimitiveT> r7 = r5.f36131a
            boolean r7 = r2.containsKey(r7)
            java.lang.Class<PrimitiveT> r8 = r5.f36131a
            if (r7 != 0) goto L183
            r2.put(r8, r5)
            r4 = r4[r0]
            java.lang.Class<PrimitiveT> r4 = r4.f36131a
            java.util.Collections.unmodifiableMap(r2)
            cg.n r2 = new cg.n
            r2.<init>(r3)
            bg.f$b[] r4 = new bg.f.b[r1]
            r4[r0] = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r5 = r4[r0]
            java.lang.Class<PrimitiveT> r7 = r5.f36131a
            boolean r7 = r2.containsKey(r7)
            java.lang.Class<PrimitiveT> r8 = r5.f36131a
            if (r7 != 0) goto L174
            r2.put(r8, r5)
            r4 = r4[r0]
            java.lang.Class<PrimitiveT> r4 = r4.f36131a
            java.util.Collections.unmodifiableMap(r2)
            cg.q r2 = new cg.q
            r2.<init>(r3)
            bg.f$b[] r4 = new bg.f.b[r1]
            r4[r0] = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r5 = r4[r0]
            java.lang.Class<PrimitiveT> r7 = r5.f36131a
            boolean r7 = r2.containsKey(r7)
            java.lang.Class<PrimitiveT> r8 = r5.f36131a
            if (r7 != 0) goto L165
            r2.put(r8, r5)
            r4 = r4[r0]
            java.lang.Class<PrimitiveT> r4 = r4.f36131a
            java.util.Collections.unmodifiableMap(r2)
            cg.l r2 = new cg.l
            r2.<init>(r3)
            bg.f$b[] r4 = new bg.f.b[r1]
            r4[r0] = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r5 = r4[r0]
            java.lang.Class<PrimitiveT> r7 = r5.f36131a
            boolean r7 = r2.containsKey(r7)
            java.lang.Class<PrimitiveT> r8 = r5.f36131a
            if (r7 != 0) goto L156
            r2.put(r8, r5)
            r4 = r4[r0]
            java.lang.Class<PrimitiveT> r4 = r4.f36131a
            java.util.Collections.unmodifiableMap(r2)
            cg.s r2 = new cg.s
            r2.<init>(r3)
            bg.f$b[] r1 = new bg.f.b[r1]
            r1[r0] = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r3 = r1[r0]
            java.lang.Class<PrimitiveT> r4 = r3.f36131a
            boolean r4 = r2.containsKey(r4)
            java.lang.Class<PrimitiveT> r5 = r3.f36131a
            if (r4 != 0) goto L147
            r2.put(r5, r3)
            r0 = r1[r0]
            java.lang.Class<PrimitiveT> r0 = r0.f36131a
            java.util.Collections.unmodifiableMap(r2)
            int r0 = p187ig.J.CONFIG_NAME_FIELD_NUMBER
            a()     // Catch: java.security.GeneralSecurityException -> L140
            return
        L140:
            r0 = move-exception
            java.lang.ExceptionInInitializerError r1 = new java.lang.ExceptionInInitializerError
            r1.<init>(r0)
            throw r1
        L147:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            java.lang.String r1 = H.C1151a.d(r5, r1)
            r0.<init>(r1)
            throw r0
        L156:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            java.lang.String r1 = H.C1151a.d(r8, r1)
            r0.<init>(r1)
            throw r0
        L165:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            java.lang.String r1 = H.C1151a.d(r8, r1)
            r0.<init>(r1)
            throw r0
        L174:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            java.lang.String r1 = H.C1151a.d(r8, r1)
            r0.<init>(r1)
            throw r0
        L183:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            java.lang.String r1 = H.C1151a.d(r8, r1)
            r0.<init>(r1)
            throw r0
        L192:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            java.lang.String r1 = H.C1151a.d(r8, r1)
            r0.<init>(r1)
            throw r0
        L1a1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            java.lang.String r1 = H.C1151a.d(r8, r1)
            r0.<init>(r1)
            throw r0
    }

    public static void a() throws java.security.GeneralSecurityException {
            r0 = 0
            r1 = 1
            p148gg.d.a()
            cg.d r2 = new cg.d
            cg.c r3 = new cg.c
            java.lang.Class<bg.a> r4 = p040bg.a.class
            r3.<init>(r4)
            bg.f$b[] r5 = new bg.f.b[r1]
            r5[r0] = r3
            java.lang.Class<ig.d> r3 = p187ig.C5069d.class
            r2.<init>(r3, r5)
            p040bg.p.f(r2, r1)
            cg.g r2 = new cg.g
            cg.f r3 = new cg.f
            r3.<init>(r4)
            bg.f$b[] r5 = new bg.f.b[r1]
            r5[r0] = r3
            java.lang.Class<ig.i> r3 = p187ig.C5074i.class
            r2.<init>(r3, r5)
            p040bg.p.f(r2, r1)
            cg.i r2 = new cg.i
            cg.h r3 = new cg.h
            r3.<init>(r4)
            bg.f$b[] r5 = new bg.f.b[r1]
            r5[r0] = r3
            java.lang.Class<ig.l> r3 = p187ig.C5077l.class
            r2.<init>(r3, r5)
            p040bg.p.f(r2, r1)
            java.lang.String r2 = "AES/GCM-SIV/NoPadding"
            javax.crypto.Cipher.getInstance(r2)     // Catch: java.lang.Throwable -> L58
            cg.k r2 = new cg.k
            cg.j r3 = new cg.j
            r3.<init>(r4)
            bg.f$b[] r5 = new bg.f.b[r1]
            r5[r0] = r3
            java.lang.Class<ig.n> r3 = p187ig.n.class
            r2.<init>(r3, r5)
            p040bg.p.f(r2, r1)
        L58:
            cg.m r2 = new cg.m
            cg.l r3 = new cg.l
            r3.<init>(r4)
            bg.f$b[] r5 = new bg.f.b[r1]
            r5[r0] = r3
            java.lang.Class<ig.r> r3 = p187ig.r.class
            r2.<init>(r3, r5)
            p040bg.p.f(r2, r1)
            cg.o r2 = new cg.o
            cg.n r3 = new cg.n
            r3.<init>(r4)
            bg.f$b[] r5 = new bg.f.b[r1]
            r5[r0] = r3
            java.lang.Class<ig.E> r3 = p187ig.E.class
            r2.<init>(r3, r5)
            p040bg.p.f(r2, r1)
            cg.r r2 = new cg.r
            cg.q r3 = new cg.q
            r3.<init>(r4)
            bg.f$b[] r5 = new bg.f.b[r1]
            r5[r0] = r3
            java.lang.Class<ig.G> r3 = p187ig.G.class
            r2.<init>(r3, r5)
            p040bg.p.f(r2, r1)
            cg.t r2 = new cg.t
            cg.s r3 = new cg.s
            r3.<init>(r4)
            bg.f$b[] r4 = new bg.f.b[r1]
            r4[r0] = r3
            java.lang.Class<ig.K> r0 = p187ig.K.class
            r2.<init>(r0, r4)
            p040bg.p.f(r2, r1)
            cg.b r0 = new cg.b
            r0.<init>()
            p040bg.p.g(r0)
            return
    }
}
