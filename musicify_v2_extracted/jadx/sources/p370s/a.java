package p370s;

import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a<K, V> extends b<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<K, b.c<K, V>> f75152e = new HashMap<>();

    @Override // p370s.b
    public final b.c<K, V> d(K k10) {
        return this.f75152e.get(k10);
    }

    @Override // p370s.b
    public final V e(K k10, V v9) {
        b.c<K, V> cVarD = d(k10);
        if (cVarD != null) {
            return cVarD.f75158b;
        }
        HashMap<K, b.c<K, V>> map = this.f75152e;
        b.c<K, V> cVar = new b.c<>(k10, v9);
        this.f75156d++;
        b.c<K, V> cVar2 = this.f75154b;
        if (cVar2 == null) {
            this.f75153a = cVar;
            this.f75154b = cVar;
        } else {
            cVar2.f75159c = cVar;
            cVar.f75160d = cVar2;
            this.f75154b = cVar;
        }
        map.put(k10, cVar);
        return null;
    }

    @Override // p370s.b
    public final V f(K k10) {
        V v9 = (V) super.f(k10);
        this.f75152e.remove(k10);
        return v9;
    }
}
