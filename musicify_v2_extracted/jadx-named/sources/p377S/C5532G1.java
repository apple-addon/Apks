package p377S;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p294O0.InterfaceC4280i;
import p295O1.C4296j;
import p295O1.C4298l;
import p295O1.EnumC4300n;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: S.G1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/G1;", "Lo1/Y;", "LS/I1;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5532G1 extends AbstractC20986Y<C5538I1> {

    /* JADX INFO: renamed from: a */
    public final EnumC5530G f18818a;

    /* JADX INFO: renamed from: b */
    public final boolean f18819b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21237p<C4298l, EnumC4300n, C4296j> f18820c;

    /* JADX INFO: renamed from: d */
    public final Object f18821d;

    public C5532G1(EnumC5530G enumC5530G, boolean z10, InterfaceC21237p interfaceC21237p, Object obj) {
        this.f18818a = enumC5530G;
        this.f18819b = z10;
        this.f18820c = interfaceC21237p;
        this.f18821d = obj;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5538I1 c5538i1 = new C5538I1();
        c5538i1.f18836L = this.f18818a;
        c5538i1.f18837M = this.f18819b;
        c5538i1.f18838Q = this.f18820c;
        return c5538i1;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5538I1 c5538i1 = (C5538I1) cVar;
        c5538i1.f18836L = this.f18818a;
        c5538i1.f18837M = this.f18819b;
        c5538i1.f18838Q = this.f18820c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5532G1.class != obj.getClass()) {
            return false;
        }
        C5532G1 c5532g1 = (C5532G1) obj;
        return this.f18818a == c5532g1.f18818a && this.f18819b == c5532g1.f18819b && C19981l.m26521c(this.f18821d, c5532g1.f18821d);
    }

    public final int hashCode() {
        return this.f18821d.hashCode() + C1364j.m2296b(this.f18818a.hashCode() * 31, 31, this.f18819b);
    }
}
