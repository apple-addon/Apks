package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.nio.charset.Charset;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17131c3 extends AbstractC17123b3 {

    /* JADX INFO: renamed from: d */
    public final byte[] f55144d;

    public C17131c3(byte[] bArr) {
        bArr.getClass();
        this.f55144d = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17093X2
    /* JADX INFO: renamed from: d */
    public byte mo21379d(int i10) {
        return this.f55144d[i10];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17093X2
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC17093X2) || mo21383r() != ((AbstractC17093X2) obj).mo21383r()) {
            return false;
        }
        if (mo21383r() == 0) {
            return true;
        }
        if (!(obj instanceof C17131c3)) {
            return obj.equals(this);
        }
        C17131c3 c17131c3 = (C17131c3) obj;
        int i10 = this.f55098a;
        int i11 = c17131c3.f55098a;
        if (i10 != 0 && i11 != 0 && i10 != i11) {
            return false;
        }
        int iMo21383r = mo21383r();
        if (iMo21383r > c17131c3.mo21383r()) {
            throw new IllegalArgumentException("Length too large: " + iMo21383r + mo21383r());
        }
        if (iMo21383r > c17131c3.mo21383r()) {
            throw new IllegalArgumentException(C2521r.m4025d(iMo21383r, c17131c3.mo21383r(), "Ran off end of other: 0, ", ", "));
        }
        int iMo21395u = mo21395u() + iMo21383r;
        int iMo21395u2 = mo21395u();
        int iMo21395u3 = c17131c3.mo21395u();
        while (iMo21395u2 < iMo21395u) {
            if (this.f55144d[iMo21395u2] != c17131c3.f55144d[iMo21395u3]) {
                return false;
            }
            iMo21395u2++;
            iMo21395u3++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17093X2
    /* JADX INFO: renamed from: f */
    public final C17131c3 mo21380f() {
        int iM21377e = AbstractC17093X2.m21377e(0, 47, mo21383r());
        return iM21377e == 0 ? AbstractC17093X2.f55096b : new C17115a3(this.f55144d, mo21395u(), iM21377e);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17093X2
    /* JADX INFO: renamed from: n */
    public final void mo21381n(AbstractC17147e3.a aVar) throws IOException {
        aVar.m21443z1(this.f55144d, mo21395u(), mo21383r());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17093X2
    /* JADX INFO: renamed from: q */
    public byte mo21382q(int i10) {
        return this.f55144d[i10];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17093X2
    /* JADX INFO: renamed from: r */
    public int mo21383r() {
        return this.f55144d.length;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17093X2
    /* JADX INFO: renamed from: s */
    public final int mo21384s(int i10, int i11) {
        int iMo21395u = mo21395u();
        Charset charset = C17268v3.f55346a;
        for (int i12 = iMo21395u; i12 < iMo21395u + i11; i12++) {
            i10 = (i10 * 31) + this.f55144d[i12];
        }
        return i10;
    }

    /* JADX INFO: renamed from: u */
    public int mo21395u() {
        return 0;
    }
}
