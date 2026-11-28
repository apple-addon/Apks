package com.google.protobuf;

import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4886f extends AbstractC4882d<Boolean> implements K.a, RandomAccess, InterfaceC4914t0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4886f f55851d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f55852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55853c;

    static {
        C4886f c4886f = new C4886f(new boolean[0], 0);
        f55851d = c4886f;
        c4886f.f55848a = false;
    }

    public C4886f() {
        this(new boolean[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f55853c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55853c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        boolean[] zArr = this.f55852b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f55852b, i10, zArr2, i10 + 1, this.f55853c - i10);
            this.f55852b = zArr2;
        }
        this.f55852b[i10] = zBooleanValue;
        this.f55853c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        d();
        Charset charset = K.f55772a;
        collection.getClass();
        if (!(collection instanceof C4886f)) {
            return super.addAll(collection);
        }
        C4886f c4886f = (C4886f) collection;
        int i10 = c4886f.f55853c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55853c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f55852b;
        if (i12 > zArr.length) {
            this.f55852b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c4886f.f55852b, 0, this.f55852b, this.f55853c, c4886f.f55853c);
        this.f55853c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(boolean z10) {
        d();
        int i10 = this.f55853c;
        boolean[] zArr = this.f55852b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[J3.F.a(i10, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f55852b = zArr2;
        }
        boolean[] zArr3 = this.f55852b;
        int i11 = this.f55853c;
        this.f55853c = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4886f)) {
            return super.equals(obj);
        }
        C4886f c4886f = (C4886f) obj;
        if (this.f55853c != c4886f.f55853c) {
            return false;
        }
        boolean[] zArr = c4886f.f55852b;
        for (int i10 = 0; i10 < this.f55853c; i10++) {
            if (this.f55852b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f55853c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55853c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        f(i10);
        return Boolean.valueOf(this.f55852b[i10]);
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i10 = 0; i10 < this.f55853c; i10++) {
            iB = (iB * 31) + K.b(this.f55852b[i10]);
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i10 = this.f55853c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f55852b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.K.j
    public final K.j<Boolean> k(int i10) {
        if (i10 >= this.f55853c) {
            return new C4886f(Arrays.copyOf(this.f55852b, i10), this.f55853c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        boolean[] zArr = this.f55852b;
        boolean z10 = zArr[i10];
        int i11 = this.f55853c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f55853c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f55852b;
        System.arraycopy(zArr, i11, zArr, i10, this.f55853c - i11);
        this.f55853c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d();
        f(i10);
        boolean[] zArr = this.f55852b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55853c;
    }

    public C4886f(boolean[] zArr, int i10) {
        this.f55852b = zArr;
        this.f55853c = i10;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Boolean) obj).booleanValue());
        return true;
    }
}
