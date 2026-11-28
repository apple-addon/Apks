package p626ej;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: ej.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18323k extends C18324l {

    /* JADX INFO: renamed from: ej.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a */
        public Map.Entry<K, C18323k> f58918a;

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f58918a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            C18323k value = this.f58918a.getValue();
            if (value == null) {
                return null;
            }
            return value.m24431a();
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (!(obj instanceof InterfaceC18328p)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            C18323k value = this.f58918a.getValue();
            InterfaceC18328p interfaceC18328p = value.f58920a;
            value.f58920a = (InterfaceC18328p) obj;
            return interfaceC18328p;
        }
    }

    /* JADX INFO: renamed from: ej.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a */
        public Iterator<Map.Entry<K, Object>> f58919a;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f58919a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f58919a.next();
            if (!(next.getValue() instanceof C18323k)) {
                return next;
            }
            a aVar = new a();
            aVar.f58918a = next;
            return aVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f58919a.remove();
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC18328p m24431a() {
        if (this.f58920a == null) {
            synchronized (this) {
                if (this.f58920a == null) {
                    try {
                        this.f58920a = null;
                    } catch (IOException unused) {
                    }
                }
            }
        }
        return this.f58920a;
    }

    public final boolean equals(Object obj) {
        return m24431a().equals(obj);
    }

    public final int hashCode() {
        return m24431a().hashCode();
    }

    public final String toString() {
        return m24431a().toString();
    }
}
