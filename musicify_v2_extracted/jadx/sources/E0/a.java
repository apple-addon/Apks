package E0;

import java.util.Map;
import java.util.Map.Entry;
import p042bi.AbstractC3145i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<E extends Map.Entry<? extends K, ? extends V>, K, V> extends AbstractC3145i<E> {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if ((entry != null ? entry : null) != null) {
            Object key = entry.getKey();
            f<K, V> fVar = ((h) this).f3029a;
            V v9 = fVar.get(key);
            if (v9 != null) {
                return v9.equals(entry.getValue());
            }
            if (entry.getValue() == null && fVar.containsKey(entry.getKey())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if ((entry != null ? entry : null) == null) {
            return false;
        }
        return ((h) this).f3029a.remove(entry.getKey(), entry.getValue());
    }
}
