package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class G implements Map, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient L f53951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient M f53952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient N f53953c;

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
        N n10 = this.f53953c;
        if (n10 == null) {
            O o10 = (O) this;
            N n11 = new N(o10.f53988e, 1, o10.f53989f);
            this.f53953c = n11;
            n10 = n11;
        }
        return n10.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        L l = this.f53951a;
        if (l != null) {
            return l;
        }
        O o10 = (O) this;
        L l10 = new L(o10, o10.f53988e, o10.f53989f);
        this.f53951a = l10;
        return l10;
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
        L l = this.f53951a;
        if (l == null) {
            O o10 = (O) this;
            L l10 = new L(o10, o10.f53988e, o10.f53989f);
            this.f53951a = l10;
            l = l10;
        }
        Iterator it = l.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((O) this).size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        M m10 = this.f53952b;
        if (m10 != null) {
            return m10;
        }
        O o10 = (O) this;
        M m11 = new M(o10, new N(o10.f53988e, 0, o10.f53989f));
        this.f53952b = m11;
        return m11;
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
        int i10 = ((O) this).f53989f;
        if (i10 < 0) {
            throw new IllegalArgumentException(F9.c.a(i10, "size cannot be negative but was: "));
        }
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) i10) * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : (L) entrySet()) {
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
        N n10 = this.f53953c;
        if (n10 != null) {
            return n10;
        }
        O o10 = (O) this;
        N n11 = new N(o10.f53988e, 1, o10.f53989f);
        this.f53953c = n11;
        return n11;
    }
}
