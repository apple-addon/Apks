package p268mh;

import D0.c;
import F9.g;
import M0.q;
import M0.r;
import O0.i;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p291o1.Y;

/* JADX INFO: renamed from: mh.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lmh/s;", "Lo1/Y;", "Lmh/u;", "haze_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class C5521s extends Y<C5523u> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5525w f65599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f65600b;

    public C5521s(C5525w state, float f10) {
        l.g(state, "state");
        this.f65599a = state;
        this.f65600b = f10;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new C5523u(this.f65599a, this.f65600b);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        C5523u node = (C5523u) cVar;
        l.g(node, "node");
        C5525w value = this.f65599a;
        l.g(value, "value");
        q<C5510g> qVar = node.f65604Q.f65610a;
        qVar.getClass();
        c cVar2 = r.c(qVar).f11951c;
        C5510g area = node.f65602L;
        boolean zContains = cVar2.contains(area);
        if (zContains) {
            C5525w c5525w = node.f65604Q;
            c5525w.getClass();
            l.g(area, "area");
            c5525w.f65610a.remove(area);
        }
        node.f65604Q = value;
        if (zContains) {
            l.g(area, "area");
            value.f65610a.add(area);
        }
        float f10 = this.f65600b;
        node.f65603M = f10;
        area.f65556c.o(f10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5521s)) {
            return false;
        }
        C5521s c5521s = (C5521s) obj;
        return l.c(this.f65599a, c5521s.f65599a) && Float.compare(this.f65600b, c5521s.f65600b) == 0;
    }

    public final int hashCode() {
        return g.b(this.f65600b, this.f65599a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "HazeSourceElement(state=" + this.f65599a + ", zIndex=" + this.f65600b + ", key=null)";
    }
}
