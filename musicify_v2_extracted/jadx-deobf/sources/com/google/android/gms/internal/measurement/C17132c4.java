package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import p195J3.C2507k;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17132c4<E> extends AbstractC17058S2<E> implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final Object[] f55145d;

    /* JADX INFO: renamed from: e */
    public static final C17132c4<Object> f55146e;

    /* JADX INFO: renamed from: b */
    public E[] f55147b;

    /* JADX INFO: renamed from: c */
    public int f55148c;

    static {
        Object[] objArr = new Object[0];
        f55145d = objArr;
        f55146e = new C17132c4<>(objArr, 0, false);
    }

    public C17132c4() {
        this(f55145d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        int i11;
        m21285a();
        if (i10 < 0 || i10 > (i11 = this.f55148c)) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55148c, "Index:", ", Size:"));
        }
        E[] eArr = this.f55147b;
        if (i11 < eArr.length) {
            System.arraycopy(eArr, i10, eArr, i10 + 1, i11 - i10);
        } else {
            E[] eArr2 = (E[]) new Object[C2507k.m4006a(eArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f55147b, 0, eArr2, 0, i10);
            System.arraycopy(this.f55147b, i10, eArr2, i10 + 1, this.f55148c - i10);
            this.f55147b = eArr2;
        }
        this.f55147b[i10] = e10;
        this.f55148c++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: d */
    public final void m21402d(int i10) {
        if (i10 < 0 || i10 >= this.f55148c) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55148c, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        m21402d(i10);
        return this.f55147b[i10];
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC16948C3
    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC16948C3 mo20759l(int i10) {
        if (i10 >= this.f55148c) {
            return new C17132c4(i10 == 0 ? f55145d : Arrays.copyOf(this.f55147b, i10), this.f55148c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractList, java.util.List
    public final E remove(int i10) {
        m21285a();
        m21402d(i10);
        E[] eArr = this.f55147b;
        E e10 = eArr[i10];
        int i11 = this.f55148c;
        if (i10 < i11 - 1) {
            System.arraycopy(eArr, i10 + 1, eArr, i10, (i11 - i10) - 1);
        }
        this.f55148c--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        m21285a();
        m21402d(i10);
        E[] eArr = this.f55147b;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55148c;
    }

    public C17132c4(E[] eArr, int i10, boolean z10) {
        super(z10);
        this.f55147b = eArr;
        this.f55148c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e10) {
        m21285a();
        int i10 = this.f55148c;
        E[] eArr = this.f55147b;
        if (i10 == eArr.length) {
            this.f55147b = (E[]) Arrays.copyOf(this.f55147b, C2507k.m4006a(eArr.length, 3, 2, 1, 10));
        }
        E[] eArr2 = this.f55147b;
        int i11 = this.f55148c;
        this.f55148c = i11 + 1;
        eArr2[i11] = e10;
        ((AbstractList) this).modCount++;
        return true;
    }
}
