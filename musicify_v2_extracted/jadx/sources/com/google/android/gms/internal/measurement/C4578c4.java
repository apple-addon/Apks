package com.google.android.gms.internal.measurement;

import J3.C1346k;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4578c4<E> extends S2<E> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object[] f53701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4578c4<Object> f53702e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E[] f53703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53704c;

    static {
        Object[] objArr = new Object[0];
        f53701d = objArr;
        f53702e = new C4578c4<>(objArr, 0, false);
    }

    public C4578c4() {
        this(f53701d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        int i11;
        a();
        if (i10 < 0 || i10 > (i11 = this.f53704c)) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f53704c, "Index:", ", Size:"));
        }
        E[] eArr = this.f53703b;
        if (i11 < eArr.length) {
            System.arraycopy(eArr, i10, eArr, i10 + 1, i11 - i10);
        } else {
            E[] eArr2 = (E[]) new Object[C1346k.a(eArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f53703b, 0, eArr2, 0, i10);
            System.arraycopy(this.f53703b, i10, eArr2, i10 + 1, this.f53704c - i10);
            this.f53703b = eArr2;
        }
        this.f53703b[i10] = e10;
        this.f53704c++;
        ((AbstractList) this).modCount++;
    }

    public final void d(int i10) {
        if (i10 < 0 || i10 >= this.f53704c) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f53704c, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        d(i10);
        return this.f53703b[i10];
    }

    @Override // com.google.android.gms.internal.measurement.C3
    public final /* synthetic */ C3 l(int i10) {
        if (i10 >= this.f53704c) {
            return new C4578c4(i10 == 0 ? f53701d : Arrays.copyOf(this.f53703b, i10), this.f53704c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.List
    public final E remove(int i10) {
        a();
        d(i10);
        E[] eArr = this.f53703b;
        E e10 = eArr[i10];
        int i11 = this.f53704c;
        if (i10 < i11 - 1) {
            System.arraycopy(eArr, i10 + 1, eArr, i10, (i11 - i10) - 1);
        }
        this.f53704c--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        a();
        d(i10);
        E[] eArr = this.f53703b;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53704c;
    }

    public C4578c4(E[] eArr, int i10, boolean z10) {
        super(z10);
        this.f53703b = eArr;
        this.f53704c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e10) {
        a();
        int i10 = this.f53704c;
        E[] eArr = this.f53703b;
        if (i10 == eArr.length) {
            this.f53703b = (E[]) Arrays.copyOf(this.f53703b, C1346k.a(eArr.length, 3, 2, 1, 10));
        }
        E[] eArr2 = this.f53703b;
        int i11 = this.f53704c;
        this.f53704c = i11 + 1;
        eArr2[i11] = e10;
        ((AbstractList) this).modCount++;
        return true;
    }
}
