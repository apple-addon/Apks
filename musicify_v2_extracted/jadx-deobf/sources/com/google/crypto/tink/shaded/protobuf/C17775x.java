package com.google.crypto.tink.shaded.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17775x extends AbstractC17736c<Integer> implements RandomAccess, InterfaceC17731Z {

    /* JADX INFO: renamed from: b */
    public int[] f57010b;

    /* JADX INFO: renamed from: c */
    public int f57011c;

    static {
        new C17775x(new int[0], 0).f56893a = false;
    }

    public C17775x() {
        this(new int[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        m22688d();
        if (i10 < 0 || i10 > (i11 = this.f57011c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f57011c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        int[] iArr = this.f57010b;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
        } else {
            int[] iArr2 = new int[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f57010b, i10, iArr2, i10 + 1, this.f57011c - i10);
            this.f57010b = iArr2;
        }
        this.f57010b[i10] = iIntValue;
        this.f57011c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        m22688d();
        Charset charset = C17776y.f57012a;
        collection.getClass();
        if (!(collection instanceof C17775x)) {
            return super.addAll(collection);
        }
        C17775x c17775x = (C17775x) collection;
        int i10 = c17775x.f57011c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f57011c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f57010b;
        if (i12 > iArr.length) {
            this.f57010b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c17775x.f57010b, 0, this.f57010b, this.f57011c, c17775x.f57011c);
        this.f57011c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m23010e(int i10) {
        m22688d();
        int i11 = this.f57011c;
        int[] iArr = this.f57010b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f57010b = iArr2;
        }
        int[] iArr3 = this.f57010b;
        int i12 = this.f57011c;
        this.f57011c = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17775x)) {
            return super.equals(obj);
        }
        C17775x c17775x = (C17775x) obj;
        if (this.f57011c != c17775x.f57011c) {
            return false;
        }
        int[] iArr = c17775x.f57010b;
        for (int i10 = 0; i10 < this.f57011c; i10++) {
            if (this.f57010b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m23011f(int i10) {
        if (i10 < 0 || i10 >= this.f57011c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f57011c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m23011f(i10);
        return Integer.valueOf(this.f57010b[i10]);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f57011c; i11++) {
            i10 = (i10 * 31) + this.f57010b[i11];
        }
        return i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C17776y.d
    /* JADX INFO: renamed from: k */
    public final C17776y.d mo22604k(int i10) {
        if (i10 >= this.f57011c) {
            return new C17775x(Arrays.copyOf(this.f57010b, i10), this.f57011c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m22688d();
        for (int i10 = 0; i10 < this.f57011c; i10++) {
            if (obj.equals(Integer.valueOf(this.f57010b[i10]))) {
                int[] iArr = this.f57010b;
                System.arraycopy(iArr, i10 + 1, iArr, i10, (this.f57011c - i10) - 1);
                this.f57011c--;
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
        int[] iArr = this.f57010b;
        System.arraycopy(iArr, i11, iArr, i10, this.f57011c - i11);
        this.f57011c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m22688d();
        m23011f(i10);
        int[] iArr = this.f57010b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f57011c;
    }

    public C17775x(int[] iArr, int i10) {
        this.f57010b = iArr;
        this.f57011c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m22688d();
        m23011f(i10);
        int[] iArr = this.f57010b;
        int i11 = iArr[i10];
        int i12 = this.f57011c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f57011c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m23010e(((Integer) obj).intValue());
        return true;
    }
}
