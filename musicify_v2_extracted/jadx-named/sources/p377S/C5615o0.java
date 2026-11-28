package p377S;

import kotlin.Metadata;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p808p1.C21390G0;

/* JADX INFO: renamed from: S.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/o0;", "Lo1/Y;", "LS/p0;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5615o0 extends AbstractC20986Y<C5618p0> {

    /* JADX INFO: renamed from: a */
    public final EnumC5624r0 f19069a;

    /* JADX INFO: renamed from: b */
    public final boolean f19070b = true;

    public C5615o0(EnumC5624r0 enumC5624r0, C21390G0.a aVar) {
        this.f19069a = enumC5624r0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5618p0 c5618p0 = new C5618p0();
        c5618p0.f19073L = this.f19069a;
        c5618p0.f19074M = this.f19070b;
        return c5618p0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5618p0 c5618p0 = (C5618p0) cVar;
        c5618p0.f19073L = this.f19069a;
        c5618p0.f19074M = this.f19070b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C5615o0 c5615o0 = obj instanceof C5615o0 ? (C5615o0) obj : null;
        return c5615o0 != null && this.f19069a == c5615o0.f19069a && this.f19070b == c5615o0.f19070b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19070b) + (this.f19069a.hashCode() * 31);
    }
}
