package com.google.android.gms.internal.measurement;

import J3.C1346k;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4716w3 extends S2<Integer> implements A3, InterfaceC4571b4, RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f53913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4716w3 f53914e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f53915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53916c;

    static {
        int[] iArr = new int[0];
        f53913d = iArr;
        f53914e = new C4716w3(iArr, 0, false);
    }

    public C4716w3() {
        this(f53913d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f53916c)) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f53916c, "Index:", ", Size:"));
        }
        int[] iArr = this.f53915b;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
        } else {
            int[] iArr2 = new int[C1346k.a(iArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f53915b, 0, iArr2, 0, i10);
            System.arraycopy(this.f53915b, i10, iArr2, i10 + 1, this.f53916c - i10);
            this.f53915b = iArr2;
        }
        this.f53915b[i10] = iIntValue;
        this.f53916c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        a();
        Charset charset = C4709v3.f53901a;
        collection.getClass();
        if (!(collection instanceof C4716w3)) {
            return super.addAll(collection);
        }
        C4716w3 c4716w3 = (C4716w3) collection;
        int i10 = c4716w3.f53916c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f53916c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f53915b;
        if (i12 > iArr.length) {
            this.f53915b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c4716w3.f53915b, 0, this.f53915b, this.f53916c, c4716w3.f53916c);
        this.f53916c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i10) {
        g(i10);
        return this.f53915b[i10];
    }

    @Override // com.google.android.gms.internal.measurement.C3
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final C4716w3 l(int i10) {
        if (i10 >= this.f53916c) {
            return new C4716w3(i10 == 0 ? f53913d : Arrays.copyOf(this.f53915b, i10), this.f53916c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4716w3)) {
            return super.equals(obj);
        }
        C4716w3 c4716w3 = (C4716w3) obj;
        if (this.f53916c != c4716w3.f53916c) {
            return false;
        }
        int[] iArr = c4716w3.f53915b;
        for (int i10 = 0; i10 < this.f53916c; i10++) {
            if (this.f53915b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        a();
        int i11 = this.f53916c;
        int[] iArr = this.f53915b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[C1346k.a(iArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f53915b, 0, iArr2, 0, this.f53916c);
            this.f53915b = iArr2;
        }
        int[] iArr3 = this.f53915b;
        int i12 = this.f53916c;
        this.f53916c = i12 + 1;
        iArr3[i12] = i10;
    }

    public final void g(int i10) {
        if (i10 < 0 || i10 >= this.f53916c) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f53916c, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        return Integer.valueOf(d(i10));
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f53916c; i11++) {
            i10 = (i10 * 31) + this.f53915b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f53916c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f53915b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i10) {
        a();
        g(i10);
        int[] iArr = this.f53915b;
        int i11 = iArr[i10];
        int i12 = this.f53916c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f53916c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f53915b;
        System.arraycopy(iArr, i11, iArr, i10, this.f53916c - i11);
        this.f53916c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        g(i10);
        int[] iArr = this.f53915b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53916c;
    }

    public C4716w3(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f53915b = iArr;
        this.f53916c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        f(((Integer) obj).intValue());
        return true;
    }
}
