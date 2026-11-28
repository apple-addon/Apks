package Kj;

import java.util.Map;
import java.util.Map.Entry;
import p042bi.AbstractC3145i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<E extends Map.Entry<? extends K, ? extends V>, K, V> extends AbstractC3145i<E> {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry<? extends K, ? extends V> element = (Map.Entry) obj;
        kotlin.jvm.internal.l.g(element, "element");
        return e(element);
    }

    public abstract boolean e(Map.Entry<? extends K, ? extends V> entry);

    public abstract boolean f(Map.Entry<? extends K, ? extends V> entry);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry<? extends K, ? extends V> element = (Map.Entry) obj;
        kotlin.jvm.internal.l.g(element, "element");
        return f(element);
    }
}
