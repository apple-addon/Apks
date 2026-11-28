package com.google.android.gms.internal.play_billing;

import java.util.Map;
import java.util.Objects;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.W1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17388W1 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17434g1 f55497a;

    /* JADX INFO: renamed from: b */
    public Object f55498b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17400Z1 f55499c;

    public C17388W1(C17400Z1 c17400z1, InterfaceC17434g1 interfaceC17434g1, Object obj) {
        Objects.requireNonNull(c17400z1);
        this.f55499c = c17400z1;
        this.f55497a = interfaceC17434g1;
        this.f55498b = obj;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f55497a.compareTo(((C17388W1) obj).f55497a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                InterfaceC17434g1 interfaceC17434g1 = this.f55497a;
                if (interfaceC17434g1 == null) {
                    zEquals = key == null;
                } else {
                    zEquals = interfaceC17434g1.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f55498b;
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
        return this.f55497a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f55498b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        InterfaceC17434g1 interfaceC17434g1 = this.f55497a;
        int iHashCode = interfaceC17434g1 == null ? 0 : interfaceC17434g1.hashCode();
        Object obj = this.f55498b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        int i10 = C17400Z1.f55509g;
        this.f55499c.m22025j();
        Object obj2 = this.f55498b;
        this.f55498b = obj;
        return obj2;
    }

    public final String toString() {
        return C2495e.m3980a(String.valueOf(this.f55497a), "=", String.valueOf(this.f55498b));
    }
}
