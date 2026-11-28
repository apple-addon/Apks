package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4746b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f54077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f54078b;

    public C4746b1(java.lang.Object r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f54077a = r1
            r0.f54078b = r2
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof com.google.android.gms.internal.play_billing.C4746b1
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.google.android.gms.internal.play_billing.b1 r4 = (com.google.android.gms.internal.play_billing.C4746b1) r4
            java.lang.Object r0 = r4.f54077a
            java.lang.Object r2 = r3.f54077a
            if (r2 != r0) goto L16
            int r3 = r3.f54078b
            int r4 = r4.f54078b
            if (r3 != r4) goto L16
            r3 = 1
            return r3
        L16:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            java.lang.Object r0 = r2.f54077a
            int r0 = java.lang.System.identityHashCode(r0)
            r1 = 65535(0xffff, float:9.1834E-41)
            int r0 = r0 * r1
            int r2 = r2.f54078b
            int r0 = r0 + r2
            return r0
    }
}
