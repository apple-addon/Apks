package com.google.android.gms.internal.play_billing;

import com.google.android.exoplayer2.util.Log;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2507k;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17399Z0 extends AbstractC17344L0 implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final double[] f55506d;

    /* JADX INFO: renamed from: b */
    public double[] f55507b;

    /* JADX INFO: renamed from: c */
    public int f55508c;

    static {
        double[] dArr = new double[0];
        f55506d = dArr;
        new C17399Z0(dArr, 0, false);
    }

    public C17399Z0() {
        this(f55506d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        m21844a();
        if (i10 < 0 || i10 > (i11 = this.f55508c)) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55508c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        double[] dArr = this.f55507b;
        int length = dArr.length;
        if (i11 < length) {
            System.arraycopy(dArr, i10, dArr, i12, i11 - i10);
        } else {
            double[] dArr2 = new double[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f55507b, 0, dArr2, 0, i10);
            System.arraycopy(this.f55507b, i10, dArr2, i12, this.f55508c - i10);
            this.f55507b = dArr2;
        }
        this.f55507b[i10] = dDoubleValue;
        this.f55508c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m21844a();
        collection.getClass();
        if (!(collection instanceof C17399Z0)) {
            return super.addAll(collection);
        }
        C17399Z0 c17399z0 = (C17399Z0) collection;
        int i10 = c17399z0.f55508c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55508c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f55507b;
        if (i12 > dArr.length) {
            this.f55507b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c17399z0.f55507b, 0, this.f55507b, this.f55508c, c17399z0.f55508c);
        this.f55508c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m22017d(double d10) {
        m21844a();
        int i10 = this.f55508c;
        int length = this.f55507b.length;
        if (i10 == length) {
            double[] dArr = new double[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f55507b, 0, dArr, 0, this.f55508c);
            this.f55507b = dArr;
        }
        double[] dArr2 = this.f55507b;
        int i11 = this.f55508c;
        this.f55508c = i11 + 1;
        dArr2[i11] = d10;
    }

    /* JADX INFO: renamed from: e */
    public final void m22018e(int i10) {
        if (i10 < 0 || i10 >= this.f55508c) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55508c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17399Z0)) {
            return super.equals(obj);
        }
        C17399Z0 c17399z0 = (C17399Z0) obj;
        if (this.f55508c != c17399z0.f55508c) {
            return false;
        }
        double[] dArr = c17399z0.f55507b;
        for (int i10 = 0; i10 < this.f55508c; i10++) {
            if (Double.doubleToLongBits(this.f55507b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m22018e(i10);
        return Double.valueOf(this.f55507b[i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f55508c; i11++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f55507b[i11]);
            byte[] bArr = C17506v1.f55619a;
            i10 = (i10 * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i10 = this.f55508c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f55507b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17502u1
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ InterfaceC17502u1 mo21819p(int i10) {
        if (i10 >= this.f55508c) {
            return new C17399Z0(i10 == 0 ? f55506d : Arrays.copyOf(this.f55507b, i10), this.f55508c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m21844a();
        m22018e(i10);
        double[] dArr = this.f55507b;
        double d10 = dArr[i10];
        int i11 = this.f55508c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f55508c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m21844a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f55507b;
        System.arraycopy(dArr, i11, dArr, i10, this.f55508c - i11);
        this.f55508c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        m21844a();
        m22018e(i10);
        double[] dArr = this.f55507b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55508c;
    }

    public C17399Z0(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f55507b = dArr;
        this.f55508c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m22017d(((Double) obj).doubleValue());
        return true;
    }
}
