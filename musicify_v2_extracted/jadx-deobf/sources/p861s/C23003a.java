package p861s;

import java.util.HashMap;

/* JADX INFO: renamed from: s.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23003a<K, V> extends C23004b<K, V> {

    /* JADX INFO: renamed from: e */
    public final HashMap<K, C23004b.c<K, V>> f76878e = new HashMap<>();

    @Override // p861s.C23004b
    /* JADX INFO: renamed from: d */
    public final C23004b.c<K, V> mo29339d(K k10) {
        return this.f76878e.get(k10);
    }

    @Override // p861s.C23004b
    /* JADX INFO: renamed from: e */
    public final V mo29340e(K k10, V v9) {
        C23004b.c<K, V> cVarMo29339d = mo29339d(k10);
        if (cVarMo29339d != null) {
            return cVarMo29339d.f76884b;
        }
        HashMap<K, C23004b.c<K, V>> map = this.f76878e;
        C23004b.c<K, V> cVar = new C23004b.c<>(k10, v9);
        this.f76882d++;
        C23004b.c<K, V> cVar2 = this.f76880b;
        if (cVar2 == null) {
            this.f76879a = cVar;
            this.f76880b = cVar;
        } else {
            cVar2.f76885c = cVar;
            cVar.f76886d = cVar2;
            this.f76880b = cVar;
        }
        map.put(k10, cVar);
        return null;
    }

    @Override // p861s.C23004b
    /* JADX INFO: renamed from: f */
    public final V mo29341f(K k10) {
        V v9 = (V) super.mo29341f(k10);
        this.f76878e.remove(k10);
        return v9;
    }
}
