package p903uj;

import bi.C10056H;
import bi.C10077p;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1141f0;
import p106Ei.InterfaceC1143g0;

/* JADX INFO: renamed from: uj.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23558T {

    /* JADX INFO: renamed from: a */
    public final C23558T f78771a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1141f0 f78772b;

    /* JADX INFO: renamed from: c */
    public final List<InterfaceC23572d0> f78773c;

    /* JADX INFO: renamed from: d */
    public final Map<InterfaceC1143g0, InterfaceC23572d0> f78774d;

    /* JADX INFO: renamed from: uj.T$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C23558T m29892a(C23558T c23558t, InterfaceC1141f0 typeAliasDescriptor, List arguments) {
            C19981l.m26525g(typeAliasDescriptor, "typeAliasDescriptor");
            C19981l.m26525g(arguments, "arguments");
            List<InterfaceC1143g0> parameters = typeAliasDescriptor.mo1227i().getParameters();
            C19981l.m26524f(parameters, "getParameters(...)");
            List<InterfaceC1143g0> list = parameters;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC1143g0) it.next()).mo1846a());
            }
            return new C23558T(c23558t, typeAliasDescriptor, arguments, C10056H.m14330y(C10083v.m14439U0(arrayList, arguments)));
        }
    }

    public C23558T(C23558T c23558t, InterfaceC1141f0 interfaceC1141f0, List list, Map map) {
        this.f78771a = c23558t;
        this.f78772b = interfaceC1141f0;
        this.f78773c = list;
        this.f78774d = map;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m29891a(InterfaceC1141f0 descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        if (C19981l.m26521c(this.f78772b, descriptor)) {
            return true;
        }
        C23558T c23558t = this.f78771a;
        return c23558t != null ? c23558t.m29891a(descriptor) : false;
    }
}
