package com.google.crypto.tink.shaded.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17713G extends AbstractC17736c<Long> implements RandomAccess, InterfaceC17731Z {

    /* JADX INFO: renamed from: b */
    public long[] f56857b;

    /* JADX INFO: renamed from: c */
    public int f56858c;

    static {
        new C17713G(new long[0], 0).f56893a = false;
    }

    public C17713G() {
        this(new long[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        m22688d();
        if (i10 < 0 || i10 > (i11 = this.f56858c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f56858c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        long[] jArr = this.f56857b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f56857b, i10, jArr2, i10 + 1, this.f56858c - i10);
            this.f56857b = jArr2;
        }
        this.f56857b[i10] = jLongValue;
        this.f56858c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        m22688d();
        Charset charset = C17776y.f57012a;
        collection.getClass();
        if (!(collection instanceof C17713G)) {
            return super.addAll(collection);
        }
        C17713G c17713g = (C17713G) collection;
        int i10 = c17713g.f56858c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f56858c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f56857b;
        if (i12 > jArr.length) {
            this.f56857b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c17713g.f56857b, 0, this.f56857b, this.f56858c, c17713g.f56858c);
        this.f56858c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m22610e(long j10) {
        m22688d();
        int i10 = this.f56858c;
        long[] jArr = this.f56857b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[C2454F.m3863a(i10, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f56857b = jArr2;
        }
        long[] jArr3 = this.f56857b;
        int i11 = this.f56858c;
        this.f56858c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17713G)) {
            return super.equals(obj);
        }
        C17713G c17713g = (C17713G) obj;
        if (this.f56858c != c17713g.f56858c) {
            return false;
        }
        long[] jArr = c17713g.f56857b;
        for (int i10 = 0; i10 < this.f56858c; i10++) {
            if (this.f56857b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m22611f(int i10) {
        if (i10 < 0 || i10 >= this.f56858c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f56858c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m22611f(i10);
        return Long.valueOf(this.f56857b[i10]);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM23013b = 1;
        for (int i10 = 0; i10 < this.f56858c; i10++) {
            iM23013b = (iM23013b * 31) + C17776y.m23013b(this.f56857b[i10]);
        }
        return iM23013b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C17776y.d
    /* JADX INFO: renamed from: k */
    public final C17776y.d mo22604k(int i10) {
        if (i10 >= this.f56858c) {
            return new C17713G(Arrays.copyOf(this.f56857b, i10), this.f56858c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m22688d();
        for (int i10 = 0; i10 < this.f56858c; i10++) {
            if (obj.equals(Long.valueOf(this.f56857b[i10]))) {
                long[] jArr = this.f56857b;
                System.arraycopy(jArr, i10 + 1, jArr, i10, (this.f56858c - i10) - 1);
                this.f56858c--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m22688d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f56857b;
        System.arraycopy(jArr, i11, jArr, i10, this.f56858c - i11);
        this.f56858c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m22688d();
        m22611f(i10);
        long[] jArr = this.f56857b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f56858c;
    }

    public C17713G(long[] jArr, int i10) {
        this.f56857b = jArr;
        this.f56858c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m22688d();
        m22611f(i10);
        long[] jArr = this.f56857b;
        long j10 = jArr[i10];
        int i11 = this.f56858c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f56858c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m22610e(((Long) obj).longValue());
        return true;
    }
}
