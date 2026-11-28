package com.google.android.gms.internal.cast;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u7 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparable f53328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f53329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x7 f53330c;

    public u7(x7 x7Var, Comparable comparable, Object obj) {
        Objects.requireNonNull(x7Var);
        this.f53330c = x7Var;
        this.f53328a = comparable;
        this.f53329b = obj;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f53328a.compareTo(((u7) obj).f53328a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f53328a;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f53329b;
                    Object value = entry.getValue();
                    if (obj2 == null) {
                        zEquals2 = value == null;
                    } else {
                        zEquals2 = obj2.equals(value);
                    }
                    if (zEquals2) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f53328a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f53329b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f53328a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f53329b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f53330c.i();
        Object obj2 = this.f53329b;
        this.f53329b = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f53328a);
        String strValueOf2 = String.valueOf(this.f53329b);
        return F9.k.c(new StringBuilder(strValueOf.length() + 1 + strValueOf2.length()), strValueOf, "=", strValueOf2);
    }
}
