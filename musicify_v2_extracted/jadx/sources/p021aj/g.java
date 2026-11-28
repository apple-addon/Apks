package p021aj;

import Yi.p;
import Yi.s;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.o;
import p109ej.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<p> f29180a;

    public g(s typeTable) {
        l.g(typeTable, "typeTable");
        List<p> list = typeTable.f27379c;
        if ((typeTable.f27378b & 1) == 1) {
            int i10 = typeTable.f27380d;
            l.f(list, "getTypeList(...)");
            List<p> list2 = list;
            ArrayList arrayList = new ArrayList(p042bi.p.A(list2, 10));
            int i11 = 0;
            for (Object obj : list2) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    o.z();
                    throw null;
                }
                p pVarG = (p) obj;
                if (i11 >= i10) {
                    pVarG.getClass();
                    p.c cVarL = p.l(pVarG);
                    cVarL.f27324d |= 2;
                    cVarL.f27326f = true;
                    pVarG = cVarL.g();
                    if (!pVarG.isInitialized()) {
                        throw new v();
                    }
                }
                arrayList.add(pVarG);
                i11 = i12;
            }
            list = arrayList;
        }
        l.f(list, "run(...)");
        this.f29180a = list;
    }

    public final p a(int i10) {
        return this.f29180a.get(i10);
    }
}
