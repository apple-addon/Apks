package p941x0;

import p294O0.C4275d;
import p295O1.C4297k;
import p295O1.EnumC4300n;
import p902ui.C23539j;

/* JADX INFO: renamed from: x0.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24781I0 implements InterfaceC24812g0 {

    /* JADX INFO: renamed from: a */
    public final C4275d.a f84382a;

    public C24781I0(C4275d.a aVar) {
        this.f84382a = aVar;
    }

    @Override // p941x0.InterfaceC24812g0
    /* JADX INFO: renamed from: a */
    public final int mo30858a(C4297k c4297k, long j10, int i10, EnumC4300n enumC4300n) {
        int i11 = (int) (j10 >> 32);
        if (i10 >= i11) {
            return Math.round((1 + (enumC4300n != EnumC4300n.Ltr ? 0.0f * (-1) : 0.0f)) * ((i11 - i10) / 2.0f));
        }
        return C23539j.m29860h(this.f84382a.mo6429a(i10, i11, enumC4300n), 0, i11 - i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C24781I0) {
            return this.f84382a.equals(((C24781I0) obj).f84382a);
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + (Float.hashCode(this.f84382a.f14536a) * 31);
    }

    public final String toString() {
        return "Horizontal(alignment=" + this.f84382a + ", margin=0)";
    }
}
