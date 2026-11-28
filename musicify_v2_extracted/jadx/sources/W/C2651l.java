package W;

import kotlin.Metadata;

/* JADX INFO: renamed from: W.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LW/l;", "Lo1/Y;", "LW/o;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2651l extends p291o1.Y<C2656o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2657p f24533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2649k f24534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O.D0 f24535c;

    public C2651l(InterfaceC2657p interfaceC2657p, C2649k c2649k, O.D0 d10) {
        this.f24533a = interfaceC2657p;
        this.f24534b = c2649k;
        this.f24535c = d10;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        C2656o c2656o = new C2656o();
        c2656o.f24556L = this.f24533a;
        c2656o.f24557M = this.f24534b;
        c2656o.f24558Q = this.f24535c;
        return c2656o;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        C2656o c2656o = (C2656o) cVar;
        c2656o.f24556L = this.f24533a;
        c2656o.f24557M = this.f24534b;
        c2656o.f24558Q = this.f24535c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2651l)) {
            return false;
        }
        C2651l c2651l = (C2651l) obj;
        return kotlin.jvm.internal.l.c(this.f24533a, c2651l.f24533a) && kotlin.jvm.internal.l.c(this.f24534b, c2651l.f24534b) && this.f24535c == c2651l.f24535c;
    }

    public final int hashCode() {
        return this.f24535c.hashCode() + F9.j.b((this.f24534b.hashCode() + (this.f24533a.hashCode() * 31)) * 31, 31, false);
    }
}
