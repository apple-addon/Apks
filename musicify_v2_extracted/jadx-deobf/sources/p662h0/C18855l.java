package p662h0;

import bb.C9907a;
import kotlin.Metadata;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p807p0.C21339i0;
import p807p0.C21341j0;

/* JADX INFO: renamed from: h0.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lh0/l;", "Lo1/Y;", "Lh0/o;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C18855l extends AbstractC20986Y<C18858o> {

    /* JADX INFO: renamed from: a */
    public final C18860q f60550a;

    /* JADX INFO: renamed from: b */
    public final C21339i0 f60551b;

    /* JADX INFO: renamed from: c */
    public final C21341j0 f60552c;

    /* JADX INFO: renamed from: d */
    public final C9907a f60553d;

    public C18855l(C18860q c18860q, C21339i0 c21339i0, C21341j0 c21341j0, C9907a c9907a) {
        this.f60550a = c18860q;
        this.f60551b = c21339i0;
        this.f60552c = c21341j0;
        this.f60553d = c9907a;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C18858o(this.f60550a, this.f60551b, this.f60552c, this.f60553d);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C18858o c18858o = (C18858o) cVar;
        c18858o.f60558Q.f60565a = null;
        C18860q c18860q = this.f60550a;
        c18858o.f60558Q = c18860q;
        c18860q.f60565a = c18858o;
        c18860q.f60566b = c18858o.f14548H ? EnumC18859p.Attached : EnumC18859p.Detached;
        c18858o.f60559T = this.f60551b;
        c18858o.f60560U = this.f60552c;
        c18858o.f60561V = this.f60553d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18855l)) {
            return false;
        }
        C18855l c18855l = (C18855l) obj;
        return this.f60550a == c18855l.f60550a && this.f60551b == c18855l.f60551b && this.f60552c == c18855l.f60552c && this.f60553d == c18855l.f60553d;
    }

    public final int hashCode() {
        int iHashCode = this.f60550a.hashCode() * 31;
        C21339i0 c21339i0 = this.f60551b;
        int iHashCode2 = (iHashCode + (c21339i0 != null ? c21339i0.hashCode() : 0)) * 31;
        C21341j0 c21341j0 = this.f60552c;
        return this.f60553d.hashCode() + ((iHashCode2 + (c21341j0 != null ? c21341j0.hashCode() : 0)) * 31);
    }
}
