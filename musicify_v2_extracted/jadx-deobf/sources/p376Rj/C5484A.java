package p376Rj;

import kotlin.jvm.internal.C19981l;
import p355Qj.C4881o0;
import p355Qj.InterfaceC4899x0;

/* JADX INFO: renamed from: Rj.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5484A extends C4881o0<Integer> implements InterfaceC4899x0<Integer> {
    @Override // p355Qj.InterfaceC4899x0
    public final Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f16345h;
            C19981l.m26522d(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.f16346j + ((long) ((int) ((m7117p() + ((long) this.f16348l)) - this.f16346j)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    /* JADX INFO: renamed from: w */
    public final void m8113w(int i10) {
        synchronized (this) {
            Object[] objArr = this.f16345h;
            C19981l.m26522d(objArr);
            mo7104a(Integer.valueOf(((Number) objArr[((int) ((this.f16346j + ((long) ((int) ((m7117p() + ((long) this.f16348l)) - this.f16346j)))) - 1)) & (objArr.length - 1)]).intValue() + i10));
        }
    }
}
