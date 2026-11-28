package com.google.android.gms.internal.cast;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2507k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.x6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16912x6 extends AbstractC16804l6 implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final double[] f54806d;

    /* JADX INFO: renamed from: b */
    public double[] f54807b;

    /* JADX INFO: renamed from: c */
    public int f54808c;

    static {
        double[] dArr = new double[0];
        f54806d = dArr;
        new C16912x6(dArr, 0, false);
    }

    public C16912x6() {
        this(f54806d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        m20596d();
        if (i10 < 0 || i10 > (i11 = this.f54808c)) {
            throw new IndexOutOfBoundsException(C16652U1.m20461a(this.f54808c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        double[] dArr = this.f54807b;
        int length = dArr.length;
        if (i11 < length) {
            System.arraycopy(dArr, i10, dArr, i12, i11 - i10);
        } else {
            double[] dArr2 = new double[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54807b, 0, dArr2, 0, i10);
            System.arraycopy(this.f54807b, i10, dArr2, i12, this.f54808c - i10);
            this.f54807b = dArr2;
        }
        this.f54807b[i10] = dDoubleValue;
        this.f54808c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m20596d();
        Charset charset = C16626Q6.f54409a;
        collection.getClass();
        if (!(collection instanceof C16912x6)) {
            return super.addAll(collection);
        }
        C16912x6 c16912x6 = (C16912x6) collection;
        int i10 = c16912x6.f54808c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f54808c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f54807b;
        if (i12 > dArr.length) {
            this.f54807b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c16912x6.f54807b, 0, this.f54807b, this.f54808c, c16912x6.f54808c);
        this.f54808c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m20720e(int i10) {
        if (i10 < 0 || i10 >= this.f54808c) {
            throw new IndexOutOfBoundsException(C16652U1.m20461a(this.f54808c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16912x6)) {
            return super.equals(obj);
        }
        C16912x6 c16912x6 = (C16912x6) obj;
        if (this.f54808c != c16912x6.f54808c) {
            return false;
        }
        double[] dArr = c16912x6.f54807b;
        for (int i10 = 0; i10 < this.f54808c; i10++) {
            if (Double.doubleToLongBits(this.f54807b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m20720e(i10);
        return Double.valueOf(this.f54807b[i10]);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f54808c; i11++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f54807b[i11]);
            Charset charset = C16626Q6.f54409a;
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
        int i10 = this.f54808c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f54807b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16618P6
    /* JADX INFO: renamed from: m */
    public final InterfaceC16618P6 mo20384m(int i10) {
        if (i10 >= this.f54808c) {
            return new C16912x6(i10 == 0 ? f54806d : Arrays.copyOf(this.f54807b, i10), this.f54808c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m20596d();
        m20720e(i10);
        double[] dArr = this.f54807b;
        double d10 = dArr[i10];
        int i11 = this.f54808c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f54808c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m20596d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f54807b;
        System.arraycopy(dArr, i11, dArr, i10, this.f54808c - i11);
        this.f54808c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        m20596d();
        m20720e(i10);
        double[] dArr = this.f54807b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54808c;
    }

    public C16912x6(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f54807b = dArr;
        this.f54808c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        m20596d();
        int i10 = this.f54808c;
        int length = this.f54807b.length;
        if (i10 == length) {
            double[] dArr = new double[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54807b, 0, dArr, 0, this.f54808c);
            this.f54807b = dArr;
        }
        double[] dArr2 = this.f54807b;
        int i11 = this.f54808c;
        this.f54808c = i11 + 1;
        dArr2[i11] = dDoubleValue;
        return true;
    }
}
