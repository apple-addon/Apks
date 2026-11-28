package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17250t implements InterfaceC17229q {

    /* JADX INFO: renamed from: a */
    public final String f55326a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<InterfaceC17229q> f55327b;

    public C17250t(String str, ArrayList arrayList) {
        this.f55326a = str;
        ArrayList<InterfaceC17229q> arrayList2 = new ArrayList<>();
        this.f55327b = arrayList2;
        arrayList2.addAll(arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: d */
    public final Double mo21455d() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: e */
    public final String mo21456e() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17250t)) {
            return false;
        }
        C17250t c17250t = (C17250t) obj;
        String str = this.f55326a;
        if (str == null ? c17250t.f55326a != null : !str.equals(c17250t.f55326a)) {
            return false;
        }
        ArrayList<InterfaceC17229q> arrayList = this.f55327b;
        if (arrayList != null) {
            return arrayList.equals(c17250t.f55327b);
        }
        return c17250t.f55327b == null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: f */
    public final Boolean mo21457f() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: g */
    public final Iterator<InterfaceC17229q> mo21458g() {
        return null;
    }

    public final int hashCode() {
        String str = this.f55326a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ArrayList<InterfaceC17229q> arrayList = this.f55327b;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: r */
    public final InterfaceC17229q mo21461r(String str, C17204m2 c17204m2, ArrayList arrayList) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: c */
    public final InterfaceC17229q mo21454c() {
        return this;
    }
}
