package p395Si;

import bi.C10077p;
import bi.C10083v;
import fj.C18499q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p149Gj.C1708A;
import p782nj.InterfaceC20897l;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23601t;
import p903uj.AbstractC23607z;
import p903uj.C23561W;
import p903uj.InterfaceC23572d0;
import p918vj.AbstractC23843g;
import p918vj.InterfaceC23840d;

/* JADX INFO: renamed from: Si.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6216i extends AbstractC23601t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6216i(AbstractC23547H lowerBound, AbstractC23547H upperBound) {
        super(lowerBound, upperBound);
        C19981l.m26525g(lowerBound, "lowerBound");
        C19981l.m26525g(upperBound, "upperBound");
        InterfaceC23840d.f79668a.m30247d(lowerBound, upperBound);
    }

    /* JADX INFO: renamed from: R0 */
    public static final ArrayList m8490R0(C18499q c18499q, AbstractC23607z abstractC23607z) {
        List<InterfaceC23572d0> listMo25158y = abstractC23607z.mo25158y();
        ArrayList arrayList = new ArrayList(C10077p.m14397A(listMo25158y, 10));
        Iterator<T> it = listMo25158y.iterator();
        while (it.hasNext()) {
            arrayList.add(c18499q.m24676e0((InterfaceC23572d0) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: S0 */
    public static final String m8491S0(String str, String str2) {
        if (!C1708A.m2850G(str, '<')) {
            return str;
        }
        return C1708A.m2877h0(str, '<') + '<' + str2 + '>' + C1708A.m2875f0('>', str, str);
    }

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: L0 */
    public final AbstractC23594o0 mo8493L0(boolean z10) {
        return new C6216i(this.f78833b.mo8493L0(z10), this.f78834c.mo8493L0(z10));
    }

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: N0 */
    public final AbstractC23594o0 mo8495N0(C23561W newAttributes) {
        C19981l.m26525g(newAttributes, "newAttributes");
        return new C6216i(this.f78833b.mo8495N0(newAttributes), this.f78834c.mo8495N0(newAttributes));
    }

    @Override // p903uj.AbstractC23601t
    /* JADX INFO: renamed from: O0 */
    public final AbstractC23547H mo8496O0() {
        return this.f78833b;
    }

    @Override // p903uj.AbstractC23601t
    /* JADX INFO: renamed from: P0 */
    public final String mo8497P0(C18499q c18499q, C18499q c18499q2) {
        AbstractC23547H abstractC23547H = this.f78833b;
        String strM24665Y = c18499q.m24665Y(abstractC23547H);
        AbstractC23547H abstractC23547H2 = this.f78834c;
        String strM24665Y2 = c18499q.m24665Y(abstractC23547H2);
        if (c18499q2.f59745d.m24703n()) {
            return "raw (" + strM24665Y + ".." + strM24665Y2 + ')';
        }
        if (abstractC23547H2.mo25158y().isEmpty()) {
            return c18499q.m24647F(strM24665Y, strM24665Y2, C0748c.m1372m(this));
        }
        ArrayList arrayListM8490R0 = m8490R0(c18499q, abstractC23547H);
        ArrayList arrayListM8490R1 = m8490R0(c18499q, abstractC23547H2);
        String strM14454j0 = C10083v.m14454j0(arrayListM8490R0, ", ", null, null, C6215h.f20938a, 30);
        ArrayList arrayListM14439U0 = C10083v.m14439U0(arrayListM8490R0, arrayListM8490R1);
        if (!arrayListM14439U0.isEmpty()) {
            Iterator it = arrayListM14439U0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strM24665Y2 = m8491S0(strM24665Y2, strM14454j0);
                    break;
                }
                Pair pair = (Pair) it.next();
                String str = (String) pair.getFirst();
                String str2 = (String) pair.getSecond();
                if (!C19981l.m26521c(str, C1708A.m2865V(str2, "out ")) && !str2.equals("*")) {
                    break;
                }
            }
        } else {
            strM24665Y2 = m8491S0(strM24665Y2, strM14454j0);
            break;
        }
        String strM8491S0 = m8491S0(strM24665Y, strM14454j0);
        return C19981l.m26521c(strM8491S0, strM24665Y2) ? strM8491S0 : c18499q.m24647F(strM8491S0, strM24665Y2, C0748c.m1372m(this));
    }

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public final AbstractC23601t mo29875R0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C6216i((AbstractC23547H) kotlinTypeRefiner.mo29925c(this.f78833b), (AbstractC23547H) kotlinTypeRefiner.mo29925c(this.f78834c));
    }

    @Override // p903uj.AbstractC23601t, p903uj.AbstractC23607z
    /* JADX INFO: renamed from: l */
    public final InterfaceC20897l mo8499l() {
        InterfaceC1144h interfaceC1144hMo1235d = mo25157n0().mo1235d();
        InterfaceC1138e interfaceC1138e = interfaceC1144hMo1235d instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo1235d : null;
        if (interfaceC1138e != null) {
            InterfaceC20897l interfaceC20897lMo1868K = interfaceC1138e.mo1868K(new C6214g());
            C19981l.m26524f(interfaceC20897lMo1868K, "getMemberScope(...)");
            return interfaceC20897lMo1868K;
        }
        throw new IllegalStateException(("Incorrect classifier: " + mo25157n0().mo1235d()).toString());
    }
}
