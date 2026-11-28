package com.google.android.gms.internal.play_billing;

import J3.C1346k;
import com.google.android.exoplayer2.util.Log;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4806q1 extends L0 implements RandomAccess, InterfaceC4817t1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f54158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4806q1 f54159e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f54160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54161c;

    static {
        int[] iArr = new int[0];
        f54158d = iArr;
        f54159e = new C4806q1(iArr, 0, false);
    }

    public C4806q1() {
        this(f54158d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f54161c)) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f54161c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        int[] iArr = this.f54160b;
        int length = iArr.length;
        if (i11 < length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54160b, 0, iArr2, 0, i10);
            System.arraycopy(this.f54160b, i10, iArr2, i12, this.f54161c - i10);
            this.f54160b = iArr2;
        }
        this.f54160b[i10] = iIntValue;
        this.f54161c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        collection.getClass();
        if (!(collection instanceof C4806q1)) {
            return super.addAll(collection);
        }
        C4806q1 c4806q1 = (C4806q1) collection;
        int i10 = c4806q1.f54161c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f54161c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f54160b;
        if (i12 > iArr.length) {
            this.f54160b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c4806q1.f54160b, 0, this.f54160b, this.f54161c, c4806q1.f54161c);
        this.f54161c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i10) {
        g(i10);
        return this.f54160b[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4821u1
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final C4806q1 p(int i10) {
        if (i10 >= this.f54161c) {
            return new C4806q1(i10 == 0 ? f54158d : Arrays.copyOf(this.f54160b, i10), this.f54161c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4806q1)) {
            return super.equals(obj);
        }
        C4806q1 c4806q1 = (C4806q1) obj;
        if (this.f54161c != c4806q1.f54161c) {
            return false;
        }
        int[] iArr = c4806q1.f54160b;
        for (int i10 = 0; i10 < this.f54161c; i10++) {
            if (this.f54160b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        a();
        int i11 = this.f54161c;
        int length = this.f54160b.length;
        if (i11 == length) {
            int[] iArr = new int[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54160b, 0, iArr, 0, this.f54161c);
            this.f54160b = iArr;
        }
        int[] iArr2 = this.f54160b;
        int i12 = this.f54161c;
        this.f54161c = i12 + 1;
        iArr2[i12] = i10;
    }

    public final void g(int i10) {
        if (i10 < 0 || i10 >= this.f54161c) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f54161c, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        g(i10);
        return Integer.valueOf(this.f54160b[i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f54161c; i11++) {
            i10 = (i10 * 31) + this.f54160b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f54161c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f54160b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        g(i10);
        int[] iArr = this.f54160b;
        int i11 = iArr[i10];
        int i12 = this.f54161c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f54161c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f54160b;
        System.arraycopy(iArr, i11, iArr, i10, this.f54161c - i11);
        this.f54161c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        g(i10);
        int[] iArr = this.f54160b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54161c;
    }

    public C4806q1(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f54160b = iArr;
        this.f54161c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        f(((Integer) obj).intValue());
        return true;
    }
}
