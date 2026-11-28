package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T6 implements java.util.Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map.Entry f52999a;

    public /* synthetic */ T6(java.util.Map.Entry r1) {
            r0 = this;
            r0.<init>()
            r0.f52999a = r1
            return
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getKey() {
            r0 = this;
            java.util.Map$Entry r0 = r0.f52999a
            java.lang.Object r0 = r0.getKey()
            return r0
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getValue() {
            r1 = this;
            java.util.Map$Entry r1 = r1.f52999a
            java.lang.Object r1 = r1.getValue()
            com.google.android.gms.internal.cast.V6 r1 = (com.google.android.gms.internal.cast.V6) r1
            r0 = 0
            if (r1 != 0) goto Lc
            return r0
        Lc:
            throw r0
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object setValue(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof com.google.android.gms.internal.cast.i7
            if (r0 == 0) goto L16
            java.util.Map$Entry r2 = r2.f52999a
            java.lang.Object r2 = r2.getValue()
            com.google.android.gms.internal.cast.V6 r2 = (com.google.android.gms.internal.cast.V6) r2
            com.google.android.gms.internal.cast.i7 r3 = (com.google.android.gms.internal.cast.i7) r3
            com.google.android.gms.internal.cast.i7 r0 = r2.f53025a
            r1 = 0
            r2.f53026b = r1
            r2.f53025a = r3
            return r0
        L16:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite"
            r2.<init>(r3)
            throw r2
    }
}
