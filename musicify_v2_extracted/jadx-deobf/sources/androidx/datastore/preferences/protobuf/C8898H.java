package androidx.datastore.preferences.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8898H extends AbstractC8920c<Long> implements RandomAccess, InterfaceC8917a0 {

    /* JADX INFO: renamed from: b */
    public long[] f31063b;

    /* JADX INFO: renamed from: c */
    public int f31064c;

    static {
        new C8898H(new long[0], 0, false);
    }

    public C8898H() {
        this(new long[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        m11805d();
        if (i10 < 0 || i10 > (i11 = this.f31064c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31064c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        long[] jArr = this.f31063b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f31063b, i10, jArr2, i10 + 1, this.f31064c - i10);
            this.f31063b = jArr2;
        }
        this.f31063b[i10] = jLongValue;
        this.f31064c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        m11805d();
        Charset charset = C8959y.f31224a;
        collection.getClass();
        if (!(collection instanceof C8898H)) {
            return super.addAll(collection);
        }
        C8898H c8898h = (C8898H) collection;
        int i10 = c8898h.f31064c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f31064c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f31063b;
        if (i12 > jArr.length) {
            this.f31063b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c8898h.f31063b, 0, this.f31063b, this.f31064c, c8898h.f31064c);
        this.f31064c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m11730e(long j10) {
        m11805d();
        int i10 = this.f31064c;
        long[] jArr = this.f31063b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[C2454F.m3863a(i10, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f31063b = jArr2;
        }
        long[] jArr3 = this.f31063b;
        int i11 = this.f31064c;
        this.f31064c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8898H)) {
            return super.equals(obj);
        }
        C8898H c8898h = (C8898H) obj;
        if (this.f31064c != c8898h.f31064c) {
            return false;
        }
        long[] jArr = c8898h.f31063b;
        for (int i10 = 0; i10 < this.f31064c; i10++) {
            if (this.f31063b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m11731f(int i10) {
        if (i10 < 0 || i10 >= this.f31064c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31064c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    /* JADX INFO: renamed from: g */
    public final long m11732g(int i10) {
        m11731f(i10);
        return this.f31063b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Long.valueOf(m11732g(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM12083b = 1;
        for (int i10 = 0; i10 < this.f31064c; i10++) {
            iM12083b = (iM12083b * 31) + C8959y.m12083b(this.f31063b[i10]);
        }
        return iM12083b;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f31064c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f31063b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.C8959y.c
    /* JADX INFO: renamed from: k */
    public final C8959y.c mo11733k(int i10) {
        if (i10 >= this.f31064c) {
            return new C8898H(Arrays.copyOf(this.f31063b, i10), this.f31064c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m11805d();
        m11731f(i10);
        long[] jArr = this.f31063b;
        long j10 = jArr[i10];
        int i11 = this.f31064c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f31064c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m11805d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f31063b;
        System.arraycopy(jArr, i11, jArr, i10, this.f31064c - i11);
        this.f31064c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m11805d();
        m11731f(i10);
        long[] jArr = this.f31063b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31064c;
    }

    public C8898H(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f31063b = jArr;
        this.f31064c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m11730e(((Long) obj).longValue());
        return true;
    }
}
