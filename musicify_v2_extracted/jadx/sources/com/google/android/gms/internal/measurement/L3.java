package com.google.android.gms.internal.measurement;

import J3.C1346k;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L3 extends S2<Long> implements InterfaceC4737z3, InterfaceC4571b4, RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f53547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final L3 f53548e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f53549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53550c;

    static {
        long[] jArr = new long[0];
        f53547d = jArr;
        f53548e = new L3(jArr, 0, false);
    }

    public L3() {
        this(f53547d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f53550c)) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f53550c, "Index:", ", Size:"));
        }
        long[] jArr = this.f53549b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[C1346k.a(jArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f53549b, 0, jArr2, 0, i10);
            System.arraycopy(this.f53549b, i10, jArr2, i10 + 1, this.f53550c - i10);
            this.f53549b = jArr2;
        }
        this.f53549b[i10] = jLongValue;
        this.f53550c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        a();
        Charset charset = C4709v3.f53901a;
        collection.getClass();
        if (!(collection instanceof L3)) {
            return super.addAll(collection);
        }
        L3 l10 = (L3) collection;
        int i10 = l10.f53550c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f53550c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f53549b;
        if (i12 > jArr.length) {
            this.f53549b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(l10.f53549b, 0, this.f53549b, this.f53550c, l10.f53550c);
        this.f53550c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(long j10) {
        a();
        int i10 = this.f53550c;
        long[] jArr = this.f53549b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[C1346k.a(jArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f53549b, 0, jArr2, 0, this.f53550c);
            this.f53549b = jArr2;
        }
        long[] jArr3 = this.f53549b;
        int i11 = this.f53550c;
        this.f53550c = i11 + 1;
        jArr3[i11] = j10;
    }

    public final long e(int i10) {
        g(i10);
        return this.f53549b[i10];
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L3)) {
            return super.equals(obj);
        }
        L3 l10 = (L3) obj;
        if (this.f53550c != l10.f53550c) {
            return false;
        }
        long[] jArr = l10.f53549b;
        for (int i10 = 0; i10 < this.f53550c; i10++) {
            if (this.f53549b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.C3
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final L3 l(int i10) {
        if (i10 >= this.f53550c) {
            return new L3(i10 == 0 ? f53547d : Arrays.copyOf(this.f53549b, i10), this.f53550c, true);
        }
        throw new IllegalArgumentException();
    }

    public final void g(int i10) {
        if (i10 < 0 || i10 >= this.f53550c) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f53550c, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        return Long.valueOf(e(i10));
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i10 = 0; i10 < this.f53550c; i10++) {
            iA = (iA * 31) + C4709v3.a(this.f53549b[i10]);
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f53550c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f53549b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i10) {
        a();
        g(i10);
        long[] jArr = this.f53549b;
        long j10 = jArr[i10];
        int i11 = this.f53550c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f53550c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f53549b;
        System.arraycopy(jArr, i11, jArr, i10, this.f53550c - i11);
        this.f53550c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        a();
        g(i10);
        long[] jArr = this.f53549b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53550c;
    }

    public L3(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f53549b = jArr;
        this.f53550c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        d(((Long) obj).longValue());
        return true;
    }
}
