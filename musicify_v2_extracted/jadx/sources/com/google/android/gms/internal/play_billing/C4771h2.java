package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4771h2 extends AbstractC4779j2 {
    @Override // com.google.android.gms.internal.play_billing.AbstractC4779j2
    public final double a(long j10, Object obj) {
        return Double.longBitsToDouble(this.f54118a.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4779j2
    public final float b(long j10, Object obj) {
        return Float.intBitsToFloat(this.f54118a.getInt(obj, j10));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4779j2
    public final void c(boolean z10, long j10, Object obj) {
        if (C4783k2.f54124e) {
            C4783k2.f(z10, j10, obj);
        } else {
            C4783k2.g(z10, j10, obj);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4779j2
    public final void d(Object obj, long j10, double d10) {
        this.f54118a.putLong(obj, j10, Double.doubleToLongBits(d10));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4779j2
    public final void e(Object obj, long j10, float f10) {
        this.f54118a.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4779j2
    public final boolean f(long j10, Object obj) {
        return C4783k2.f54124e ? C4783k2.k(j10, obj) : C4783k2.l(j10, obj);
    }
}
