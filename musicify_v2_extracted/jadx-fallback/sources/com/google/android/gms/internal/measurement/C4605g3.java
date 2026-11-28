package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4605g3 implements com.google.android.gms.internal.measurement.D4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.AbstractC4591e3.a f53754a;

    public C4605g3(com.google.android.gms.internal.measurement.AbstractC4591e3.a r2) {
            r1 = this;
            r1.<init>()
            java.nio.charset.Charset r0 = com.google.android.gms.internal.measurement.C4709v3.f53901a
            if (r2 == 0) goto Lc
            r1.f53754a = r2
            r2.f53724b = r1
            return
        Lc:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "output"
            r1.<init>(r2)
            throw r1
    }

    public final void a(int r2, java.lang.Object r3, com.google.android.gms.internal.measurement.InterfaceC4599f4 r4) throws java.io.IOException {
            r1 = this;
            com.google.android.gms.internal.measurement.T3 r3 = (com.google.android.gms.internal.measurement.T3) r3
            com.google.android.gms.internal.measurement.e3$a r1 = r1.f53754a
            r0 = 3
            r1.F1(r2, r0)
            com.google.android.gms.internal.measurement.g3 r0 = r1.f53724b
            r4.f(r3, r0)
            r3 = 4
            r1.F1(r2, r3)
            return
    }
}
