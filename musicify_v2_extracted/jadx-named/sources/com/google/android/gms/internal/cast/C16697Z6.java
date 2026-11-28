package com.google.android.gms.internal.cast;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2507k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.Z6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16697Z6 extends AbstractC16804l6 implements RandomAccess, InterfaceC16610O6 {

    /* JADX INFO: renamed from: d */
    public static final long[] f54487d;

    /* JADX INFO: renamed from: e */
    public static final C16697Z6 f54488e;

    /* JADX INFO: renamed from: b */
    public long[] f54489b;

    /* JADX INFO: renamed from: c */
    public int f54490c;

    static {
        long[] jArr = new long[0];
        f54487d = jArr;
        f54488e = new C16697Z6(jArr, 0, false);
    }

    public C16697Z6() {
        this(f54487d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        m20596d();
        if (i10 < 0 || i10 > (i11 = this.f54490c)) {
            throw new IndexOutOfBoundsException(C16652U1.m20461a(this.f54490c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        long[] jArr = this.f54489b;
        int length = jArr.length;
        if (i11 < length) {
            System.arraycopy(jArr, i10, jArr, i12, i11 - i10);
        } else {
            long[] jArr2 = new long[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54489b, 0, jArr2, 0, i10);
            System.arraycopy(this.f54489b, i10, jArr2, i12, this.f54490c - i10);
            this.f54489b = jArr2;
        }
        this.f54489b[i10] = jLongValue;
        this.f54490c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m20596d();
        Charset charset = C16626Q6.f54409a;
        collection.getClass();
        if (!(collection instanceof C16697Z6)) {
            return super.addAll(collection);
        }
        C16697Z6 c16697z6 = (C16697Z6) collection;
        int i10 = c16697z6.f54490c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f54490c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f54489b;
        if (i12 > jArr.length) {
            this.f54489b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c16697z6.f54489b, 0, this.f54489b, this.f54490c, c16697z6.f54490c);
        this.f54490c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final long m20482e(int i10) {
        m20483f(i10);
        return this.f54489b[i10];
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16697Z6)) {
            return super.equals(obj);
        }
        C16697Z6 c16697z6 = (C16697Z6) obj;
        if (this.f54490c != c16697z6.f54490c) {
            return false;
        }
        long[] jArr = c16697z6.f54489b;
        for (int i10 = 0; i10 < this.f54490c; i10++) {
            if (this.f54489b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m20483f(int i10) {
        if (i10 < 0 || i10 >= this.f54490c) {
            throw new IndexOutOfBoundsException(C16652U1.m20461a(this.f54490c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m20483f(i10);
        return Long.valueOf(this.f54489b[i10]);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f54490c; i11++) {
            long j10 = this.f54489b[i11];
            Charset charset = C16626Q6.f54409a;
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
        int i10 = this.f54490c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f54489b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16618P6
    /* JADX INFO: renamed from: m */
    public final InterfaceC16618P6 mo20384m(int i10) {
        if (i10 >= this.f54490c) {
            return new C16697Z6(i10 == 0 ? f54487d : Arrays.copyOf(this.f54489b, i10), this.f54490c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m20596d();
        m20483f(i10);
        long[] jArr = this.f54489b;
        long j10 = jArr[i10];
        int i11 = this.f54490c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f54490c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m20596d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f54489b;
        System.arraycopy(jArr, i11, jArr, i10, this.f54490c - i11);
        this.f54490c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m20596d();
        m20483f(i10);
        long[] jArr = this.f54489b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54490c;
    }

    public C16697Z6(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f54489b = jArr;
        this.f54490c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m20596d();
        int i10 = this.f54490c;
        int length = this.f54489b.length;
        if (i10 == length) {
            long[] jArr = new long[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54489b, 0, jArr, 0, this.f54490c);
            this.f54489b = jArr;
        }
        long[] jArr2 = this.f54489b;
        int i11 = this.f54490c;
        this.f54490c = i11 + 1;
        jArr2[i11] = jLongValue;
        return true;
    }
}
