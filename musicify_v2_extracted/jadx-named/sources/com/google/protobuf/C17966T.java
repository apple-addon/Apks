package com.google.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.google.protobuf.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17966T extends AbstractC17981d<Long> implements C17949K.i, RandomAccess, InterfaceC18014t0 {

    /* JADX INFO: renamed from: d */
    public static final C17966T f57297d;

    /* JADX INFO: renamed from: b */
    public long[] f57298b;

    /* JADX INFO: renamed from: c */
    public int f57299c;

    static {
        C17966T c17966t = new C17966T(new long[0], 0);
        f57297d = c17966t;
        c17966t.f57326a = false;
    }

    public C17966T() {
        this(new long[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        m23429d();
        if (i10 < 0 || i10 > (i11 = this.f57299c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f57299c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        long[] jArr = this.f57298b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f57298b, i10, jArr2, i10 + 1, this.f57299c - i10);
            this.f57298b = jArr2;
        }
        this.f57298b[i10] = jLongValue;
        this.f57299c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        m23429d();
        Charset charset = C17949K.f57250a;
        collection.getClass();
        if (!(collection instanceof C17966T)) {
            return super.addAll(collection);
        }
        C17966T c17966t = (C17966T) collection;
        int i10 = c17966t.f57299c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f57299c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f57298b;
        if (i12 > jArr.length) {
            this.f57298b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c17966t.f57298b, 0, this.f57298b, this.f57299c, c17966t.f57299c);
        this.f57299c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m23399e(long j10) {
        m23429d();
        int i10 = this.f57299c;
        long[] jArr = this.f57298b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[C2454F.m3863a(i10, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f57298b = jArr2;
        }
        long[] jArr3 = this.f57298b;
        int i11 = this.f57299c;
        this.f57299c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17966T)) {
            return super.equals(obj);
        }
        C17966T c17966t = (C17966T) obj;
        if (this.f57299c != c17966t.f57299c) {
            return false;
        }
        long[] jArr = c17966t.f57298b;
        for (int i10 = 0; i10 < this.f57299c; i10++) {
            if (this.f57298b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m23400f(int i10) {
        if (i10 < 0 || i10 >= this.f57299c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f57299c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    /* JADX INFO: renamed from: g */
    public final long m23401g(int i10) {
        m23400f(i10);
        return this.f57298b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Long.valueOf(m23401g(i10));
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM23278c = 1;
        for (int i10 = 0; i10 < this.f57299c; i10++) {
            iM23278c = (iM23278c * 31) + C17949K.m23278c(this.f57298b[i10]);
        }
        return iM23278c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f57299c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f57298b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.C17949K.j
    /* JADX INFO: renamed from: k */
    public final C17949K.j<Long> mo23218k(int i10) {
        if (i10 >= this.f57299c) {
            return new C17966T(Arrays.copyOf(this.f57298b, i10), this.f57299c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m23429d();
        m23400f(i10);
        long[] jArr = this.f57298b;
        long j10 = jArr[i10];
        int i11 = this.f57299c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f57299c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m23429d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f57298b;
        System.arraycopy(jArr, i11, jArr, i10, this.f57299c - i11);
        this.f57299c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m23429d();
        m23400f(i10);
        long[] jArr = this.f57298b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f57299c;
    }

    public C17966T(long[] jArr, int i10) {
        this.f57298b = jArr;
        this.f57299c = i10;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m23399e(((Long) obj).longValue());
        return true;
    }
}
