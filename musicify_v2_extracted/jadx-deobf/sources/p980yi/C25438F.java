package p980yi;

import bi.C10083v;
import dj.C18163b;
import dj.C18167f;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p106Ei.InterfaceC1146i;
import p106Ei.InterfaceC1148j;
import p106Ei.InterfaceC1168v;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p583cj.C10368b;
import p659gj.C18791j;
import p738kj.C19955d;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: yi.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25438F implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C25440H f87553a;

    /* JADX INFO: renamed from: b */
    public final String f87554b;

    public C25438F(C25440H c25440h, String str) {
        this.f87553a = c25440h;
        this.f87554b = str;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00b7  */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        List listMo31578o;
        ArrayList arrayList;
        String strMo31608a;
        C25440H c25440h = this.f87553a;
        AbstractC25437E abstractC25437E = c25440h.f87557g;
        abstractC25437E.getClass();
        String str = this.f87554b;
        String signature = c25440h.f87558h;
        C19981l.m26525g(signature, "signature");
        if (str.equals("<init>")) {
            listMo31578o = C10083v.m14426M0(abstractC25437E.mo31577n());
            arrayList = new ArrayList();
            for (Object obj : listMo31578o) {
                InterfaceC1148j interfaceC1148j = (InterfaceC1148j) obj;
                if (interfaceC1148j.mo1877a0()) {
                    InterfaceC1146i interfaceC1146iMo1223d = interfaceC1148j.mo1223d();
                    C19981l.m26524f(interfaceC1146iMo1223d, "getContainingDeclaration(...)");
                    if (C18791j.m24948d(interfaceC1146iMo1223d)) {
                        String strMo31608a2 = C25485n0.m31618c(interfaceC1148j).mo31608a();
                        if (!C1732w.m2973E(strMo31608a2, "constructor-impl", false) || !C1732w.m2979x(strMo31608a2, ")V", false)) {
                            throw new IllegalArgumentException(("Invalid signature of " + interfaceC1148j + ": " + strMo31608a2).toString());
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(C1708A.m2866W(strMo31608a2, "V"));
                        InterfaceC1146i interfaceC1146iMo1223d2 = interfaceC1148j.mo1223d();
                        C19981l.m26524f(interfaceC1146iMo1223d2, "getContainingDeclaration(...)");
                        C18163b c18163bM26452f = C19955d.m26452f(interfaceC1146iMo1223d2);
                        C19981l.m26522d(c18163bM26452f);
                        sb2.append(C10368b.m14858b(c18163bM26452f.m24161b()));
                        strMo31608a = sb2.toString();
                    } else {
                        strMo31608a = C25485n0.m31618c(interfaceC1148j).mo31608a();
                    }
                } else {
                    strMo31608a = C25485n0.m31618c(interfaceC1148j).mo31608a();
                }
                if (C19981l.m26521c(strMo31608a, signature)) {
                    arrayList.add(obj);
                }
            }
        } else {
            listMo31578o = abstractC25437E.mo31578o(C18167f.m24182o(str));
            arrayList = new ArrayList();
            for (Object obj2 : listMo31578o) {
                if (C19981l.m26521c(C25485n0.m31618c((InterfaceC1168v) obj2).mo31608a(), signature)) {
                    arrayList.add(obj2);
                }
            }
        }
        if (arrayList.size() == 1) {
            return (InterfaceC1168v) C10083v.m14470z0(arrayList);
        }
        String strM14454j0 = C10083v.m14454j0(listMo31578o, "\n", null, null, C25436D.f87547a, 30);
        StringBuilder sbM226b = C0087m.m226b("Function '", str, "' (JVM signature: ", signature, ") not resolved in ");
        sbM226b.append(abstractC25437E);
        sbM226b.append(':');
        sbM226b.append(strM14454j0.length() == 0 ? " no members found" : "\n".concat(strM14454j0));
        throw new C25473h0(sbM226b.toString());
    }
}
