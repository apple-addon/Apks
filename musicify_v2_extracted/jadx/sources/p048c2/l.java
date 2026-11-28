package p048c2;

import V1.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends m {
    @Override // p048c2.m
    public final void a0(int i10, int i11, int i12, int i13) {
        int iV = this.f36547B0 + this.f36548C0;
        int iP = this.f36554x0 + this.f36555y0;
        if (this.f36544w0 > 0) {
            iV += this.f36543v0[0].v();
            iP += this.f36543v0[0].p();
        }
        int iMax = Math.max(this.f36436e0, iV);
        int iMax2 = Math.max(this.f36438f0, iP);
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
        this.f36550E0 = i11;
        this.f36551F0 = i13;
        W(i11);
        R(i13);
        this.f36549D0 = this.f36544w0 > 0;
    }

    @Override // p048c2.e
    public final void f(d dVar, boolean z10) {
        super.f(dVar, z10);
        if (this.f36544w0 > 0) {
            e eVar = this.f36543v0[0];
            eVar.I();
            eVar.f36442h0 = 0.5f;
            eVar.f36440g0 = 0.5f;
            d.a aVar = d.a.LEFT;
            eVar.i(aVar, this, aVar, 0);
            d.a aVar2 = d.a.RIGHT;
            eVar.i(aVar2, this, aVar2, 0);
            d.a aVar3 = d.a.TOP;
            eVar.i(aVar3, this, aVar3, 0);
            d.a aVar4 = d.a.BOTTOM;
            eVar.i(aVar4, this, aVar4, 0);
        }
    }
}
