package com.google.android.gms.internal.measurement;

import J3.C1346k;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4598f3 extends S2<Double> implements InterfaceC4571b4, RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final double[] f53740d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f53741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53742c;

    static {
        double[] dArr = new double[0];
        f53740d = dArr;
        new C4598f3(dArr, 0, false);
    }

    public C4598f3() {
        this(f53740d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f53742c)) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f53742c, "Index:", ", Size:"));
        }
        double[] dArr = this.f53741b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[C1346k.a(dArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f53741b, 0, dArr2, 0, i10);
            System.arraycopy(this.f53741b, i10, dArr2, i10 + 1, this.f53742c - i10);
            this.f53741b = dArr2;
        }
        this.f53741b[i10] = dDoubleValue;
        this.f53742c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        a();
        Charset charset = C4709v3.f53901a;
        collection.getClass();
        if (!(collection instanceof C4598f3)) {
            return super.addAll(collection);
        }
        C4598f3 c4598f3 = (C4598f3) collection;
        int i10 = c4598f3.f53742c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f53742c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f53741b;
        if (i12 > dArr.length) {
            this.f53741b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c4598f3.f53741b, 0, this.f53741b, this.f53742c, c4598f3.f53742c);
        this.f53742c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(double d10) {
        a();
        int i10 = this.f53742c;
        double[] dArr = this.f53741b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[C1346k.a(dArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f53741b, 0, dArr2, 0, this.f53742c);
            this.f53741b = dArr2;
        }
        double[] dArr3 = this.f53741b;
        int i11 = this.f53742c;
        this.f53742c = i11 + 1;
        dArr3[i11] = d10;
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 >= this.f53742c) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f53742c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4598f3)) {
            return super.equals(obj);
        }
        C4598f3 c4598f3 = (C4598f3) obj;
        if (this.f53742c != c4598f3.f53742c) {
            return false;
        }
        double[] dArr = c4598f3.f53741b;
        for (int i10 = 0; i10 < this.f53742c; i10++) {
            if (Double.doubleToLongBits(this.f53741b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        e(i10);
        return Double.valueOf(this.f53741b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i10 = 0; i10 < this.f53742c; i10++) {
            iA = (iA * 31) + C4709v3.a(Double.doubleToLongBits(this.f53741b[i10]));
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i10 = this.f53742c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f53741b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.C3
    public final /* synthetic */ C3 l(int i10) {
        if (i10 >= this.f53742c) {
            return new C4598f3(i10 == 0 ? f53740d : Arrays.copyOf(this.f53741b, i10), this.f53742c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i10) {
        a();
        e(i10);
        double[] dArr = this.f53741b;
        double d10 = dArr[i10];
        int i11 = this.f53742c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f53742c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f53741b;
        System.arraycopy(dArr, i11, dArr, i10, this.f53742c - i11);
        this.f53742c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        e(i10);
        double[] dArr = this.f53741b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53742c;
    }

    public C4598f3(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f53741b = dArr;
        this.f53742c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        d(((Double) obj).doubleValue());
        return true;
    }
}
