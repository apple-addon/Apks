package p426uj;

import Ei.f0;
import Ei.g0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import p042bi.H;
import p042bi.p;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f77015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0 f77016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<d0> f77017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<g0, d0> f77018d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static T a(T t9, f0 typeAliasDescriptor, List arguments) {
            l.g(typeAliasDescriptor, "typeAliasDescriptor");
            l.g(arguments, "arguments");
            List<g0> parameters = typeAliasDescriptor.i().getParameters();
            l.f(parameters, "getParameters(...)");
            List<g0> list = parameters;
            ArrayList arrayList = new ArrayList(p.A(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((g0) it.next()).a());
            }
            return new T(t9, typeAliasDescriptor, arguments, H.y(v.U0(arrayList, arguments)));
        }
    }

    public T(T t9, f0 f0Var, List list, Map map) {
        this.f77015a = t9;
        this.f77016b = f0Var;
        this.f77017c = list;
        this.f77018d = map;
    }

    public final boolean a(f0 descriptor) {
        l.g(descriptor, "descriptor");
        if (l.c(this.f77016b, descriptor)) {
            return true;
        }
        T t9 = this.f77015a;
        return t9 != null ? t9.a(descriptor) : false;
    }
}
