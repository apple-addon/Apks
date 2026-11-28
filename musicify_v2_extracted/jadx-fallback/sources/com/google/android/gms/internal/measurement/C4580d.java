package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4580d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.C4587e f53707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.C4587e f53708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.ArrayList f53709c;

    public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r3 = this;
            com.google.android.gms.internal.measurement.d r0 = new com.google.android.gms.internal.measurement.d
            com.google.android.gms.internal.measurement.e r1 = r3.f53707a
            java.lang.Object r1 = r1.clone()
            com.google.android.gms.internal.measurement.e r1 = (com.google.android.gms.internal.measurement.C4587e) r1
            r0.<init>()
            r0.f53707a = r1
            java.lang.Object r1 = r1.clone()
            com.google.android.gms.internal.measurement.e r1 = (com.google.android.gms.internal.measurement.C4587e) r1
            r0.f53708b = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f53709c = r1
            java.util.ArrayList r3 = r3.f53709c
            java.util.Iterator r3 = r3.iterator()
        L24:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L3c
            java.lang.Object r1 = r3.next()
            com.google.android.gms.internal.measurement.e r1 = (com.google.android.gms.internal.measurement.C4587e) r1
            java.util.ArrayList r2 = r0.f53709c
            java.lang.Object r1 = r1.clone()
            com.google.android.gms.internal.measurement.e r1 = (com.google.android.gms.internal.measurement.C4587e) r1
            r2.add(r1)
            goto L24
        L3c:
            return r0
    }
}
