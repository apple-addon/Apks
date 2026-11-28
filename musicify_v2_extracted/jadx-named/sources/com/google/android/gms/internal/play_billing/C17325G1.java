package com.google.android.gms.internal.play_billing;

import com.google.android.exoplayer2.util.Log;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2507k;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.G1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17325G1 extends AbstractC17344L0 implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final long[] f55399d;

    /* JADX INFO: renamed from: b */
    public long[] f55400b;

    /* JADX INFO: renamed from: c */
    public int f55401c;

    static {
        long[] jArr = new long[0];
        f55399d = jArr;
        new C17325G1(jArr, 0, false);
    }

    public C17325G1() {
        this(f55399d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        m21844a();
        if (i10 < 0 || i10 > (i11 = this.f55401c)) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55401c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        long[] jArr = this.f55400b;
        int length = jArr.length;
        if (i11 < length) {
            System.arraycopy(jArr, i10, jArr, i12, i11 - i10);
        } else {
            long[] jArr2 = new long[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f55400b, 0, jArr2, 0, i10);
            System.arraycopy(this.f55400b, i10, jArr2, i12, this.f55401c - i10);
            this.f55400b = jArr2;
        }
        this.f55400b[i10] = jLongValue;
        this.f55401c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m21844a();
        collection.getClass();
        if (!(collection instanceof C17325G1)) {
            return super.addAll(collection);
        }
        C17325G1 c17325g1 = (C17325G1) collection;
        int i10 = c17325g1.f55401c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55401c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f55400b;
        if (i12 > jArr.length) {
            this.f55400b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c17325g1.f55400b, 0, this.f55400b, this.f55401c, c17325g1.f55401c);
        this.f55401c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final long m21816d(int i10) {
        m21818f(i10);
        return this.f55400b[i10];
    }

    /* JADX INFO: renamed from: e */
    public final void m21817e(long j10) {
        m21844a();
        int i10 = this.f55401c;
        int length = this.f55400b.length;
        if (i10 == length) {
            long[] jArr = new long[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f55400b, 0, jArr, 0, this.f55401c);
            this.f55400b = jArr;
        }
        long[] jArr2 = this.f55400b;
        int i11 = this.f55401c;
        this.f55401c = i11 + 1;
        jArr2[i11] = j10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17325G1)) {
            return super.equals(obj);
        }
        C17325G1 c17325g1 = (C17325G1) obj;
        if (this.f55401c != c17325g1.f55401c) {
            return false;
        }
        long[] jArr = c17325g1.f55400b;
        for (int i10 = 0; i10 < this.f55401c; i10++) {
            if (this.f55400b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m21818f(int i10) {
        if (i10 < 0 || i10 >= this.f55401c) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55401c, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m21818f(i10);
        return Long.valueOf(this.f55400b[i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f55401c; i11++) {
            long j10 = this.f55400b[i11];
            byte[] bArr = C17506v1.f55619a;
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
        int i10 = this.f55401c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f55400b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17502u1
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ InterfaceC17502u1 mo21819p(int i10) {
        if (i10 >= this.f55401c) {
            return new C17325G1(i10 == 0 ? f55399d : Arrays.copyOf(this.f55400b, i10), this.f55401c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m21844a();
        m21818f(i10);
        long[] jArr = this.f55400b;
        long j10 = jArr[i10];
        int i11 = this.f55401c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f55401c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m21844a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f55400b;
        System.arraycopy(jArr, i11, jArr, i10, this.f55401c - i11);
        this.f55401c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m21844a();
        m21818f(i10);
        long[] jArr = this.f55400b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55401c;
    }

    public C17325G1(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f55400b = jArr;
        this.f55401c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m21817e(((Long) obj).longValue());
        return true;
    }
}
