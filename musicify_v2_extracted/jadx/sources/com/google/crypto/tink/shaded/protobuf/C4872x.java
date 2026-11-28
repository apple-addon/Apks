package com.google.crypto.tink.shaded.protobuf;

import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4872x extends AbstractC4852c<Integer> implements RandomAccess, Z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f55536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55537c;

    static {
        new C4872x(new int[0], 0).f55419a = false;
    }

    public C4872x() {
        this(new int[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f55537c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55537c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        int[] iArr = this.f55536b;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
        } else {
            int[] iArr2 = new int[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f55536b, i10, iArr2, i10 + 1, this.f55537c - i10);
            this.f55536b = iArr2;
        }
        this.f55536b[i10] = iIntValue;
        this.f55537c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        d();
        Charset charset = C4873y.f55538a;
        collection.getClass();
        if (!(collection instanceof C4872x)) {
            return super.addAll(collection);
        }
        C4872x c4872x = (C4872x) collection;
        int i10 = c4872x.f55537c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55537c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f55536b;
        if (i12 > iArr.length) {
            this.f55536b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c4872x.f55536b, 0, this.f55536b, this.f55537c, c4872x.f55537c);
        this.f55537c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void e(int i10) {
        d();
        int i11 = this.f55537c;
        int[] iArr = this.f55536b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f55536b = iArr2;
        }
        int[] iArr3 = this.f55536b;
        int i12 = this.f55537c;
        this.f55537c = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4872x)) {
            return super.equals(obj);
        }
        C4872x c4872x = (C4872x) obj;
        if (this.f55537c != c4872x.f55537c) {
            return false;
        }
        int[] iArr = c4872x.f55536b;
        for (int i10 = 0; i10 < this.f55537c; i10++) {
            if (this.f55536b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f55537c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55537c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        f(i10);
        return Integer.valueOf(this.f55536b[i10]);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f55537c; i11++) {
            i10 = (i10 * 31) + this.f55536b[i11];
        }
        return i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C4873y.d
    public final C4873y.d k(int i10) {
        if (i10 >= this.f55537c) {
            return new C4872x(Arrays.copyOf(this.f55536b, i10), this.f55537c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        d();
        for (int i10 = 0; i10 < this.f55537c; i10++) {
            if (obj.equals(Integer.valueOf(this.f55536b[i10]))) {
                int[] iArr = this.f55536b;
                System.arraycopy(iArr, i10 + 1, iArr, i10, (this.f55537c - i10) - 1);
                this.f55537c--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f55536b;
        System.arraycopy(iArr, i11, iArr, i10, this.f55537c - i11);
        this.f55537c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        d();
        f(i10);
        int[] iArr = this.f55536b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55537c;
    }

    public C4872x(int[] iArr, int i10) {
        this.f55536b = iArr;
        this.f55537c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        int[] iArr = this.f55536b;
        int i11 = iArr[i10];
        int i12 = this.f55537c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f55537c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Integer) obj).intValue());
        return true;
    }
}
