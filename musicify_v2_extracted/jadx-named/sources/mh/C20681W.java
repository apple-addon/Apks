package mh;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: mh.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20681W<K, V> {

    /* JADX INFO: renamed from: a */
    public final int f67199a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f67200b = new LinkedHashMap();

    public C20681W(int i10) {
        this.f67199a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m27232a(K k10, V v9) {
        Object obj;
        LinkedHashMap linkedHashMap = this.f67200b;
        linkedHashMap.put(k10, new C20686e(v9));
        while (linkedHashMap.size() > this.f67199a) {
            Iterator it = linkedHashMap.entrySet().iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    long j10 = ((C20686e) ((Map.Entry) next).getValue()).f67209b;
                    do {
                        Object next2 = it.next();
                        long j11 = ((C20686e) ((Map.Entry) next2).getValue()).f67209b;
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
