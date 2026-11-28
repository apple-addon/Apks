package com.google.android.gms.internal.cast;

import java.util.Map;
import java.util.Objects;
import p118F9.C1365k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.u7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16886u7 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a */
    public final Comparable f54769a;

    /* JADX INFO: renamed from: b */
    public Object f54770b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C16913x7 f54771c;

    public C16886u7(C16913x7 c16913x7, Comparable comparable, Object obj) {
        Objects.requireNonNull(c16913x7);
        this.f54771c = c16913x7;
        this.f54769a = comparable;
        this.f54770b = obj;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f54769a.compareTo(((C16886u7) obj).f54769a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f54769a;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f54770b;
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
        return this.f54769a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f54770b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f54769a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f54770b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f54771c.m20726i();
        Object obj2 = this.f54770b;
        this.f54770b = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f54769a);
        String strValueOf2 = String.valueOf(this.f54770b);
        return C1365k.m2299c(new StringBuilder(strValueOf.length() + 1 + strValueOf2.length()), strValueOf, "=", strValueOf2);
    }
}
