package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4664p implements InterfaceC4636l, InterfaceC4671q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f53839a = new HashMap();

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final InterfaceC4671q c() {
        C4664p c4664p = new C4664p();
        for (Map.Entry entry : this.f53839a.entrySet()) {
            boolean z10 = entry.getValue() instanceof InterfaceC4636l;
            HashMap map = c4664p.f53839a;
            if (z10) {
                map.put((String) entry.getKey(), (InterfaceC4671q) entry.getValue());
            } else {
                map.put((String) entry.getKey(), ((InterfaceC4671q) entry.getValue()).c());
            }
        }
        return c4664p;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Double d() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final String e() {
        return "[object Object]";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4664p) {
            return this.f53839a.equals(((C4664p) obj).f53839a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Boolean f() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Iterator<InterfaceC4671q> g() {
        return new C4650n(this.f53839a.keySet().iterator());
    }

    public final int hashCode() {
        return this.f53839a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4636l
    public final InterfaceC4671q n(String str) {
        HashMap map = this.f53839a;
        return map.containsKey(str) ? (InterfaceC4671q) map.get(str) : InterfaceC4671q.f53848v;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4636l
    public final boolean q(String str) {
        return this.f53839a.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public InterfaceC4671q r(String str, C4646m2 c4646m2, ArrayList arrayList) {
        return "toString".equals(str) ? new C4684s(toString()) : B3.h.r(this, new C4684s(str), c4646m2, arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4636l
    public final void s(String str, InterfaceC4671q interfaceC4671q) {
        HashMap map = this.f53839a;
        if (interfaceC4671q == null) {
            map.remove(str);
        } else {
            map.put(str, interfaceC4671q);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        HashMap map = this.f53839a;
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
