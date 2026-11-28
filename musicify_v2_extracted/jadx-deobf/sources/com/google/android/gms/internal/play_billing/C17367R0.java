package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17367R0 extends AbstractC17371S0 {

    /* JADX INFO: renamed from: c */
    public final byte[] f55465c;

    /* JADX INFO: renamed from: d */
    public final int f55466d;

    /* JADX INFO: renamed from: e */
    public final int f55467e;

    public C17367R0(byte[] bArr, int i10, int i11) {
        AbstractC17379U0.m21932s(i10, i10 + i11, bArr.length);
        this.f55465c = bArr;
        this.f55466d = i10;
        this.f55467e = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17379U0
    /* JADX INFO: renamed from: d */
    public final byte mo21924d(int i10) {
        return this.f55465c[this.f55466d + i10];
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17379U0
    /* JADX INFO: renamed from: e */
    public final int mo21925e(int i10, int i11) {
        return C17506v1.m22168a(i10, this.f55466d, i11, this.f55465c);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17379U0
    /* JADX INFO: renamed from: f */
    public final int mo21926f() {
        return this.f55467e;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17379U0
    /* JADX INFO: renamed from: g */
    public final AbstractC17371S0 mo21927g(int i10, int i11) {
        int iM21932s = AbstractC17379U0.m21932s(i10, i11, this.f55467e);
        if (iM21932s == 0) {
            return AbstractC17379U0.f55484b;
        }
        return new C17367R0(this.f55465c, this.f55466d + i10, iM21932s);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17379U0
    /* JADX INFO: renamed from: n */
    public final void mo21928n(int i10, byte[] bArr) {
        System.arraycopy(this.f55465c, this.f55466d, bArr, 0, i10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17379U0
    /* JADX INFO: renamed from: q */
    public final void mo21929q(C17387W0 c17387w0) throws IOException {
        c17387w0.m21970d(this.f55465c, this.f55466d, this.f55467e);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17379U0
    /* JADX INFO: renamed from: r */
    public final boolean mo21930r(AbstractC17379U0 abstractC17379U0) {
        boolean z10 = abstractC17379U0 instanceof C17375T0;
        if (!z10 && !(abstractC17379U0 instanceof C17367R0)) {
            return abstractC17379U0.mo21930r(this);
        }
        int iMo21926f = abstractC17379U0.mo21926f();
        int i10 = this.f55467e;
        if (i10 > iMo21926f) {
            throw new IllegalArgumentException("Length too large: " + i10 + i10);
        }
        if (i10 > abstractC17379U0.mo21926f()) {
            throw new IllegalArgumentException(C2521r.m4025d(i10, abstractC17379U0.mo21926f(), "Ran off end of other: 0, ", ", "));
        }
        byte[] bArr = this.f55465c;
        int i11 = this.f55466d;
        if (z10) {
            return AbstractC17379U0.m21934y(i11, bArr, 0, ((C17375T0) abstractC17379U0).f55480c, i10);
        }
        if (!(abstractC17379U0 instanceof C17367R0)) {
            return abstractC17379U0.mo21927g(0, i10).equals(mo21927g(i11, i10 + i11));
        }
        C17367R0 c17367r0 = (C17367R0) abstractC17379U0;
        return AbstractC17379U0.m21934y(i11, bArr, c17367r0.f55466d, c17367r0.f55465c, i10);
    }
}
