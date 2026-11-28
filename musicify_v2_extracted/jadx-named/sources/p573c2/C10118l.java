package p573c2;

import p439V1.C7022d;

/* JADX INFO: renamed from: c2.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10118l extends C10119m {
    @Override // p573c2.C10119m
    /* JADX INFO: renamed from: a0 */
    public final void mo14069a0(int i10, int i11, int i12, int i13) {
        int iM14551v = this.f37115B0 + this.f37116C0;
        int iM14547p = this.f37122x0 + this.f37123y0;
        if (this.f37112w0 > 0) {
            iM14551v += this.f37111v0[0].m14551v();
            iM14547p += this.f37111v0[0].m14547p();
        }
        int iMax = Math.max(this.f37001e0, iM14551v);
        int iMax2 = Math.max(this.f37003f0, iM14547p);
        if (i10 != 1073741824) {
            if (i10 == Integer.MIN_VALUE) {
                i11 = Math.min(iMax, i11);
            } else {
                i11 = i10 == 0 ? iMax : 0;
            }
        }
        if (i12 != 1073741824) {
            if (i12 == Integer.MIN_VALUE) {
                i13 = Math.min(iMax2, i13);
            } else {
                i13 = i12 == 0 ? iMax2 : 0;
            }
        }
        this.f37118E0 = i11;
        this.f37119F0 = i13;
        m14535W(i11);
        m14530R(i13);
        this.f37117D0 = this.f37112w0 > 0;
    }

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: f */
    public final void mo14072f(C7022d c7022d, boolean z10) {
        super.mo14072f(c7022d, z10);
        if (this.f37112w0 > 0) {
            C10111e c10111e = this.f37111v0[0];
            c10111e.m14523I();
            c10111e.f37007h0 = 0.5f;
            c10111e.f37005g0 = 0.5f;
            C10110d.a aVar = C10110d.a.LEFT;
            c10111e.m14541i(aVar, this, aVar, 0);
            C10110d.a aVar2 = C10110d.a.RIGHT;
            c10111e.m14541i(aVar2, this, aVar2, 0);
            C10110d.a aVar3 = C10110d.a.TOP;
            c10111e.m14541i(aVar3, this, aVar3, 0);
            C10110d.a aVar4 = C10110d.a.BOTTOM;
            c10111e.m14541i(aVar4, this, aVar4, 0);
        }
    }
}
