package com.google.protobuf;

import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends AbstractC4882d<Double> implements K.b, RandomAccess, InterfaceC4914t0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f56452d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f56453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f56454c;

    static {
        r rVar = new r(new double[0], 0);
        f56452d = rVar;
        rVar.f55848a = false;
    }

    public r() {
        this(new double[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f56454c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f56454c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        double[] dArr = this.f56453b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f56453b, i10, dArr2, i10 + 1, this.f56454c - i10);
            this.f56453b = dArr2;
        }
        this.f56453b[i10] = dDoubleValue;
        this.f56454c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        d();
        Charset charset = K.f55772a;
        collection.getClass();
        if (!(collection instanceof r)) {
            return super.addAll(collection);
        }
        r rVar = (r) collection;
        int i10 = rVar.f56454c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f56454c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f56453b;
        if (i12 > dArr.length) {
            this.f56453b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(rVar.f56453b, 0, this.f56453b, this.f56454c, rVar.f56454c);
        this.f56454c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(double d10) {
        d();
        int i10 = this.f56454c;
        double[] dArr = this.f56453b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[J3.F.a(i10, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f56453b = dArr2;
        }
        double[] dArr3 = this.f56453b;
        int i11 = this.f56454c;
        this.f56454c = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return super.equals(obj);
        }
        r rVar = (r) obj;
        if (this.f56454c != rVar.f56454c) {
            return false;
        }
        double[] dArr = rVar.f56453b;
        for (int i10 = 0; i10 < this.f56454c; i10++) {
            if (Double.doubleToLongBits(this.f56453b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f56454c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f56454c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        f(i10);
        return Double.valueOf(this.f56453b[i10]);
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iC = 1;
        for (int i10 = 0; i10 < this.f56454c; i10++) {
            iC = (iC * 31) + K.c(Double.doubleToLongBits(this.f56453b[i10]));
        }
        return iC;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i10 = this.f56454c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f56453b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.K.j
    public final K.j<Double> k(int i10) {
        if (i10 >= this.f56454c) {
            return new r(Arrays.copyOf(this.f56453b, i10), this.f56454c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        double[] dArr = this.f56453b;
        double d10 = dArr[i10];
        int i11 = this.f56454c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f56454c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f56453b;
        System.arraycopy(dArr, i11, dArr, i10, this.f56454c - i11);
        this.f56454c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        d();
        f(i10);
        double[] dArr = this.f56453b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f56454c;
    }

    public r(double[] dArr, int i10) {
        this.f56453b = dArr;
        this.f56454c = i10;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Double) obj).doubleValue());
        return true;
    }
}
