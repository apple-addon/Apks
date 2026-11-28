package com.google.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.google.protobuf.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17947J extends AbstractC17981d<Integer> implements C17949K.g, RandomAccess, InterfaceC18014t0 {

    /* JADX INFO: renamed from: d */
    public static final C17947J f57244d;

    /* JADX INFO: renamed from: b */
    public int[] f57245b;

    /* JADX INFO: renamed from: c */
    public int f57246c;

    static {
        C17947J c17947j = new C17947J(new int[0], 0);
        f57244d = c17947j;
        c17947j.f57326a = false;
    }

    public C17947J() {
        this(new int[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        m23429d();
        if (i10 < 0 || i10 > (i11 = this.f57246c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f57246c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        int[] iArr = this.f57245b;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
        } else {
            int[] iArr2 = new int[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f57245b, i10, iArr2, i10 + 1, this.f57246c - i10);
            this.f57245b = iArr2;
        }
        this.f57245b[i10] = iIntValue;
        this.f57246c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        m23429d();
        Charset charset = C17949K.f57250a;
        collection.getClass();
        if (!(collection instanceof C17947J)) {
            return super.addAll(collection);
        }
        C17947J c17947j = (C17947J) collection;
        int i10 = c17947j.f57246c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f57246c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f57245b;
        if (i12 > iArr.length) {
            this.f57245b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c17947j.f57245b, 0, this.f57245b, this.f57246c, c17947j.f57246c);
        this.f57246c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m23273e(int i10) {
        m23429d();
        int i11 = this.f57246c;
        int[] iArr = this.f57245b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f57245b = iArr2;
        }
        int[] iArr3 = this.f57245b;
        int i12 = this.f57246c;
        this.f57246c = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17947J)) {
            return super.equals(obj);
        }
        C17947J c17947j = (C17947J) obj;
        if (this.f57246c != c17947j.f57246c) {
            return false;
        }
        int[] iArr = c17947j.f57245b;
        for (int i10 = 0; i10 < this.f57246c; i10++) {
            if (this.f57245b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m23274f(int i10) {
        if (i10 < 0 || i10 >= this.f57246c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f57246c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m23275g(int i10) {
        m23274f(i10);
        return this.f57245b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Integer.valueOf(m23275g(i10));
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f57246c; i11++) {
            i10 = (i10 * 31) + this.f57245b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f57246c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f57245b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.C17949K.j
    /* JADX INFO: renamed from: k */
    public final C17949K.j<Integer> mo23218k(int i10) {
        if (i10 >= this.f57246c) {
            return new C17947J(Arrays.copyOf(this.f57245b, i10), this.f57246c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m23429d();
        m23274f(i10);
        int[] iArr = this.f57245b;
        int i11 = iArr[i10];
        int i12 = this.f57246c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f57246c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m23429d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f57245b;
        System.arraycopy(iArr, i11, iArr, i10, this.f57246c - i11);
        this.f57246c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m23429d();
        m23274f(i10);
        int[] iArr = this.f57245b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f57246c;
    }

    public C17947J(int[] iArr, int i10) {
        this.f57245b = iArr;
        this.f57246c = i10;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m23273e(((Integer) obj).intValue());
        return true;
    }
}
