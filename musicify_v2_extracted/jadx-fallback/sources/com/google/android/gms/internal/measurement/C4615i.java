package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4615i implements java.util.Iterator<com.google.android.gms.internal.measurement.InterfaceC4671q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C4601g f53779b;

    public C4615i(com.google.android.gms.internal.measurement.C4601g r1) {
            r0 = this;
            r0.<init>()
            r0.f53779b = r1
            r1 = 0
            r0.f53778a = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f53778a
            com.google.android.gms.internal.measurement.g r1 = r1.f53779b
            int r1 = r1.A()
            if (r0 >= r1) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // java.util.Iterator
    public final /* synthetic */ com.google.android.gms.internal.measurement.InterfaceC4671q next() {
            r3 = this;
            int r0 = r3.f53778a
            com.google.android.gms.internal.measurement.g r1 = r3.f53779b
            int r2 = r1.A()
            if (r0 >= r2) goto L15
            int r0 = r3.f53778a
            int r2 = r0 + 1
            r3.f53778a = r2
            com.google.android.gms.internal.measurement.q r3 = r1.u(r0)
            return r3
        L15:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            int r3 = r3.f53778a
            java.lang.String r1 = "Out of bounds index: "
            java.lang.String r3 = F9.c.a(r3, r1)
            r0.<init>(r3)
            throw r0
    }
}
