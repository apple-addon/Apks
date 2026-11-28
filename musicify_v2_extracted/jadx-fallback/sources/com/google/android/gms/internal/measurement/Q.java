package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q extends com.google.android.gms.internal.measurement.AbstractC4726y {
    @Override // com.google.android.gms.internal.measurement.AbstractC4726y
    public final com.google.android.gms.internal.measurement.InterfaceC4671q a(java.lang.String r5, com.google.android.gms.internal.measurement.C4646m2 r6, java.util.ArrayList r7) {
            r4 = this;
            int[] r0 = com.google.android.gms.internal.measurement.P.f53578a
            com.google.android.gms.internal.measurement.T r1 = com.google.android.gms.internal.measurement.C4735z1.b(r5)
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 2
            r2 = 0
            r3 = 1
            switch(r0) {
                case 1: goto L328;
                case 2: goto L2bf;
                case 3: goto L284;
                case 4: goto L220;
                case 5: goto L1f7;
                case 6: goto L1c5;
                case 7: goto L127;
                case 8: goto L127;
                case 9: goto L11f;
                case 10: goto Lb3;
                case 11: goto L5f;
                case 12: goto L57;
                case 13: goto L17;
                default: goto L12;
            }
        L12:
            r4.b(r5)
            r4 = 0
            throw r4
        L17:
            com.google.android.gms.internal.measurement.T r4 = com.google.android.gms.internal.measurement.T.zzbi
            com.google.android.gms.internal.measurement.C4735z1.k(r4, r3, r7)
            java.util.Iterator r4 = r7.iterator()
        L20:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L54
            java.lang.Object r5 = r4.next()
            com.google.android.gms.internal.measurement.q r5 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r5
            com.google.android.gms.internal.measurement.C r7 = r6.f53817b
            com.google.android.gms.internal.measurement.q r5 = r7.a(r6, r5)
            boolean r7 = r5 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r7 == 0) goto L40
            com.google.android.gms.internal.measurement.s r5 = (com.google.android.gms.internal.measurement.C4684s) r5
            java.lang.String r5 = r5.f53873a
            com.google.android.gms.internal.measurement.x r7 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            r6.e(r5, r7)
            goto L20
        L40:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getCanonicalName()
            java.lang.String r6 = "Expected string for var name. got "
            java.lang.String r5 = A.b.e(r6, r5)
            r4.<init>(r5)
            throw r4
        L54:
            com.google.android.gms.internal.measurement.x r4 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r4
        L57:
            com.google.android.gms.internal.measurement.T r4 = com.google.android.gms.internal.measurement.T.zzbh
            com.google.android.gms.internal.measurement.C4735z1.f(r4, r2, r7)
            com.google.android.gms.internal.measurement.x r4 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r4
        L5f:
            com.google.android.gms.internal.measurement.T r4 = com.google.android.gms.internal.measurement.T.zzbg
            com.google.android.gms.internal.measurement.C4735z1.f(r4, r3, r7)
            java.lang.Object r4 = r7.get(r2)
            com.google.android.gms.internal.measurement.q r4 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r4
            com.google.android.gms.internal.measurement.C r5 = r6.f53817b
            com.google.android.gms.internal.measurement.q r4 = r5.a(r6, r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C4719x
            if (r5 == 0) goto L77
            java.lang.String r4 = "undefined"
            goto L9d
        L77:
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C4608h
            if (r5 == 0) goto L7e
            java.lang.String r4 = "boolean"
            goto L9d
        L7e:
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C4622j
            if (r5 == 0) goto L85
            java.lang.String r4 = "number"
            goto L9d
        L85:
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r5 == 0) goto L8c
            java.lang.String r4 = "string"
            goto L9d
        L8c:
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.r
            if (r5 == 0) goto L93
            java.lang.String r4 = "function"
            goto L9d
        L93:
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C4691t
            if (r5 != 0) goto La3
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r5 != 0) goto La3
            java.lang.String r4 = "object"
        L9d:
            com.google.android.gms.internal.measurement.s r5 = new com.google.android.gms.internal.measurement.s
            r5.<init>(r4)
            return r5
        La3:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Unsupported value type %s in typeof"
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r4 = java.lang.String.format(r6, r4)
            r5.<init>(r4)
            throw r5
        Lb3:
            com.google.android.gms.internal.measurement.T r4 = com.google.android.gms.internal.measurement.T.zzbc
            r5 = 3
            com.google.android.gms.internal.measurement.C4735z1.f(r4, r5, r7)
            java.lang.Object r4 = r7.get(r2)
            com.google.android.gms.internal.measurement.q r4 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r4
            com.google.android.gms.internal.measurement.C r5 = r6.f53817b
            com.google.android.gms.internal.measurement.q r4 = r5.a(r6, r4)
            java.lang.Object r5 = r7.get(r3)
            com.google.android.gms.internal.measurement.q r5 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r5
            com.google.android.gms.internal.measurement.C r0 = r6.f53817b
            com.google.android.gms.internal.measurement.q r5 = r0.a(r6, r5)
            java.lang.Object r7 = r7.get(r1)
            com.google.android.gms.internal.measurement.q r7 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r7
            com.google.android.gms.internal.measurement.C r0 = r6.f53817b
            com.google.android.gms.internal.measurement.q r6 = r0.a(r6, r7)
            com.google.android.gms.internal.measurement.x r7 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            if (r4 == r7) goto L109
            com.google.android.gms.internal.measurement.o r7 = com.google.android.gms.internal.measurement.InterfaceC4671q.w
            if (r4 == r7) goto L109
            boolean r7 = r4 instanceof com.google.android.gms.internal.measurement.C4601g
            if (r7 == 0) goto Lfb
            boolean r7 = r5 instanceof com.google.android.gms.internal.measurement.C4622j
            if (r7 == 0) goto Lfb
            com.google.android.gms.internal.measurement.g r4 = (com.google.android.gms.internal.measurement.C4601g) r4
            com.google.android.gms.internal.measurement.j r5 = (com.google.android.gms.internal.measurement.C4622j) r5
            java.lang.Double r5 = r5.f53783a
            int r5 = r5.intValue()
            r4.E(r5, r6)
            return r6
        Lfb:
            boolean r7 = r4 instanceof com.google.android.gms.internal.measurement.InterfaceC4636l
            if (r7 == 0) goto L108
            com.google.android.gms.internal.measurement.l r4 = (com.google.android.gms.internal.measurement.InterfaceC4636l) r4
            java.lang.String r5 = r5.e()
            r4.s(r5, r6)
        L108:
            return r6
        L109:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r5 = r5.e()
            java.lang.String r4 = r4.e()
            java.lang.String r7 = "Can't set property "
            java.lang.String r0 = " of "
            java.lang.String r4 = J4.C1480w1.d(r7, r5, r0, r4)
            r6.<init>(r4)
            throw r6
        L11f:
            com.google.android.gms.internal.measurement.T r4 = com.google.android.gms.internal.measurement.T.zzau
            com.google.android.gms.internal.measurement.C4735z1.f(r4, r2, r7)
            com.google.android.gms.internal.measurement.o r4 = com.google.android.gms.internal.measurement.InterfaceC4671q.w
            return r4
        L127:
            com.google.android.gms.internal.measurement.T r4 = com.google.android.gms.internal.measurement.T.zzah
            com.google.android.gms.internal.measurement.C4735z1.f(r4, r1, r7)
            java.lang.Object r4 = r7.get(r2)
            com.google.android.gms.internal.measurement.q r4 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r4
            com.google.android.gms.internal.measurement.C r5 = r6.f53817b
            com.google.android.gms.internal.measurement.q r4 = r5.a(r6, r4)
            java.lang.Object r5 = r7.get(r3)
            com.google.android.gms.internal.measurement.q r5 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r5
            com.google.android.gms.internal.measurement.C r7 = r6.f53817b
            com.google.android.gms.internal.measurement.q r5 = r7.a(r6, r5)
            boolean r6 = r4 instanceof com.google.android.gms.internal.measurement.C4601g
            if (r6 == 0) goto L15d
            boolean r6 = com.google.android.gms.internal.measurement.C4735z1.l(r5)
            if (r6 == 0) goto L15d
            com.google.android.gms.internal.measurement.g r4 = (com.google.android.gms.internal.measurement.C4601g) r4
            java.lang.Double r5 = r5.d()
            int r5 = r5.intValue()
            com.google.android.gms.internal.measurement.q r4 = r4.u(r5)
            return r4
        L15d:
            boolean r6 = r4 instanceof com.google.android.gms.internal.measurement.InterfaceC4636l
            if (r6 == 0) goto L16c
            com.google.android.gms.internal.measurement.l r4 = (com.google.android.gms.internal.measurement.InterfaceC4636l) r4
            java.lang.String r5 = r5.e()
            com.google.android.gms.internal.measurement.q r4 = r4.n(r5)
            return r4
        L16c:
            boolean r6 = r4 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r6 == 0) goto L1c2
            java.lang.String r6 = r5.e()
            java.lang.String r7 = "length"
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L18f
            com.google.android.gms.internal.measurement.j r5 = new com.google.android.gms.internal.measurement.j
            com.google.android.gms.internal.measurement.s r4 = (com.google.android.gms.internal.measurement.C4684s) r4
            java.lang.String r4 = r4.f53873a
            int r4 = r4.length()
            double r6 = (double) r4
            java.lang.Double r4 = java.lang.Double.valueOf(r6)
            r5.<init>(r4)
            return r5
        L18f:
            boolean r6 = com.google.android.gms.internal.measurement.C4735z1.l(r5)
            if (r6 == 0) goto L1c2
            java.lang.Double r6 = r5.d()
            double r6 = r6.doubleValue()
            com.google.android.gms.internal.measurement.s r4 = (com.google.android.gms.internal.measurement.C4684s) r4
            java.lang.String r0 = r4.f53873a
            int r0 = r0.length()
            double r0 = (double) r0
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 >= 0) goto L1c2
            com.google.android.gms.internal.measurement.s r6 = new com.google.android.gms.internal.measurement.s
            java.lang.Double r5 = r5.d()
            int r5 = r5.intValue()
            java.lang.String r4 = r4.f53873a
            char r4 = r4.charAt(r5)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r6.<init>(r4)
            return r6
        L1c2:
            com.google.android.gms.internal.measurement.x r4 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r4
        L1c5:
            com.google.android.gms.internal.measurement.T r4 = com.google.android.gms.internal.measurement.T.zzaf
            com.google.android.gms.internal.measurement.C4735z1.f(r4, r3, r7)
            java.lang.Object r4 = r7.get(r2)
            com.google.android.gms.internal.measurement.q r4 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r4
            com.google.android.gms.internal.measurement.C r5 = r6.f53817b
            com.google.android.gms.internal.measurement.q r4 = r5.a(r6, r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r5 == 0) goto L1e3
            com.google.android.gms.internal.measurement.s r4 = (com.google.android.gms.internal.measurement.C4684s) r4
            java.lang.String r4 = r4.f53873a
            com.google.android.gms.internal.measurement.q r4 = r6.c(r4)
            return r4
        L1e3:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.String r6 = "Expected string for get var. got "
            java.lang.String r4 = A.b.e(r6, r4)
            r5.<init>(r4)
            throw r5
        L1f7:
            com.google.android.gms.internal.measurement.T r4 = com.google.android.gms.internal.measurement.T.zzw
            com.google.android.gms.internal.measurement.C4735z1.k(r4, r3, r7)
            com.google.android.gms.internal.measurement.x r4 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
        L1fe:
            int r5 = r7.size()
            if (r2 >= r5) goto L21f
            java.lang.Object r4 = r7.get(r2)
            com.google.android.gms.internal.measurement.q r4 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r4
            com.google.android.gms.internal.measurement.C r5 = r6.f53817b
            com.google.android.gms.internal.measurement.q r4 = r5.a(r6, r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r5 != 0) goto L217
            int r2 = r2 + 1
            goto L1fe
        L217:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "ControlValue cannot be in an expression list"
            r4.<init>(r5)
            throw r4
        L21f:
            return r4
        L220:
            boolean r4 = r7.isEmpty()
            if (r4 == 0) goto L22c
            com.google.android.gms.internal.measurement.p r4 = new com.google.android.gms.internal.measurement.p
            r4.<init>()
            return r4
        L22c:
            int r4 = r7.size()
            int r4 = r4 % r1
            if (r4 != 0) goto L274
            com.google.android.gms.internal.measurement.p r4 = new com.google.android.gms.internal.measurement.p
            r4.<init>()
        L238:
            int r5 = r7.size()
            int r5 = r5 - r3
            if (r2 >= r5) goto L273
            java.lang.Object r5 = r7.get(r2)
            com.google.android.gms.internal.measurement.q r5 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r5
            com.google.android.gms.internal.measurement.C r0 = r6.f53817b
            com.google.android.gms.internal.measurement.q r5 = r0.a(r6, r5)
            int r0 = r2 + 1
            java.lang.Object r0 = r7.get(r0)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r6.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r6, r0)
            boolean r1 = r5 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r1 != 0) goto L26b
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r1 != 0) goto L26b
            java.lang.String r5 = r5.e()
            r4.s(r5, r0)
            int r2 = r2 + 2
            goto L238
        L26b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Failed to evaluate map entry"
            r4.<init>(r5)
            throw r4
        L273:
            return r4
        L274:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            int r5 = r7.size()
            java.lang.String r6 = "CREATE_OBJECT requires an even number of arguments, found "
            java.lang.String r5 = F9.c.a(r5, r6)
            r4.<init>(r5)
            throw r4
        L284:
            boolean r4 = r7.isEmpty()
            if (r4 == 0) goto L290
            com.google.android.gms.internal.measurement.g r4 = new com.google.android.gms.internal.measurement.g
            r4.<init>()
            return r4
        L290:
            com.google.android.gms.internal.measurement.g r4 = new com.google.android.gms.internal.measurement.g
            r4.<init>()
            java.util.Iterator r5 = r7.iterator()
        L299:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L2be
            java.lang.Object r7 = r5.next()
            com.google.android.gms.internal.measurement.q r7 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r7
            com.google.android.gms.internal.measurement.C r0 = r6.f53817b
            com.google.android.gms.internal.measurement.q r7 = r0.a(r6, r7)
            boolean r0 = r7 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r0 != 0) goto L2b6
            int r0 = r2 + 1
            r4.E(r2, r7)
            r2 = r0
            goto L299
        L2b6:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Failed to evaluate array element"
            r4.<init>(r5)
            throw r4
        L2be:
            return r4
        L2bf:
            com.google.android.gms.internal.measurement.T r4 = com.google.android.gms.internal.measurement.T.zzo
            com.google.android.gms.internal.measurement.C4735z1.k(r4, r1, r7)
            int r4 = r7.size()
            int r4 = r4 % r1
            if (r4 != 0) goto L318
        L2cb:
            int r4 = r7.size()
            int r4 = r4 - r3
            if (r2 >= r4) goto L315
            java.lang.Object r4 = r7.get(r2)
            com.google.android.gms.internal.measurement.q r4 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r4
            com.google.android.gms.internal.measurement.C r5 = r6.f53817b
            com.google.android.gms.internal.measurement.q r4 = r5.a(r6, r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r5 == 0) goto L301
            com.google.android.gms.internal.measurement.s r4 = (com.google.android.gms.internal.measurement.C4684s) r4
            java.lang.String r4 = r4.f53873a
            int r5 = r2 + 1
            java.lang.Object r5 = r7.get(r5)
            com.google.android.gms.internal.measurement.q r5 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r5
            com.google.android.gms.internal.measurement.C r0 = r6.f53817b
            com.google.android.gms.internal.measurement.q r5 = r0.a(r6, r5)
            r6.e(r4, r5)
            java.util.HashMap r5 = r6.f53819d
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r5.put(r4, r0)
            int r2 = r2 + 2
            goto L2cb
        L301:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.String r6 = "Expected string for const name. got "
            java.lang.String r4 = A.b.e(r6, r4)
            r5.<init>(r4)
            throw r5
        L315:
            com.google.android.gms.internal.measurement.x r4 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r4
        L318:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            int r5 = r7.size()
            java.lang.String r6 = "CONST requires an even number of arguments, found "
            java.lang.String r5 = F9.c.a(r5, r6)
            r4.<init>(r5)
            throw r4
        L328:
            com.google.android.gms.internal.measurement.T r4 = com.google.android.gms.internal.measurement.T.zzd
            com.google.android.gms.internal.measurement.C4735z1.f(r4, r1, r7)
            java.lang.Object r4 = r7.get(r2)
            com.google.android.gms.internal.measurement.q r4 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r4
            com.google.android.gms.internal.measurement.C r5 = r6.f53817b
            com.google.android.gms.internal.measurement.q r4 = r5.a(r6, r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r5 == 0) goto L365
            com.google.android.gms.internal.measurement.s r4 = (com.google.android.gms.internal.measurement.C4684s) r4
            java.lang.String r5 = r4.f53873a
            boolean r5 = r6.f(r5)
            java.lang.String r4 = r4.f53873a
            if (r5 == 0) goto L359
            java.lang.Object r5 = r7.get(r3)
            com.google.android.gms.internal.measurement.q r5 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r5
            com.google.android.gms.internal.measurement.C r7 = r6.f53817b
            com.google.android.gms.internal.measurement.q r5 = r7.a(r6, r5)
            r6.g(r4, r5)
            return r5
        L359:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Attempting to assign undefined value "
            java.lang.String r4 = A.b.e(r6, r4)
            r5.<init>(r4)
            throw r5
        L365:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.String r6 = "Expected string for assign var. got "
            java.lang.String r4 = A.b.e(r6, r4)
            r5.<init>(r4)
            throw r5
    }
}
