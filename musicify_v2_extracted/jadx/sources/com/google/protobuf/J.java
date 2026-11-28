package com.google.protobuf;

import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J extends AbstractC4882d<Integer> implements K.g, RandomAccess, InterfaceC4914t0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final J f55766d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f55767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55768c;

    static {
        J j10 = new J(new int[0], 0);
        f55766d = j10;
        j10.f55848a = false;
    }

    public J() {
        this(new int[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f55768c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55768c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        int[] iArr = this.f55767b;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
        } else {
            int[] iArr2 = new int[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f55767b, i10, iArr2, i10 + 1, this.f55768c - i10);
            this.f55767b = iArr2;
        }
        this.f55767b[i10] = iIntValue;
        this.f55768c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        d();
        Charset charset = K.f55772a;
        collection.getClass();
        if (!(collection instanceof J)) {
            return super.addAll(collection);
        }
        J j10 = (J) collection;
        int i10 = j10.f55768c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55768c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f55767b;
        if (i12 > iArr.length) {
            this.f55767b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(j10.f55767b, 0, this.f55767b, this.f55768c, j10.f55768c);
        this.f55768c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i10) {
        d();
        int i11 = this.f55768c;
        int[] iArr = this.f55767b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f55767b = iArr2;
        }
        int[] iArr3 = this.f55767b;
        int i12 = this.f55768c;
        this.f55768c = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return super.equals(obj);
        }
        J j10 = (J) obj;
        if (this.f55768c != j10.f55768c) {
            return false;
        }
        int[] iArr = j10.f55767b;
        for (int i10 = 0; i10 < this.f55768c; i10++) {
            if (this.f55767b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f55768c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55768c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    public final int g(int i10) {
        f(i10);
        return this.f55767b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Integer.valueOf(g(i10));
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f55768c; i11++) {
            i10 = (i10 * 31) + this.f55767b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f55768c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f55767b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.K.j
    public final K.j<Integer> k(int i10) {
        if (i10 >= this.f55768c) {
            return new J(Arrays.copyOf(this.f55767b, i10), this.f55768c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        int[] iArr = this.f55767b;
        int i11 = iArr[i10];
        int i12 = this.f55768c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f55768c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f55767b;
        System.arraycopy(iArr, i11, iArr, i10, this.f55768c - i11);
        this.f55768c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        d();
        f(i10);
        int[] iArr = this.f55767b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55768c;
    }

    public J(int[] iArr, int i10) {
        this.f55767b = iArr;
        this.f55768c = i10;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Integer) obj).intValue());
        return true;
    }
}
