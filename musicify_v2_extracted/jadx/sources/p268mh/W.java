package p268mh;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f65544b = new LinkedHashMap();

    public W(int i10) {
        this.f65543a = i10;
    }

    public final void a(K k10, V v9) {
        Object obj;
        LinkedHashMap linkedHashMap = this.f65544b;
        linkedHashMap.put(k10, new C5508e(v9));
        while (linkedHashMap.size() > this.f65543a) {
            Iterator it = linkedHashMap.entrySet().iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    long j10 = ((C5508e) ((Map.Entry) next).getValue()).f65553b;
                    do {
                        Object next2 = it.next();
                        long j11 = ((C5508e) ((Map.Entry) next2).getValue()).f65553b;
                        if (j10 > j11) {
                            next = next2;
                            j10 = j11;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (entry != null) {
                linkedHashMap.remove(entry.getKey());
            }
        }
    }
}
