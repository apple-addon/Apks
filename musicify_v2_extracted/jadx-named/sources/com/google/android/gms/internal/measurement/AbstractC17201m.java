package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p025B3.C0236h;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17201m implements InterfaceC17194l, InterfaceC17229q {

    /* JADX INFO: renamed from: a */
    public final String f55258a;

    /* JADX INFO: renamed from: b */
    public final HashMap f55259b = new HashMap();

    public AbstractC17201m(String str) {
        this.f55258a = str;
    }

    /* JADX INFO: renamed from: a */
    public abstract InterfaceC17229q mo21220a(C17204m2 c17204m2, List<InterfaceC17229q> list);

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: d */
    public final Double mo21455d() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: e */
    public final String mo21456e() {
        return this.f55258a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC17201m)) {
            return false;
        }
        AbstractC17201m abstractC17201m = (AbstractC17201m) obj;
        String str = this.f55258a;
        if (str != null) {
            return str.equals(abstractC17201m.f55258a);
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
        return new C17208n(this.f55259b.keySet().iterator());
    }

    public final int hashCode() {
        String str = this.f55258a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17194l
    /* JADX INFO: renamed from: n */
    public final InterfaceC17229q mo21459n(String str) {
        HashMap map = this.f55259b;
        return map.containsKey(str) ? (InterfaceC17229q) map.get(str) : InterfaceC17229q.f55292v;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17194l
    /* JADX INFO: renamed from: q */
    public final boolean mo21460q(String str) {
        return this.f55259b.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: r */
    public final InterfaceC17229q mo21461r(String str, C17204m2 c17204m2, ArrayList arrayList) {
        return "toString".equals(str) ? new C17243s(this.f55258a) : C0236h.m497r(this, new C17243s(str), c17204m2, arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17194l
    /* JADX INFO: renamed from: s */
    public final void mo21462s(String str, InterfaceC17229q interfaceC17229q) {
        HashMap map = this.f55259b;
        if (interfaceC17229q == null) {
            map.remove(str);
        } else {
            map.put(str, interfaceC17229q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: c */
    public InterfaceC17229q mo21454c() {
        return this;
    }
}
