package p463W5;

import bi.C10083v;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1715f;
import p150H.C1787a;
import p258M5.AbstractC3639r;
import p424U5.C6652m;
import p424U5.C6665z;
import p424U5.InterfaceC6636U;
import p424U5.InterfaceC6653n;
import p424U5.InterfaceC6659t;

/* JADX INFO: renamed from: W5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7417a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f25120a = 0;

    static {
        C19981l.m26524f(AbstractC3639r.m5644b("DiagnosticsWrkr"), "tagWithPrefix(...)");
    }

    /* JADX INFO: renamed from: a */
    public static final void m9858a(InterfaceC6659t interfaceC6659t, InterfaceC6636U interfaceC6636U, InterfaceC6653n interfaceC6653n, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C6665z c6665z = (C6665z) it.next();
            C6652m c6652mM9013b = interfaceC6653n.m9013b(C1715f.m2924j(c6665z));
            Integer numValueOf = c6652mM9013b != null ? Integer.valueOf(c6652mM9013b.f22430c) : null;
            String str = c6665z.f22452a;
            String strM14454j0 = C10083v.m14454j0(interfaceC6659t.mo9018b(str), ",", null, null, null, 62);
            String strM14454j1 = C10083v.m14454j0(interfaceC6636U.mo8992a(str), ",", null, null, null, 62);
            StringBuilder sbM3022h = C1787a.m3022h("\n", str, "\t ");
            sbM3022h.append(c6665z.f22454c);
            sbM3022h.append("\t ");
            sbM3022h.append(numValueOf);
            sbM3022h.append("\t ");
            sbM3022h.append(c6665z.f22453b.name());
            sbM3022h.append("\t ");
            sbM3022h.append(strM14454j0);
            sbM3022h.append("\t ");
            sbM3022h.append(strM14454j1);
            sbM3022h.append('\t');
        }
    }
}
