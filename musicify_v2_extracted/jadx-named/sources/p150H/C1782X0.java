package p150H;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p170I.InterfaceC2049E;
import p294O0.C4276e;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4298l;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: H.X0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LH/X0;", "Lo1/Y;", "LH/Y0;", "animation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C1782X0 extends AbstractC20986Y<C1784Y0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2049E<C4298l> f5756a;

    /* JADX INFO: renamed from: b */
    public final C4276e f5757b;

    public C1782X0(InterfaceC2049E interfaceC2049E) {
        C4276e c4276e = InterfaceC4274c.a.f14520a;
        this.f5756a = interfaceC2049E;
        this.f5757b = c4276e;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C1784Y0(this.f5756a, this.f5757b);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C1784Y0 c1784y0 = (C1784Y0) cVar;
        c1784y0.f5759L = this.f5756a;
        c1784y0.f5760M = this.f5757b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1782X0)) {
            return false;
        }
        C1782X0 c1782x0 = (C1782X0) obj;
        return C19981l.m26521c(c1782x0.f5756a, this.f5756a) && C19981l.m26521c(c1782x0.f5757b, this.f5757b);
    }

    public final int hashCode() {
        return (this.f5757b.hashCode() + (this.f5756a.hashCode() * 31)) * 31;
    }
}
