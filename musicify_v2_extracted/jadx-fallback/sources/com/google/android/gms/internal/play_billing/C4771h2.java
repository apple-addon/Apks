package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4771h2 extends com.google.android.gms.internal.play_billing.AbstractC4779j2 {
    @Override // com.google.android.gms.internal.play_billing.AbstractC4779j2
    public final double a(long r1, java.lang.Object r3) {
            r0 = this;
            sun.misc.Unsafe r0 = r0.f54118a
            long r0 = r0.getLong(r3, r1)
            double r0 = java.lang.Double.longBitsToDouble(r0)
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4779j2
    public final float b(long r1, java.lang.Object r3) {
            r0 = this;
            sun.misc.Unsafe r0 = r0.f54118a
            int r0 = r0.getInt(r3, r1)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4779j2
    public final void c(boolean r1, long r2, java.lang.Object r4) {
            r0 = this;
            boolean r0 = com.google.android.gms.internal.play_billing.C4783k2.f54124e
            if (r0 == 0) goto L8
            com.google.android.gms.internal.play_billing.C4783k2.f(r1, r2, r4)
            return
        L8:
            com.google.android.gms.internal.play_billing.C4783k2.g(r1, r2, r4)
            return
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4779j2
    public final void d(java.lang.Object r1, long r2, double r4) {
            r0 = this;
            long r4 = java.lang.Double.doubleToLongBits(r4)
            sun.misc.Unsafe r0 = r0.f54118a
            r0.putLong(r1, r2, r4)
            return
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4779j2
    public final void e(java.lang.Object r1, long r2, float r4) {
            r0 = this;
            int r4 = java.lang.Float.floatToIntBits(r4)
            sun.misc.Unsafe r0 = r0.f54118a
            r0.putInt(r1, r2, r4)
            return
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4779j2
    public final boolean f(long r1, java.lang.Object r3) {
            r0 = this;
            boolean r0 = com.google.android.gms.internal.play_billing.C4783k2.f54124e
            if (r0 == 0) goto L9
            boolean r0 = com.google.android.gms.internal.play_billing.C4783k2.k(r1, r3)
            return r0
        L9:
            boolean r0 = com.google.android.gms.internal.play_billing.C4783k2.l(r1, r3)
            return r0
    }
}
