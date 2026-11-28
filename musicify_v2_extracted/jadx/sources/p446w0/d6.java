package p446w0;

import G3.f;
import O1.k;
import O1.n;
import S1.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d6 implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f79069a;

    public d6(int i10) {
        this.f79069a = i10;
    }

    @Override // S1.S
    public final long a(k kVar, long j10, n nVar, long j11) {
        int i10 = (int) (j11 >> 32);
        int iA = f.a(kVar.d(), i10, 2, kVar.f14402a);
        if (iA < 0) {
            iA = kVar.f14402a;
        } else if (iA + i10 > ((int) (j10 >> 32))) {
            iA = kVar.f14404c - i10;
        }
        int i11 = kVar.f14403b;
        int i12 = this.f79069a;
        int i13 = (i11 - ((int) (j11 & 4294967295L))) - i12;
        if (i13 < 0) {
            i13 = kVar.f14405d + i12;
        }
        return (((long) iA) << 32) | (4294967295L & ((long) i13));
    }
}
