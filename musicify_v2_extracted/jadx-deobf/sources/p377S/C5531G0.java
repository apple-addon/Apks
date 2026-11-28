package p377S;

import kotlin.Metadata;
import p179I8.C2316a;
import p294O0.InterfaceC4280i;
import p295O1.C4296j;
import p295O1.InterfaceC4289c;
import p786o1.AbstractC20986Y;
import p786o1.C20956E;
import p786o1.C21008k;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/G0;", "Lo1/Y;", "LS/I0;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5531G0 extends AbstractC20986Y<C5537I0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<InterfaceC4289c, C4296j> f18816a;

    /* JADX INFO: renamed from: b */
    public final boolean f18817b = true;

    public C5531G0(InterfaceC21233l interfaceC21233l, C5516B0 c5516b0) {
        this.f18816a = interfaceC21233l;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5537I0 c5537i0 = new C5537I0();
        c5537i0.f18834L = this.f18816a;
        c5537i0.f18835M = this.f18817b;
        return c5537i0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5537I0 c5537i0 = (C5537I0) cVar;
        InterfaceC21233l<? super InterfaceC4289c, C4296j> interfaceC21233l = c5537i0.f18834L;
        InterfaceC21233l<InterfaceC4289c, C4296j> interfaceC21233l2 = this.f18816a;
        boolean z10 = this.f18817b;
        if (interfaceC21233l != interfaceC21233l2 || c5537i0.f18835M != z10) {
            C20956E c20956eM27770g = C21008k.m27770g(c5537i0);
            C20956E.c cVar2 = C20956E.f68132u0;
            c20956eM27770g.m27586f0(false);
        }
        c5537i0.f18834L = interfaceC21233l2;
        c5537i0.f18835M = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C5531G0 c5531g0 = obj instanceof C5531G0 ? (C5531G0) obj : null;
        return c5531g0 != null && this.f18816a == c5531g0.f18816a && this.f18817b == c5531g0.f18817b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18817b) + (this.f18816a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OffsetPxModifier(offset=");
        sb2.append(this.f18816a);
        sb2.append(", rtlAware=");
        return C2316a.m3648a(sb2, this.f18817b, ')');
    }
}
