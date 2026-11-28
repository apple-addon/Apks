package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2507k;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17275w3 extends AbstractC17058S2<Integer> implements InterfaceC16934A3, InterfaceC17124b4, RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final int[] f55358d;

    /* JADX INFO: renamed from: e */
    public static final C17275w3 f55359e;

    /* JADX INFO: renamed from: b */
    public int[] f55360b;

    /* JADX INFO: renamed from: c */
    public int f55361c;

    static {
        int[] iArr = new int[0];
        f55358d = iArr;
        f55359e = new C17275w3(iArr, 0, false);
    }

    public C17275w3() {
        this(f55358d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        m21285a();
        if (i10 < 0 || i10 > (i11 = this.f55361c)) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55361c, "Index:", ", Size:"));
        }
        int[] iArr = this.f55360b;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
        } else {
            int[] iArr2 = new int[C2507k.m4006a(iArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f55360b, 0, iArr2, 0, i10);
            System.arraycopy(this.f55360b, i10, iArr2, i10 + 1, this.f55361c - i10);
            this.f55360b = iArr2;
        }
        this.f55360b[i10] = iIntValue;
        this.f55361c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        m21285a();
        Charset charset = C17268v3.f55346a;
        collection.getClass();
        if (!(collection instanceof C17275w3)) {
            return super.addAll(collection);
        }
        C17275w3 c17275w3 = (C17275w3) collection;
        int i10 = c17275w3.f55361c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55361c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f55360b;
        if (i12 > iArr.length) {
            this.f55360b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c17275w3.f55360b, 0, this.f55360b, this.f55361c, c17275w3.f55361c);
        this.f55361c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final int m21743d(int i10) {
        m21746g(i10);
        return this.f55360b[i10];
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC16948C3
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final C17275w3 mo20759l(int i10) {
        if (i10 >= this.f55361c) {
            return new C17275w3(i10 == 0 ? f55358d : Arrays.copyOf(this.f55360b, i10), this.f55361c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17275w3)) {
            return super.equals(obj);
        }
        C17275w3 c17275w3 = (C17275w3) obj;
        if (this.f55361c != c17275w3.f55361c) {
            return false;
        }
        int[] iArr = c17275w3.f55360b;
        for (int i10 = 0; i10 < this.f55361c; i10++) {
            if (this.f55360b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m21745f(int i10) {
        m21285a();
        int i11 = this.f55361c;
        int[] iArr = this.f55360b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[C2507k.m4006a(iArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f55360b, 0, iArr2, 0, this.f55361c);
            this.f55360b = iArr2;
        }
        int[] iArr3 = this.f55360b;
        int i12 = this.f55361c;
        this.f55361c = i12 + 1;
        iArr3[i12] = i10;
    }

    /* JADX INFO: renamed from: g */
    public final void m21746g(int i10) {
        if (i10 < 0 || i10 >= this.f55361c) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55361c, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        return Integer.valueOf(m21743d(i10));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f55361c; i11++) {
            i10 = (i10 * 31) + this.f55360b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f55361c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f55360b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i10) {
        m21285a();
        m21746g(i10);
        int[] iArr = this.f55360b;
        int i11 = iArr[i10];
        int i12 = this.f55361c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f55361c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m21285a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f55360b;
        System.arraycopy(iArr, i11, iArr, i10, this.f55361c - i11);
        this.f55361c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m21285a();
        m21746g(i10);
        int[] iArr = this.f55360b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55361c;
    }

    public C17275w3(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f55360b = iArr;
        this.f55361c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m21745f(((Integer) obj).intValue());
        return true;
    }
}
