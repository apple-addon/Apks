package androidx.glance.appwidget.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9104n extends AbstractC9082c<Double> implements RandomAccess, InterfaceC9081b0 {

    /* JADX INFO: renamed from: b */
    public double[] f31811b;

    /* JADX INFO: renamed from: c */
    public int f31812c;

    static {
        new C9104n(new double[0], 0, false);
    }

    public C9104n() {
        this(new double[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        m12472d();
        if (i10 < 0 || i10 > (i11 = this.f31812c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31812c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        double[] dArr = this.f31811b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f31811b, i10, dArr2, i10 + 1, this.f31812c - i10);
            this.f31811b = dArr2;
        }
        this.f31811b[i10] = dDoubleValue;
        this.f31812c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        m12472d();
        Charset charset = C9123z.f31854a;
        collection.getClass();
        if (!(collection instanceof C9104n)) {
            return super.addAll(collection);
        }
        C9104n c9104n = (C9104n) collection;
        int i10 = c9104n.f31812c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f31812c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f31811b;
        if (i12 > dArr.length) {
            this.f31811b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c9104n.f31811b, 0, this.f31811b, this.f31812c, c9104n.f31812c);
        this.f31812c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m12673e(double d10) {
        m12472d();
        int i10 = this.f31812c;
        double[] dArr = this.f31811b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[C2454F.m3863a(i10, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f31811b = dArr2;
        }
        double[] dArr3 = this.f31811b;
        int i11 = this.f31812c;
        this.f31812c = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9104n)) {
            return super.equals(obj);
        }
        C9104n c9104n = (C9104n) obj;
        if (this.f31812c != c9104n.f31812c) {
            return false;
        }
        double[] dArr = c9104n.f31811b;
        for (int i10 = 0; i10 < this.f31812c; i10++) {
            if (Double.doubleToLongBits(this.f31811b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m12674f(int i10) {
        if (i10 < 0 || i10 >= this.f31812c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31812c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m12674f(i10);
        return Double.valueOf(this.f31811b[i10]);
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM12765b = 1;
        for (int i10 = 0; i10 < this.f31812c; i10++) {
            iM12765b = (iM12765b * 31) + C9123z.m12765b(Double.doubleToLongBits(this.f31811b[i10]));
        }
        return iM12765b;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i10 = this.f31812c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f31811b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.glance.appwidget.protobuf.C9123z.e
    /* JADX INFO: renamed from: k */
    public final C9123z.e mo12394k(int i10) {
        if (i10 >= this.f31812c) {
            return new C9104n(Arrays.copyOf(this.f31811b, i10), this.f31812c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m12472d();
        m12674f(i10);
        double[] dArr = this.f31811b;
        double d10 = dArr[i10];
        int i11 = this.f31812c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f31812c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m12472d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f31811b;
        System.arraycopy(dArr, i11, dArr, i10, this.f31812c - i11);
        this.f31812c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        m12472d();
        m12674f(i10);
        double[] dArr = this.f31811b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31812c;
    }

    public C9104n(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f31811b = dArr;
        this.f31812c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m12673e(((Double) obj).doubleValue());
        return true;
    }
}
