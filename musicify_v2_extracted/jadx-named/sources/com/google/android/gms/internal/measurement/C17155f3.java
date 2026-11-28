package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2507k;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17155f3 extends AbstractC17058S2<Double> implements InterfaceC17124b4, RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final double[] f55184d;

    /* JADX INFO: renamed from: b */
    public double[] f55185b;

    /* JADX INFO: renamed from: c */
    public int f55186c;

    static {
        double[] dArr = new double[0];
        f55184d = dArr;
        new C17155f3(dArr, 0, false);
    }

    public C17155f3() {
        this(f55184d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        m21285a();
        if (i10 < 0 || i10 > (i11 = this.f55186c)) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55186c, "Index:", ", Size:"));
        }
        double[] dArr = this.f55185b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[C2507k.m4006a(dArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f55185b, 0, dArr2, 0, i10);
            System.arraycopy(this.f55185b, i10, dArr2, i10 + 1, this.f55186c - i10);
            this.f55185b = dArr2;
        }
        this.f55185b[i10] = dDoubleValue;
        this.f55186c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        m21285a();
        Charset charset = C17268v3.f55346a;
        collection.getClass();
        if (!(collection instanceof C17155f3)) {
            return super.addAll(collection);
        }
        C17155f3 c17155f3 = (C17155f3) collection;
        int i10 = c17155f3.f55186c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55186c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f55185b;
        if (i12 > dArr.length) {
            this.f55185b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c17155f3.f55185b, 0, this.f55185b, this.f55186c, c17155f3.f55186c);
        this.f55186c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m21445d(double d10) {
        m21285a();
        int i10 = this.f55186c;
        double[] dArr = this.f55185b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[C2507k.m4006a(dArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f55185b, 0, dArr2, 0, this.f55186c);
            this.f55185b = dArr2;
        }
        double[] dArr3 = this.f55185b;
        int i11 = this.f55186c;
        this.f55186c = i11 + 1;
        dArr3[i11] = d10;
    }

    /* JADX INFO: renamed from: e */
    public final void m21446e(int i10) {
        if (i10 < 0 || i10 >= this.f55186c) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55186c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17155f3)) {
            return super.equals(obj);
        }
        C17155f3 c17155f3 = (C17155f3) obj;
        if (this.f55186c != c17155f3.f55186c) {
            return false;
        }
        double[] dArr = c17155f3.f55185b;
        for (int i10 = 0; i10 < this.f55186c; i10++) {
            if (Double.doubleToLongBits(this.f55185b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m21446e(i10);
        return Double.valueOf(this.f55185b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM21732a = 1;
        for (int i10 = 0; i10 < this.f55186c; i10++) {
            iM21732a = (iM21732a * 31) + C17268v3.m21732a(Double.doubleToLongBits(this.f55185b[i10]));
        }
        return iM21732a;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i10 = this.f55186c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f55185b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC16948C3
    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC16948C3 mo20759l(int i10) {
        if (i10 >= this.f55186c) {
            return new C17155f3(i10 == 0 ? f55184d : Arrays.copyOf(this.f55185b, i10), this.f55186c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i10) {
        m21285a();
        m21446e(i10);
        double[] dArr = this.f55185b;
        double d10 = dArr[i10];
        int i11 = this.f55186c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f55186c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m21285a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f55185b;
        System.arraycopy(dArr, i11, dArr, i10, this.f55186c - i11);
        this.f55186c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        m21285a();
        m21446e(i10);
        double[] dArr = this.f55185b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55186c;
    }

    public C17155f3(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f55185b = dArr;
        this.f55186c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m21445d(((Double) obj).doubleValue());
        return true;
    }
}
