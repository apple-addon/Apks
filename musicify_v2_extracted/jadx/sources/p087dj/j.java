package p087dj;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import p042bi.G;
import p042bi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public static final b a(String str) {
        c cVar = i.f56916a;
        return new b(i.f56916a, f.o(str));
    }

    public static final b b(String str) {
        c cVar = i.f56916a;
        return new b(i.f56918c, f.o(str));
    }

    public static final LinkedHashMap c(LinkedHashMap linkedHashMap) {
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        int iN = G.n(p.A(setEntrySet, 10));
        if (iN < 16) {
            iN = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iN);
        for (Map.Entry entry : setEntrySet) {
            Pair pair = new Pair(entry.getValue(), entry.getKey());
            linkedHashMap2.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap2;
    }

    public static final b d(f fVar) {
        c cVar = i.f56916a;
        b bVar = i.f56927m;
        return new b(bVar.f56893a, f.o(fVar.g().concat(bVar.f().g())));
    }

    public static final b e(String str) {
        c cVar = i.f56916a;
        return new b(i.f56917b, f.o(str));
    }

    public static final b f(b bVar) {
        c cVar = i.f56916a;
        return new b(i.f56916a, f.o("U".concat(bVar.f().g())));
    }
}
