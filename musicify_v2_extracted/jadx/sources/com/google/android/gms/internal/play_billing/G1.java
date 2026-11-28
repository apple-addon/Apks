package com.google.android.gms.internal.play_billing;

import J3.C1346k;
import com.google.android.exoplayer2.util.Log;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G1 extends L0 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f53954d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f53955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53956c;

    static {
        long[] jArr = new long[0];
        f53954d = jArr;
        new G1(jArr, 0, false);
    }

    public G1() {
        this(f53954d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f53956c)) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f53956c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        long[] jArr = this.f53955b;
        int length = jArr.length;
        if (i11 < length) {
            System.arraycopy(jArr, i10, jArr, i12, i11 - i10);
        } else {
            long[] jArr2 = new long[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f53955b, 0, jArr2, 0, i10);
            System.arraycopy(this.f53955b, i10, jArr2, i12, this.f53956c - i10);
            this.f53955b = jArr2;
        }
        this.f53955b[i10] = jLongValue;
        this.f53956c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        collection.getClass();
        if (!(collection instanceof G1)) {
            return super.addAll(collection);
        }
        G1 g10 = (G1) collection;
        int i10 = g10.f53956c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f53956c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f53955b;
        if (i12 > jArr.length) {
            this.f53955b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(g10.f53955b, 0, this.f53955b, this.f53956c, g10.f53956c);
        this.f53956c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final long d(int i10) {
        f(i10);
        return this.f53955b[i10];
    }

    public final void e(long j10) {
        a();
        int i10 = this.f53956c;
        int length = this.f53955b.length;
        if (i10 == length) {
            long[] jArr = new long[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f53955b, 0, jArr, 0, this.f53956c);
            this.f53955b = jArr;
        }
        long[] jArr2 = this.f53955b;
        int i11 = this.f53956c;
        this.f53956c = i11 + 1;
        jArr2[i11] = j10;
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G1)) {
            return super.equals(obj);
        }
        G1 g10 = (G1) obj;
        if (this.f53956c != g10.f53956c) {
            return false;
        }
        long[] jArr = g10.f53955b;
        for (int i10 = 0; i10 < this.f53956c; i10++) {
            if (this.f53955b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f53956c) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f53956c, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        f(i10);
        return Long.valueOf(this.f53955b[i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f53956c; i11++) {
            long j10 = this.f53955b[i11];
            byte[] bArr = C4825v1.f54174a;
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
        int i10 = this.f53956c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f53955b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4821u1
    public final /* bridge */ /* synthetic */ InterfaceC4821u1 p(int i10) {
        if (i10 >= this.f53956c) {
            return new G1(i10 == 0 ? f53954d : Arrays.copyOf(this.f53955b, i10), this.f53956c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        f(i10);
        long[] jArr = this.f53955b;
        long j10 = jArr[i10];
        int i11 = this.f53956c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f53956c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f53955b;
        System.arraycopy(jArr, i11, jArr, i10, this.f53956c - i11);
        this.f53956c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        a();
        f(i10);
        long[] jArr = this.f53955b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53956c;
    }

    public G1(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f53955b = jArr;
        this.f53956c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        e(((Long) obj).longValue());
        return true;
    }
}
