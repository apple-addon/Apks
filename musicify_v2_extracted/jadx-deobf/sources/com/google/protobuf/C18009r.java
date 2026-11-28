package com.google.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.google.protobuf.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18009r extends AbstractC17981d<Double> implements C17949K.b, RandomAccess, InterfaceC18014t0 {

    /* JADX INFO: renamed from: d */
    public static final C18009r f57949d;

    /* JADX INFO: renamed from: b */
    public double[] f57950b;

    /* JADX INFO: renamed from: c */
    public int f57951c;

    static {
        C18009r c18009r = new C18009r(new double[0], 0);
        f57949d = c18009r;
        c18009r.f57326a = false;
    }

    public C18009r() {
        this(new double[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        m23429d();
        if (i10 < 0 || i10 > (i11 = this.f57951c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f57951c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        double[] dArr = this.f57950b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f57950b, i10, dArr2, i10 + 1, this.f57951c - i10);
            this.f57950b = dArr2;
        }
        this.f57950b[i10] = dDoubleValue;
        this.f57951c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        m23429d();
        Charset charset = C17949K.f57250a;
        collection.getClass();
        if (!(collection instanceof C18009r)) {
            return super.addAll(collection);
        }
        C18009r c18009r = (C18009r) collection;
        int i10 = c18009r.f57951c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f57951c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f57950b;
        if (i12 > dArr.length) {
            this.f57950b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c18009r.f57950b, 0, this.f57950b, this.f57951c, c18009r.f57951c);
        this.f57951c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m23979e(double d10) {
        m23429d();
        int i10 = this.f57951c;
        double[] dArr = this.f57950b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[C2454F.m3863a(i10, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f57950b = dArr2;
        }
        double[] dArr3 = this.f57950b;
        int i11 = this.f57951c;
        this.f57951c = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18009r)) {
            return super.equals(obj);
        }
        C18009r c18009r = (C18009r) obj;
        if (this.f57951c != c18009r.f57951c) {
            return false;
        }
        double[] dArr = c18009r.f57950b;
        for (int i10 = 0; i10 < this.f57951c; i10++) {
            if (Double.doubleToLongBits(this.f57950b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m23980f(int i10) {
        if (i10 < 0 || i10 >= this.f57951c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f57951c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m23980f(i10);
        return Double.valueOf(this.f57950b[i10]);
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM23278c = 1;
        for (int i10 = 0; i10 < this.f57951c; i10++) {
            iM23278c = (iM23278c * 31) + C17949K.m23278c(Double.doubleToLongBits(this.f57950b[i10]));
        }
        return iM23278c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i10 = this.f57951c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f57950b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.C17949K.j
    /* JADX INFO: renamed from: k */
    public final C17949K.j<Double> mo23218k(int i10) {
        if (i10 >= this.f57951c) {
            return new C18009r(Arrays.copyOf(this.f57950b, i10), this.f57951c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m23429d();
        m23980f(i10);
        double[] dArr = this.f57950b;
        double d10 = dArr[i10];
        int i11 = this.f57951c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f57951c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m23429d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f57950b;
        System.arraycopy(dArr, i11, dArr, i10, this.f57951c - i11);
        this.f57951c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        m23429d();
        m23980f(i10);
        double[] dArr = this.f57950b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f57951c;
    }

    public C18009r(double[] dArr, int i10) {
        this.f57950b = dArr;
        this.f57951c = i10;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m23979e(((Double) obj).doubleValue());
        return true;
    }
}
