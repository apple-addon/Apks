package F9;

import android.webkit.URLUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements Dh.g<p434v6.a, Map<Long, List<p434v6.a.C0853a>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f4127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f4128b;

    public n(List list, LinkedHashMap linkedHashMap) {
        this.f4127a = list;
        this.f4128b = linkedHashMap;
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final Map<Long, List<p434v6.a.C0853a>> mo3apply(p434v6.a aVar) throws Throwable {
        String strB;
        p434v6.a aVar2 = aVar;
        LinkedHashMap linkedHashMap = this.f4128b;
        if (aVar2 != null && !aVar2.f77394a.keySet().isEmpty()) {
            for (M6.d dVar : this.f4127a) {
                Vector<p434v6.a.C0853a> vectorA = aVar2.a(dVar);
                if (!vectorA.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (p434v6.a.C0853a c0853a : vectorA) {
                        String str = c0853a.f77396b;
                        String str2 = c0853a.f77395a;
                        if (str == null || str.equalsIgnoreCase(str2)) {
                            strB = null;
                        } else {
                            strB = p179i7.e.b(c0853a.f77396b, true);
                            c0853a.f77396b = strB;
                        }
                        if (strB == null && URLUtil.isValidUrl(str2)) {
                            c0853a.f77396b = str2;
                        }
                        arrayList.add(c0853a);
                    }
                    if (!arrayList.isEmpty()) {
                        linkedHashMap.put(Long.valueOf(dVar.f12307a.get().itemID()), arrayList);
                    }
                }
            }
        }
        return linkedHashMap;
    }
}
