package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2507k;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.L3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17011L3 extends AbstractC17058S2<Long> implements InterfaceC17296z3, InterfaceC17124b4, RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final long[] f54990d;

    /* JADX INFO: renamed from: e */
    public static final C17011L3 f54991e;

    /* JADX INFO: renamed from: b */
    public long[] f54992b;

    /* JADX INFO: renamed from: c */
    public int f54993c;

    static {
        long[] jArr = new long[0];
        f54990d = jArr;
        f54991e = new C17011L3(jArr, 0, false);
    }

    public C17011L3() {
        this(f54990d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        m21285a();
        if (i10 < 0 || i10 > (i11 = this.f54993c)) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f54993c, "Index:", ", Size:"));
        }
        long[] jArr = this.f54992b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[C2507k.m4006a(jArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f54992b, 0, jArr2, 0, i10);
            System.arraycopy(this.f54992b, i10, jArr2, i10 + 1, this.f54993c - i10);
            this.f54992b = jArr2;
        }
        this.f54992b[i10] = jLongValue;
        this.f54993c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        m21285a();
        Charset charset = C17268v3.f55346a;
        collection.getClass();
        if (!(collection instanceof C17011L3)) {
            return super.addAll(collection);
        }
        C17011L3 c17011l3 = (C17011L3) collection;
        int i10 = c17011l3.f54993c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f54993c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f54992b;
        if (i12 > jArr.length) {
            this.f54992b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c17011l3.f54992b, 0, this.f54992b, this.f54993c, c17011l3.f54993c);
        this.f54993c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m20985d(long j10) {
        m21285a();
        int i10 = this.f54993c;
        long[] jArr = this.f54992b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[C2507k.m4006a(jArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f54992b, 0, jArr2, 0, this.f54993c);
            this.f54992b = jArr2;
        }
        long[] jArr3 = this.f54992b;
        int i11 = this.f54993c;
        this.f54993c = i11 + 1;
        jArr3[i11] = j10;
    }

    /* JADX INFO: renamed from: e */
    public final long m20986e(int i10) {
        m20988g(i10);
        return this.f54992b[i10];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17011L3)) {
            return super.equals(obj);
        }
        C17011L3 c17011l3 = (C17011L3) obj;
        if (this.f54993c != c17011l3.f54993c) {
            return false;
        }
        long[] jArr = c17011l3.f54992b;
        for (int i10 = 0; i10 < this.f54993c; i10++) {
            if (this.f54992b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC16948C3
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final C17011L3 mo20759l(int i10) {
        if (i10 >= this.f54993c) {
            return new C17011L3(i10 == 0 ? f54990d : Arrays.copyOf(this.f54992b, i10), this.f54993c, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: g */
    public final void m20988g(int i10) {
        if (i10 < 0 || i10 >= this.f54993c) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f54993c, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        return Long.valueOf(m20986e(i10));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM21732a = 1;
        for (int i10 = 0; i10 < this.f54993c; i10++) {
            iM21732a = (iM21732a * 31) + C17268v3.m21732a(this.f54992b[i10]);
        }
        return iM21732a;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f54993c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f54992b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i10) {
        m21285a();
        m20988g(i10);
        long[] jArr = this.f54992b;
        long j10 = jArr[i10];
        int i11 = this.f54993c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f54993c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m21285a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f54992b;
        System.arraycopy(jArr, i11, jArr, i10, this.f54993c - i11);
        this.f54993c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m21285a();
        m20988g(i10);
        long[] jArr = this.f54992b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54993c;
    }

    public C17011L3(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f54992b = jArr;
        this.f54993c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m20985d(((Long) obj).longValue());
        return true;
    }
}
