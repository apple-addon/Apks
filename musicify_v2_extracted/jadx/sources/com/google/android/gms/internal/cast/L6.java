package com.google.android.gms.internal.cast;

import J3.C1346k;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L6 extends AbstractC4447l6 implements RandomAccess, N6 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f52947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final L6 f52948e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f52949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f52950c;

    static {
        int[] iArr = new int[0];
        f52947d = iArr;
        f52948e = new L6(iArr, 0, false);
    }

    public L6() {
        this(f52947d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f52950c)) {
            throw new IndexOutOfBoundsException(U1.a(this.f52950c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        int[] iArr = this.f52949b;
        int length = iArr.length;
        if (i11 < length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f52949b, 0, iArr2, 0, i10);
            System.arraycopy(this.f52949b, i10, iArr2, i12, this.f52950c - i10);
            this.f52949b = iArr2;
        }
        this.f52949b[i10] = iIntValue;
        this.f52950c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        Charset charset = Q6.f52973a;
        collection.getClass();
        if (!(collection instanceof L6)) {
            return super.addAll(collection);
        }
        L6 l10 = (L6) collection;
        int i10 = l10.f52950c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f52950c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f52949b;
        if (i12 > iArr.length) {
            this.f52949b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(l10.f52949b, 0, this.f52949b, this.f52950c, l10.f52950c);
        this.f52950c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.cast.P6
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final L6 m(int i10) {
        if (i10 >= this.f52950c) {
            return new L6(i10 == 0 ? f52947d : Arrays.copyOf(this.f52949b, i10), this.f52950c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L6)) {
            return super.equals(obj);
        }
        L6 l10 = (L6) obj;
        if (this.f52950c != l10.f52950c) {
            return false;
        }
        int[] iArr = l10.f52949b;
        for (int i10 = 0; i10 < this.f52950c; i10++) {
            if (this.f52949b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i10) {
        n(i10);
        return this.f52949b[i10];
    }

    public final void g(int i10) {
        d();
        int i11 = this.f52950c;
        int length = this.f52949b.length;
        if (i11 == length) {
            int[] iArr = new int[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f52949b, 0, iArr, 0, this.f52950c);
            this.f52949b = iArr;
        }
        int[] iArr2 = this.f52949b;
        int i12 = this.f52950c;
        this.f52950c = i12 + 1;
        iArr2[i12] = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        n(i10);
        return Integer.valueOf(this.f52949b[i10]);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f52950c; i11++) {
            i10 = (i10 * 31) + this.f52949b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f52950c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f52949b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    public final void n(int i10) {
        if (i10 < 0 || i10 >= this.f52950c) {
            throw new IndexOutOfBoundsException(U1.a(this.f52950c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        d();
        n(i10);
        int[] iArr = this.f52949b;
        int i11 = iArr[i10];
        int i12 = this.f52950c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f52950c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f52949b;
        System.arraycopy(iArr, i11, iArr, i10, this.f52950c - i11);
        this.f52950c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        d();
        n(i10);
        int[] iArr = this.f52949b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f52950c;
    }

    public L6(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f52949b = iArr;
        this.f52950c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Integer) obj).intValue());
        return true;
    }
}
