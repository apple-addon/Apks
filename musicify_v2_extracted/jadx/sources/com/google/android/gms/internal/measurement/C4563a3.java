package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4563a3 extends C4577c3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f53682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f53683f;

    public C4563a3(byte[] bArr, int i10, int i11) {
        super(bArr);
        X2.e(i10, i10 + i11, bArr.length);
        this.f53682e = i10;
        this.f53683f = i11;
    }

    @Override // com.google.android.gms.internal.measurement.C4577c3, com.google.android.gms.internal.measurement.X2
    public final byte d(int i10) {
        int i11 = this.f53683f;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f53700d[this.f53682e + i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException(F9.c.a(i10, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(J3.r.d(i10, i11, "Index > length: ", ", "));
    }

    @Override // com.google.android.gms.internal.measurement.C4577c3, com.google.android.gms.internal.measurement.X2
    public final byte q(int i10) {
        return this.f53700d[this.f53682e + i10];
    }

    @Override // com.google.android.gms.internal.measurement.C4577c3, com.google.android.gms.internal.measurement.X2
    public final int r() {
        return this.f53683f;
    }

    @Override // com.google.android.gms.internal.measurement.C4577c3
    public final int u() {
        return this.f53682e;
    }
}
