package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4566b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.TreeMap<java.lang.Integer, com.google.android.gms.internal.measurement.r> f53686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.TreeMap<java.lang.Integer, com.google.android.gms.internal.measurement.r> f53687b;

    public C4566b() {
            r1 = this;
            r1.<init>()
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r1.f53686a = r0
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r1.f53687b = r0
            return
    }

    public final void a(com.google.android.gms.internal.measurement.C4646m2 r10, com.google.android.gms.internal.measurement.C4580d r11) {
            r9 = this;
            com.google.android.gms.internal.measurement.p4 r0 = new com.google.android.gms.internal.measurement.p4
            r0.<init>(r11)
            java.util.TreeMap<java.lang.Integer, com.google.android.gms.internal.measurement.r> r1 = r9.f53686a
            java.util.Set r2 = r1.keySet()
            java.util.Iterator r2 = r2.iterator()
        Lf:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L4c
            java.lang.Object r3 = r2.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            com.google.android.gms.internal.measurement.e r4 = r11.f53708b
            java.lang.Object r4 = r4.clone()
            com.google.android.gms.internal.measurement.e r4 = (com.google.android.gms.internal.measurement.C4587e) r4
            java.lang.Object r3 = r1.get(r3)
            com.google.android.gms.internal.measurement.r r3 = (com.google.android.gms.internal.measurement.r) r3
            java.util.List r5 = java.util.Collections.singletonList(r0)
            com.google.android.gms.internal.measurement.q r3 = r3.a(r10, r5)
            boolean r5 = r3 instanceof com.google.android.gms.internal.measurement.C4622j
            r6 = -1
            if (r5 == 0) goto L43
            com.google.android.gms.internal.measurement.j r3 = (com.google.android.gms.internal.measurement.C4622j) r3
            java.lang.Double r3 = r3.f53783a
            double r7 = r3.doubleValue()
            int r3 = com.google.android.gms.internal.measurement.C4735z1.i(r7)
            goto L44
        L43:
            r3 = r6
        L44:
            r5 = 2
            if (r3 == r5) goto L49
            if (r3 != r6) goto Lf
        L49:
            r11.f53708b = r4
            goto Lf
        L4c:
            java.util.TreeMap<java.lang.Integer, com.google.android.gms.internal.measurement.r> r9 = r9.f53687b
            java.util.Set r11 = r9.keySet()
            java.util.Iterator r11 = r11.iterator()
        L56:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L80
            java.lang.Object r1 = r11.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r1 = r9.get(r1)
            com.google.android.gms.internal.measurement.r r1 = (com.google.android.gms.internal.measurement.r) r1
            java.util.List r2 = java.util.Collections.singletonList(r0)
            com.google.android.gms.internal.measurement.q r1 = r1.a(r10, r2)
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.C4622j
            if (r2 == 0) goto L56
            com.google.android.gms.internal.measurement.j r1 = (com.google.android.gms.internal.measurement.C4622j) r1
            java.lang.Double r1 = r1.f53783a
            double r1 = r1.doubleValue()
            com.google.android.gms.internal.measurement.C4735z1.i(r1)
            goto L56
        L80:
            return
    }
}
