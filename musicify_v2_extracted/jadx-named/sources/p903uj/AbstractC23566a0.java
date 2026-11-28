package p903uj;

import bi.C10056H;
import bi.C10077p;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1143g0;

/* JADX INFO: renamed from: uj.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23566a0 extends AbstractC23578g0 {

    /* JADX INFO: renamed from: b */
    public static final a f78791b = new a();

    /* JADX INFO: renamed from: uj.a0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public final AbstractC23578g0 m29905a(InterfaceC23563Y typeConstructor, List<? extends InterfaceC23572d0> arguments) {
            C19981l.m26525g(typeConstructor, "typeConstructor");
            C19981l.m26525g(arguments, "arguments");
            List<InterfaceC1143g0> parameters = typeConstructor.getParameters();
            C19981l.m26524f(parameters, "getParameters(...)");
            InterfaceC1143g0 interfaceC1143g0 = (InterfaceC1143g0) C10083v.m14457m0(parameters);
            if (interfaceC1143g0 == null || !interfaceC1143g0.mo1864Q()) {
                return new C23604w((InterfaceC1143g0[]) parameters.toArray(new InterfaceC1143g0[0]), (InterfaceC23572d0[]) arguments.toArray(new InterfaceC23572d0[0]), false);
            }
            List<InterfaceC1143g0> parameters2 = typeConstructor.getParameters();
            C19981l.m26524f(parameters2, "getParameters(...)");
            List<InterfaceC1143g0> list = parameters2;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC1143g0) it.next()).mo1227i());
            }
            return new C23564Z(C10056H.m14330y(C10083v.m14439U0(arrayList, arguments)));
        }
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: d */
    public final InterfaceC23572d0 mo8487d(AbstractC23607z abstractC23607z) {
        return mo29884g(abstractC23607z.mo25157n0());
    }

    /* JADX INFO: renamed from: g */
    public abstract InterfaceC23572d0 mo29884g(InterfaceC23563Y interfaceC23563Y);
}
