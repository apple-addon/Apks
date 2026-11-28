package com.google.android.gms.internal.cast;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4497s1 extends AbstractC4418i1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object[] f53278j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C4497s1 f53279k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f53280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f53281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f53282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f53283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f53284h;

    static {
        Object[] objArr = new Object[0];
        f53278j = objArr;
        f53279k = new C4497s1(0, 0, 0, objArr, objArr);
    }

    public C4497s1(int i10, int i11, int i12, Object[] objArr, Object[] objArr2) {
        this.f53280d = objArr;
        this.f53281e = i10;
        this.f53282f = objArr2;
        this.f53283g = i11;
        this.f53284h = i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f53282f;
            if (objArr.length != 0) {
                int iA = D2.a(obj.hashCode());
                while (true) {
                    int i10 = iA & this.f53283g;
                    Object obj2 = objArr[i10];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iA = i10 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final Object[] d() {
        return this.f53280d;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int e() {
        return 0;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int f() {
        return this.f53284h;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int g(Object[] objArr) {
        Object[] objArr2 = this.f53280d;
        int i10 = this.f53284h;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4418i1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f53281e;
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
        return AbstractC4394f1.q(this.f53284h, this.f53280d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f53284h;
    }
}
