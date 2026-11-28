package U1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final void a(U1.G r6, java.util.List<? extends p252m1.Z> r7) {
            int r0 = r7.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L70
            java.lang.Object r2 = r7.get(r1)
            m1.Z r2 = (p252m1.Z) r2
            java.lang.Object r3 = p252m1.D.a(r2)
            if (r3 != 0) goto L1f
            java.lang.String r3 = Ei.k0.h(r2)
            if (r3 != 0) goto L1f
            g1.c r3 = new g1.c
            r4 = 5
            r3.<init>(r4)
        L1f:
            java.lang.String r4 = r3.toString()
            Z1.a r4 = r6.b(r4)
            if (r4 == 0) goto L31
            r4.f27548g0 = r2
            c2.e r4 = r4.f27550h0
            if (r4 == 0) goto L31
            r4.f36444i0 = r2
        L31:
            java.lang.Object r2 = r2.d()
            boolean r4 = r2 instanceof U1.o
            r5 = 0
            if (r4 == 0) goto L3d
            U1.o r2 = (U1.o) r2
            goto L3e
        L3d:
            r2 = r5
        L3e:
            if (r2 == 0) goto L44
            java.lang.String r5 = r2.b()
        L44:
            if (r5 == 0) goto L6d
            boolean r2 = r3 instanceof java.lang.String
            if (r2 == 0) goto L6d
            java.lang.String r3 = (java.lang.String) r3
            Z1.a r2 = r6.b(r3)
            if (r2 == 0) goto L6d
            java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.String>> r2 = r6.f27599e
            boolean r4 = r2.containsKey(r5)
            if (r4 != 0) goto L63
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r2.put(r5, r4)
            goto L6a
        L63:
            java.lang.Object r2 = r2.get(r5)
            r4 = r2
            java.util.ArrayList r4 = (java.util.ArrayList) r4
        L6a:
            r4.add(r3)
        L6d:
            int r1 = r1 + 1
            goto L5
        L70:
            return
    }
}
