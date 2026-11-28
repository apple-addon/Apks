package p232Kj;

import bi.AbstractC10070i;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Kj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3382a<E extends Map.Entry<? extends K, ? extends V>, K, V> extends AbstractC10070i<E> {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry<? extends K, ? extends V> element = (Map.Entry) obj;
        C19981l.m26525g(element, "element");
        return mo5267e(element);
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo5267e(Map.Entry<? extends K, ? extends V> entry);

    /* JADX INFO: renamed from: f */
    public abstract boolean mo5268f(Map.Entry<? extends K, ? extends V> entry);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry<? extends K, ? extends V> element = (Map.Entry) obj;
        C19981l.m26525g(element, "element");
        return mo5268f(element);
    }
}
