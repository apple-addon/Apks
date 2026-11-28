package p062cg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends bg.f.b<p040bg.a, p187ig.C5069d> {
    @Override // bg.f.b
    public final java.lang.Object a(com.google.crypto.tink.shaded.protobuf.P r15) throws java.security.GeneralSecurityException {
            r14 = this;
            r14 = 0
            r0 = 1
            ig.d r15 = (p187ig.C5069d) r15
            jg.k r1 = new jg.k
            cg.e r2 = new cg.e
            java.lang.Class<jg.n> r3 = p208jg.n.class
            r2.<init>(r3)
            bg.f$b[] r4 = new bg.f.b[r0]
            r4[r14] = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            int r5 = r4.length
            r6 = r14
        L18:
            java.lang.String r7 = "KeyTypeManager constructed with duplicate factories for primitive "
            if (r6 >= r5) goto L3c
            r8 = r4[r6]
            java.lang.Class<PrimitiveT> r9 = r8.f36131a
            boolean r9 = r2.containsKey(r9)
            java.lang.Class<PrimitiveT> r10 = r8.f36131a
            if (r9 != 0) goto L2d
            r2.put(r10, r8)
            int r6 = r6 + r0
            goto L18
        L2d:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>(r7)
            java.lang.String r15 = H.C1151a.d(r10, r15)
            r14.<init>(r15)
            throw r14
        L3c:
            int r5 = r4.length
            if (r5 <= 0) goto L43
            r4 = r4[r14]
            java.lang.Class<PrimitiveT> r4 = r4.f36131a
        L43:
            java.util.Map r2 = java.util.Collections.unmodifiableMap(r2)
            ig.f r4 = r15.t()
            java.lang.Object r2 = r2.get(r3)
            bg.f$b r2 = (bg.f.b) r2
            java.lang.String r5 = " not supported."
            java.lang.String r6 = "Requested primitive class "
            if (r2 == 0) goto Ld7
            java.lang.Object r2 = r2.a(r4)
            jg.n r2 = (p208jg.n) r2
            gg.c$a r3 = new gg.c$a
            java.lang.Class<bg.k> r4 = p040bg.k.class
            r3.<init>(r4)
            bg.f$b[] r8 = new bg.f.b[r0]
            r8[r14] = r3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            int r9 = r8.length
            r10 = r14
        L6f:
            if (r10 >= r9) goto L91
            r11 = r8[r10]
            java.lang.Class<PrimitiveT> r12 = r11.f36131a
            boolean r12 = r3.containsKey(r12)
            java.lang.Class<PrimitiveT> r13 = r11.f36131a
            if (r12 != 0) goto L82
            r3.put(r13, r11)
            int r10 = r10 + r0
            goto L6f
        L82:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>(r7)
            java.lang.String r15 = H.C1151a.d(r13, r15)
            r14.<init>(r15)
            throw r14
        L91:
            int r0 = r8.length
            if (r0 <= 0) goto L98
            r14 = r8[r14]
            java.lang.Class<PrimitiveT> r14 = r14.f36131a
        L98:
            java.util.Map r14 = java.util.Collections.unmodifiableMap(r3)
            ig.v r0 = r15.u()
            java.lang.Object r14 = r14.get(r4)
            bg.f$b r14 = (bg.f.b) r14
            if (r14 == 0) goto Lbe
            java.lang.Object r14 = r14.a(r0)
            bg.k r14 = (p040bg.k) r14
            ig.v r15 = r15.u()
            ig.x r15 = r15.v()
            int r15 = r15.r()
            r1.<init>(r2, r14, r15)
            return r1
        Lbe:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>(r6)
            java.lang.String r0 = r4.getCanonicalName()
            r15.append(r0)
            r15.append(r5)
            java.lang.String r15 = r15.toString()
            r14.<init>(r15)
            throw r14
        Ld7:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>(r6)
            java.lang.String r0 = r3.getCanonicalName()
            r15.append(r0)
            r15.append(r5)
            java.lang.String r15 = r15.toString()
            r14.<init>(r15)
            throw r14
    }
}
