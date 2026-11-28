package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4691t implements com.google.android.gms.internal.measurement.InterfaceC4671q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f53881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList<com.google.android.gms.internal.measurement.InterfaceC4671q> f53882b;

    public C4691t(java.lang.String r1, java.util.ArrayList r2) {
            r0 = this;
            r0.<init>()
            r0.f53881a = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f53882b = r1
            r1.addAll(r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q c() {
            r0 = this;
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Double d() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Statement cannot be cast as Double"
            r1.<init>(r0)
            throw r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.String e() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Statement cannot be cast as String"
            r1.<init>(r0)
            throw r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.google.android.gms.internal.measurement.C4691t
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C4691t) r5
            java.lang.String r1 = r4.f53881a
            if (r1 == 0) goto L19
            java.lang.String r3 = r5.f53881a
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1e
            goto L1d
        L19:
            java.lang.String r1 = r5.f53881a
            if (r1 == 0) goto L1e
        L1d:
            return r2
        L1e:
            java.util.ArrayList<com.google.android.gms.internal.measurement.q> r4 = r4.f53882b
            if (r4 == 0) goto L29
            java.util.ArrayList<com.google.android.gms.internal.measurement.q> r5 = r5.f53882b
            boolean r4 = r4.equals(r5)
            return r4
        L29:
            java.util.ArrayList<com.google.android.gms.internal.measurement.q> r4 = r5.f53882b
            if (r4 != 0) goto L2e
            return r0
        L2e:
            return r2
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Boolean f() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Statement cannot be cast as Boolean"
            r1.<init>(r0)
            throw r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.util.Iterator<com.google.android.gms.internal.measurement.InterfaceC4671q> g() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r0 = 0
            java.lang.String r1 = r2.f53881a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            java.util.ArrayList<com.google.android.gms.internal.measurement.q> r2 = r2.f53882b
            if (r2 == 0) goto L15
            int r0 = r2.hashCode()
        L15:
            int r1 = r1 + r0
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q r(java.lang.String r1, com.google.android.gms.internal.measurement.C4646m2 r2, java.util.ArrayList r3) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Statement is not an evaluated entity"
            r0.<init>(r1)
            throw r0
    }
}
