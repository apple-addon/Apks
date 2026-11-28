package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4650n implements java.util.Iterator<com.google.android.gms.internal.measurement.InterfaceC4671q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.Iterator f53826a;

    public C4650n(java.util.Iterator r1) {
            r0 = this;
            r0.<init>()
            r0.f53826a = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            java.util.Iterator r0 = r0.f53826a
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.Iterator
    public final /* synthetic */ com.google.android.gms.internal.measurement.InterfaceC4671q next() {
            r1 = this;
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.util.Iterator r1 = r1.f53826a
            java.lang.Object r1 = r1.next()
            java.lang.String r1 = (java.lang.String) r1
            r0.<init>(r1)
            return r0
    }
}
