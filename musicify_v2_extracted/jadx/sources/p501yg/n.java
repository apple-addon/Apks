package p501yg;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends F.e.d.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<F.e.d.a.b.AbstractC0901d> f85560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f85561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.a f85562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f85563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<F.e.d.a.b.AbstractC0899a> f85564e;

    public n() {
        throw null;
    }

    public n(List list, p pVar, F.a aVar, q qVar, List list2) {
        this.f85560a = list;
        this.f85561b = pVar;
        this.f85562c = aVar;
        this.f85563d = qVar;
        this.f85564e = list2;
    }

    @Override // yg.F.e.d.a.b
    public final F.a a() {
        return this.f85562c;
    }

    @Override // yg.F.e.d.a.b
    public final List<F.e.d.a.b.AbstractC0899a> b() {
        return this.f85564e;
    }

    @Override // yg.F.e.d.a.b
    public final F.e.d.a.b.AbstractC0900b c() {
        return this.f85561b;
    }

    @Override // yg.F.e.d.a.b
    public final F.e.d.a.b.c d() {
        return this.f85563d;
    }

    @Override // yg.F.e.d.a.b
    public final List<F.e.d.a.b.AbstractC0901d> e() {
        return this.f85560a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.e.d.a.b)) {
            return false;
        }
        F.e.d.a.b bVar = (F.e.d.a.b) obj;
        List<F.e.d.a.b.AbstractC0901d> list = this.f85560a;
        if (list == null) {
            if (bVar.e() != null) {
                return false;
            }
        } else if (!list.equals(bVar.e())) {
            return false;
        }
        p pVar = this.f85561b;
        if (pVar == null) {
            if (bVar.c() != null) {
                return false;
            }
        } else if (!pVar.equals(bVar.c())) {
            return false;
        }
        F.a aVar = this.f85562c;
        if (aVar == null) {
            if (bVar.a() != null) {
                return false;
            }
        } else if (!aVar.equals(bVar.a())) {
            return false;
        }
        return this.f85563d.equals(bVar.d()) && this.f85564e.equals(bVar.b());
    }

    public final int hashCode() {
        List<F.e.d.a.b.AbstractC0901d> list = this.f85560a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        p pVar = this.f85561b;
        int iHashCode2 = (iHashCode ^ (pVar == null ? 0 : pVar.hashCode())) * 1000003;
        F.a aVar = this.f85562c;
        return this.f85564e.hashCode() ^ (((((aVar != null ? aVar.hashCode() : 0) ^ iHashCode2) * 1000003) ^ this.f85563d.hashCode()) * 1000003);
    }

    public final String toString() {
        return "Execution{threads=" + this.f85560a + ", exception=" + this.f85561b + ", appExitInfo=" + this.f85562c + ", signal=" + this.f85563d + ", binaries=" + this.f85564e + "}";
    }
}
