package com.google.crypto.tink.shaded.protobuf;

import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G extends AbstractC4852c<Long> implements RandomAccess, Z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f55384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55385c;

    static {
        new G(new long[0], 0).f55419a = false;
    }

    public G() {
        this(new long[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f55385c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55385c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        long[] jArr = this.f55384b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f55384b, i10, jArr2, i10 + 1, this.f55385c - i10);
            this.f55384b = jArr2;
        }
        this.f55384b[i10] = jLongValue;
        this.f55385c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        d();
        Charset charset = C4873y.f55538a;
        collection.getClass();
        if (!(collection instanceof G)) {
            return super.addAll(collection);
        }
        G g10 = (G) collection;
        int i10 = g10.f55385c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55385c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f55384b;
        if (i12 > jArr.length) {
            this.f55384b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(g10.f55384b, 0, this.f55384b, this.f55385c, g10.f55385c);
        this.f55385c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void e(long j10) {
        d();
        int i10 = this.f55385c;
        long[] jArr = this.f55384b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[J3.F.a(i10, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f55384b = jArr2;
        }
        long[] jArr3 = this.f55384b;
        int i11 = this.f55385c;
        this.f55385c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return super.equals(obj);
        }
        G g10 = (G) obj;
        if (this.f55385c != g10.f55385c) {
            return false;
        }
        long[] jArr = g10.f55384b;
        for (int i10 = 0; i10 < this.f55385c; i10++) {
            if (this.f55384b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f55385c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55385c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        f(i10);
        return Long.valueOf(this.f55384b[i10]);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i10 = 0; i10 < this.f55385c; i10++) {
            iB = (iB * 31) + C4873y.b(this.f55384b[i10]);
        }
        return iB;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C4873y.d
    public final C4873y.d k(int i10) {
        if (i10 >= this.f55385c) {
            return new G(Arrays.copyOf(this.f55384b, i10), this.f55385c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        d();
        for (int i10 = 0; i10 < this.f55385c; i10++) {
            if (obj.equals(Long.valueOf(this.f55384b[i10]))) {
                long[] jArr = this.f55384b;
                System.arraycopy(jArr, i10 + 1, jArr, i10, (this.f55385c - i10) - 1);
                this.f55385c--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f55384b;
        System.arraycopy(jArr, i11, jArr, i10, this.f55385c - i11);
        this.f55385c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        d();
        f(i10);
        long[] jArr = this.f55384b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55385c;
    }

    public G(long[] jArr, int i10) {
        this.f55384b = jArr;
        this.f55385c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        long[] jArr = this.f55384b;
        long j10 = jArr[i10];
        int i11 = this.f55385c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f55385c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Long) obj).longValue());
        return true;
    }
}
