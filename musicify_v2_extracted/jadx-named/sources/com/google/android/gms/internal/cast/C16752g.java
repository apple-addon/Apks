package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16752g extends AbstractC16761h {
    @Override // com.google.android.gms.internal.cast.AbstractC16761h
    /* JADX INFO: renamed from: a */
    public final void mo20523a(Object obj, long j10, byte b10) {
        if (C16770i.f54595g) {
            C16770i.m20554b(obj, j10, b10);
        } else {
            C16770i.m20555c(obj, j10, b10);
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16761h
    /* JADX INFO: renamed from: b */
    public final boolean mo20524b(long j10, Object obj) {
        return C16770i.f54595g ? C16770i.m20565m(j10, obj) : C16770i.m20566n(j10, obj);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16761h
    /* JADX INFO: renamed from: c */
    public final void mo20525c(boolean z10, long j10, Object obj) {
        if (C16770i.f54595g) {
            C16770i.m20554b(obj, j10, z10 ? (byte) 1 : (byte) 0);
        } else {
            C16770i.m20555c(obj, j10, z10 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16761h
    /* JADX INFO: renamed from: d */
    public final float mo20526d(long j10, Object obj) {
        return Float.intBitsToFloat(this.f54582a.getInt(obj, j10));
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16761h
    /* JADX INFO: renamed from: e */
    public final void mo20527e(Object obj, long j10, float f10) {
        this.f54582a.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16761h
    /* JADX INFO: renamed from: f */
    public final double mo20528f(long j10, Object obj) {
        return Double.longBitsToDouble(this.f54582a.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16761h
    /* JADX INFO: renamed from: g */
    public final void mo20529g(Object obj, long j10, double d10) {
        this.f54582a.putLong(obj, j10, Double.doubleToLongBits(d10));
    }
}
