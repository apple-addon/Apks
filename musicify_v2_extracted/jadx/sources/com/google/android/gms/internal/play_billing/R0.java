package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class R0 extends S0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f54020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f54022e;

    public R0(byte[] bArr, int i10, int i11) {
        U0.s(i10, i10 + i11, bArr.length);
        this.f54020c = bArr;
        this.f54021d = i10;
        this.f54022e = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final byte d(int i10) {
        return this.f54020c[this.f54021d + i10];
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final int e(int i10, int i11) {
        return C4825v1.a(i10, this.f54021d, i11, this.f54020c);
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final int f() {
        return this.f54022e;
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final S0 g(int i10, int i11) {
        int iS = U0.s(i10, i11, this.f54022e);
        if (iS == 0) {
            return U0.f54039b;
        }
        return new R0(this.f54020c, this.f54021d + i10, iS);
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final void n(int i10, byte[] bArr) {
        System.arraycopy(this.f54020c, this.f54021d, bArr, 0, i10);
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final void q(W0 w10) throws IOException {
        w10.d(this.f54020c, this.f54021d, this.f54022e);
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final boolean r(U0 u9) {
        boolean z10 = u9 instanceof T0;
        if (!z10 && !(u9 instanceof R0)) {
            return u9.r(this);
        }
        int iF = u9.f();
        int i10 = this.f54022e;
        if (i10 > iF) {
            throw new IllegalArgumentException("Length too large: " + i10 + i10);
        }
        if (i10 > u9.f()) {
            throw new IllegalArgumentException(J3.r.d(i10, u9.f(), "Ran off end of other: 0, ", ", "));
        }
        byte[] bArr = this.f54020c;
        int i11 = this.f54021d;
        if (z10) {
            return U0.y(i11, bArr, 0, ((T0) u9).f54035c, i10);
        }
        if (!(u9 instanceof R0)) {
            return u9.g(0, i10).equals(g(i11, i10 + i11));
        }
        R0 r10 = (R0) u9;
        return U0.y(i11, bArr, r10.f54021d, r10.f54020c, i10);
    }
}
