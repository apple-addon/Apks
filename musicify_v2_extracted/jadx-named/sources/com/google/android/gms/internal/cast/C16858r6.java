package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.r6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C16858r6 extends AbstractC16849q6 {

    /* JADX INFO: renamed from: c */
    public final byte[] f54715c;

    public C16858r6(byte[] bArr) {
        bArr.getClass();
        this.f54715c = bArr;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16867s6
    /* JADX INFO: renamed from: d */
    public byte mo20633d(int i10) {
        return this.f54715c[i10];
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16867s6
    /* JADX INFO: renamed from: e */
    public byte mo20634e(int i10) {
        return this.f54715c[i10];
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16867s6
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC16867s6) && mo20635f() == ((AbstractC16867s6) obj).mo20635f()) {
            if (mo20635f() == 0) {
                return true;
            }
            if (!(obj instanceof C16858r6)) {
                return obj.equals(this);
            }
            C16858r6 c16858r6 = (C16858r6) obj;
            int i10 = this.f54727a;
            int i11 = c16858r6.f54727a;
            if (i10 == 0 || i11 == 0 || i10 == i11) {
                int iMo20635f = mo20635f();
                if (iMo20635f > c16858r6.mo20635f()) {
                    int iMo20635f2 = mo20635f();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iMo20635f).length() + 18 + String.valueOf(iMo20635f2).length());
                    sb2.append("Length too large: ");
                    sb2.append(iMo20635f);
                    sb2.append(iMo20635f2);
                    throw new IllegalArgumentException(sb2.toString());
                }
                if (iMo20635f <= c16858r6.mo20635f()) {
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < iMo20635f) {
                        if (this.f54715c[i12] == c16858r6.f54715c[i13]) {
                            i12++;
                            i13++;
                        }
                    }
                    return true;
                }
                int iMo20635f3 = c16858r6.mo20635f();
                StringBuilder sb3 = new StringBuilder(String.valueOf(iMo20635f).length() + 27 + String.valueOf(iMo20635f3).length());
                sb3.append("Ran off end of other: 0, ");
                sb3.append(iMo20635f);
                sb3.append(", ");
                sb3.append(iMo20635f3);
                throw new IllegalArgumentException(sb3.toString());
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16867s6
    /* JADX INFO: renamed from: f */
    public int mo20635f() {
        return this.f54715c.length;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16867s6
    /* JADX INFO: renamed from: g */
    public final C16858r6 mo20645g() {
        AbstractC16867s6.m20659r(mo20635f());
        return new C16840p6(this.f54715c);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16867s6
    /* JADX INFO: renamed from: n */
    public final void mo20646n(C16876t6 c16876t6) throws IOException {
        c16876t6.m20704t(mo20635f(), this.f54715c);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16867s6
    /* JADX INFO: renamed from: q */
    public final int mo20647q(int i10, int i11) {
        Charset charset = C16626Q6.f54409a;
        for (int i12 = 0; i12 < i11; i12++) {
            i10 = (i10 * 31) + this.f54715c[i12];
        }
        return i10;
    }
}
