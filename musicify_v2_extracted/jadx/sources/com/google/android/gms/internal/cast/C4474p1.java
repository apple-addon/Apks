package com.google.android.gms.internal.cast;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4474p1 extends AbstractC4418i1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient C4489r1 f53240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient C4482q1 f53241e;

    public C4474p1(C4489r1 c4489r1, C4482q1 c4482q1) {
        this.f53240d = c4489r1;
        this.f53241e = c4482q1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f53240d.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int g(Object[] objArr) {
        return this.f53241e.g(objArr);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4418i1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f53241e.listIterator(0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4418i1
    /* JADX INFO: renamed from: n */
    public final AbstractC4513u1 iterator() {
        return this.f53241e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f53240d.f53272f;
    }
}
