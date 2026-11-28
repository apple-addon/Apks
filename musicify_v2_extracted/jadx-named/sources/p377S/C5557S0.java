package p377S;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: S.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/S0;", "Lo1/Y;", "LS/V0;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5557S0 extends AbstractC20986Y<C5563V0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5555R0 f18908a;

    public C5557S0(InterfaceC5555R0 interfaceC5555R0, C5546M0 c5546m0) {
        this.f18908a = interfaceC5555R0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5563V0 c5563v0 = new C5563V0();
        c5563v0.f18923L = this.f18908a;
        return c5563v0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C5563V0) cVar).f18923L = this.f18908a;
    }

    public final boolean equals(Object obj) {
        C5557S0 c5557s0 = obj instanceof C5557S0 ? (C5557S0) obj : null;
        if (c5557s0 == null) {
            return false;
        }
        return C19981l.m26521c(this.f18908a, c5557s0.f18908a);
    }

    public final int hashCode() {
        return this.f18908a.hashCode();
    }
}
