package p150H;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p170I.C2046C0;
import p170I.C2137p;
import p294O0.InterfaceC4280i;
import p295O1.C4296j;
import p295O1.C4298l;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: H.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LH/n0;", "Lo1/Y;", "LH/L0;", "animation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C1820n0 extends AbstractC20986Y<C1759L0> {

    /* JADX INFO: renamed from: a */
    public final C2046C0<EnumC1818m0> f5876a;

    /* JADX INFO: renamed from: b */
    public final C2046C0<EnumC1818m0>.a<C4298l, C2137p> f5877b;

    /* JADX INFO: renamed from: c */
    public final C2046C0<EnumC1818m0>.a<C4296j, C2137p> f5878c;

    /* JADX INFO: renamed from: d */
    public final C2046C0<EnumC1818m0>.a<C4296j, C2137p> f5879d;

    /* JADX INFO: renamed from: e */
    public final AbstractC1761M0 f5880e;

    /* JADX INFO: renamed from: f */
    public final AbstractC1765O0 f5881f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC21222a<Boolean> f5882g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC1774T0 f5883h;

    public C1820n0(C2046C0<EnumC1818m0> c2046c0, C2046C0<EnumC1818m0>.a<C4298l, C2137p> aVar, C2046C0<EnumC1818m0>.a<C4296j, C2137p> aVar2, C2046C0<EnumC1818m0>.a<C4296j, C2137p> aVar3, AbstractC1761M0 abstractC1761M0, AbstractC1765O0 abstractC1765O0, InterfaceC21222a<Boolean> interfaceC21222a, InterfaceC1774T0 interfaceC1774T0) {
        this.f5876a = c2046c0;
        this.f5877b = aVar;
        this.f5878c = aVar2;
        this.f5879d = aVar3;
        this.f5880e = abstractC1761M0;
        this.f5881f = abstractC1765O0;
        this.f5882g = interfaceC21222a;
        this.f5883h = interfaceC1774T0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        AbstractC1761M0 abstractC1761M0 = this.f5880e;
        AbstractC1765O0 abstractC1765O0 = this.f5881f;
        return new C1759L0(this.f5876a, this.f5877b, this.f5878c, this.f5879d, abstractC1761M0, abstractC1765O0, this.f5882g, this.f5883h);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C1759L0 c1759l0 = (C1759L0) cVar;
        c1759l0.f5685L = this.f5876a;
        c1759l0.f5686M = this.f5877b;
        c1759l0.f5687Q = this.f5878c;
        c1759l0.f5688T = this.f5879d;
        c1759l0.f5689U = this.f5880e;
        c1759l0.f5690V = this.f5881f;
        c1759l0.f5691W = this.f5882g;
        c1759l0.f5692X = this.f5883h;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1820n0)) {
            return false;
        }
        C1820n0 c1820n0 = (C1820n0) obj;
        return C19981l.m26521c(c1820n0.f5876a, this.f5876a) && C19981l.m26521c(c1820n0.f5877b, this.f5877b) && C19981l.m26521c(c1820n0.f5878c, this.f5878c) && C19981l.m26521c(c1820n0.f5879d, this.f5879d) && C19981l.m26521c(c1820n0.f5880e, this.f5880e) && C19981l.m26521c(c1820n0.f5881f, this.f5881f) && c1820n0.f5882g == this.f5882g && C19981l.m26521c(c1820n0.f5883h, this.f5883h);
    }

    public final int hashCode() {
        int iHashCode = this.f5876a.hashCode() * 31;
        C2046C0<EnumC1818m0>.a<C4298l, C2137p> aVar = this.f5877b;
        int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
        C2046C0<EnumC1818m0>.a<C4296j, C2137p> aVar2 = this.f5878c;
        int iHashCode3 = (iHashCode2 + (aVar2 != null ? aVar2.hashCode() : 0)) * 31;
        C2046C0<EnumC1818m0>.a<C4296j, C2137p> aVar3 = this.f5879d;
        return this.f5883h.hashCode() + ((this.f5882g.hashCode() + ((this.f5881f.hashCode() + ((this.f5880e.hashCode() + ((iHashCode3 + (aVar3 != null ? aVar3.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
