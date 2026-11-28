package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4392f extends com.google.android.gms.internal.cast.AbstractC4408h {
    @Override // com.google.android.gms.internal.cast.AbstractC4408h
    public final void a(java.lang.Object r1, long r2, byte r4) {
            r0 = this;
            boolean r0 = com.google.android.gms.internal.cast.C4416i.f53156g
            if (r0 == 0) goto L8
            com.google.android.gms.internal.cast.C4416i.b(r1, r2, r4)
            return
        L8:
            com.google.android.gms.internal.cast.C4416i.c(r1, r2, r4)
            return
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4408h
    public final boolean b(long r1, java.lang.Object r3) {
            r0 = this;
            boolean r0 = com.google.android.gms.internal.cast.C4416i.f53156g
            if (r0 == 0) goto L9
            boolean r0 = com.google.android.gms.internal.cast.C4416i.m(r1, r3)
            return r0
        L9:
            boolean r0 = com.google.android.gms.internal.cast.C4416i.n(r1, r3)
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4408h
    public final void c(boolean r1, long r2, java.lang.Object r4) {
            r0 = this;
            boolean r0 = com.google.android.gms.internal.cast.C4416i.f53156g
            if (r0 == 0) goto L8
            com.google.android.gms.internal.cast.C4416i.b(r4, r2, r1)
            return
        L8:
            com.google.android.gms.internal.cast.C4416i.c(r4, r2, r1)
            return
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4408h
    public final float d(long r1, java.lang.Object r3) {
            r0 = this;
            sun.misc.Unsafe r0 = r0.f53143a
            int r0 = r0.getInt(r3, r1)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4408h
    public final void e(java.lang.Object r1, long r2, float r4) {
            r0 = this;
            int r4 = java.lang.Float.floatToIntBits(r4)
            sun.misc.Unsafe r0 = r0.f53143a
            r0.putInt(r1, r2, r4)
            return
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4408h
    public final double f(long r1, java.lang.Object r3) {
            r0 = this;
            sun.misc.Unsafe r0 = r0.f53143a
            long r0 = r0.getLong(r3, r1)
            double r0 = java.lang.Double.longBitsToDouble(r0)
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4408h
    public final void g(java.lang.Object r1, long r2, double r4) {
            r0 = this;
            long r4 = java.lang.Double.doubleToLongBits(r4)
            sun.misc.Unsafe r0 = r0.f53143a
            r0.putLong(r1, r2, r4)
            return
    }
}
