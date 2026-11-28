package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q0 implements java.util.Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f54016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.play_billing.U0 f54017c;

    public Q0(com.google.android.gms.internal.play_billing.U0 r2) {
            r1 = this;
            r1.<init>()
            r1.f54017c = r2
            r0 = 0
            r1.f54015a = r0
            int r2 = r2.f()
            r1.f54016b = r2
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f54015a
            int r1 = r1.f54016b
            if (r0 >= r1) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r2 = this;
            int r0 = r2.f54015a
            int r1 = r2.f54016b
            if (r0 >= r1) goto L15
            int r1 = r0 + 1
            r2.f54015a = r1
            com.google.android.gms.internal.play_billing.U0 r2 = r2.f54017c
            byte r2 = r2.d(r0)
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            return r2
        L15:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            r2.<init>()
            throw r2
    }

    @Override // java.util.Iterator
    public final void remove() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }
}
