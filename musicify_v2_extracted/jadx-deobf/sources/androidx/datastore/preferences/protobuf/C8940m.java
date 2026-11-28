package androidx.datastore.preferences.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8940m extends AbstractC8920c<Double> implements RandomAccess, InterfaceC8917a0 {

    /* JADX INFO: renamed from: b */
    public double[] f31182b;

    /* JADX INFO: renamed from: c */
    public int f31183c;

    static {
        new C8940m(new double[0], 0, false);
    }

    public C8940m() {
        this(new double[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        m11805d();
        if (i10 < 0 || i10 > (i11 = this.f31183c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31183c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        double[] dArr = this.f31182b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f31182b, i10, dArr2, i10 + 1, this.f31183c - i10);
            this.f31182b = dArr2;
        }
        this.f31182b[i10] = dDoubleValue;
        this.f31183c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        m11805d();
        Charset charset = C8959y.f31224a;
        collection.getClass();
        if (!(collection instanceof C8940m)) {
            return super.addAll(collection);
        }
        C8940m c8940m = (C8940m) collection;
        int i10 = c8940m.f31183c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f31183c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f31182b;
        if (i12 > dArr.length) {
            this.f31182b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c8940m.f31182b, 0, this.f31182b, this.f31183c, c8940m.f31183c);
        this.f31183c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m11997e(double d10) {
        m11805d();
        int i10 = this.f31183c;
        double[] dArr = this.f31182b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[C2454F.m3863a(i10, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f31182b = dArr2;
        }
        double[] dArr3 = this.f31182b;
        int i11 = this.f31183c;
        this.f31183c = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8940m)) {
            return super.equals(obj);
        }
        C8940m c8940m = (C8940m) obj;
        if (this.f31183c != c8940m.f31183c) {
            return false;
        }
        double[] dArr = c8940m.f31182b;
        for (int i10 = 0; i10 < this.f31183c; i10++) {
            if (Double.doubleToLongBits(this.f31182b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m11998f(int i10) {
        if (i10 < 0 || i10 >= this.f31183c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31183c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m11998f(i10);
        return Double.valueOf(this.f31182b[i10]);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM12083b = 1;
        for (int i10 = 0; i10 < this.f31183c; i10++) {
            iM12083b = (iM12083b * 31) + C8959y.m12083b(Double.doubleToLongBits(this.f31182b[i10]));
        }
        return iM12083b;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i10 = this.f31183c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f31182b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.C8959y.c
    /* JADX INFO: renamed from: k */
    public final C8959y.c mo11733k(int i10) {
        if (i10 >= this.f31183c) {
            return new C8940m(Arrays.copyOf(this.f31182b, i10), this.f31183c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m11805d();
        m11998f(i10);
        double[] dArr = this.f31182b;
        double d10 = dArr[i10];
        int i11 = this.f31183c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f31183c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m11805d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f31182b;
        System.arraycopy(dArr, i11, dArr, i10, this.f31183c - i11);
        this.f31183c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        m11805d();
        m11998f(i10);
        double[] dArr = this.f31182b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31183c;
    }

    public C8940m(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f31182b = dArr;
        this.f31183c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m11997e(((Double) obj).doubleValue());
        return true;
    }
}
