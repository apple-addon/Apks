package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4829w1 implements java.util.Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map.Entry f54176a;

    public /* synthetic */ C4829w1(java.util.Map.Entry r1) {
            r0 = this;
            r0.<init>()
            r0.f54176a = r1
            return
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getKey() {
            r0 = this;
            java.util.Map$Entry r0 = r0.f54176a
            java.lang.Object r0 = r0.getKey()
            return r0
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getValue() {
            r0 = this;
            java.util.Map$Entry r0 = r0.f54176a
            java.lang.Object r0 = r0.getValue()
            com.google.android.gms.internal.play_billing.y1 r0 = (com.google.android.gms.internal.play_billing.C4837y1) r0
            if (r0 != 0) goto Lc
            r0 = 0
            return r0
        Lc:
            com.google.android.gms.internal.play_billing.L1 r0 = r0.a()
            return r0
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object setValue(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof com.google.android.gms.internal.play_billing.L1
            if (r0 == 0) goto L19
            java.util.Map$Entry r2 = r2.f54176a
            java.lang.Object r0 = r2.getValue()
            com.google.android.gms.internal.play_billing.y1 r0 = (com.google.android.gms.internal.play_billing.C4837y1) r0
            com.google.android.gms.internal.play_billing.L1 r0 = r0.f54181d
            com.google.android.gms.internal.play_billing.y1 r1 = new com.google.android.gms.internal.play_billing.y1
            com.google.android.gms.internal.play_billing.L1 r3 = (com.google.android.gms.internal.play_billing.L1) r3
            r1.<init>(r3)
            r2.setValue(r1)
            return r0
        L19:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Lazy field only supports MessageLite values."
            r2.<init>(r3)
            throw r2
    }
}
