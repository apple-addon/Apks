package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4698u implements java.util.Iterator<com.google.android.gms.internal.measurement.InterfaceC4671q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C4684s f53890b;

    public C4698u(com.google.android.gms.internal.measurement.C4684s r1) {
            r0 = this;
            r0.<init>()
            r0.f53890b = r1
            r1 = 0
            r0.f53889a = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f53889a
            com.google.android.gms.internal.measurement.s r1 = r1.f53890b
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
            r4 = this;
            int r0 = r4.f53889a
            com.google.android.gms.internal.measurement.s r1 = r4.f53890b
            java.lang.String r2 = r1.f53873a
            int r2 = r2.length()
            if (r0 >= r2) goto L22
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.lang.String r1 = r1.f53873a
            int r2 = r4.f53889a
            int r3 = r2 + 1
            r4.f53889a = r3
            char r4 = r1.charAt(r2)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r0.<init>(r4)
            return r0
        L22:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            r4.<init>()
            throw r4
    }
}
