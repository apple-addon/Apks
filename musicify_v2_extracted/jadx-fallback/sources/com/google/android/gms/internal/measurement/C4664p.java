package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4664p implements com.google.android.gms.internal.measurement.InterfaceC4636l, com.google.android.gms.internal.measurement.InterfaceC4671q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f53839a;

    public C4664p() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f53839a = r0
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q c() {
            r4 = this;
            com.google.android.gms.internal.measurement.p r0 = new com.google.android.gms.internal.measurement.p
            r0.<init>()
            java.util.HashMap r4 = r4.f53839a
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        Lf:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L49
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            boolean r2 = r2 instanceof com.google.android.gms.internal.measurement.InterfaceC4636l
            java.util.HashMap r3 = r0.f53839a
            if (r2 == 0) goto L35
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            r3.put(r2, r1)
            goto Lf
        L35:
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            com.google.android.gms.internal.measurement.q r1 = r1.c()
            r3.put(r2, r1)
            goto Lf
        L49:
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Double d() {
            r2 = this;
            r0 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            java.lang.Double r2 = java.lang.Double.valueOf(r0)
            return r2
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = "[object Object]"
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof com.google.android.gms.internal.measurement.C4664p
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            com.google.android.gms.internal.measurement.p r2 = (com.google.android.gms.internal.measurement.C4664p) r2
            java.util.HashMap r1 = r1.f53839a
            java.util.HashMap r2 = r2.f53839a
            boolean r1 = r1.equals(r2)
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Boolean f() {
            r0 = this;
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.util.Iterator<com.google.android.gms.internal.measurement.InterfaceC4671q> g() {
            r1 = this;
            java.util.HashMap r1 = r1.f53839a
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
            com.google.android.gms.internal.measurement.n r0 = new com.google.android.gms.internal.measurement.n
            r0.<init>(r1)
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.util.HashMap r0 = r0.f53839a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4636l
    public final com.google.android.gms.internal.measurement.InterfaceC4671q n(java.lang.String r2) {
            r1 = this;
            java.util.HashMap r1 = r1.f53839a
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto Lf
            java.lang.Object r1 = r1.get(r2)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            return r1
        Lf:
            com.google.android.gms.internal.measurement.x r1 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4636l
    public final boolean q(java.lang.String r1) {
            r0 = this;
            java.util.HashMap r0 = r0.f53839a
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public com.google.android.gms.internal.measurement.InterfaceC4671q r(java.lang.String r2, com.google.android.gms.internal.measurement.C4646m2 r3, java.util.ArrayList r4) {
            r1 = this;
            java.lang.String r0 = "toString"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L12
            com.google.android.gms.internal.measurement.s r2 = new com.google.android.gms.internal.measurement.s
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            return r2
        L12:
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            r0.<init>(r2)
            com.google.android.gms.internal.measurement.q r1 = B3.h.r(r1, r0, r3, r4)
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4636l
    public final void s(java.lang.String r1, com.google.android.gms.internal.measurement.InterfaceC4671q r2) {
            r0 = this;
            java.util.HashMap r0 = r0.f53839a
            if (r2 != 0) goto L8
            r0.remove(r1)
            return
        L8:
            r0.put(r1, r2)
            return
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "{"
            r0.<init>(r1)
            java.util.HashMap r4 = r4.f53839a
            boolean r1 = r4.isEmpty()
            if (r1 != 0) goto L3e
            java.util.Set r1 = r4.keySet()
            java.util.Iterator r1 = r1.iterator()
        L17:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L35
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r4.get(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r3 = "%s: %s,"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r0.append(r2)
            goto L17
        L35:
            java.lang.String r4 = ","
            int r4 = r0.lastIndexOf(r4)
            r0.deleteCharAt(r4)
        L3e:
            java.lang.String r4 = "}"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
