package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p118F9.C1357c;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17323G implements Map, Serializable {

    /* JADX INFO: renamed from: a */
    public transient C17343L f55396a;

    /* JADX INFO: renamed from: b */
    public transient C17347M f55397b;

    /* JADX INFO: renamed from: c */
    public transient C17351N f55398c;

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        C17351N c17351n = this.f55398c;
        if (c17351n == null) {
            C17355O c17355o = (C17355O) this;
            C17351N c17351n2 = new C17351N(c17355o.f55433e, 1, c17355o.f55434f);
            this.f55398c = c17351n2;
            c17351n = c17351n2;
        }
        return c17351n.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C17343L c17343l = this.f55396a;
        if (c17343l != null) {
            return c17343l;
        }
        C17355O c17355o = (C17355O) this;
        C17343L c17343l2 = new C17343L(c17355o, c17355o.f55433e, c17355o.f55434f);
        this.f55396a = c17343l2;
        return c17343l2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        C17343L c17343l = this.f55396a;
        if (c17343l == null) {
            C17355O c17355o = (C17355O) this;
            C17343L c17343l2 = new C17343L(c17355o, c17355o.f55433e, c17355o.f55434f);
            this.f55396a = c17343l2;
            c17343l = c17343l2;
        }
        Iterator it = c17343l.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((C17355O) this).size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C17347M c17347m = this.f55397b;
        if (c17347m != null) {
            return c17347m;
        }
        C17355O c17355o = (C17355O) this;
        C17347M c17347m2 = new C17347M(c17355o, new C17351N(c17355o.f55433e, 0, c17355o.f55434f));
        this.f55397b = c17347m2;
        return c17347m2;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int i10 = ((C17355O) this).f55434f;
        if (i10 < 0) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "size cannot be negative but was: "));
        }
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) i10) * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : (C17343L) entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        C17351N c17351n = this.f55398c;
        if (c17351n != null) {
            return c17351n;
        }
        C17355O c17355o = (C17355O) this;
        C17351N c17351n2 = new C17351N(c17355o.f55433e, 1, c17355o.f55434f);
        this.f55398c = c17351n2;
        return c17351n2;
    }
}
