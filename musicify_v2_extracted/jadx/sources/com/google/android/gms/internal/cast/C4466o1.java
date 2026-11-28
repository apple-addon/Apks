package com.google.android.gms.internal.cast;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4466o1 extends AbstractC4418i1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient AbstractC4410h1 f53224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f53225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f53226f;

    public C4466o1(AbstractC4410h1 abstractC4410h1, Object[] objArr, int i10) {
        this.f53224d = abstractC4410h1;
        this.f53225e = objArr;
        this.f53226f = i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f53224d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int g(Object[] objArr) {
        AbstractC4394f1 abstractC4394f1S = this.f53162b;
        if (abstractC4394f1S == null) {
            abstractC4394f1S = s();
            this.f53162b = abstractC4394f1S;
        }
        return abstractC4394f1S.g(objArr);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4418i1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AbstractC4394f1 abstractC4394f1S = this.f53162b;
        if (abstractC4394f1S == null) {
            abstractC4394f1S = s();
            this.f53162b = abstractC4394f1S;
        }
        return abstractC4394f1S.listIterator(0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4418i1
    /* JADX INFO: renamed from: n */
    public final AbstractC4513u1 iterator() {
        AbstractC4394f1 abstractC4394f1S = this.f53162b;
        if (abstractC4394f1S == null) {
            abstractC4394f1S = s();
            this.f53162b = abstractC4394f1S;
        }
        return abstractC4394f1S.listIterator(0);
    }

    public final AbstractC4394f1 s() {
        return new C4458n1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f53226f;
    }
}
