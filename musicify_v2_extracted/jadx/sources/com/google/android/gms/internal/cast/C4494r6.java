package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.r6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4494r6 extends AbstractC4487q6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f53275c;

    public C4494r6(byte[] bArr) {
        bArr.getClass();
        this.f53275c = bArr;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4502s6
    public byte d(int i10) {
        return this.f53275c[i10];
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4502s6
    public byte e(int i10) {
        return this.f53275c[i10];
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4502s6
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC4502s6) && f() == ((AbstractC4502s6) obj).f()) {
            if (f() == 0) {
                return true;
            }
            if (!(obj instanceof C4494r6)) {
                return obj.equals(this);
            }
            C4494r6 c4494r6 = (C4494r6) obj;
            int i10 = this.f53287a;
            int i11 = c4494r6.f53287a;
            if (i10 == 0 || i11 == 0 || i10 == i11) {
                int iF = f();
                if (iF > c4494r6.f()) {
                    int iF2 = f();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iF).length() + 18 + String.valueOf(iF2).length());
                    sb2.append("Length too large: ");
                    sb2.append(iF);
                    sb2.append(iF2);
                    throw new IllegalArgumentException(sb2.toString());
                }
                if (iF <= c4494r6.f()) {
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < iF) {
                        if (this.f53275c[i12] == c4494r6.f53275c[i13]) {
                            i12++;
                            i13++;
                        }
                    }
                    return true;
                }
                int iF3 = c4494r6.f();
                StringBuilder sb3 = new StringBuilder(String.valueOf(iF).length() + 27 + String.valueOf(iF3).length());
                sb3.append("Ran off end of other: 0, ");
                sb3.append(iF);
                sb3.append(", ");
                sb3.append(iF3);
                throw new IllegalArgumentException(sb3.toString());
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4502s6
    public int f() {
        return this.f53275c.length;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4502s6
    public final C4494r6 g() {
        AbstractC4502s6.r(f());
        return new C4479p6(this.f53275c);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4502s6
    public final void n(C4510t6 c4510t6) throws IOException {
        c4510t6.t(f(), this.f53275c);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4502s6
    public final int q(int i10, int i11) {
        Charset charset = Q6.f52973a;
        for (int i12 = 0; i12 < i11; i12++) {
            i10 = (i10 * 31) + this.f53275c[i12];
        }
        return i10;
    }
}
