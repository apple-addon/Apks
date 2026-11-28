package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.p6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4479p6 extends C4494r6 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53243d;

    public C4479p6(byte[] bArr) {
        super(bArr);
        AbstractC4502s6.r(bArr.length);
        this.f53243d = 47;
    }

    @Override // com.google.android.gms.internal.cast.C4494r6, com.google.android.gms.internal.cast.AbstractC4502s6
    public final byte d(int i10) {
        int i11 = this.f53243d;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f53275c[i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException(C3.c0.a(i10, "Index < 0: ", new StringBuilder(String.valueOf(i10).length() + 11)));
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 18 + String.valueOf(i11).length());
        sb2.append("Index > length: ");
        sb2.append(i10);
        sb2.append(", ");
        sb2.append(i11);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.cast.C4494r6, com.google.android.gms.internal.cast.AbstractC4502s6
    public final byte e(int i10) {
        return this.f53275c[i10];
    }

    @Override // com.google.android.gms.internal.cast.C4494r6, com.google.android.gms.internal.cast.AbstractC4502s6
    public final int f() {
        return this.f53243d;
    }
}
