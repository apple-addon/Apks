package Rj;

import Qj.o0;
import Qj.x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends o0<Integer> implements x0<Integer> {
    @Override // Qj.x0
    public final Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f16146h;
            kotlin.jvm.internal.l.d(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.f16147j + ((long) ((int) ((p() + ((long) this.l)) - this.f16147j)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void w(int i10) {
        synchronized (this) {
            Object[] objArr = this.f16146h;
            kotlin.jvm.internal.l.d(objArr);
            a(Integer.valueOf(((Number) objArr[((int) ((this.f16147j + ((long) ((int) ((p() + ((long) this.l)) - this.f16147j)))) - 1)) & (objArr.length - 1)]).intValue() + i10));
        }
    }
}
