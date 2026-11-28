package mh;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p066D0.AbstractC0733c;
import p118F9.C1361g;
import p253M0.C3584q;
import p253M0.C3585r;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: mh.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lmh/s;", "Lo1/Y;", "Lmh/u;", "haze_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class C20700s extends AbstractC20986Y<C20702u> {

    /* JADX INFO: renamed from: a */
    public final C20704w f67255a;

    /* JADX INFO: renamed from: b */
    public final float f67256b;

    public C20700s(C20704w state, float f10) {
        C19981l.m26525g(state, "state");
        this.f67255a = state;
        this.f67256b = f10;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C20702u(this.f67255a, this.f67256b);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C20702u node = (C20702u) cVar;
        C19981l.m26525g(node, "node");
        C20704w value = this.f67255a;
        C19981l.m26525g(value, "value");
        C3584q<C20688g> c3584q = node.f67260Q.f67266a;
        c3584q.getClass();
        AbstractC0733c abstractC0733c = C3585r.m5558c(c3584q).f12092c;
        C20688g area = node.f67258L;
        boolean zContains = abstractC0733c.contains(area);
        if (zContains) {
            C20704w c20704w = node.f67260Q;
            c20704w.getClass();
            C19981l.m26525g(area, "area");
            c20704w.f67266a.remove(area);
        }
        node.f67260Q = value;
        if (zContains) {
            C19981l.m26525g(area, "area");
            value.f67266a.add(area);
        }
        float f10 = this.f67256b;
        node.f67259M = f10;
        area.f67212c.mo31896o(f10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20700s)) {
            return false;
        }
        C20700s c20700s = (C20700s) obj;
        return C19981l.m26521c(this.f67255a, c20700s.f67255a) && Float.compare(this.f67256b, c20700s.f67256b) == 0;
    }

    public final int hashCode() {
        return C1361g.m2290b(this.f67256b, this.f67255a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "HazeSourceElement(state=" + this.f67255a + ", zIndex=" + this.f67256b + ", key=null)";
    }
}
