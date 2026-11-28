package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4691t implements InterfaceC4671q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<InterfaceC4671q> f53882b;

    public C4691t(String str, ArrayList arrayList) {
        this.f53881a = str;
        ArrayList<InterfaceC4671q> arrayList2 = new ArrayList<>();
        this.f53882b = arrayList2;
        arrayList2.addAll(arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Double d() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final String e() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4691t)) {
            return false;
        }
        C4691t c4691t = (C4691t) obj;
        String str = this.f53881a;
        if (str == null ? c4691t.f53881a != null : !str.equals(c4691t.f53881a)) {
            return false;
        }
        ArrayList<InterfaceC4671q> arrayList = this.f53882b;
        if (arrayList != null) {
            return arrayList.equals(c4691t.f53882b);
        }
        return c4691t.f53882b == null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Boolean f() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Iterator<InterfaceC4671q> g() {
        return null;
    }

    public final int hashCode() {
        String str = this.f53881a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ArrayList<InterfaceC4671q> arrayList = this.f53882b;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final InterfaceC4671q r(String str, C4646m2 c4646m2, ArrayList arrayList) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final InterfaceC4671q c() {
        return this;
    }
}
