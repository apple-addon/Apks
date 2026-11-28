package p663h1;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p358R1.C4939r;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: h1.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lh1/e;", "Lo1/Y;", "Lh1/g;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C18865e extends AbstractC20986Y<C18867g> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18861a f60578a;

    /* JADX INFO: renamed from: b */
    public final C18862b f60579b;

    public C18865e(InterfaceC18861a interfaceC18861a, C18862b c18862b) {
        this.f60578a = interfaceC18861a;
        this.f60579b = c18862b;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C18867g(this.f60578a, this.f60579b);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C18867g c18867g = (C18867g) cVar;
        c18867g.f60580L = this.f60578a;
        C18862b c18862b = c18867g.f60581M;
        if (c18862b.f60567a == c18867g) {
            c18862b.f60567a = null;
        }
        C18862b c18862b2 = this.f60579b;
        if (c18862b2 == null) {
            c18867g.f60581M = new C18862b();
        } else if (!c18862b2.equals(c18862b)) {
            c18867g.f60581M = c18862b2;
        }
        if (c18867g.f14548H) {
            C18862b c18862b3 = c18867g.f60581M;
            c18862b3.f60567a = c18867g;
            c18862b3.f60568b = null;
            c18867g.f60582Q = null;
            c18862b3.f60569c = new C4939r(c18867g, 1);
            c18867g.f60581M.f60570d = c18867g.m6437f2();
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C18865e)) {
            return false;
        }
        C18865e c18865e = (C18865e) obj;
        return C19981l.m26521c(c18865e.f60578a, this.f60578a) && C19981l.m26521c(c18865e.f60579b, this.f60579b);
    }

    public final int hashCode() {
        int iHashCode = this.f60578a.hashCode() * 31;
        C18862b c18862b = this.f60579b;
        return iHashCode + (c18862b != null ? c18862b.hashCode() : 0);
    }
}
