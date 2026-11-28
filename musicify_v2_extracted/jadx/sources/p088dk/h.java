package p088dk;

import Gj.A;
import Gj.s;
import H.C1151a;
import fk.g0;
import fk.h0;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p042bi.n;
import p064ci.c;
import p064ci.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public static final g0 a(String str, d kind) {
        l.g(kind, "kind");
        if (A.Q(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        Object it = ((f) h0.f58319a.values()).iterator();
        while (((c.d) it).hasNext()) {
            p044bk.c cVar = (p044bk.c) ((c.f) it).next();
            if (str.equals(cVar.getDescriptor().h())) {
                StringBuilder sbH = C1151a.h("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                sbH.append(G.f62970a.b(cVar.getClass()).i());
                sbH.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                throw new IllegalArgumentException(s.l(sbH.toString()));
            }
        }
        return new g0(str, kind);
    }

    public static f b(String str, e[] eVarArr) {
        if (A.Q(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        a aVar = new a(str);
        Unit unit = Unit.f62964a;
        return new f(str, j.a.f56976a, aVar.f56942c.size(), n.m0(eVarArr), aVar);
    }

    public static final f c(String serialName, i kind, e[] eVarArr, p308oi.l lVar) {
        l.g(serialName, "serialName");
        l.g(kind, "kind");
        if (A.Q(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (kind.equals(j.a.f56976a)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        a aVar = new a(serialName);
        lVar.invoke(aVar);
        return new f(serialName, kind, aVar.f56942c.size(), n.m0(eVarArr), aVar);
    }
}
