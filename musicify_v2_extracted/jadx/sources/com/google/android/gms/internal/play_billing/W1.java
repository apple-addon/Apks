package com.google.android.gms.internal.play_billing;

import J3.C1334e;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W1 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC4766g1 f54052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f54053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Z1 f54054c;

    public W1(Z1 z10, InterfaceC4766g1 interfaceC4766g1, Object obj) {
        Objects.requireNonNull(z10);
        this.f54054c = z10;
        this.f54052a = interfaceC4766g1;
        this.f54053b = obj;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f54052a.compareTo(((W1) obj).f54052a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                InterfaceC4766g1 interfaceC4766g1 = this.f54052a;
                if (interfaceC4766g1 == null) {
                    zEquals = key == null;
                } else {
                    zEquals = interfaceC4766g1.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f54053b;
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
        return this.f54052a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f54053b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        InterfaceC4766g1 interfaceC4766g1 = this.f54052a;
        int iHashCode = interfaceC4766g1 == null ? 0 : interfaceC4766g1.hashCode();
        Object obj = this.f54053b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        int i10 = Z1.f54064g;
        this.f54054c.j();
        Object obj2 = this.f54053b;
        this.f54053b = obj;
        return obj2;
    }

    public final String toString() {
        return C1334e.a(String.valueOf(this.f54052a), "=", String.valueOf(this.f54053b));
    }
}
