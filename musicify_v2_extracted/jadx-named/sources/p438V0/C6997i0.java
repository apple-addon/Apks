package p438V0;

/* JADX INFO: renamed from: V0.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6997i0 extends AbstractC7014v {

    /* JADX INFO: renamed from: a */
    public final long f23578a;

    public C6997i0(long j10) {
        this.f23578a = j10;
    }

    @Override // p438V0.AbstractC7014v
    /* JADX INFO: renamed from: a */
    public final void mo9429a(float f10, long j10, InterfaceC6976W interfaceC6976W) {
        interfaceC6976W.mo9382r(1.0f);
        long jM9469b = this.f23578a;
        if (f10 != 1.0f) {
            jM9469b = C7017y.m9469b(jM9469b, C7017y.m9471d(jM9469b) * f10);
        }
        interfaceC6976W.mo9375c(jM9469b);
        if (interfaceC6976W.mo9379g() != null) {
            interfaceC6976W.mo9378f(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6997i0) {
            return C7017y.m9470c(this.f23578a, ((C6997i0) obj).f23578a);
        }
        return false;
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f23578a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) C7017y.m9476i(this.f23578a)) + ')';
    }
}
