package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q extends H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object f54014d;

    public Q(Object obj) {
        this.f54014d = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f54014d.equals(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int d(Object[] objArr) {
        objArr[0] = this.f54014d;
        return 1;
    }

    @Override // com.google.android.gms.internal.play_billing.H, com.google.android.gms.internal.play_billing.AbstractC4839z
    public final D g() {
        Object[] objArr = {this.f54014d};
        for (int i10 = 0; i10 < 1; i10++) {
            A a10 = D.f53943b;
            if (objArr[i10] == null) {
                throw new NullPointerException(F9.c.a(i10, "at index "));
            }
        }
        return D.u(1, objArr);
    }

    @Override // com.google.android.gms.internal.play_billing.H, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f54014d.hashCode();
    }

    @Override // com.google.android.gms.internal.play_billing.H, com.google.android.gms.internal.play_billing.AbstractC4839z, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return new I(this.f54014d);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    /* JADX INFO: renamed from: n */
    public final S iterator() {
        return new I(this.f54014d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return F9.j.c("[", this.f54014d.toString(), "]");
    }
}
