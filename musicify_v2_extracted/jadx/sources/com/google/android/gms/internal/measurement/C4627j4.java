package com.google.android.gms.internal.measurement;

import J3.C1334e;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4627j4 implements Comparable, Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparable f53789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f53790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4606g4 f53791c;

    public C4627j4(C4606g4 c4606g4, Comparable comparable, Object obj) {
        this.f53791c = c4606g4;
        this.f53789a = comparable;
        this.f53790b = obj;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.f53789a.compareTo(((C4627j4) obj).f53789a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f53789a;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f53790b;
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
        return this.f53789a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f53790b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f53789a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f53790b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        int i10 = C4606g4.f53755g;
        this.f53791c.j();
        Object obj2 = this.f53790b;
        this.f53790b = obj;
        return obj2;
    }

    public final String toString() {
        return C1334e.a(String.valueOf(this.f53789a), "=", String.valueOf(this.f53790b));
    }
}
