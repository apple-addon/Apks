package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4656n5 extends com.google.android.gms.internal.measurement.AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.L0 f53828c;

    public C4656n5(Re.L0 r1) {
            r0 = this;
            r0.f53828c = r1
            java.lang.String r1 = "getValue"
            r0.<init>(r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final com.google.android.gms.internal.measurement.InterfaceC4671q a(com.google.android.gms.internal.measurement.C4646m2 r3, java.util.List<com.google.android.gms.internal.measurement.InterfaceC4671q> r4) {
            r2 = this;
            java.lang.String r0 = "getValue"
            r1 = 2
            com.google.android.gms.internal.measurement.C4735z1.e(r1, r0, r4)
            r0 = 0
            java.lang.Object r0 = r4.get(r0)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r3.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r3, r0)
            r1 = 1
            java.lang.Object r4 = r4.get(r1)
            com.google.android.gms.internal.measurement.q r4 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r4
            com.google.android.gms.internal.measurement.C r1 = r3.f53817b
            com.google.android.gms.internal.measurement.q r3 = r1.a(r3, r4)
            java.lang.String r4 = r0.e()
            Re.L0 r2 = r2.f53828c
            Re.G0 r0 = r2.f17470b
            F.a r0 = r0.f17264d
            java.lang.String r2 = r2.f17469a
            java.lang.Object r2 = r0.get(r2)
            java.util.Map r2 = (java.util.Map) r2
            if (r2 == 0) goto L42
            boolean r0 = r2.containsKey(r4)
            if (r0 != 0) goto L3b
            goto L42
        L3b:
            java.lang.Object r2 = r2.get(r4)
            java.lang.String r2 = (java.lang.String) r2
            goto L43
        L42:
            r2 = 0
        L43:
            if (r2 == 0) goto L4a
            com.google.android.gms.internal.measurement.s r3 = new com.google.android.gms.internal.measurement.s
            r3.<init>(r2)
        L4a:
            return r3
    }
}
