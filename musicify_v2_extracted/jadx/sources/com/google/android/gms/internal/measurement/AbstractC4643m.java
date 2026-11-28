package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4643m implements InterfaceC4636l, InterfaceC4671q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f53815b = new HashMap();

    public AbstractC4643m(String str) {
        this.f53814a = str;
    }

    public abstract InterfaceC4671q a(C4646m2 c4646m2, List<InterfaceC4671q> list);

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Double d() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final String e() {
        return this.f53814a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC4643m)) {
            return false;
        }
        AbstractC4643m abstractC4643m = (AbstractC4643m) obj;
        String str = this.f53814a;
        if (str != null) {
            return str.equals(abstractC4643m.f53814a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Boolean f() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Iterator<InterfaceC4671q> g() {
        return new C4650n(this.f53815b.keySet().iterator());
    }

    public final int hashCode() {
        String str = this.f53814a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4636l
    public final InterfaceC4671q n(String str) {
        HashMap map = this.f53815b;
        return map.containsKey(str) ? (InterfaceC4671q) map.get(str) : InterfaceC4671q.f53848v;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4636l
    public final boolean q(String str) {
        return this.f53815b.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final InterfaceC4671q r(String str, C4646m2 c4646m2, ArrayList arrayList) {
        return "toString".equals(str) ? new C4684s(this.f53814a) : B3.h.r(this, new C4684s(str), c4646m2, arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4636l
    public final void s(String str, InterfaceC4671q interfaceC4671q) {
        HashMap map = this.f53815b;
        if (interfaceC4671q == null) {
            map.remove(str);
        } else {
            map.put(str, interfaceC4671q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public InterfaceC4671q c() {
        return this;
    }
}
