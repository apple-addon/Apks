package com.google.crypto.tink.shaded.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17756m extends AbstractC17736c<Double> implements RandomAccess, InterfaceC17731Z {

    /* JADX INFO: renamed from: b */
    public double[] f56965b;

    /* JADX INFO: renamed from: c */
    public int f56966c;

    static {
        new C17756m(new double[0], 0).f56893a = false;
    }

    public C17756m() {
        this(new double[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        m22688d();
        if (i10 < 0 || i10 > (i11 = this.f56966c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f56966c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        double[] dArr = this.f56965b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f56965b, i10, dArr2, i10 + 1, this.f56966c - i10);
            this.f56965b = dArr2;
        }
        this.f56965b[i10] = dDoubleValue;
        this.f56966c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        m22688d();
        Charset charset = C17776y.f57012a;
        collection.getClass();
        if (!(collection instanceof C17756m)) {
            return super.addAll(collection);
        }
        C17756m c17756m = (C17756m) collection;
        int i10 = c17756m.f56966c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f56966c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f56965b;
        if (i12 > dArr.length) {
            this.f56965b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c17756m.f56965b, 0, this.f56965b, this.f56966c, c17756m.f56966c);
        this.f56966c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m22922e(double d10) {
        m22688d();
        int i10 = this.f56966c;
        double[] dArr = this.f56965b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[C2454F.m3863a(i10, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f56965b = dArr2;
        }
        double[] dArr3 = this.f56965b;
        int i11 = this.f56966c;
        this.f56966c = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17756m)) {
            return super.equals(obj);
        }
        C17756m c17756m = (C17756m) obj;
        if (this.f56966c != c17756m.f56966c) {
            return false;
        }
        double[] dArr = c17756m.f56965b;
        for (int i10 = 0; i10 < this.f56966c; i10++) {
            if (Double.doubleToLongBits(this.f56965b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m22923f(int i10) {
        if (i10 < 0 || i10 >= this.f56966c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f56966c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m22923f(i10);
        return Double.valueOf(this.f56965b[i10]);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM23013b = 1;
        for (int i10 = 0; i10 < this.f56966c; i10++) {
            iM23013b = (iM23013b * 31) + C17776y.m23013b(Double.doubleToLongBits(this.f56965b[i10]));
        }
        return iM23013b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C17776y.d
    /* JADX INFO: renamed from: k */
    public final C17776y.d mo22604k(int i10) {
        if (i10 >= this.f56966c) {
            return new C17756m(Arrays.copyOf(this.f56965b, i10), this.f56966c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m22688d();
        for (int i10 = 0; i10 < this.f56966c; i10++) {
            if (obj.equals(Double.valueOf(this.f56965b[i10]))) {
                double[] dArr = this.f56965b;
                System.arraycopy(dArr, i10 + 1, dArr, i10, (this.f56966c - i10) - 1);
                this.f56966c--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m22688d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f56965b;
        System.arraycopy(dArr, i11, dArr, i10, this.f56966c - i11);
        this.f56966c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        m22688d();
        m22923f(i10);
        double[] dArr = this.f56965b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f56966c;
    }

    public C17756m(double[] dArr, int i10) {
        this.f56965b = dArr;
        this.f56966c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m22688d();
        m22923f(i10);
        double[] dArr = this.f56965b;
        double d10 = dArr[i10];
        int i11 = this.f56966c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f56966c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m22922e(((Double) obj).doubleValue());
        return true;
    }
}
