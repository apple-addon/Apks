package com.google.android.gms.internal.play_billing;

import com.google.android.exoplayer2.util.Log;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2507k;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17484q1 extends AbstractC17344L0 implements RandomAccess, InterfaceC17498t1 {

    /* JADX INFO: renamed from: d */
    public static final int[] f55603d;

    /* JADX INFO: renamed from: e */
    public static final C17484q1 f55604e;

    /* JADX INFO: renamed from: b */
    public int[] f55605b;

    /* JADX INFO: renamed from: c */
    public int f55606c;

    static {
        int[] iArr = new int[0];
        f55603d = iArr;
        f55604e = new C17484q1(iArr, 0, false);
    }

    public C17484q1() {
        this(f55603d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        m21844a();
        if (i10 < 0 || i10 > (i11 = this.f55606c)) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55606c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        int[] iArr = this.f55605b;
        int length = iArr.length;
        if (i11 < length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f55605b, 0, iArr2, 0, i10);
            System.arraycopy(this.f55605b, i10, iArr2, i12, this.f55606c - i10);
            this.f55605b = iArr2;
        }
        this.f55605b[i10] = iIntValue;
        this.f55606c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m21844a();
        collection.getClass();
        if (!(collection instanceof C17484q1)) {
            return super.addAll(collection);
        }
        C17484q1 c17484q1 = (C17484q1) collection;
        int i10 = c17484q1.f55606c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55606c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f55605b;
        if (i12 > iArr.length) {
            this.f55605b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c17484q1.f55605b, 0, this.f55605b, this.f55606c, c17484q1.f55606c);
        this.f55606c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final int m22139d(int i10) {
        m22142g(i10);
        return this.f55605b[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17502u1
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final C17484q1 mo21819p(int i10) {
        if (i10 >= this.f55606c) {
            return new C17484q1(i10 == 0 ? f55603d : Arrays.copyOf(this.f55605b, i10), this.f55606c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17484q1)) {
            return super.equals(obj);
        }
        C17484q1 c17484q1 = (C17484q1) obj;
        if (this.f55606c != c17484q1.f55606c) {
            return false;
        }
        int[] iArr = c17484q1.f55605b;
        for (int i10 = 0; i10 < this.f55606c; i10++) {
            if (this.f55605b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m22141f(int i10) {
        m21844a();
        int i11 = this.f55606c;
        int length = this.f55605b.length;
        if (i11 == length) {
            int[] iArr = new int[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f55605b, 0, iArr, 0, this.f55606c);
            this.f55605b = iArr;
        }
        int[] iArr2 = this.f55605b;
        int i12 = this.f55606c;
        this.f55606c = i12 + 1;
        iArr2[i12] = i10;
    }

    /* JADX INFO: renamed from: g */
    public final void m22142g(int i10) {
        if (i10 < 0 || i10 >= this.f55606c) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55606c, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m22142g(i10);
        return Integer.valueOf(this.f55605b[i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f55606c; i11++) {
            i10 = (i10 * 31) + this.f55605b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f55606c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f55605b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m21844a();
        m22142g(i10);
        int[] iArr = this.f55605b;
        int i11 = iArr[i10];
        int i12 = this.f55606c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f55606c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m21844a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f55605b;
        System.arraycopy(iArr, i11, iArr, i10, this.f55606c - i11);
        this.f55606c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m21844a();
        m22142g(i10);
        int[] iArr = this.f55605b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55606c;
    }

    public C17484q1(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f55605b = iArr;
        this.f55606c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m22141f(((Integer) obj).intValue());
        return true;
    }
}
