package p388sj;

import Bi.q;
import Ei.e0;
import Fi.g;
import Hi.AbstractC1206e;
import Yi.p;
import Yi.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.n;
import p087dj.f;
import p232kj.d;
import p348qj.C6249l;
import p348qj.C6251n;
import p348qj.F;
import p348qj.I;
import p408tj.c;
import p426uj.AbstractC6333z;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends AbstractC1206e {
    public final C6251n l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final r f75798x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final a f75799y;

    /* JADX WARN: Illegal instructions before constructor call */
    public x(C6251n c10, r rVar, int i10) {
        p0 p0Var;
        l.g(c10, "c");
        C6249l c6249l = c10.f74461a;
        c cVar = c6249l.f74441a;
        g.a.C0051a c0051a = g.a.f4448a;
        f fVarB = F.b(c10.f74462b, rVar.f27361e);
        r.c cVar2 = rVar.f27363g;
        l.f(cVar2, "getVariance(...)");
        int i11 = I.a.f74403c[cVar2.ordinal()];
        if (i11 == 1) {
            p0Var = p0.IN_VARIANCE;
        } else if (i11 == 2) {
            p0Var = p0.OUT_VARIANCE;
        } else {
            if (i11 != 3) {
                throw new n();
            }
            p0Var = p0.INVARIANT;
        }
        p0 p0Var2 = p0Var;
        super(cVar, c10.f74463c, c0051a, fVarB, p0Var2, rVar.f27362f, i10, e0.a.f3436a);
        this.l = c10;
        this.f75798x = rVar;
        this.f75799y = new a(c6249l.f74441a, new q(this, 1));
    }

    @Override // Hi.AbstractC1215n
    public final void N0(AbstractC6333z type) {
        l.g(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // Hi.AbstractC1215n
    public final List<AbstractC6333z> O0() {
        C6251n c6251n = this.l;
        p021aj.g gVar = c6251n.f74464d;
        r rVar = this.f75798x;
        l.g(rVar, "<this>");
        List<p> list = rVar.f27364h;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> list2 = rVar.f27365j;
            l.f(list2, "getUpperBoundIdList(...)");
            List<Integer> list3 = list2;
            arrayList = new ArrayList(p042bi.p.A(list3, 10));
            for (Integer num : list3) {
                l.d(num);
                arrayList.add(gVar.a(num.intValue()));
            }
        }
        if (arrayList.isEmpty()) {
            return Bd.c.l(d.e(this).n());
        }
        Iterable iterable = (Iterable) arrayList;
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(c6251n.f74468h.g((p) it.next()));
        }
        return arrayList2;
    }

    @Override // Ck.b0, Fi.a
    public final g getAnnotations() {
        return this.f75799y;
    }
}
