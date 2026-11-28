package p649g1;

import kotlin.Metadata;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: g1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lg1/d;", "Lo1/Y;", "Lg1/g;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C18624d extends AbstractC20986Y<C18627g> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<C18622b, Boolean> f60040a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<C18622b, Boolean> f60041b;

    /* JADX WARN: Multi-variable type inference failed */
    public C18624d(InterfaceC21233l<? super C18622b, Boolean> interfaceC21233l, InterfaceC21233l<? super C18622b, Boolean> interfaceC21233l2) {
        this.f60040a = interfaceC21233l;
        this.f60041b = interfaceC21233l2;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C18627g c18627g = new C18627g();
        c18627g.f60042L = this.f60040a;
        c18627g.f60043M = this.f60041b;
        return c18627g;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C18627g c18627g = (C18627g) cVar;
        c18627g.f60042L = this.f60040a;
        c18627g.f60043M = this.f60041b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18624d)) {
            return false;
        }
        C18624d c18624d = (C18624d) obj;
        return this.f60040a == c18624d.f60040a && this.f60041b == c18624d.f60041b;
    }

    public final int hashCode() {
        InterfaceC21233l<C18622b, Boolean> interfaceC21233l = this.f60040a;
        int iHashCode = (interfaceC21233l != null ? interfaceC21233l.hashCode() : 0) * 31;
        InterfaceC21233l<C18622b, Boolean> interfaceC21233l2 = this.f60041b;
        return iHashCode + (interfaceC21233l2 != null ? interfaceC21233l2.hashCode() : 0);
    }
}
