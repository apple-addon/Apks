package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends com.google.android.gms.internal.measurement.AbstractC4726y {
    public static boolean c(com.google.android.gms.internal.measurement.InterfaceC4671q r5, com.google.android.gms.internal.measurement.InterfaceC4671q r6) {
        L0:
            java.lang.Class r0 = r5.getClass()
            java.lang.Class r1 = r6.getClass()
            boolean r0 = r0.equals(r1)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L77
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.C4719x
            if (r0 != 0) goto L76
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.C4657o
            if (r0 == 0) goto L19
            goto L76
        L19:
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.C4622j
            if (r0 == 0) goto L50
            java.lang.Double r0 = r5.d()
            double r3 = r0.doubleValue()
            boolean r0 = java.lang.Double.isNaN(r3)
            if (r0 != 0) goto L4f
            java.lang.Double r0 = r6.d()
            double r3 = r0.doubleValue()
            boolean r0 = java.lang.Double.isNaN(r3)
            if (r0 == 0) goto L3a
            goto L4f
        L3a:
            java.lang.Double r5 = r5.d()
            double r3 = r5.doubleValue()
            java.lang.Double r5 = r6.d()
            double r5 = r5.doubleValue()
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L4f
            return r2
        L4f:
            return r1
        L50:
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r0 == 0) goto L61
            java.lang.String r5 = r5.e()
            java.lang.String r6 = r6.e()
            boolean r5 = r5.equals(r6)
            return r5
        L61:
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.C4608h
            if (r0 == 0) goto L72
            java.lang.Boolean r5 = r5.f()
            java.lang.Boolean r6 = r6.f()
            boolean r5 = r5.equals(r6)
            return r5
        L72:
            if (r5 != r6) goto L75
            return r2
        L75:
            return r1
        L76:
            return r2
        L77:
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.C4719x
            if (r0 != 0) goto L7f
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.C4657o
            if (r0 == 0) goto L89
        L7f:
            boolean r0 = r6 instanceof com.google.android.gms.internal.measurement.C4719x
            if (r0 != 0) goto Lf6
            boolean r0 = r6 instanceof com.google.android.gms.internal.measurement.C4657o
            if (r0 == 0) goto L89
            goto Lf6
        L89:
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.C4622j
            if (r0 == 0) goto L9d
            boolean r2 = r6 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r2 == 0) goto L9d
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            java.lang.Double r6 = r6.d()
            r0.<init>(r6)
        L9a:
            r6 = r0
            goto L0
        L9d:
            boolean r2 = r5 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r2 == 0) goto Lb1
            boolean r3 = r6 instanceof com.google.android.gms.internal.measurement.C4622j
            if (r3 == 0) goto Lb1
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            java.lang.Double r5 = r5.d()
            r0.<init>(r5)
        Lae:
            r5 = r0
            goto L0
        Lb1:
            boolean r3 = r5 instanceof com.google.android.gms.internal.measurement.C4608h
            if (r3 == 0) goto Lbf
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            java.lang.Double r5 = r5.d()
            r0.<init>(r5)
            goto Lae
        Lbf:
            boolean r3 = r6 instanceof com.google.android.gms.internal.measurement.C4608h
            if (r3 == 0) goto Lcd
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            java.lang.Double r6 = r6.d()
            r0.<init>(r6)
            goto L9a
        Lcd:
            if (r2 != 0) goto Ld1
            if (r0 == 0) goto Ldf
        Ld1:
            boolean r0 = r6 instanceof com.google.android.gms.internal.measurement.InterfaceC4636l
            if (r0 == 0) goto Ldf
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.lang.String r6 = r6.e()
            r0.<init>(r6)
            goto L9a
        Ldf:
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.InterfaceC4636l
            if (r0 == 0) goto Lf5
            boolean r0 = r6 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r0 != 0) goto Leb
            boolean r0 = r6 instanceof com.google.android.gms.internal.measurement.C4622j
            if (r0 == 0) goto Lf5
        Leb:
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.lang.String r5 = r5.e()
            r0.<init>(r5)
            goto Lae
        Lf5:
            return r1
        Lf6:
            return r2
    }

    public static boolean d(com.google.android.gms.internal.measurement.InterfaceC4671q r9, com.google.android.gms.internal.measurement.InterfaceC4671q r10) {
            boolean r0 = r9 instanceof com.google.android.gms.internal.measurement.InterfaceC4636l
            if (r0 == 0) goto Le
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.lang.String r9 = r9.e()
            r0.<init>(r9)
            r9 = r0
        Le:
            boolean r0 = r10 instanceof com.google.android.gms.internal.measurement.InterfaceC4636l
            if (r0 == 0) goto L1c
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.lang.String r10 = r10.e()
            r0.<init>(r10)
            r10 = r0
        L1c:
            boolean r0 = r9 instanceof com.google.android.gms.internal.measurement.C4684s
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L37
            boolean r0 = r10 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r0 != 0) goto L27
            goto L37
        L27:
            com.google.android.gms.internal.measurement.s r9 = (com.google.android.gms.internal.measurement.C4684s) r9
            java.lang.String r9 = r9.f53873a
            com.google.android.gms.internal.measurement.s r10 = (com.google.android.gms.internal.measurement.C4684s) r10
            java.lang.String r10 = r10.f53873a
            int r9 = r9.compareTo(r10)
            if (r9 >= 0) goto L36
            return r1
        L36:
            return r2
        L37:
            java.lang.Double r9 = r9.d()
            double r3 = r9.doubleValue()
            java.lang.Double r9 = r10.d()
            double r9 = r9.doubleValue()
            boolean r0 = java.lang.Double.isNaN(r3)
            if (r0 != 0) goto L70
            boolean r0 = java.lang.Double.isNaN(r9)
            if (r0 == 0) goto L54
            goto L70
        L54:
            r5 = 0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r7 = -9223372036854775808
            if (r0 != 0) goto L60
            int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r0 == 0) goto L68
        L60:
            int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r0 != 0) goto L69
            int r0 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r0 != 0) goto L69
        L68:
            return r2
        L69:
            int r9 = java.lang.Double.compare(r3, r9)
            if (r9 >= 0) goto L70
            return r1
        L70:
            return r2
    }

    public static boolean e(com.google.android.gms.internal.measurement.InterfaceC4671q r4, com.google.android.gms.internal.measurement.InterfaceC4671q r5) {
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.InterfaceC4636l
            if (r0 == 0) goto Le
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.lang.String r4 = r4.e()
            r0.<init>(r4)
            r4 = r0
        Le:
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.InterfaceC4636l
            if (r0 == 0) goto L1c
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.lang.String r5 = r5.e()
            r0.<init>(r5)
            r5 = r0
        L1c:
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.C4684s
            r1 = 0
            if (r0 == 0) goto L25
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r0 != 0) goto L42
        L25:
            java.lang.Double r0 = r4.d()
            double r2 = r0.doubleValue()
            boolean r0 = java.lang.Double.isNaN(r2)
            if (r0 != 0) goto L4a
            java.lang.Double r0 = r5.d()
            double r2 = r0.doubleValue()
            boolean r0 = java.lang.Double.isNaN(r2)
            if (r0 == 0) goto L42
            goto L4a
        L42:
            boolean r4 = d(r5, r4)
            if (r4 != 0) goto L4a
            r4 = 1
            return r4
        L4a:
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4726y
    public final com.google.android.gms.internal.measurement.InterfaceC4671q a(java.lang.String r4, com.google.android.gms.internal.measurement.C4646m2 r5, java.util.ArrayList r6) {
            r3 = this;
            com.google.android.gms.internal.measurement.T r0 = com.google.android.gms.internal.measurement.C4735z1.b(r4)
            java.lang.String r0 = r0.name()
            r1 = 2
            com.google.android.gms.internal.measurement.C4735z1.e(r1, r0, r6)
            r0 = 0
            java.lang.Object r0 = r6.get(r0)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r5.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r5, r0)
            r1 = 1
            java.lang.Object r6 = r6.get(r1)
            com.google.android.gms.internal.measurement.q r6 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r6
            com.google.android.gms.internal.measurement.C r2 = r5.f53817b
            com.google.android.gms.internal.measurement.q r5 = r2.a(r5, r6)
            int[] r6 = com.google.android.gms.internal.measurement.E.f53425a
            com.google.android.gms.internal.measurement.T r2 = com.google.android.gms.internal.measurement.C4735z1.b(r4)
            int r2 = r2.ordinal()
            r6 = r6[r2]
            switch(r6) {
                case 1: goto L5e;
                case 2: goto L59;
                case 3: goto L54;
                case 4: goto L4f;
                case 5: goto L4a;
                case 6: goto L45;
                case 7: goto L40;
                case 8: goto L3a;
                default: goto L35;
            }
        L35:
            r3.b(r4)
            r3 = 0
            throw r3
        L3a:
            boolean r3 = c(r0, r5)
        L3e:
            r3 = r3 ^ r1
            goto L62
        L40:
            boolean r3 = e(r0, r5)
            goto L62
        L45:
            boolean r3 = d(r0, r5)
            goto L62
        L4a:
            boolean r3 = com.google.android.gms.internal.measurement.C4735z1.h(r0, r5)
            goto L3e
        L4f:
            boolean r3 = com.google.android.gms.internal.measurement.C4735z1.h(r0, r5)
            goto L62
        L54:
            boolean r3 = e(r5, r0)
            goto L62
        L59:
            boolean r3 = d(r5, r0)
            goto L62
        L5e:
            boolean r3 = c(r0, r5)
        L62:
            if (r3 == 0) goto L67
            com.google.android.gms.internal.measurement.h r3 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53845C
            return r3
        L67:
            com.google.android.gms.internal.measurement.h r3 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53846D
            return r3
    }
}
