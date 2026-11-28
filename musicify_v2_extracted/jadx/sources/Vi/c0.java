package Vi;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f24301a;

    public c0(LinkedHashMap linkedHashMap) {
        this.f24301a = linkedHashMap;
    }

    public final c0 a() {
        LinkedHashMap linkedHashMap = this.f24301a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(p042bi.G.n(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            C2611h c2611h = (C2611h) entry.getValue();
            linkedHashMap2.put(key, new C2611h(c2611h.f24316a, c2611h.f24317b, c2611h.f24318c, true));
        }
        return new c0(linkedHashMap2);
    }
}
