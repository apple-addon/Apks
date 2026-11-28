package p941x0;

import kotlin.Metadata;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;

/* JADX INFO: renamed from: x0.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lx0/k0;", "Lo1/Y;", "Lx0/j0;", "material3"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C24820k0 extends AbstractC20986Y<C24818j0> {

    /* JADX INFO: renamed from: a */
    public final C24849z f84474a;

    public C24820k0(C24849z c24849z) {
        this.f84474a = c24849z;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C24818j0(this.f84474a);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C24818j0 c24818j0 = (C24818j0) cVar;
        c24818j0.f84465L = this.f84474a;
        C21008k.m27770g(c24818j0).m27572Q();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C24820k0) {
            return this.f84474a == ((C24820k0) obj).f84474a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f84474a.hashCode();
    }
}
