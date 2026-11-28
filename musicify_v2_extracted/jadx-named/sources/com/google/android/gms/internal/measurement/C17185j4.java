package com.google.android.gms.internal.measurement;

import java.util.Map;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17185j4 implements Comparable, Map.Entry {

    /* JADX INFO: renamed from: a */
    public final Comparable f55233a;

    /* JADX INFO: renamed from: b */
    public Object f55234b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17164g4 f55235c;

    public C17185j4(C17164g4 c17164g4, Comparable comparable, Object obj) {
        this.f55235c = c17164g4;
        this.f55233a = comparable;
        this.f55234b = obj;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.f55233a.compareTo(((C17185j4) obj).f55233a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f55233a;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f55234b;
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
        return this.f55233a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f55234b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f55233a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f55234b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        int i10 = C17164g4.f55199g;
        this.f55235c.m21473j();
        Object obj2 = this.f55234b;
        this.f55234b = obj;
        return obj2;
    }

    public final String toString() {
        return C2495e.m3980a(String.valueOf(this.f55233a), "=", String.valueOf(this.f55234b));
    }
}
