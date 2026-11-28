package com.google.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.google.protobuf.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17985f extends AbstractC17981d<Boolean> implements C17949K.a, RandomAccess, InterfaceC18014t0 {

    /* JADX INFO: renamed from: d */
    public static final C17985f f57329d;

    /* JADX INFO: renamed from: b */
    public boolean[] f57330b;

    /* JADX INFO: renamed from: c */
    public int f57331c;

    static {
        C17985f c17985f = new C17985f(new boolean[0], 0);
        f57329d = c17985f;
        c17985f.f57326a = false;
    }

    public C17985f() {
        this(new boolean[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m23429d();
        if (i10 < 0 || i10 > (i11 = this.f57331c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f57331c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        boolean[] zArr = this.f57330b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f57330b, i10, zArr2, i10 + 1, this.f57331c - i10);
            this.f57330b = zArr2;
        }
        this.f57330b[i10] = zBooleanValue;
        this.f57331c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        m23429d();
        Charset charset = C17949K.f57250a;
        collection.getClass();
        if (!(collection instanceof C17985f)) {
            return super.addAll(collection);
        }
        C17985f c17985f = (C17985f) collection;
        int i10 = c17985f.f57331c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f57331c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f57330b;
        if (i12 > zArr.length) {
            this.f57330b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c17985f.f57330b, 0, this.f57330b, this.f57331c, c17985f.f57331c);
        this.f57331c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m23431e(boolean z10) {
        m23429d();
        int i10 = this.f57331c;
        boolean[] zArr = this.f57330b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[C2454F.m3863a(i10, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f57330b = zArr2;
        }
        boolean[] zArr3 = this.f57330b;
        int i11 = this.f57331c;
        this.f57331c = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17985f)) {
            return super.equals(obj);
        }
        C17985f c17985f = (C17985f) obj;
        if (this.f57331c != c17985f.f57331c) {
            return false;
        }
        boolean[] zArr = c17985f.f57330b;
        for (int i10 = 0; i10 < this.f57331c; i10++) {
            if (this.f57330b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m23432f(int i10) {
        if (i10 < 0 || i10 >= this.f57331c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f57331c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m23432f(i10);
        return Boolean.valueOf(this.f57330b[i10]);
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM23277b = 1;
        for (int i10 = 0; i10 < this.f57331c; i10++) {
            iM23277b = (iM23277b * 31) + C17949K.m23277b(this.f57330b[i10]);
        }
        return iM23277b;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i10 = this.f57331c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f57330b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.C17949K.j
    /* JADX INFO: renamed from: k */
    public final C17949K.j<Boolean> mo23218k(int i10) {
        if (i10 >= this.f57331c) {
            return new C17985f(Arrays.copyOf(this.f57330b, i10), this.f57331c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m23429d();
        m23432f(i10);
        boolean[] zArr = this.f57330b;
        boolean z10 = zArr[i10];
        int i11 = this.f57331c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f57331c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m23429d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f57330b;
        System.arraycopy(zArr, i11, zArr, i10, this.f57331c - i11);
        this.f57331c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m23429d();
        m23432f(i10);
        boolean[] zArr = this.f57330b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f57331c;
    }

    public C17985f(boolean[] zArr, int i10) {
        this.f57330b = zArr;
        this.f57331c = i10;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m23431e(((Boolean) obj).booleanValue());
        return true;
    }
}
