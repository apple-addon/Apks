package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17440h2 extends AbstractC17450j2 {
    @Override // com.google.android.gms.internal.play_billing.AbstractC17450j2
    /* JADX INFO: renamed from: a */
    public final double mo22074a(long j10, Object obj) {
        return Double.longBitsToDouble(this.f55563a.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17450j2
    /* JADX INFO: renamed from: b */
    public final float mo22075b(long j10, Object obj) {
        return Float.intBitsToFloat(this.f55563a.getInt(obj, j10));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17450j2
    /* JADX INFO: renamed from: c */
    public final void mo22076c(boolean z10, long j10, Object obj) {
        if (C17455k2.f55569e) {
            C17455k2.m22094f(z10, j10, obj);
        } else {
            C17455k2.m22095g(z10, j10, obj);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17450j2
    /* JADX INFO: renamed from: d */
    public final void mo22077d(Object obj, long j10, double d10) {
        this.f55563a.putLong(obj, j10, Double.doubleToLongBits(d10));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17450j2
    /* JADX INFO: renamed from: e */
    public final void mo22078e(Object obj, long j10, float f10) {
        this.f55563a.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17450j2
    /* JADX INFO: renamed from: f */
    public final boolean mo22079f(long j10, Object obj) {
        return C17455k2.f55569e ? C17455k2.m22099k(j10, obj) : C17455k2.m22100l(j10, obj);
    }
}
