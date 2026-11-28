package vj;

import Ei.InterfaceC1078k;
import p426uj.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w {
    public static final String a(Y y10) {
        StringBuilder sb2 = new StringBuilder();
        b("type: " + y10, sb2);
        b("hashCode: " + y10.hashCode(), sb2);
        b("javaClass: " + y10.getClass().getCanonicalName(), sb2);
        for (InterfaceC1078k interfaceC1078kD = y10.d(); interfaceC1078kD != null; interfaceC1078kD = interfaceC1078kD.d()) {
            b("fqName: " + p130fj.n.f58189a.w(interfaceC1078kD), sb2);
            b("javaClass: " + interfaceC1078kD.getClass().getCanonicalName(), sb2);
        }
        return sb2.toString();
    }

    public static final void b(String str, StringBuilder sb2) {
        kotlin.jvm.internal.l.g(str, "<this>");
        sb2.append(str);
        sb2.append('\n');
    }
}
