package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4577c3 extends AbstractC4570b3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f53700d;

    public C4577c3(byte[] bArr) {
        bArr.getClass();
        this.f53700d = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.X2
    public byte d(int i10) {
        return this.f53700d[i10];
    }

    @Override // com.google.android.gms.internal.measurement.X2
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X2) || r() != ((X2) obj).r()) {
            return false;
        }
        if (r() == 0) {
            return true;
        }
        if (!(obj instanceof C4577c3)) {
            return obj.equals(this);
        }
        C4577c3 c4577c3 = (C4577c3) obj;
        int i10 = this.f53654a;
        int i11 = c4577c3.f53654a;
        if (i10 != 0 && i11 != 0 && i10 != i11) {
            return false;
        }
        int iR = r();
        if (iR > c4577c3.r()) {
            throw new IllegalArgumentException("Length too large: " + iR + r());
        }
        if (iR > c4577c3.r()) {
            throw new IllegalArgumentException(J3.r.d(iR, c4577c3.r(), "Ran off end of other: 0, ", ", "));
        }
        int iU = u() + iR;
        int iU2 = u();
        int iU3 = c4577c3.u();
        while (iU2 < iU) {
            if (this.f53700d[iU2] != c4577c3.f53700d[iU3]) {
                return false;
            }
            iU2++;
            iU3++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.X2
    public final C4577c3 f() {
        int iE = X2.e(0, 47, r());
        return iE == 0 ? X2.f53652b : new C4563a3(this.f53700d, u(), iE);
    }

    @Override // com.google.android.gms.internal.measurement.X2
    public final void n(AbstractC4591e3.a aVar) throws IOException {
        aVar.z1(this.f53700d, u(), r());
    }

    @Override // com.google.android.gms.internal.measurement.X2
    public byte q(int i10) {
        return this.f53700d[i10];
    }

    @Override // com.google.android.gms.internal.measurement.X2
    public int r() {
        return this.f53700d.length;
    }

    @Override // com.google.android.gms.internal.measurement.X2
    public final int s(int i10, int i11) {
        int iU = u();
        Charset charset = C4709v3.f53901a;
        for (int i12 = iU; i12 < iU + i11; i12++) {
            i10 = (i10 * 31) + this.f53700d[i12];
        }
        return i10;
    }

    public int u() {
        return 0;
    }
}
