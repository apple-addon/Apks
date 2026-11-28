package p426uj;

import Ei.g0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.H;
import p042bi.p;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a0 extends g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f77035b = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final g0 a(Y typeConstructor, List<? extends d0> arguments) {
            l.g(typeConstructor, "typeConstructor");
            l.g(arguments, "arguments");
            List<g0> parameters = typeConstructor.getParameters();
            l.f(parameters, "getParameters(...)");
            g0 g0Var = (g0) v.m0(parameters);
            if (g0Var == null || !g0Var.Q()) {
                return new C6330w((g0[]) parameters.toArray(new g0[0]), (d0[]) arguments.toArray(new d0[0]), false);
            }
            List<g0> parameters2 = typeConstructor.getParameters();
            l.f(parameters2, "getParameters(...)");
            List<g0> list = parameters2;
            ArrayList arrayList = new ArrayList(p.A(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((g0) it.next()).i());
            }
            return new Z(H.y(v.U0(arrayList, arguments)));
        }
    }

    @Override // p426uj.g0
    public final d0 d(AbstractC6333z abstractC6333z) {
        return g(abstractC6333z.n0());
    }

    public abstract d0 g(Y y10);
}
