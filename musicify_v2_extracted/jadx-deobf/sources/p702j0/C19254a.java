package p702j0;

import kotlin.Metadata;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: j0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lj0/a;", "Lo1/Y;", "Lj0/c;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C19254a extends AbstractC20986Y<C19256c> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21222a<Unit> f61538a;

    public C19254a(InterfaceC21222a<Unit> interfaceC21222a) {
        this.f61538a = interfaceC21222a;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C19256c(this.f61538a);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C19256c) cVar).f61540Q = this.f61538a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19254a) {
            return this.f61538a == ((C19254a) obj).f61538a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f61538a.hashCode();
    }
}
