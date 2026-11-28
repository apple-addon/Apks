package com.google.android.gms.internal.cast;

import java.util.Iterator;
import p118F9.C1365k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.t1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16871t1 extends AbstractC16772i1 {

    /* JADX INFO: renamed from: d */
    public final transient Object f54731d;

    public C16871t1(Object obj) {
        this.f54731d = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f54731d.equals(obj);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16718c1
    /* JADX INFO: renamed from: g */
    public final int mo20501g(Object[] objArr) {
        objArr[0] = this.f54731d;
        return 1;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16772i1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f54731d.hashCode();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16772i1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new C16790k1(this.f54731d);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16772i1
    /* JADX INFO: renamed from: n */
    public final AbstractC16880u1 iterator() {
        return new C16790k1(this.f54731d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.f54731d.toString();
        return C1365k.m2299c(new StringBuilder(String.valueOf(string).length() + 2), "[", string, "]");
    }
}
