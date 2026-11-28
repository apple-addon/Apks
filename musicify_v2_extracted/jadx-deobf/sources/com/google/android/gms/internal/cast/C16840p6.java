package com.google.android.gms.internal.cast;

import p047C3.C0517c0;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.p6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16840p6 extends C16858r6 {

    /* JADX INFO: renamed from: d */
    public final int f54682d;

    public C16840p6(byte[] bArr) {
        super(bArr);
        AbstractC16867s6.m20659r(bArr.length);
        this.f54682d = 47;
    }

    @Override // com.google.android.gms.internal.cast.C16858r6, com.google.android.gms.internal.cast.AbstractC16867s6
    /* JADX INFO: renamed from: d */
    public final byte mo20633d(int i10) {
        int i11 = this.f54682d;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f54715c[i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException(C0517c0.m955a(i10, "Index < 0: ", new StringBuilder(String.valueOf(i10).length() + 11)));
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 18 + String.valueOf(i11).length());
        sb2.append("Index > length: ");
        sb2.append(i10);
        sb2.append(", ");
        sb2.append(i11);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.cast.C16858r6, com.google.android.gms.internal.cast.AbstractC16867s6
    /* JADX INFO: renamed from: e */
    public final byte mo20634e(int i10) {
        return this.f54715c[i10];
    }

    @Override // com.google.android.gms.internal.cast.C16858r6, com.google.android.gms.internal.cast.AbstractC16867s6
    /* JADX INFO: renamed from: f */
    public final int mo20635f() {
        return this.f54682d;
    }
}
