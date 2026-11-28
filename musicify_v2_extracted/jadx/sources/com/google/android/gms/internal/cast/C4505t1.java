package com.google.android.gms.internal.cast;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4505t1 extends AbstractC4418i1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object f53291d;

    public C4505t1(Object obj) {
        this.f53291d = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f53291d.equals(obj);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int g(Object[] objArr) {
        objArr[0] = this.f53291d;
        return 1;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4418i1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f53291d.hashCode();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4418i1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new C4434k1(this.f53291d);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4418i1
    /* JADX INFO: renamed from: n */
    public final AbstractC4513u1 iterator() {
        return new C4434k1(this.f53291d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.f53291d.toString();
        return F9.k.c(new StringBuilder(String.valueOf(string).length() + 2), "[", string, "]");
    }
}
