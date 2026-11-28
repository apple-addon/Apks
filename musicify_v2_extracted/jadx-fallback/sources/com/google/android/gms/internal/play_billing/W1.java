package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W1 implements java.util.Map.Entry, java.lang.Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.InterfaceC4766g1 f54052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f54053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.play_billing.Z1 f54054c;

    public W1(com.google.android.gms.internal.play_billing.Z1 r1, com.google.android.gms.internal.play_billing.InterfaceC4766g1 r2, java.lang.Object r3) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.f54054c = r1
            r0.f54052a = r2
            r0.f54053b = r3
            return
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(java.lang.Object r1) {
            r0 = this;
            com.google.android.gms.internal.play_billing.W1 r1 = (com.google.android.gms.internal.play_billing.W1) r1
            com.google.android.gms.internal.play_billing.g1 r1 = r1.f54052a
            com.google.android.gms.internal.play_billing.g1 r0 = r0.f54052a
            int r0 = r0.compareTo(r1)
            return r0
    }

    @Override // java.util.Map.Entry
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            goto L34
        L4:
            boolean r1 = r5 instanceof java.util.Map.Entry
            r2 = 0
            if (r1 != 0) goto La
            goto L35
        La:
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r1 = r5.getKey()
            com.google.android.gms.internal.play_billing.g1 r3 = r4.f54052a
            if (r3 != 0) goto L1a
            if (r1 == 0) goto L18
            r1 = r2
            goto L1e
        L18:
            r1 = r0
            goto L1e
        L1a:
            boolean r1 = r3.equals(r1)
        L1e:
            if (r1 == 0) goto L35
            java.lang.Object r4 = r4.f54053b
            java.lang.Object r5 = r5.getValue()
            if (r4 != 0) goto L2e
            if (r5 == 0) goto L2c
            r4 = r2
            goto L32
        L2c:
            r4 = r0
            goto L32
        L2e:
            boolean r4 = r4.equals(r5)
        L32:
            if (r4 == 0) goto L35
        L34:
            return r0
        L35:
            return r2
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ java.lang.Object getKey() {
            r0 = this;
            com.google.android.gms.internal.play_billing.g1 r0 = r0.f54052a
            return r0
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getValue() {
            r0 = this;
            java.lang.Object r0 = r0.f54053b
            return r0
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
            r2 = this;
            r0 = 0
            com.google.android.gms.internal.play_billing.g1 r1 = r2.f54052a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            java.lang.Object r2 = r2.f54053b
            if (r2 != 0) goto L10
            goto L14
        L10:
            int r0 = r2.hashCode()
        L14:
            r2 = r1 ^ r0
            return r2
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object setValue(java.lang.Object r2) {
            r1 = this;
            int r0 = com.google.android.gms.internal.play_billing.Z1.f54064g
            com.google.android.gms.internal.play_billing.Z1 r0 = r1.f54054c
            r0.j()
            java.lang.Object r0 = r1.f54053b
            r1.f54053b = r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            com.google.android.gms.internal.play_billing.g1 r0 = r2.f54052a
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.Object r2 = r2.f54053b
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r1 = "="
            java.lang.String r2 = J3.C1334e.a(r0, r1, r2)
            return r2
    }
}
