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
public final class T extends AbstractC4882d<Long> implements K.i, RandomAccess, InterfaceC4914t0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final T f55819d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f55820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55821c;

    static {
        T t9 = new T(new long[0], 0);
        f55819d = t9;
        t9.f55848a = false;
    }

    public T() {
        this(new long[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f55821c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55821c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        long[] jArr = this.f55820b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f55820b, i10, jArr2, i10 + 1, this.f55821c - i10);
            this.f55820b = jArr2;
        }
        this.f55820b[i10] = jLongValue;
        this.f55821c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        d();
        Charset charset = K.f55772a;
        collection.getClass();
        if (!(collection instanceof T)) {
            return super.addAll(collection);
        }
        T t9 = (T) collection;
        int i10 = t9.f55821c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55821c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f55820b;
        if (i12 > jArr.length) {
            this.f55820b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(t9.f55820b, 0, this.f55820b, this.f55821c, t9.f55821c);
        this.f55821c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(long j10) {
        d();
        int i10 = this.f55821c;
        long[] jArr = this.f55820b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[J3.F.a(i10, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f55820b = jArr2;
        }
        long[] jArr3 = this.f55820b;
        int i11 = this.f55821c;
        this.f55821c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T)) {
            return super.equals(obj);
        }
        T t9 = (T) obj;
        if (this.f55821c != t9.f55821c) {
            return false;
        }
        long[] jArr = t9.f55820b;
        for (int i10 = 0; i10 < this.f55821c; i10++) {
            if (this.f55820b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f55821c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55821c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    public final long g(int i10) {
        f(i10);
        return this.f55820b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Long.valueOf(g(i10));
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iC = 1;
        for (int i10 = 0; i10 < this.f55821c; i10++) {
            iC = (iC * 31) + K.c(this.f55820b[i10]);
        }
        return iC;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f55821c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f55820b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.K.j
    public final K.j<Long> k(int i10) {
        if (i10 >= this.f55821c) {
            return new T(Arrays.copyOf(this.f55820b, i10), this.f55821c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        long[] jArr = this.f55820b;
        long j10 = jArr[i10];
        int i11 = this.f55821c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f55821c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f55820b;
        System.arraycopy(jArr, i11, jArr, i10, this.f55821c - i11);
        this.f55821c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        d();
        f(i10);
        long[] jArr = this.f55820b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55821c;
    }

    public T(long[] jArr, int i10) {
        this.f55820b = jArr;
        this.f55821c = i10;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Long) obj).longValue());
        return true;
    }
}
