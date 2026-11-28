package androidx.datastore.preferences.protobuf;

import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H extends AbstractC2830c<Long> implements RandomAccess, a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f30609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30610c;

    static {
        new H(new long[0], 0, false);
    }

    public H() {
        this(new long[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f30610c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f30610c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        long[] jArr = this.f30609b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f30609b, i10, jArr2, i10 + 1, this.f30610c - i10);
            this.f30609b = jArr2;
        }
        this.f30609b[i10] = jLongValue;
        this.f30610c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        d();
        Charset charset = C2851y.f30768a;
        collection.getClass();
        if (!(collection instanceof H)) {
            return super.addAll(collection);
        }
        H h3 = (H) collection;
        int i10 = h3.f30610c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f30610c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f30609b;
        if (i12 > jArr.length) {
            this.f30609b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(h3.f30609b, 0, this.f30609b, this.f30610c, h3.f30610c);
        this.f30610c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(long j10) {
        d();
        int i10 = this.f30610c;
        long[] jArr = this.f30609b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[J3.F.a(i10, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f30609b = jArr2;
        }
        long[] jArr3 = this.f30609b;
        int i11 = this.f30610c;
        this.f30610c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return super.equals(obj);
        }
        H h3 = (H) obj;
        if (this.f30610c != h3.f30610c) {
            return false;
        }
        long[] jArr = h3.f30609b;
        for (int i10 = 0; i10 < this.f30610c; i10++) {
            if (this.f30609b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f30610c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f30610c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    public final long g(int i10) {
        f(i10);
        return this.f30609b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Long.valueOf(g(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i10 = 0; i10 < this.f30610c; i10++) {
            iB = (iB * 31) + C2851y.b(this.f30609b[i10]);
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f30610c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f30609b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.C2851y.c
    public final C2851y.c k(int i10) {
        if (i10 >= this.f30610c) {
            return new H(Arrays.copyOf(this.f30609b, i10), this.f30610c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        long[] jArr = this.f30609b;
        long j10 = jArr[i10];
        int i11 = this.f30610c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f30610c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f30609b;
        System.arraycopy(jArr, i11, jArr, i10, this.f30610c - i11);
        this.f30610c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        d();
        f(i10);
        long[] jArr = this.f30609b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f30610c;
    }

    public H(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f30609b = jArr;
        this.f30610c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Long) obj).longValue());
        return true;
    }
}
