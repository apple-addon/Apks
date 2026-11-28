package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4594f implements java.util.Iterator<com.google.android.gms.internal.measurement.InterfaceC4671q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.Iterator f53732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.Iterator f53733b;

    public C4594f(java.util.Iterator r1, java.util.Iterator r2) {
            r0 = this;
            r0.<init>()
            r0.f53732a = r1
            r0.f53733b = r2
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            java.util.Iterator r0 = r1.f53732a
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto La
            r1 = 1
            return r1
        La:
            java.util.Iterator r1 = r1.f53733b
            boolean r1 = r1.hasNext()
            return r1
    }

    @Override // java.util.Iterator
    public final /* synthetic */ com.google.android.gms.internal.measurement.InterfaceC4671q next() {
            r2 = this;
            java.util.Iterator r0 = r2.f53732a
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L18
            com.google.android.gms.internal.measurement.s r2 = new com.google.android.gms.internal.measurement.s
            java.lang.Object r0 = r0.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            return r2
        L18:
            java.util.Iterator r2 = r2.f53733b
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2c
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.lang.Object r2 = r2.next()
            java.lang.String r2 = (java.lang.String) r2
            r0.<init>(r2)
            return r0
        L2c:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            r2.<init>()
            throw r2
    }
}
