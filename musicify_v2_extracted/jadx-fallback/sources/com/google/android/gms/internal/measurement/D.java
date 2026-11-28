package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends com.google.android.gms.internal.measurement.AbstractC4726y {
    public static com.google.android.gms.internal.measurement.r c(com.google.android.gms.internal.measurement.C4646m2 r5, java.util.ArrayList r6) {
            com.google.android.gms.internal.measurement.T r0 = com.google.android.gms.internal.measurement.T.zzx
            r1 = 2
            com.google.android.gms.internal.measurement.C4735z1.k(r0, r1, r6)
            r0 = 0
            java.lang.Object r0 = r6.get(r0)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r2 = r5.f53817b
            com.google.android.gms.internal.measurement.q r0 = r2.a(r5, r0)
            r2 = 1
            java.lang.Object r2 = r6.get(r2)
            com.google.android.gms.internal.measurement.q r2 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r2
            com.google.android.gms.internal.measurement.C r3 = r5.f53817b
            com.google.android.gms.internal.measurement.q r2 = r3.a(r5, r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.C4601g
            if (r3 == 0) goto L47
            com.google.android.gms.internal.measurement.g r2 = (com.google.android.gms.internal.measurement.C4601g) r2
            java.util.ArrayList r2 = r2.I()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r6.size()
            if (r4 <= r1) goto L3d
            int r3 = r6.size()
            java.util.List r3 = r6.subList(r1, r3)
        L3d:
            com.google.android.gms.internal.measurement.r r6 = new com.google.android.gms.internal.measurement.r
            java.lang.String r0 = r0.e()
            r6.<init>(r0, r2, r3, r5)
            return r6
        L47:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.Class r6 = r2.getClass()
            java.lang.String r6 = r6.getCanonicalName()
            java.lang.String r0 = "FN requires an ArrayValue of parameter names found "
            java.lang.String r6 = A.b.e(r0, r6)
            r5.<init>(r6)
            throw r5
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4726y
    public final com.google.android.gms.internal.measurement.InterfaceC4671q a(java.lang.String r8, com.google.android.gms.internal.measurement.C4646m2 r9, java.util.ArrayList r10) {
            r7 = this;
            int[] r0 = com.google.android.gms.internal.measurement.F.f53432a
            com.google.android.gms.internal.measurement.T r1 = com.google.android.gms.internal.measurement.C4735z1.b(r8)
            int r1 = r1.ordinal()
            r0 = r0[r1]
            java.lang.String r1 = "return"
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            switch(r0) {
                case 1: goto L1d3;
                case 2: goto L1c5;
                case 3: goto L1bd;
                case 4: goto L19d;
                case 5: goto L19d;
                case 6: goto L195;
                case 7: goto L17e;
                case 8: goto L179;
                case 9: goto L127;
                case 10: goto L121;
                case 11: goto L101;
                case 12: goto L4f;
                case 13: goto L1a;
                default: goto L16;
            }
        L16:
            r7.b(r8)
            throw r2
        L1a:
            com.google.android.gms.internal.measurement.T r7 = com.google.android.gms.internal.measurement.T.zzbf
            com.google.android.gms.internal.measurement.C4735z1.f(r7, r3, r10)
            java.lang.Object r7 = r10.get(r6)
            com.google.android.gms.internal.measurement.q r7 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r7
            com.google.android.gms.internal.measurement.C r8 = r9.f53817b
            com.google.android.gms.internal.measurement.q r7 = r8.a(r9, r7)
            java.lang.Boolean r7 = r7.f()
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L42
            java.lang.Object r7 = r10.get(r5)
            com.google.android.gms.internal.measurement.q r7 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r7
            com.google.android.gms.internal.measurement.C r8 = r9.f53817b
            com.google.android.gms.internal.measurement.q r7 = r8.a(r9, r7)
            return r7
        L42:
            java.lang.Object r7 = r10.get(r4)
            com.google.android.gms.internal.measurement.q r7 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r7
            com.google.android.gms.internal.measurement.C r8 = r9.f53817b
            com.google.android.gms.internal.measurement.q r7 = r8.a(r9, r7)
            return r7
        L4f:
            com.google.android.gms.internal.measurement.T r7 = com.google.android.gms.internal.measurement.T.zzbe
            com.google.android.gms.internal.measurement.C4735z1.f(r7, r3, r10)
            java.lang.Object r7 = r10.get(r6)
            com.google.android.gms.internal.measurement.q r7 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r7
            com.google.android.gms.internal.measurement.C r8 = r9.f53817b
            com.google.android.gms.internal.measurement.q r7 = r8.a(r9, r7)
            java.lang.Object r8 = r10.get(r5)
            com.google.android.gms.internal.measurement.q r8 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r8
            com.google.android.gms.internal.measurement.C r0 = r9.f53817b
            com.google.android.gms.internal.measurement.q r8 = r0.a(r9, r8)
            java.lang.Object r10 = r10.get(r4)
            com.google.android.gms.internal.measurement.q r10 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r10
            com.google.android.gms.internal.measurement.C r0 = r9.f53817b
            com.google.android.gms.internal.measurement.q r10 = r0.a(r9, r10)
            boolean r0 = r8 instanceof com.google.android.gms.internal.measurement.C4601g
            if (r0 == 0) goto Lf9
            boolean r0 = r10 instanceof com.google.android.gms.internal.measurement.C4601g
            if (r0 == 0) goto Lf1
            com.google.android.gms.internal.measurement.g r8 = (com.google.android.gms.internal.measurement.C4601g) r8
            com.google.android.gms.internal.measurement.g r10 = (com.google.android.gms.internal.measurement.C4601g) r10
            r0 = r6
        L85:
            int r2 = r8.A()
            if (r6 >= r2) goto Lbd
            if (r0 != 0) goto L9d
            com.google.android.gms.internal.measurement.q r2 = r8.u(r6)
            com.google.android.gms.internal.measurement.C r3 = r9.f53817b
            com.google.android.gms.internal.measurement.q r2 = r3.a(r9, r2)
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto Lba
        L9d:
            com.google.android.gms.internal.measurement.q r0 = r10.u(r6)
            com.google.android.gms.internal.measurement.C r2 = r9.f53817b
            com.google.android.gms.internal.measurement.q r0 = r2.a(r9, r0)
            boolean r2 = r0 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r2 == 0) goto Lb9
            r7 = r0
            com.google.android.gms.internal.measurement.k r7 = (com.google.android.gms.internal.measurement.C4629k) r7
            java.lang.String r7 = r7.f53793b
            java.lang.String r8 = "break"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto Lee
            return r0
        Lb9:
            r0 = r5
        Lba:
            int r6 = r6 + 1
            goto L85
        Lbd:
            int r7 = r8.A()
            int r7 = r7 + r5
            int r0 = r10.A()
            if (r7 != r0) goto Lee
            int r7 = r8.A()
            com.google.android.gms.internal.measurement.q r7 = r10.u(r7)
            com.google.android.gms.internal.measurement.C r8 = r9.f53817b
            com.google.android.gms.internal.measurement.q r7 = r8.a(r9, r7)
            boolean r8 = r7 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r8 == 0) goto Lee
            r8 = r7
            com.google.android.gms.internal.measurement.k r8 = (com.google.android.gms.internal.measurement.C4629k) r8
            java.lang.String r8 = r8.f53793b
            boolean r9 = r8.equals(r1)
            if (r9 != 0) goto Led
            java.lang.String r9 = "continue"
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto Lee
        Led:
            return r7
        Lee:
            com.google.android.gms.internal.measurement.x r7 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r7
        Lf1:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Malformed SWITCH statement, case statements are not a list"
            r7.<init>(r8)
            throw r7
        Lf9:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Malformed SWITCH statement, cases are not a list"
            r7.<init>(r8)
            throw r7
        L101:
            boolean r7 = r10.isEmpty()
            if (r7 == 0) goto L10a
            com.google.android.gms.internal.measurement.k r7 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53844B
            return r7
        L10a:
            com.google.android.gms.internal.measurement.T r7 = com.google.android.gms.internal.measurement.T.zzbb
            com.google.android.gms.internal.measurement.C4735z1.f(r7, r5, r10)
            java.lang.Object r7 = r10.get(r6)
            com.google.android.gms.internal.measurement.q r7 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r7
            com.google.android.gms.internal.measurement.C r8 = r9.f53817b
            com.google.android.gms.internal.measurement.q r7 = r8.a(r9, r7)
            com.google.android.gms.internal.measurement.k r8 = new com.google.android.gms.internal.measurement.k
            r8.<init>(r1, r7)
            return r8
        L121:
            com.google.android.gms.internal.measurement.g r7 = new com.google.android.gms.internal.measurement.g
            r7.<init>(r10)
            return r7
        L127:
            com.google.android.gms.internal.measurement.T r7 = com.google.android.gms.internal.measurement.T.zzam
            com.google.android.gms.internal.measurement.C4735z1.k(r7, r4, r10)
            java.lang.Object r7 = r10.get(r6)
            com.google.android.gms.internal.measurement.q r7 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r7
            com.google.android.gms.internal.measurement.C r8 = r9.f53817b
            com.google.android.gms.internal.measurement.q r7 = r8.a(r9, r7)
            java.lang.Object r8 = r10.get(r5)
            com.google.android.gms.internal.measurement.q r8 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r8
            com.google.android.gms.internal.measurement.C r0 = r9.f53817b
            com.google.android.gms.internal.measurement.q r8 = r0.a(r9, r8)
            int r0 = r10.size()
            if (r0 <= r4) goto L156
            java.lang.Object r10 = r10.get(r4)
            com.google.android.gms.internal.measurement.q r10 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r10
            com.google.android.gms.internal.measurement.C r0 = r9.f53817b
            com.google.android.gms.internal.measurement.q r2 = r0.a(r9, r10)
        L156:
            com.google.android.gms.internal.measurement.x r10 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            java.lang.Boolean r7 = r7.f()
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L169
            com.google.android.gms.internal.measurement.g r8 = (com.google.android.gms.internal.measurement.C4601g) r8
            com.google.android.gms.internal.measurement.q r7 = r9.a(r8)
            goto L173
        L169:
            if (r2 == 0) goto L172
            com.google.android.gms.internal.measurement.g r2 = (com.google.android.gms.internal.measurement.C4601g) r2
            com.google.android.gms.internal.measurement.q r7 = r9.a(r2)
            goto L173
        L172:
            r7 = r10
        L173:
            boolean r8 = r7 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r8 == 0) goto L178
            return r7
        L178:
            return r10
        L179:
            com.google.android.gms.internal.measurement.r r7 = c(r9, r10)
            return r7
        L17e:
            com.google.android.gms.internal.measurement.T r7 = com.google.android.gms.internal.measurement.T.zzt
            com.google.android.gms.internal.measurement.C4735z1.k(r7, r4, r10)
            com.google.android.gms.internal.measurement.r r7 = c(r9, r10)
            java.lang.String r8 = r7.f53814a
            if (r8 != 0) goto L191
            java.lang.String r8 = ""
            r9.g(r8, r7)
            return r7
        L191:
            r9.g(r8, r7)
            return r7
        L195:
            com.google.android.gms.internal.measurement.T r7 = com.google.android.gms.internal.measurement.T.zzm
            com.google.android.gms.internal.measurement.C4735z1.f(r7, r6, r10)
            com.google.android.gms.internal.measurement.k r7 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53849z
            return r7
        L19d:
            boolean r7 = r10.isEmpty()
            if (r7 != 0) goto L1ba
            java.lang.Object r7 = r10.get(r6)
            com.google.android.gms.internal.measurement.q r7 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r7
            com.google.android.gms.internal.measurement.C r8 = r9.f53817b
            com.google.android.gms.internal.measurement.q r7 = r8.a(r9, r7)
            boolean r8 = r7 instanceof com.google.android.gms.internal.measurement.C4601g
            if (r8 == 0) goto L1ba
            com.google.android.gms.internal.measurement.g r7 = (com.google.android.gms.internal.measurement.C4601g) r7
            com.google.android.gms.internal.measurement.q r7 = r9.a(r7)
            return r7
        L1ba:
            com.google.android.gms.internal.measurement.x r7 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r7
        L1bd:
            com.google.android.gms.internal.measurement.T r7 = com.google.android.gms.internal.measurement.T.zzm
            com.google.android.gms.internal.measurement.C4735z1.f(r7, r6, r10)
            com.google.android.gms.internal.measurement.k r7 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53843A
            return r7
        L1c5:
            com.google.android.gms.internal.measurement.m2 r7 = r9.d()
            com.google.android.gms.internal.measurement.g r8 = new com.google.android.gms.internal.measurement.g
            r8.<init>(r10)
            com.google.android.gms.internal.measurement.q r7 = r7.a(r8)
            return r7
        L1d3:
            com.google.android.gms.internal.measurement.T r7 = com.google.android.gms.internal.measurement.T.zzc
            com.google.android.gms.internal.measurement.C4735z1.f(r7, r3, r10)
            java.lang.Object r7 = r10.get(r6)
            com.google.android.gms.internal.measurement.q r7 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r7
            com.google.android.gms.internal.measurement.C r8 = r9.f53817b
            com.google.android.gms.internal.measurement.q r7 = r8.a(r9, r7)
            java.lang.Object r8 = r10.get(r5)
            com.google.android.gms.internal.measurement.q r8 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r8
            com.google.android.gms.internal.measurement.C r0 = r9.f53817b
            com.google.android.gms.internal.measurement.q r8 = r0.a(r9, r8)
            java.lang.String r8 = r8.e()
            java.lang.Object r10 = r10.get(r4)
            com.google.android.gms.internal.measurement.q r10 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r10
            com.google.android.gms.internal.measurement.C r0 = r9.f53817b
            com.google.android.gms.internal.measurement.q r10 = r0.a(r9, r10)
            boolean r0 = r10 instanceof com.google.android.gms.internal.measurement.C4601g
            if (r0 == 0) goto L21d
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L215
            com.google.android.gms.internal.measurement.g r10 = (com.google.android.gms.internal.measurement.C4601g) r10
            java.util.ArrayList r10 = r10.I()
            com.google.android.gms.internal.measurement.q r7 = r7.r(r8, r9, r10)
            return r7
        L215:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Function name for apply is undefined"
            r7.<init>(r8)
            throw r7
        L21d:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.Class r8 = r10.getClass()
            java.lang.String r8 = r8.getCanonicalName()
            java.lang.String r9 = "Function arguments for Apply are not a list found "
            java.lang.String r8 = A.b.e(r9, r8)
            r7.<init>(r8)
            throw r7
    }
}
