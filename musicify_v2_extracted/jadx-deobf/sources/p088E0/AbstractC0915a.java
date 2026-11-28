package p088E0;

import bi.AbstractC10070i;
import java.util.Map;
import java.util.Map.Entry;

/* JADX INFO: renamed from: E0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0915a<E extends Map.Entry<? extends K, ? extends V>, K, V> extends AbstractC10070i<E> {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if ((entry != null ? entry : null) != null) {
            Object key = entry.getKey();
            C0920f<K, V> c0920f = ((C0922h) this).f3032a;
            V v9 = c0920f.get(key);
            if (v9 != null) {
                return v9.equals(entry.getValue());
            }
            if (entry.getValue() == null && c0920f.containsKey(entry.getKey())) {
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
        return ((C0922h) this).f3032a.remove(entry.getKey(), entry.getValue());
    }
}
