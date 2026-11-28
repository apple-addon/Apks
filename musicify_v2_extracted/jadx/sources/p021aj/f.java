package p021aj;

import Yi.h;
import Yi.m;
import Yi.p;
import Yi.t;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public static final p a(p pVar, g gVar) {
        l.g(pVar, "<this>");
        int i10 = pVar.f27296c;
        if ((i10 & 256) == 256) {
            return pVar.f27305y;
        }
        if ((i10 & 512) == 512) {
            return gVar.a(pVar.f27289H);
        }
        return null;
    }

    public static final p b(h hVar, g typeTable) {
        l.g(hVar, "<this>");
        l.g(typeTable, "typeTable");
        int i10 = hVar.f27170c;
        if ((i10 & 32) == 32) {
            return hVar.f27177k;
        }
        if ((i10 & 64) == 64) {
            return typeTable.a(hVar.l);
        }
        return null;
    }

    public static final p c(h hVar, g typeTable) {
        l.g(hVar, "<this>");
        l.g(typeTable, "typeTable");
        int i10 = hVar.f27170c;
        if ((i10 & 8) == 8) {
            p pVar = hVar.f27174g;
            l.f(pVar, "getReturnType(...)");
            return pVar;
        }
        if ((i10 & 16) == 16) {
            return typeTable.a(hVar.f27175h);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function");
    }

    public static final p d(m mVar, g typeTable) {
        l.g(mVar, "<this>");
        l.g(typeTable, "typeTable");
        int i10 = mVar.f27234c;
        if ((i10 & 8) == 8) {
            p pVar = mVar.f27238g;
            l.f(pVar, "getReturnType(...)");
            return pVar;
        }
        if ((i10 & 16) == 16) {
            return typeTable.a(mVar.f27239h);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property");
    }

    public static final p e(t tVar, g typeTable) {
        l.g(typeTable, "typeTable");
        int i10 = tVar.f27389c;
        if ((i10 & 4) == 4) {
            p pVar = tVar.f27392f;
            l.f(pVar, "getType(...)");
            return pVar;
        }
        if ((i10 & 8) == 8) {
            return typeTable.a(tVar.f27393g);
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
    }
}
