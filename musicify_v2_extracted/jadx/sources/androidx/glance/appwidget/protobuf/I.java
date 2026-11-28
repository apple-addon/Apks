package androidx.glance.appwidget.protobuf;

import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I extends AbstractC2880c<Long> implements RandomAccess, b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f31229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31230c;

    static {
        new I(new long[0], 0, false);
    }

    public I() {
        this(new long[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f31230c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f31230c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        long[] jArr = this.f31229b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f31229b, i10, jArr2, i10 + 1, this.f31230c - i10);
            this.f31229b = jArr2;
        }
        this.f31229b[i10] = jLongValue;
        this.f31230c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        d();
        Charset charset = C2902z.f31389a;
        collection.getClass();
        if (!(collection instanceof I)) {
            return super.addAll(collection);
        }
        I i10 = (I) collection;
        int i11 = i10.f31230c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f31230c;
        if (Log.LOG_LEVEL_OFF - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        long[] jArr = this.f31229b;
        if (i13 > jArr.length) {
            this.f31229b = Arrays.copyOf(jArr, i13);
        }
        System.arraycopy(i10.f31229b, 0, this.f31229b, this.f31230c, i10.f31230c);
        this.f31230c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(long j10) {
        d();
        int i10 = this.f31230c;
        long[] jArr = this.f31229b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[J3.F.a(i10, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f31229b = jArr2;
        }
        long[] jArr3 = this.f31229b;
        int i11 = this.f31230c;
        this.f31230c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return super.equals(obj);
        }
        I i10 = (I) obj;
        if (this.f31230c != i10.f31230c) {
            return false;
        }
        long[] jArr = i10.f31229b;
        for (int i11 = 0; i11 < this.f31230c; i11++) {
            if (this.f31229b[i11] != jArr[i11]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f31230c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f31230c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    public final long g(int i10) {
        f(i10);
        return this.f31229b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Long.valueOf(g(i10));
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i10 = 0; i10 < this.f31230c; i10++) {
            iB = (iB * 31) + C2902z.b(this.f31229b[i10]);
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f31230c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f31229b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.glance.appwidget.protobuf.C2902z.e
    public final C2902z.e k(int i10) {
        if (i10 >= this.f31230c) {
            return new I(Arrays.copyOf(this.f31229b, i10), this.f31230c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        long[] jArr = this.f31229b;
        long j10 = jArr[i10];
        int i11 = this.f31230c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f31230c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f31229b;
        System.arraycopy(jArr, i11, jArr, i10, this.f31230c - i11);
        this.f31230c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        d();
        f(i10);
        long[] jArr = this.f31229b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31230c;
    }

    public I(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f31229b = jArr;
        this.f31230c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Long) obj).longValue());
        return true;
    }
}
