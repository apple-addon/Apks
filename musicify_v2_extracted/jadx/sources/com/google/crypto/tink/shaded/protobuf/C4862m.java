package com.google.crypto.tink.shaded.protobuf;

import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4862m extends AbstractC4852c<Double> implements RandomAccess, Z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f55491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55492c;

    static {
        new C4862m(new double[0], 0).f55419a = false;
    }

    public C4862m() {
        this(new double[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f55492c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55492c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        double[] dArr = this.f55491b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f55491b, i10, dArr2, i10 + 1, this.f55492c - i10);
            this.f55491b = dArr2;
        }
        this.f55491b[i10] = dDoubleValue;
        this.f55492c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        d();
        Charset charset = C4873y.f55538a;
        collection.getClass();
        if (!(collection instanceof C4862m)) {
            return super.addAll(collection);
        }
        C4862m c4862m = (C4862m) collection;
        int i10 = c4862m.f55492c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55492c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f55491b;
        if (i12 > dArr.length) {
            this.f55491b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c4862m.f55491b, 0, this.f55491b, this.f55492c, c4862m.f55492c);
        this.f55492c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void e(double d10) {
        d();
        int i10 = this.f55492c;
        double[] dArr = this.f55491b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[J3.F.a(i10, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f55491b = dArr2;
        }
        double[] dArr3 = this.f55491b;
        int i11 = this.f55492c;
        this.f55492c = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4862m)) {
            return super.equals(obj);
        }
        C4862m c4862m = (C4862m) obj;
        if (this.f55492c != c4862m.f55492c) {
            return false;
        }
        double[] dArr = c4862m.f55491b;
        for (int i10 = 0; i10 < this.f55492c; i10++) {
            if (Double.doubleToLongBits(this.f55491b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f55492c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55492c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        f(i10);
        return Double.valueOf(this.f55491b[i10]);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i10 = 0; i10 < this.f55492c; i10++) {
            iB = (iB * 31) + C4873y.b(Double.doubleToLongBits(this.f55491b[i10]));
        }
        return iB;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C4873y.d
    public final C4873y.d k(int i10) {
        if (i10 >= this.f55492c) {
            return new C4862m(Arrays.copyOf(this.f55491b, i10), this.f55492c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        d();
        for (int i10 = 0; i10 < this.f55492c; i10++) {
            if (obj.equals(Double.valueOf(this.f55491b[i10]))) {
                double[] dArr = this.f55491b;
                System.arraycopy(dArr, i10 + 1, dArr, i10, (this.f55492c - i10) - 1);
                this.f55492c--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f55491b;
        System.arraycopy(dArr, i11, dArr, i10, this.f55492c - i11);
        this.f55492c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        d();
        f(i10);
        double[] dArr = this.f55491b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55492c;
    }

    public C4862m(double[] dArr, int i10) {
        this.f55491b = dArr;
        this.f55492c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        double[] dArr = this.f55491b;
        double d10 = dArr[i10];
        int i11 = this.f55492c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f55492c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Double) obj).doubleValue());
        return true;
    }
}
