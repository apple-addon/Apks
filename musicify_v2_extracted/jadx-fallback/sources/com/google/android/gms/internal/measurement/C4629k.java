package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4629k implements com.google.android.gms.internal.measurement.InterfaceC4671q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.InterfaceC4671q f53792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f53793b;

    public C4629k() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.measurement.x r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            r1.f53792a = r0
            java.lang.String r0 = "return"
            r1.f53793b = r0
            return
    }

    public C4629k(java.lang.String r2) {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.measurement.x r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            r1.f53792a = r0
            r1.f53793b = r2
            return
    }

    public C4629k(java.lang.String r1, com.google.android.gms.internal.measurement.InterfaceC4671q r2) {
            r0 = this;
            r0.<init>()
            r0.f53792a = r2
            r0.f53793b = r1
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q c() {
            r2 = this;
            com.google.android.gms.internal.measurement.k r0 = new com.google.android.gms.internal.measurement.k
            com.google.android.gms.internal.measurement.q r1 = r2.f53792a
            com.google.android.gms.internal.measurement.q r1 = r1.c()
            java.lang.String r2 = r2.f53793b
            r0.<init>(r2, r1)
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Double d() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Control is not a double"
            r1.<init>(r0)
            throw r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.String e() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Control is not a String"
            r1.<init>(r0)
            throw r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.google.android.gms.internal.measurement.C4629k
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.google.android.gms.internal.measurement.k r5 = (com.google.android.gms.internal.measurement.C4629k) r5
            java.lang.String r1 = r5.f53793b
            java.lang.String r3 = r4.f53793b
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L21
            com.google.android.gms.internal.measurement.q r4 = r4.f53792a
            com.google.android.gms.internal.measurement.q r5 = r5.f53792a
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L21
            return r0
        L21:
            return r2
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Boolean f() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Control is not a boolean"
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
            r1 = this;
            java.lang.String r0 = r1.f53793b
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            com.google.android.gms.internal.measurement.q r1 = r1.f53792a
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q r(java.lang.String r1, com.google.android.gms.internal.measurement.C4646m2 r2, java.util.ArrayList r3) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Control does not have functions"
            r0.<init>(r1)
            throw r0
    }
}
