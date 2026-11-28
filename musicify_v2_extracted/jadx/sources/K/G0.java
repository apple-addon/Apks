package K;

import kotlin.Metadata;
import p291o1.InterfaceC5569j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/G0;", "Lo1/Y;", "LK/H0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class G0 extends p291o1.Y<H0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q.k f9450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I0 f9451b;

    public G0(Q.k kVar, I0 i10) {
        this.f9450a = kVar;
        this.f9451b = i10;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        InterfaceC5569j interfaceC5569jA = this.f9451b.a(this.f9450a);
        H0 h3 = new H0();
        h3.f9455Q = interfaceC5569jA;
        h3.r2(interfaceC5569jA);
        return h3;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        H0 h3 = (H0) cVar;
        InterfaceC5569j interfaceC5569jA = this.f9451b.a(this.f9450a);
        h3.s2(h3.f9455Q);
        h3.f9455Q = interfaceC5569jA;
        h3.r2(interfaceC5569jA);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G0)) {
            return false;
        }
        G0 g10 = (G0) obj;
        return kotlin.jvm.internal.l.c(this.f9450a, g10.f9450a) && kotlin.jvm.internal.l.c(this.f9451b, g10.f9451b);
    }

    public final int hashCode() {
        return this.f9451b.hashCode() + (this.f9450a.hashCode() * 31);
    }
}
