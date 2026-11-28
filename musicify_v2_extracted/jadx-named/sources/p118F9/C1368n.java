package p118F9;

import android.webkit.URLUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import p083Dh.InterfaceC0875g;
import p259M6.C3651d;
import p689i7.C19120e;
import p911v6.C23670a;

/* JADX INFO: renamed from: F9.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1368n implements InterfaceC0875g<C23670a, Map<Long, List<C23670a.a>>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f4142a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LinkedHashMap f4143b;

    public C1368n(List list, LinkedHashMap linkedHashMap) {
        this.f4142a = list;
        this.f4143b = linkedHashMap;
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public final Map<Long, List<C23670a.a>> mo32311apply(C23670a c23670a) throws Throwable {
        String strM25341b;
        C23670a c23670a2 = c23670a;
        LinkedHashMap linkedHashMap = this.f4143b;
        if (c23670a2 != null && !c23670a2.f79151a.keySet().isEmpty()) {
            for (C3651d c3651d : this.f4142a) {
                Vector<C23670a.a> vectorM30043a = c23670a2.m30043a(c3651d);
                if (!vectorM30043a.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (C23670a.a aVar : vectorM30043a) {
                        String str = aVar.f79153b;
                        String str2 = aVar.f79152a;
                        if (str == null || str.equalsIgnoreCase(str2)) {
                            strM25341b = null;
                        } else {
                            strM25341b = C19120e.m25341b(aVar.f79153b, true);
                            aVar.f79153b = strM25341b;
                        }
                        if (strM25341b == null && URLUtil.isValidUrl(str2)) {
                            aVar.f79153b = str2;
                        }
                        arrayList.add(aVar);
                    }
                    if (!arrayList.isEmpty()) {
                        linkedHashMap.put(Long.valueOf(c3651d.f12459a.get().itemID()), arrayList);
                    }
                }
            }
        }
        return linkedHashMap;
    }
}
