package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4705v implements java.util.Iterator<com.google.android.gms.internal.measurement.InterfaceC4671q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C4684s f53900b;

    public C4705v(com.google.android.gms.internal.measurement.C4684s r1) {
            r0 = this;
            r0.<init>()
            r0.f53900b = r1
            r1 = 0
            r0.f53899a = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f53899a
            com.google.android.gms.internal.measurement.s r1 = r1.f53900b
            java.lang.String r1 = r1.f53873a
            int r1 = r1.length()
            if (r0 >= r1) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    @Override // java.util.Iterator
    public final /* synthetic */ com.google.android.gms.internal.measurement.InterfaceC4671q next() {
            r3 = this;
            int r0 = r3.f53899a
            com.google.android.gms.internal.measurement.s r1 = r3.f53900b
            java.lang.String r1 = r1.f53873a
            int r1 = r1.length()
            if (r0 >= r1) goto L1c
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            int r1 = r3.f53899a
            int r2 = r1 + 1
            r3.f53899a = r2
            java.lang.String r3 = java.lang.String.valueOf(r1)
            r0.<init>(r3)
            return r0
        L1c:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            r3.<init>()
            throw r3
    }
}
