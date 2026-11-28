package p456Vi;

import bi.C10055G;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Vi.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7251c0 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f24620a;

    public C7251c0(LinkedHashMap linkedHashMap) {
        this.f24620a = linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    public final C7251c0 m9712a() {
        LinkedHashMap linkedHashMap = this.f24620a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C10055G.m14317n(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            C7257h c7257h = (C7257h) entry.getValue();
            linkedHashMap2.put(key, new C7257h(c7257h.f24635a, c7257h.f24636b, c7257h.f24637c, true));
        }
        return new C7251c0(linkedHashMap2);
    }
}
