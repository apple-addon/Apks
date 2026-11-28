package p903uj;

import java.util.List;
import p067D1.C0767v;
import p127Fi.InterfaceC1435a;
import p127Fi.InterfaceC1441g;
import p649g1.C18623c;
import p782nj.InterfaceC20897l;
import p918vj.AbstractC23843g;
import p918vj.C23854r;
import p960xj.InterfaceC25195f;

/* JADX INFO: renamed from: uj.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23607z implements InterfaceC1435a, InterfaceC25195f {

    /* JADX INFO: renamed from: a */
    public int f78845a;

    /* JADX INFO: renamed from: I0 */
    public abstract boolean mo9719I0();

    /* JADX INFO: renamed from: J0 */
    public abstract AbstractC23607z mo8492J0(AbstractC23843g abstractC23843g);

    /* JADX INFO: renamed from: K0 */
    public abstract AbstractC23594o0 mo29958K0();

    /* JADX INFO: renamed from: U */
    public abstract C23561W mo25156U();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC23607z)) {
            return false;
        }
        AbstractC23607z abstractC23607z = (AbstractC23607z) obj;
        if (mo9719I0() == abstractC23607z.mo9719I0()) {
            return C0767v.m1401m(C23854r.f79693a, mo29958K0(), abstractC23607z.mo29958K0());
        }
        return false;
    }

    @Override // p127Fi.InterfaceC1435a
    public final InterfaceC1441g getAnnotations() {
        return C23581i.m29926a(mo25156U());
    }

    public final int hashCode() {
        int iHashCode;
        int i10 = this.f78845a;
        if (i10 != 0) {
            return i10;
        }
        if (C18623c.m24757l(this)) {
            iHashCode = super.hashCode();
        } else {
            iHashCode = (mo9719I0() ? 1 : 0) + ((mo25158y().hashCode() + (mo25157n0().hashCode() * 31)) * 31);
        }
        this.f78845a = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: l */
    public abstract InterfaceC20897l mo8499l();

    /* JADX INFO: renamed from: n0 */
    public abstract InterfaceC23563Y mo25157n0();

    /* JADX INFO: renamed from: y */
    public abstract List<InterfaceC23572d0> mo25158y();
}
