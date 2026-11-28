package com.google.android.gms.internal.cast;

import J3.C1346k;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z6 extends AbstractC4447l6 implements RandomAccess, O6 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f53050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Z6 f53051e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f53052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53053c;

    static {
        long[] jArr = new long[0];
        f53050d = jArr;
        f53051e = new Z6(jArr, 0, false);
    }

    public Z6() {
        this(f53050d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f53053c)) {
            throw new IndexOutOfBoundsException(U1.a(this.f53053c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        long[] jArr = this.f53052b;
        int length = jArr.length;
        if (i11 < length) {
            System.arraycopy(jArr, i10, jArr, i12, i11 - i10);
        } else {
            long[] jArr2 = new long[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f53052b, 0, jArr2, 0, i10);
            System.arraycopy(this.f53052b, i10, jArr2, i12, this.f53053c - i10);
            this.f53052b = jArr2;
        }
        this.f53052b[i10] = jLongValue;
        this.f53053c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        Charset charset = Q6.f52973a;
        collection.getClass();
        if (!(collection instanceof Z6)) {
            return super.addAll(collection);
        }
        Z6 z10 = (Z6) collection;
        int i10 = z10.f53053c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f53053c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f53052b;
        if (i12 > jArr.length) {
            this.f53052b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(z10.f53052b, 0, this.f53052b, this.f53053c, z10.f53053c);
        this.f53053c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final long e(int i10) {
        f(i10);
        return this.f53052b[i10];
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z6)) {
            return super.equals(obj);
        }
        Z6 z10 = (Z6) obj;
        if (this.f53053c != z10.f53053c) {
            return false;
        }
        long[] jArr = z10.f53052b;
        for (int i10 = 0; i10 < this.f53053c; i10++) {
            if (this.f53052b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f53053c) {
            throw new IndexOutOfBoundsException(U1.a(this.f53053c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        f(i10);
        return Long.valueOf(this.f53052b[i10]);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f53053c; i11++) {
            long j10 = this.f53052b[i11];
            Charset charset = Q6.f52973a;
            i10 = (i10 * 31) + ((int) (j10 ^ (j10 >>> 32)));
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f53053c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f53052b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.cast.P6
    public final P6 m(int i10) {
        if (i10 >= this.f53053c) {
            return new Z6(i10 == 0 ? f53050d : Arrays.copyOf(this.f53052b, i10), this.f53053c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        d();
        f(i10);
        long[] jArr = this.f53052b;
        long j10 = jArr[i10];
        int i11 = this.f53053c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f53053c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f53052b;
        System.arraycopy(jArr, i11, jArr, i10, this.f53053c - i11);
        this.f53053c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        d();
        f(i10);
        long[] jArr = this.f53052b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53053c;
    }

    public Z6(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f53052b = jArr;
        this.f53053c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        long jLongValue = ((Long) obj).longValue();
        d();
        int i10 = this.f53053c;
        int length = this.f53052b.length;
        if (i10 == length) {
            long[] jArr = new long[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f53052b, 0, jArr, 0, this.f53053c);
            this.f53052b = jArr;
        }
        long[] jArr2 = this.f53052b;
        int i11 = this.f53053c;
        this.f53053c = i11 + 1;
        jArr2[i11] = jLongValue;
        return true;
    }
}
