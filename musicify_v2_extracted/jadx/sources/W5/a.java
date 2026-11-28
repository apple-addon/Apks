package W5;

import Gj.f;
import H.C1151a;
import M5.r;
import U5.C2439m;
import U5.InterfaceC2440n;
import U5.InterfaceC2445t;
import U5.U;
import U5.z;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f24790a = 0;

    static {
        l.f(r.b("DiagnosticsWrkr"), "tagWithPrefix(...)");
    }

    public static final void a(InterfaceC2445t interfaceC2445t, U u9, InterfaceC2440n interfaceC2440n, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            z zVar = (z) it.next();
            C2439m c2439mB = interfaceC2440n.b(f.j(zVar));
            Integer numValueOf = c2439mB != null ? Integer.valueOf(c2439mB.f22147c) : null;
            String str = zVar.f22169a;
            String strJ0 = v.j0(interfaceC2445t.b(str), ",", null, null, null, 62);
            String strJ1 = v.j0(u9.a(str), ",", null, null, null, 62);
            StringBuilder sbH = C1151a.h("\n", str, "\t ");
            sbH.append(zVar.f22171c);
            sbH.append("\t ");
            sbH.append(numValueOf);
            sbH.append("\t ");
            sbH.append(zVar.f22170b.name());
            sbH.append("\t ");
            sbH.append(strJ0);
            sbH.append("\t ");
            sbH.append(strJ1);
            sbH.append('\t');
        }
    }
}
