package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4657o implements com.google.android.gms.internal.measurement.InterfaceC4671q {
    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q c() {
            r0 = this;
            com.google.android.gms.internal.measurement.o r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.w
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Double d() {
            r2 = this;
            r0 = 0
            java.lang.Double r2 = java.lang.Double.valueOf(r0)
            return r2
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = "null"
            return r0
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            if (r1 != r0) goto L4
            r0 = 1
            return r0
        L4:
            boolean r0 = r1 instanceof com.google.android.gms.internal.measurement.C4657o
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Boolean f() {
            r0 = this;
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.util.Iterator<com.google.android.gms.internal.measurement.InterfaceC4671q> g() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final int hashCode() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q r(java.lang.String r1, com.google.android.gms.internal.measurement.C4646m2 r2, java.util.ArrayList r3) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "null has no function "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
    }
}
