package com.google.android.gms.internal.measurement;

import p118F9.C1357c;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17115a3 extends C17131c3 {

    /* JADX INFO: renamed from: e */
    public final int f55126e;

    /* JADX INFO: renamed from: f */
    public final int f55127f;

    public C17115a3(byte[] bArr, int i10, int i11) {
        super(bArr);
        AbstractC17093X2.m21377e(i10, i10 + i11, bArr.length);
        this.f55126e = i10;
        this.f55127f = i11;
    }

    @Override // com.google.android.gms.internal.measurement.C17131c3, com.google.android.gms.internal.measurement.AbstractC17093X2
    /* JADX INFO: renamed from: d */
    public final byte mo21379d(int i10) {
        int i11 = this.f55127f;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f55144d[this.f55126e + i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException(C1357c.m2282a(i10, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(C2521r.m4025d(i10, i11, "Index > length: ", ", "));
    }

    @Override // com.google.android.gms.internal.measurement.C17131c3, com.google.android.gms.internal.measurement.AbstractC17093X2
    /* JADX INFO: renamed from: q */
    public final byte mo21382q(int i10) {
        return this.f55144d[this.f55126e + i10];
    }

    @Override // com.google.android.gms.internal.measurement.C17131c3, com.google.android.gms.internal.measurement.AbstractC17093X2
    /* JADX INFO: renamed from: r */
    public final int mo21383r() {
        return this.f55127f;
    }

    @Override // com.google.android.gms.internal.measurement.C17131c3
    /* JADX INFO: renamed from: u */
    public final int mo21395u() {
        return this.f55126e;
    }
}
