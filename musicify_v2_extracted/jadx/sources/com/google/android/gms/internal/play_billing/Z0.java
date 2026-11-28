package com.google.android.gms.internal.play_billing;

import J3.C1346k;
import com.google.android.exoplayer2.util.Log;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z0 extends L0 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final double[] f54061d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f54062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54063c;

    static {
        double[] dArr = new double[0];
        f54061d = dArr;
        new Z0(dArr, 0, false);
    }

    public Z0() {
        this(f54061d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f54063c)) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f54063c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        double[] dArr = this.f54062b;
        int length = dArr.length;
        if (i11 < length) {
            System.arraycopy(dArr, i10, dArr, i12, i11 - i10);
        } else {
            double[] dArr2 = new double[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54062b, 0, dArr2, 0, i10);
            System.arraycopy(this.f54062b, i10, dArr2, i12, this.f54063c - i10);
            this.f54062b = dArr2;
        }
        this.f54062b[i10] = dDoubleValue;
        this.f54063c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        collection.getClass();
        if (!(collection instanceof Z0)) {
            return super.addAll(collection);
        }
        Z0 z10 = (Z0) collection;
        int i10 = z10.f54063c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f54063c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f54062b;
        if (i12 > dArr.length) {
            this.f54062b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(z10.f54062b, 0, this.f54062b, this.f54063c, z10.f54063c);
        this.f54063c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(double d10) {
        a();
        int i10 = this.f54063c;
        int length = this.f54062b.length;
        if (i10 == length) {
            double[] dArr = new double[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54062b, 0, dArr, 0, this.f54063c);
            this.f54062b = dArr;
        }
        double[] dArr2 = this.f54062b;
        int i11 = this.f54063c;
        this.f54063c = i11 + 1;
        dArr2[i11] = d10;
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 >= this.f54063c) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f54063c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z0)) {
            return super.equals(obj);
        }
        Z0 z10 = (Z0) obj;
        if (this.f54063c != z10.f54063c) {
            return false;
        }
        double[] dArr = z10.f54062b;
        for (int i10 = 0; i10 < this.f54063c; i10++) {
            if (Double.doubleToLongBits(this.f54062b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        e(i10);
        return Double.valueOf(this.f54062b[i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f54063c; i11++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f54062b[i11]);
            byte[] bArr = C4825v1.f54174a;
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
        int i10 = this.f54063c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f54062b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4821u1
    public final /* bridge */ /* synthetic */ InterfaceC4821u1 p(int i10) {
        if (i10 >= this.f54063c) {
            return new Z0(i10 == 0 ? f54061d : Arrays.copyOf(this.f54062b, i10), this.f54063c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        e(i10);
        double[] dArr = this.f54062b;
        double d10 = dArr[i10];
        int i11 = this.f54063c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f54063c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f54062b;
        System.arraycopy(dArr, i11, dArr, i10, this.f54063c - i11);
        this.f54063c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        e(i10);
        double[] dArr = this.f54062b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54063c;
    }

    public Z0(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f54062b = dArr;
        this.f54063c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Double) obj).doubleValue());
        return true;
    }
}
