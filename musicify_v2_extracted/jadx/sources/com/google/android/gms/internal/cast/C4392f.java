package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4392f extends AbstractC4408h {
    @Override // com.google.android.gms.internal.cast.AbstractC4408h
    public final void a(Object obj, long j10, byte b10) {
        if (C4416i.f53156g) {
            C4416i.b(obj, j10, b10);
        } else {
            C4416i.c(obj, j10, b10);
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4408h
    public final boolean b(long j10, Object obj) {
        return C4416i.f53156g ? C4416i.m(j10, obj) : C4416i.n(j10, obj);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4408h
    public final void c(boolean z10, long j10, Object obj) {
        if (C4416i.f53156g) {
            C4416i.b(obj, j10, z10 ? (byte) 1 : (byte) 0);
        } else {
            C4416i.c(obj, j10, z10 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4408h
    public final float d(long j10, Object obj) {
        return Float.intBitsToFloat(this.f53143a.getInt(obj, j10));
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4408h
    public final void e(Object obj, long j10, float f10) {
        this.f53143a.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4408h
    public final double f(long j10, Object obj) {
        return Double.longBitsToDouble(this.f53143a.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4408h
    public final void g(Object obj, long j10, double d10) {
        this.f53143a.putLong(obj, j10, Double.doubleToLongBits(d10));
    }
}
