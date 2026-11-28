package androidx.datastore.preferences.protobuf;

import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2840m extends AbstractC2830c<Double> implements RandomAccess, a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f30726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30727c;

    static {
        new C2840m(new double[0], 0, false);
    }

    public C2840m() {
        this(new double[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f30727c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f30727c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        double[] dArr = this.f30726b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f30726b, i10, dArr2, i10 + 1, this.f30727c - i10);
            this.f30726b = dArr2;
        }
        this.f30726b[i10] = dDoubleValue;
        this.f30727c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        d();
        Charset charset = C2851y.f30768a;
        collection.getClass();
        if (!(collection instanceof C2840m)) {
            return super.addAll(collection);
        }
        C2840m c2840m = (C2840m) collection;
        int i10 = c2840m.f30727c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f30727c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f30726b;
        if (i12 > dArr.length) {
            this.f30726b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c2840m.f30726b, 0, this.f30726b, this.f30727c, c2840m.f30727c);
        this.f30727c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(double d10) {
        d();
        int i10 = this.f30727c;
        double[] dArr = this.f30726b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[J3.F.a(i10, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f30726b = dArr2;
        }
        double[] dArr3 = this.f30726b;
        int i11 = this.f30727c;
        this.f30727c = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2840m)) {
            return super.equals(obj);
        }
        C2840m c2840m = (C2840m) obj;
        if (this.f30727c != c2840m.f30727c) {
            return false;
        }
        double[] dArr = c2840m.f30726b;
        for (int i10 = 0; i10 < this.f30727c; i10++) {
            if (Double.doubleToLongBits(this.f30726b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f30727c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f30727c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        f(i10);
        return Double.valueOf(this.f30726b[i10]);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i10 = 0; i10 < this.f30727c; i10++) {
            iB = (iB * 31) + C2851y.b(Double.doubleToLongBits(this.f30726b[i10]));
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i10 = this.f30727c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f30726b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.C2851y.c
    public final C2851y.c k(int i10) {
        if (i10 >= this.f30727c) {
            return new C2840m(Arrays.copyOf(this.f30726b, i10), this.f30727c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        double[] dArr = this.f30726b;
        double d10 = dArr[i10];
        int i11 = this.f30727c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f30727c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f30726b;
        System.arraycopy(dArr, i11, dArr, i10, this.f30727c - i11);
        this.f30727c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        d();
        f(i10);
        double[] dArr = this.f30726b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f30727c;
    }

    public C2840m(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f30726b = dArr;
        this.f30727c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Double) obj).doubleValue());
        return true;
    }
}
