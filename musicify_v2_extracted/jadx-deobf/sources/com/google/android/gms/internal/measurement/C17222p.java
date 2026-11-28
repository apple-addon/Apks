package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p025B3.C0236h;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17222p implements InterfaceC17194l, InterfaceC17229q {

    /* JADX INFO: renamed from: a */
    public final HashMap f55283a = new HashMap();

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: c */
    public final InterfaceC17229q mo21454c() {
        C17222p c17222p = new C17222p();
        for (Map.Entry entry : this.f55283a.entrySet()) {
            boolean z10 = entry.getValue() instanceof InterfaceC17194l;
            HashMap map = c17222p.f55283a;
            if (z10) {
                map.put((String) entry.getKey(), (InterfaceC17229q) entry.getValue());
            } else {
                map.put((String) entry.getKey(), ((InterfaceC17229q) entry.getValue()).mo21454c());
            }
        }
        return c17222p;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: d */
    public final Double mo21455d() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: e */
    public final String mo21456e() {
        return "[object Object]";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17222p) {
            return this.f55283a.equals(((C17222p) obj).f55283a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: f */
    public final Boolean mo21457f() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: g */
    public final Iterator<InterfaceC17229q> mo21458g() {
        return new C17208n(this.f55283a.keySet().iterator());
    }

    public final int hashCode() {
        return this.f55283a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17194l
    /* JADX INFO: renamed from: n */
    public final InterfaceC17229q mo21459n(String str) {
        HashMap map = this.f55283a;
        return map.containsKey(str) ? (InterfaceC17229q) map.get(str) : InterfaceC17229q.f55292v;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17194l
    /* JADX INFO: renamed from: q */
    public final boolean mo21460q(String str) {
        return this.f55283a.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: r */
    public InterfaceC17229q mo21461r(String str, C17204m2 c17204m2, ArrayList arrayList) {
        return "toString".equals(str) ? new C17243s(toString()) : C0236h.m497r(this, new C17243s(str), c17204m2, arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17194l
    /* JADX INFO: renamed from: s */
    public final void mo21462s(String str, InterfaceC17229q interfaceC17229q) {
        HashMap map = this.f55283a;
        if (interfaceC17229q == null) {
            map.remove(str);
        } else {
            map.put(str, interfaceC17229q);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        HashMap map = this.f55283a;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb2.append(String.format("%s: %s,", str, map.get(str)));
            }
            sb2.deleteCharAt(sb2.lastIndexOf(","));
        }
        sb2.append("}");
        return sb2.toString();
    }
}
