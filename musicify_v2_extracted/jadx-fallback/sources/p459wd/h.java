package p459wd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends p426uj.AbstractC6315g implements java.io.Serializable {
    private static final long serialVersionUID = 1;

    public static void d(p422ud.C6303a r2, p440vd.a r3, p342qd.f r4, p303od.a r5, java.util.HashMap r6) {
            java.lang.String r0 = r3.f77662c
            if (r0 == 0) goto L5
            goto L13
        L5:
            java.lang.String r0 = r5.L(r2)
            if (r0 == 0) goto L13
            vd.a r1 = new vd.a
            java.lang.Class<?> r3 = r3.f77660a
            r1.<init>(r3, r0)
            r3 = r1
        L13:
            boolean r0 = r6.containsKey(r3)
            if (r0 == 0) goto L2c
            java.lang.String r2 = r3.f77662c
            if (r2 == 0) goto L2b
            java.lang.Object r2 = r6.get(r3)
            vd.a r2 = (p440vd.a) r2
            java.lang.String r2 = r2.f77662c
            if (r2 == 0) goto L28
            return
        L28:
            r6.put(r3, r3)
        L2b:
            return
        L2c:
            r6.put(r3, r3)
            java.util.List r2 = r5.K(r2)
            if (r2 == 0) goto L57
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L57
            java.util.Iterator r2 = r2.iterator()
        L41:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L57
            java.lang.Object r3 = r2.next()
            vd.a r3 = (p440vd.a) r3
            java.lang.Class<?> r0 = r3.f77660a
            ud.a r0 = p422ud.C6304b.d(r4, r0)
            d(r0, r3, r4, r5, r6)
            goto L41
        L57:
            return
    }

    public final java.util.ArrayList e(p342qd.f r4, p422ud.g r5, p303od.g r6) {
            r3 = this;
            od.a r3 = r4.c()
            if (r6 != 0) goto Lb
            java.lang.Class r6 = r5.T0()
            goto Ld
        Lb:
            java.lang.Class<?> r6 = r6.f67370b
        Ld:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            if (r5 == 0) goto L36
            java.util.List r5 = r3.K(r5)
            if (r5 == 0) goto L36
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.util.Iterator r5 = r5.iterator()
        L20:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r5.next()
            vd.a r1 = (p440vd.a) r1
            java.lang.Class<?> r2 = r1.f77660a
            ud.a r2 = p422ud.C6304b.d(r4, r2)
            d(r2, r1, r4, r3, r0)
            goto L20
        L36:
            vd.a r5 = new vd.a
            r1 = 0
            r5.<init>(r6, r1)
            ud.a r6 = p422ud.C6304b.d(r4, r6)
            d(r6, r5, r4, r3, r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            java.util.Collection r4 = r0.values()
            r3.<init>(r4)
            return r3
    }
}
