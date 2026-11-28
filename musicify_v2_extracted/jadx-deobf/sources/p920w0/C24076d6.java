package p920w0;

import p133G3.C1491f;
import p295O1.C4297k;
import p295O1.EnumC4300n;
import p379S1.InterfaceC5694S;

/* JADX INFO: renamed from: w0.d6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24076d6 implements InterfaceC5694S {

    /* JADX INFO: renamed from: a */
    public final int f80864a;

    public C24076d6(int i10) {
        this.f80864a = i10;
    }

    @Override // p379S1.InterfaceC5694S
    /* JADX INFO: renamed from: a */
    public final long mo1292a(C4297k c4297k, long j10, EnumC4300n enumC4300n, long j11) {
        int i10 = (int) (j11 >> 32);
        int iM2560a = C1491f.m2560a(c4297k.m6489d(), i10, 2, c4297k.f14585a);
        if (iM2560a < 0) {
            iM2560a = c4297k.f14585a;
        } else if (iM2560a + i10 > ((int) (j10 >> 32))) {
            iM2560a = c4297k.f14587c - i10;
        }
        int i11 = c4297k.f14586b;
        int i12 = this.f80864a;
        int i13 = (i11 - ((int) (j11 & 4294967295L))) - i12;
        if (i13 < 0) {
            i13 = c4297k.f14588d + i12;
        }
        return (((long) iM2560a) << 32) | (4294967295L & ((long) i13));
    }
}
