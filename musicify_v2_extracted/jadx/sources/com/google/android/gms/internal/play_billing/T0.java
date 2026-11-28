package com.google.android.gms.internal.play_billing;

import J3.C1334e;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T0 extends S0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f54035c;

    public T0(byte[] bArr) {
        this.f54035c = bArr;
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final byte d(int i10) {
        return this.f54035c[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final int e(int i10, int i11) {
        return C4825v1.a(i10, 0, i11, this.f54035c);
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final int f() {
        return this.f54035c.length;
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final S0 g(int i10, int i11) {
        byte[] bArr = this.f54035c;
        int iS = U0.s(0, i11, bArr.length);
        return iS == 0 ? U0.f54039b : new R0(bArr, 0, iS);
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final void n(int i10, byte[] bArr) {
        System.arraycopy(this.f54035c, 0, bArr, 0, i10);
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final void q(W0 w10) throws IOException {
        byte[] bArr = this.f54035c;
        w10.d(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final boolean r(U0 u9) {
        boolean z10 = u9 instanceof T0;
        byte[] bArr = this.f54035c;
        if (z10) {
            return Arrays.equals(bArr, ((T0) u9).f54035c);
        }
        boolean z11 = u9 instanceof R0;
        if (!z11) {
            return u9.r(this);
        }
        R0 r10 = (R0) u9;
        int i10 = r10.f54022e;
        int length = bArr.length;
        if (length > i10) {
            throw new IllegalArgumentException("Length too large: " + length + length);
        }
        if (length > i10) {
            StringBuilder sbC = C1334e.c(length, "Ran off end of other: 0, ", ", ");
            sbC.append(r10.f54022e);
            throw new IllegalArgumentException(sbC.toString());
        }
        if (z10) {
            return U0.y(0, bArr, 0, ((T0) u9).f54035c, length);
        }
        if (!z11) {
            return u9.g(0, length).equals(g(0, length));
        }
        R0 r11 = (R0) u9;
        return U0.y(0, bArr, r11.f54021d, r11.f54020c, length);
    }
}
