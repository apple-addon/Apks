package com.google.android.gms.internal.cast;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.s1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16862s1 extends AbstractC16772i1 {

    /* JADX INFO: renamed from: j */
    public static final Object[] f54718j;

    /* JADX INFO: renamed from: k */
    public static final C16862s1 f54719k;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f54720d;

    /* JADX INFO: renamed from: e */
    public final transient int f54721e;

    /* JADX INFO: renamed from: f */
    public final transient Object[] f54722f;

    /* JADX INFO: renamed from: g */
    public final transient int f54723g;

    /* JADX INFO: renamed from: h */
    public final transient int f54724h;

    static {
        Object[] objArr = new Object[0];
        f54718j = objArr;
        f54719k = new C16862s1(0, 0, 0, objArr, objArr);
    }

    public C16862s1(int i10, int i11, int i12, Object[] objArr, Object[] objArr2) {
        this.f54720d = objArr;
        this.f54721e = i10;
        this.f54722f = objArr2;
        this.f54723g = i11;
        this.f54724h = i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f54722f;
            if (objArr.length != 0) {
                int iM20378a = C16518D2.m20378a(obj.hashCode());
                while (true) {
                    int i10 = iM20378a & this.f54723g;
                    Object obj2 = objArr[i10];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iM20378a = i10 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16718c1
    /* JADX INFO: renamed from: d */
    public final Object[] mo20498d() {
        return this.f54720d;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16718c1
    /* JADX INFO: renamed from: e */
    public final int mo20499e() {
        return 0;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16718c1
    /* JADX INFO: renamed from: f */
    public final int mo20500f() {
        return this.f54724h;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16718c1
    /* JADX INFO: renamed from: g */
    public final int mo20501g(Object[] objArr) {
        Object[] objArr2 = this.f54720d;
        int i10 = this.f54724h;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16772i1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f54721e;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16772i1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AbstractC16745f1 abstractC16745f1M20648s = this.f54601b;
        if (abstractC16745f1M20648s == null) {
            abstractC16745f1M20648s = m20648s();
            this.f54601b = abstractC16745f1M20648s;
        }
        return abstractC16745f1M20648s.listIterator(0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16772i1
    /* JADX INFO: renamed from: n */
    public final AbstractC16880u1 iterator() {
        AbstractC16745f1 abstractC16745f1M20648s = this.f54601b;
        if (abstractC16745f1M20648s == null) {
            abstractC16745f1M20648s = m20648s();
            this.f54601b = abstractC16745f1M20648s;
        }
        return abstractC16745f1M20648s.listIterator(0);
    }

    /* JADX INFO: renamed from: s */
    public final AbstractC16745f1 m20648s() {
        return AbstractC16745f1.m20533q(this.f54724h, this.f54720d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f54724h;
    }
}
