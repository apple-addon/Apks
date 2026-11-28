package com.google.crypto.tink.shaded.protobuf;

import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4855f extends AbstractC4852c<Boolean> implements RandomAccess, Z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f55433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55434c;

    static {
        new C4855f(new boolean[0], 0).f55419a = false;
    }

    public C4855f() {
        this(new boolean[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f55434c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55434c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        boolean[] zArr = this.f55433b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f55433b, i10, zArr2, i10 + 1, this.f55434c - i10);
            this.f55433b = zArr2;
        }
        this.f55433b[i10] = zBooleanValue;
        this.f55434c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        d();
        Charset charset = C4873y.f55538a;
        collection.getClass();
        if (!(collection instanceof C4855f)) {
            return super.addAll(collection);
        }
        C4855f c4855f = (C4855f) collection;
        int i10 = c4855f.f55434c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55434c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f55433b;
        if (i12 > zArr.length) {
            this.f55433b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c4855f.f55433b, 0, this.f55433b, this.f55434c, c4855f.f55434c);
        this.f55434c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void e(boolean z10) {
        d();
        int i10 = this.f55434c;
        boolean[] zArr = this.f55433b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[J3.F.a(i10, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f55433b = zArr2;
        }
        boolean[] zArr3 = this.f55433b;
        int i11 = this.f55434c;
        this.f55434c = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4855f)) {
            return super.equals(obj);
        }
        C4855f c4855f = (C4855f) obj;
        if (this.f55434c != c4855f.f55434c) {
            return false;
        }
        boolean[] zArr = c4855f.f55433b;
        for (int i10 = 0; i10 < this.f55434c; i10++) {
            if (this.f55433b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f55434c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55434c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        f(i10);
        return Boolean.valueOf(this.f55433b[i10]);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f55434c; i11++) {
            int i12 = i10 * 31;
            boolean z10 = this.f55433b[i11];
            Charset charset = C4873y.f55538a;
            i10 = i12 + (z10 ? 1231 : 1237);
        }
        return i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C4873y.d
    public final C4873y.d k(int i10) {
        if (i10 >= this.f55434c) {
            return new C4855f(Arrays.copyOf(this.f55433b, i10), this.f55434c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        d();
        for (int i10 = 0; i10 < this.f55434c; i10++) {
            if (obj.equals(Boolean.valueOf(this.f55433b[i10]))) {
                boolean[] zArr = this.f55433b;
                System.arraycopy(zArr, i10 + 1, zArr, i10, (this.f55434c - i10) - 1);
                this.f55434c--;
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
        boolean[] zArr = this.f55433b;
        System.arraycopy(zArr, i11, zArr, i10, this.f55434c - i11);
        this.f55434c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d();
        f(i10);
        boolean[] zArr = this.f55433b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55434c;
    }

    public C4855f(boolean[] zArr, int i10) {
        this.f55433b = zArr;
        this.f55434c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        boolean[] zArr = this.f55433b;
        boolean z10 = zArr[i10];
        int i11 = this.f55434c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f55434c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Boolean) obj).booleanValue());
        return true;
    }
}
