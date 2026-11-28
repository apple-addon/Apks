package O;

import K.C1523a0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LO/Z;", "Lo1/Y;", "LO/d0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Z extends p291o1.Y<C1745d0> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C1523a0 f13920j = new C1523a0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1747e0 f13921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D0 f13922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Q.k f13924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1737a0.a f13926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p308oi.q<Nj.G, Float, Continuation<? super Unit>, Object> f13927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f13928h;

    public Z(InterfaceC1747e0 interfaceC1747e0, D0 d10, boolean z10, Q.k kVar, boolean z11, C1737a0.a aVar, p308oi.q qVar, boolean z12) {
        this.f13921a = interfaceC1747e0;
        this.f13922b = d10;
        this.f13923c = z10;
        this.f13924d = kVar;
        this.f13925e = z11;
        this.f13926f = aVar;
        this.f13927g = qVar;
        this.f13928h = z12;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        C1523a0 c1523a0 = f13920j;
        boolean z10 = this.f13923c;
        Q.k kVar = this.f13924d;
        D0 d10 = this.f13922b;
        C1745d0 c1745d0 = new C1745d0(c1523a0, z10, kVar, d10);
        c1745d0.f13968k0 = this.f13921a;
        c1745d0.f13969l0 = d10;
        c1745d0.f13970m0 = this.f13925e;
        c1745d0.f13971n0 = this.f13926f;
        c1745d0.f13972o0 = this.f13927g;
        c1745d0.f13973p0 = this.f13928h;
        return c1745d0;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        boolean z10;
        boolean z11;
        C1745d0 c1745d0 = (C1745d0) cVar;
        C1523a0 c1523a0 = f13920j;
        InterfaceC1747e0 interfaceC1747e0 = c1745d0.f13968k0;
        InterfaceC1747e0 interfaceC1747e1 = this.f13921a;
        if (kotlin.jvm.internal.l.c(interfaceC1747e0, interfaceC1747e1)) {
            z10 = false;
        } else {
            c1745d0.f13968k0 = interfaceC1747e1;
            z10 = true;
        }
        D0 d10 = c1745d0.f13969l0;
        D0 d11 = this.f13922b;
        if (d10 != d11) {
            c1745d0.f13969l0 = d11;
            z10 = true;
        }
        boolean z12 = c1745d0.f13973p0;
        boolean z13 = this.f13928h;
        if (z12 != z13) {
            c1745d0.f13973p0 = z13;
            z11 = true;
        } else {
            z11 = z10;
        }
        c1745d0.f13971n0 = this.f13926f;
        c1745d0.f13972o0 = this.f13927g;
        c1745d0.f13970m0 = this.f13925e;
        c1745d0.L2(c1523a0, this.f13923c, this.f13924d, d11, z11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Z.class != obj.getClass()) {
            return false;
        }
        Z z10 = (Z) obj;
        return kotlin.jvm.internal.l.c(this.f13921a, z10.f13921a) && this.f13922b == z10.f13922b && this.f13923c == z10.f13923c && kotlin.jvm.internal.l.c(this.f13924d, z10.f13924d) && this.f13925e == z10.f13925e && kotlin.jvm.internal.l.c(this.f13926f, z10.f13926f) && kotlin.jvm.internal.l.c(this.f13927g, z10.f13927g) && this.f13928h == z10.f13928h;
    }

    public final int hashCode() {
        int iB = F9.j.b((this.f13922b.hashCode() + (this.f13921a.hashCode() * 31)) * 31, 31, this.f13923c);
        Q.k kVar = this.f13924d;
        return Boolean.hashCode(this.f13928h) + ((this.f13927g.hashCode() + ((this.f13926f.hashCode() + F9.j.b((iB + (kVar != null ? kVar.hashCode() : 0)) * 31, 31, this.f13925e)) * 31)) * 31);
    }
}
