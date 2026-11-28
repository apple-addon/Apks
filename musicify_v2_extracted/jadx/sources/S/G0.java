package S;

import kotlin.Metadata;
import p291o1.C5571k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/G0;", "Lo1/Y;", "LS/I0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class G0 extends p291o1.Y<I0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<O1.c, O1.j> f18575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18576b = true;

    public G0(p308oi.l lVar, B0 b10) {
        this.f18575a = lVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        I0 i10 = new I0();
        i10.f18593L = this.f18575a;
        i10.f18594M = this.f18576b;
        return i10;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        I0 i10 = (I0) cVar;
        p308oi.l<? super O1.c, O1.j> lVar = i10.f18593L;
        p308oi.l<O1.c, O1.j> lVar2 = this.f18575a;
        boolean z10 = this.f18576b;
        if (lVar != lVar2 || i10.f18594M != z10) {
            p291o1.E eG = C5571k.g(i10);
            o1.E.c cVar2 = p291o1.E.f66463u0;
            eG.f0(false);
        }
        i10.f18593L = lVar2;
        i10.f18594M = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        G0 g10 = obj instanceof G0 ? (G0) obj : null;
        return g10 != null && this.f18575a == g10.f18575a && this.f18576b == g10.f18576b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18576b) + (this.f18575a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OffsetPxModifier(offset=");
        sb2.append(this.f18575a);
        sb2.append(", rtlAware=");
        return I8.a.a(sb2, this.f18576b, ')');
    }
}
