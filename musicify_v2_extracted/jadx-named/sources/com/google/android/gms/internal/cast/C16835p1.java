package com.google.android.gms.internal.cast;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.p1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16835p1 extends AbstractC16772i1 {

    /* JADX INFO: renamed from: d */
    public final transient C16853r1 f54679d;

    /* JADX INFO: renamed from: e */
    public final transient C16844q1 f54680e;

    public C16835p1(C16853r1 c16853r1, C16844q1 c16844q1) {
        this.f54679d = c16853r1;
        this.f54680e = c16844q1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f54679d.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16718c1
    /* JADX INFO: renamed from: g */
    public final int mo20501g(Object[] objArr) {
        return this.f54680e.mo20501g(objArr);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16772i1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f54680e.listIterator(0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16772i1
    /* JADX INFO: renamed from: n */
    public final AbstractC16880u1 iterator() {
        return this.f54680e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f54679d.f54712f;
    }
}
