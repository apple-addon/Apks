package Si;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Gj.A;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.p;
import p042bi.v;
import p130fj.q;
import p426uj.AbstractC6327t;
import p426uj.AbstractC6333z;
import p426uj.H;
import p426uj.W;
import p426uj.d0;
import p426uj.o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends AbstractC6327t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(H lowerBound, H upperBound) {
        super(lowerBound, upperBound);
        l.g(lowerBound, "lowerBound");
        l.g(upperBound, "upperBound");
        vj.d.f77903a.d(lowerBound, upperBound);
    }

    public static final ArrayList R0(q qVar, AbstractC6333z abstractC6333z) {
        List<d0> listY = abstractC6333z.y();
        ArrayList arrayList = new ArrayList(p.A(listY, 10));
        Iterator<T> it = listY.iterator();
        while (it.hasNext()) {
            arrayList.add(qVar.e0((d0) it.next()));
        }
        return arrayList;
    }

    public static final String S0(String str, String str2) {
        if (!A.G(str, '<')) {
            return str;
        }
        return A.h0(str, '<') + '<' + str2 + '>' + A.f0('>', str, str);
    }

    @Override // p426uj.o0
    public final o0 L0(boolean z10) {
        return new i(this.f77077b.L0(z10), this.f77078c.L0(z10));
    }

    @Override // p426uj.o0
    public final o0 N0(W newAttributes) {
        l.g(newAttributes, "newAttributes");
        return new i(this.f77077b.N0(newAttributes), this.f77078c.N0(newAttributes));
    }

    @Override // p426uj.AbstractC6327t
    public final H O0() {
        return this.f77077b;
    }

    @Override // p426uj.AbstractC6327t
    public final String P0(q qVar, q qVar2) {
        H h3 = this.f77077b;
        String strY = qVar.Y(h3);
        H h10 = this.f77078c;
        String strY2 = qVar.Y(h10);
        if (qVar2.f58197d.n()) {
            return "raw (" + strY + ".." + strY2 + ')';
        }
        if (h10.y().isEmpty()) {
            return qVar.F(strY, strY2, D1.c.m(this));
        }
        ArrayList arrayListR0 = R0(qVar, h3);
        ArrayList arrayListR1 = R0(qVar, h10);
        String strJ0 = v.j0(arrayListR0, ", ", null, null, h.f20676a, 30);
        ArrayList arrayListU0 = v.U0(arrayListR0, arrayListR1);
        if (!arrayListU0.isEmpty()) {
            Iterator it = arrayListU0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strY2 = S0(strY2, strJ0);
                    break;
                }
                Pair pair = (Pair) it.next();
                String str = (String) pair.getFirst();
                String str2 = (String) pair.getSecond();
                if (!l.c(str, A.V(str2, "out ")) && !str2.equals("*")) {
                    break;
                }
            }
        } else {
            strY2 = S0(strY2, strJ0);
            break;
        }
        String strS0 = S0(strY, strJ0);
        return l.c(strS0, strY2) ? strS0 : qVar.F(strS0, strY2, D1.c.m(this));
    }

    @Override // p426uj.o0
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public final AbstractC6327t R0(vj.g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new i((H) kotlinTypeRefiner.c(this.f77077b), (H) kotlinTypeRefiner.c(this.f77078c));
    }

    @Override // p426uj.AbstractC6327t, p426uj.AbstractC6333z
    public final p288nj.l l() {
        InterfaceC1075h interfaceC1075hD = n0().d();
        InterfaceC1072e interfaceC1072e = interfaceC1075hD instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hD : null;
        if (interfaceC1072e != null) {
            p288nj.l lVarK = interfaceC1072e.K(new g());
            l.f(lVarK, "getMemberScope(...)");
            return lVarK;
        }
        throw new IllegalStateException(("Incorrect classifier: " + n0().d()).toString());
    }
}
