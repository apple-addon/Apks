package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Arrays;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17375T0 extends AbstractC17371S0 {

    /* JADX INFO: renamed from: c */
    public final byte[] f55480c;

    public C17375T0(byte[] bArr) {
        this.f55480c = bArr;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17379U0
    /* JADX INFO: renamed from: d */
    public final byte mo21924d(int i10) {
        return this.f55480c[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17379U0
    /* JADX INFO: renamed from: e */
    public final int mo21925e(int i10, int i11) {
        return C17506v1.m22168a(i10, 0, i11, this.f55480c);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17379U0
    /* JADX INFO: renamed from: f */
    public final int mo21926f() {
        return this.f55480c.length;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17379U0
    /* JADX INFO: renamed from: g */
    public final AbstractC17371S0 mo21927g(int i10, int i11) {
        byte[] bArr = this.f55480c;
        int iM21932s = AbstractC17379U0.m21932s(0, i11, bArr.length);
        return iM21932s == 0 ? AbstractC17379U0.f55484b : new C17367R0(bArr, 0, iM21932s);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17379U0
    /* JADX INFO: renamed from: n */
    public final void mo21928n(int i10, byte[] bArr) {
        System.arraycopy(this.f55480c, 0, bArr, 0, i10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17379U0
    /* JADX INFO: renamed from: q */
    public final void mo21929q(C17387W0 c17387w0) throws IOException {
        byte[] bArr = this.f55480c;
        c17387w0.m21970d(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17379U0
    /* JADX INFO: renamed from: r */
    public final boolean mo21930r(AbstractC17379U0 abstractC17379U0) {
        boolean z10 = abstractC17379U0 instanceof C17375T0;
        byte[] bArr = this.f55480c;
        if (z10) {
            return Arrays.equals(bArr, ((C17375T0) abstractC17379U0).f55480c);
        }
        boolean z11 = abstractC17379U0 instanceof C17367R0;
        if (!z11) {
            return abstractC17379U0.mo21930r(this);
        }
        C17367R0 c17367r0 = (C17367R0) abstractC17379U0;
        int i10 = c17367r0.f55467e;
        int length = bArr.length;
        if (length > i10) {
            throw new IllegalArgumentException("Length too large: " + length + length);
        }
        if (length > i10) {
            StringBuilder sbM3981c = C2495e.m3981c(length, "Ran off end of other: 0, ", ", ");
            sbM3981c.append(c17367r0.f55467e);
            throw new IllegalArgumentException(sbM3981c.toString());
        }
        if (z10) {
            return AbstractC17379U0.m21934y(0, bArr, 0, ((C17375T0) abstractC17379U0).f55480c, length);
        }
        if (!z11) {
            return abstractC17379U0.mo21927g(0, length).equals(mo21927g(0, length));
        }
        C17367R0 c17367r1 = (C17367R0) abstractC17379U0;
        return AbstractC17379U0.m21934y(0, bArr, c17367r1.f55466d, c17367r1.f55465c, length);
    }
}
