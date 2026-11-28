package p294O0;

import kotlin.Metadata;
import p150H.C1787a;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: O0.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LO0/n;", "Lo1/Y;", "LO0/o;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final /* data */ class C4285n extends AbstractC20986Y<C4286o> {

    /* JADX INFO: renamed from: a */
    public final float f14570a = 1.0f;

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C4286o c4286o = new C4286o();
        c4286o.f14571L = this.f14570a;
        return c4286o;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C4286o) cVar).f14571L = this.f14570a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4285n) && Float.compare(this.f14570a, ((C4285n) obj).f14570a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f14570a);
    }

    public final String toString() {
        return C1787a.m3019e(new StringBuilder("ZIndexElement(zIndex="), this.f14570a, ')');
    }
}
