package p503yi;

import A6.m;
import Ei.InterfaceC1076i;
import Ei.InterfaceC1077j;
import Ei.InterfaceC1088v;
import Gj.A;
import Gj.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.v;
import p087dj.b;
import p087dj.f;
import p151gj.j;
import p232kj.d;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f85652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85653b;

    public F(H h3, String str) {
        this.f85652a = h3;
        this.f85653b = str;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00b7  */
    @Override // p308oi.a
    public final Object invoke() {
        List listO;
        ArrayList arrayList;
        String strA;
        H h3 = this.f85652a;
        E e10 = h3.f85656g;
        e10.getClass();
        String str = this.f85653b;
        String signature = h3.f85657h;
        l.g(signature, "signature");
        if (str.equals("<init>")) {
            listO = v.M0(e10.n());
            arrayList = new ArrayList();
            for (Object obj : listO) {
                InterfaceC1077j interfaceC1077j = (InterfaceC1077j) obj;
                if (interfaceC1077j.a0()) {
                    InterfaceC1076i interfaceC1076iD = interfaceC1077j.d();
                    l.f(interfaceC1076iD, "getContainingDeclaration(...)");
                    if (j.d(interfaceC1076iD)) {
                        String strA2 = n0.c(interfaceC1077j).a();
                        if (!w.E(strA2, "constructor-impl", false) || !w.x(strA2, ")V", false)) {
                            throw new IllegalArgumentException(("Invalid signature of " + interfaceC1077j + ": " + strA2).toString());
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(A.W(strA2, "V"));
                        InterfaceC1076i interfaceC1076iD2 = interfaceC1077j.d();
                        l.f(interfaceC1076iD2, "getContainingDeclaration(...)");
                        b bVarF = d.f(interfaceC1076iD2);
                        l.d(bVarF);
                        sb2.append(p065cj.b.b(bVarF.b()));
                        strA = sb2.toString();
                    } else {
                        strA = n0.c(interfaceC1077j).a();
                    }
                } else {
                    strA = n0.c(interfaceC1077j).a();
                }
                if (l.c(strA, signature)) {
                    arrayList.add(obj);
                }
            }
        } else {
            listO = e10.o(f.o(str));
            arrayList = new ArrayList();
            for (Object obj2 : listO) {
                if (l.c(n0.c((InterfaceC1088v) obj2).a(), signature)) {
                    arrayList.add(obj2);
                }
            }
        }
        if (arrayList.size() == 1) {
            return (InterfaceC1088v) v.z0(arrayList);
        }
        String strJ0 = v.j0(listO, "\n", null, null, D.f85646a, 30);
        StringBuilder sbB = m.b("Function '", str, "' (JVM signature: ", signature, ") not resolved in ");
        sbB.append(e10);
        sbB.append(':');
        sbB.append(strJ0.length() == 0 ? " no members found" : "\n".concat(strJ0));
        throw new h0(sbB.toString());
    }
}
