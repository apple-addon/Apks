package p377S;

import kotlin.Metadata;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p808p1.C21390G0;

/* JADX INFO: renamed from: S.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/u0;", "Lo1/Y;", "LS/v0;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5633u0 extends AbstractC20986Y<C5636v0> {

    /* JADX INFO: renamed from: a */
    public final EnumC5624r0 f19096a;

    /* JADX INFO: renamed from: b */
    public final boolean f19097b = true;

    public C5633u0(EnumC5624r0 enumC5624r0, C21390G0.a aVar) {
        this.f19096a = enumC5624r0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5636v0 c5636v0 = new C5636v0();
        c5636v0.f19101L = this.f19096a;
        c5636v0.f19102M = this.f19097b;
        return c5636v0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5636v0 c5636v0 = (C5636v0) cVar;
        c5636v0.f19101L = this.f19096a;
        c5636v0.f19102M = this.f19097b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C5633u0 c5633u0 = obj instanceof C5633u0 ? (C5633u0) obj : null;
        return c5633u0 != null && this.f19096a == c5633u0.f19096a && this.f19097b == c5633u0.f19097b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19097b) + (this.f19096a.hashCode() * 31);
    }
}
