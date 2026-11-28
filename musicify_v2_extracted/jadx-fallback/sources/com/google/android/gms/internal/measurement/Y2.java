package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y2 {
    public static com.google.android.gms.internal.measurement.InterfaceC4671q a(com.google.android.gms.internal.measurement.C4590e2 r3) {
            if (r3 != 0) goto L5
            com.google.android.gms.internal.measurement.x r3 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r3
        L5:
            int[] r0 = com.google.android.gms.internal.measurement.H2.f53448a
            com.google.android.gms.internal.measurement.e2$a r1 = r3.u()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L98
            r1 = 2
            r2 = 0
            if (r0 == r1) goto L7e
            r1 = 3
            if (r0 == r1) goto L64
            r1 = 4
            if (r0 == r1) goto L39
            r1 = 5
            if (r0 == r1) goto L31
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r1 = "Invalid entity: "
            java.lang.String r3 = r1.concat(r3)
            r0.<init>(r3)
            throw r0
        L31:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unknown type found. Cannot convert entity"
            r3.<init>(r0)
            throw r3
        L39:
            java.util.List r0 = r3.x()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L46:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L5a
            java.lang.Object r2 = r0.next()
            com.google.android.gms.internal.measurement.e2 r2 = (com.google.android.gms.internal.measurement.C4590e2) r2
            com.google.android.gms.internal.measurement.q r2 = a(r2)
            r1.add(r2)
            goto L46
        L5a:
            java.lang.String r3 = r3.v()
            com.google.android.gms.internal.measurement.t r0 = new com.google.android.gms.internal.measurement.t
            r0.<init>(r3, r1)
            return r0
        L64:
            boolean r0 = r3.z()
            if (r0 == 0) goto L78
            com.google.android.gms.internal.measurement.h r0 = new com.google.android.gms.internal.measurement.h
            boolean r3 = r3.y()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r0.<init>(r3)
            return r0
        L78:
            com.google.android.gms.internal.measurement.h r3 = new com.google.android.gms.internal.measurement.h
            r3.<init>(r2)
            return r3
        L7e:
            boolean r0 = r3.A()
            if (r0 == 0) goto L92
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            double r1 = r3.t()
            java.lang.Double r3 = java.lang.Double.valueOf(r1)
            r0.<init>(r3)
            return r0
        L92:
            com.google.android.gms.internal.measurement.j r3 = new com.google.android.gms.internal.measurement.j
            r3.<init>(r2)
            return r3
        L98:
            boolean r0 = r3.B()
            if (r0 == 0) goto La8
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.lang.String r3 = r3.w()
            r0.<init>(r3)
            return r0
        La8:
            com.google.android.gms.internal.measurement.s r3 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53847E
            return r3
    }

    public static com.google.android.gms.internal.measurement.InterfaceC4671q b(java.lang.Object r5) {
            if (r5 != 0) goto L5
            com.google.android.gms.internal.measurement.o r5 = com.google.android.gms.internal.measurement.InterfaceC4671q.w
            return r5
        L5:
            boolean r0 = r5 instanceof java.lang.String
            if (r0 == 0) goto L11
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.lang.String r5 = (java.lang.String) r5
            r0.<init>(r5)
            return r0
        L11:
            boolean r0 = r5 instanceof java.lang.Double
            if (r0 == 0) goto L1d
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            java.lang.Double r5 = (java.lang.Double) r5
            r0.<init>(r5)
            return r0
        L1d:
            boolean r0 = r5 instanceof java.lang.Long
            if (r0 == 0) goto L31
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            java.lang.Long r5 = (java.lang.Long) r5
            double r1 = r5.doubleValue()
            java.lang.Double r5 = java.lang.Double.valueOf(r1)
            r0.<init>(r5)
            return r0
        L31:
            boolean r0 = r5 instanceof java.lang.Integer
            if (r0 == 0) goto L45
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            java.lang.Integer r5 = (java.lang.Integer) r5
            double r1 = r5.doubleValue()
            java.lang.Double r5 = java.lang.Double.valueOf(r1)
            r0.<init>(r5)
            return r0
        L45:
            boolean r0 = r5 instanceof java.lang.Boolean
            if (r0 == 0) goto L51
            com.google.android.gms.internal.measurement.h r0 = new com.google.android.gms.internal.measurement.h
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r0.<init>(r5)
            return r0
        L51:
            boolean r0 = r5 instanceof java.util.Map
            if (r0 == 0) goto L87
            com.google.android.gms.internal.measurement.p r0 = new com.google.android.gms.internal.measurement.p
            r0.<init>()
            java.util.Map r5 = (java.util.Map) r5
            java.util.Set r1 = r5.keySet()
            java.util.Iterator r1 = r1.iterator()
        L64:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L86
            java.lang.Object r2 = r1.next()
            java.lang.Object r3 = r5.get(r2)
            com.google.android.gms.internal.measurement.q r3 = b(r3)
            if (r2 == 0) goto L64
            boolean r4 = r2 instanceof java.lang.String
            if (r4 != 0) goto L80
            java.lang.String r2 = r2.toString()
        L80:
            java.lang.String r2 = (java.lang.String) r2
            r0.s(r2, r3)
            goto L64
        L86:
            return r0
        L87:
            boolean r0 = r5 instanceof java.util.List
            if (r0 == 0) goto La9
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            r0.<init>()
            java.util.List r5 = (java.util.List) r5
            java.util.Iterator r5 = r5.iterator()
        L96:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto La8
            java.lang.Object r1 = r5.next()
            com.google.android.gms.internal.measurement.q r1 = b(r1)
            r0.y(r1)
            goto L96
        La8:
            return r0
        La9:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Invalid value type"
            r5.<init>(r0)
            throw r5
    }
}
