package p918vj;

import fj.AbstractC18496n;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1150k;
import p903uj.InterfaceC23563Y;

/* JADX INFO: renamed from: vj.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23859w {
    /* JADX INFO: renamed from: a */
    public static final String m30254a(InterfaceC23563Y interfaceC23563Y) {
        StringBuilder sb2 = new StringBuilder();
        m30255b("type: " + interfaceC23563Y, sb2);
        m30255b("hashCode: " + interfaceC23563Y.hashCode(), sb2);
        m30255b("javaClass: " + interfaceC23563Y.getClass().getCanonicalName(), sb2);
        for (InterfaceC1150k interfaceC1150kMo1235d = interfaceC23563Y.mo1235d(); interfaceC1150kMo1235d != null; interfaceC1150kMo1235d = interfaceC1150kMo1235d.mo1223d()) {
            m30255b("fqName: " + AbstractC18496n.f59737a.m24697w(interfaceC1150kMo1235d), sb2);
            m30255b("javaClass: " + interfaceC1150kMo1235d.getClass().getCanonicalName(), sb2);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static final void m30255b(String str, StringBuilder sb2) {
        C19981l.m26525g(str, "<this>");
        sb2.append(str);
        sb2.append('\n');
    }
}
