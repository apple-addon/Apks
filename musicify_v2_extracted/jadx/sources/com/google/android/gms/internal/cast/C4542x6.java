package com.google.android.gms.internal.cast;

import J3.C1346k;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.x6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4542x6 extends AbstractC4447l6 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final double[] f53365d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f53366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53367c;

    static {
        double[] dArr = new double[0];
        f53365d = dArr;
        new C4542x6(dArr, 0, false);
    }

    public C4542x6() {
        this(f53365d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f53367c)) {
            throw new IndexOutOfBoundsException(U1.a(this.f53367c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        double[] dArr = this.f53366b;
        int length = dArr.length;
        if (i11 < length) {
            System.arraycopy(dArr, i10, dArr, i12, i11 - i10);
        } else {
            double[] dArr2 = new double[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f53366b, 0, dArr2, 0, i10);
            System.arraycopy(this.f53366b, i10, dArr2, i12, this.f53367c - i10);
            this.f53366b = dArr2;
        }
        this.f53366b[i10] = dDoubleValue;
        this.f53367c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        Charset charset = Q6.f52973a;
        collection.getClass();
        if (!(collection instanceof C4542x6)) {
            return super.addAll(collection);
        }
        C4542x6 c4542x6 = (C4542x6) collection;
        int i10 = c4542x6.f53367c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f53367c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f53366b;
        if (i12 > dArr.length) {
            this.f53366b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c4542x6.f53366b, 0, this.f53366b, this.f53367c, c4542x6.f53367c);
        this.f53367c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 >= this.f53367c) {
            throw new IndexOutOfBoundsException(U1.a(this.f53367c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4542x6)) {
            return super.equals(obj);
        }
        C4542x6 c4542x6 = (C4542x6) obj;
        if (this.f53367c != c4542x6.f53367c) {
            return false;
        }
        double[] dArr = c4542x6.f53366b;
        for (int i10 = 0; i10 < this.f53367c; i10++) {
            if (Double.doubleToLongBits(this.f53366b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        e(i10);
        return Double.valueOf(this.f53366b[i10]);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f53367c; i11++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f53366b[i11]);
            Charset charset = Q6.f52973a;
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
        int i10 = this.f53367c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f53366b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.cast.P6
    public final P6 m(int i10) {
        if (i10 >= this.f53367c) {
            return new C4542x6(i10 == 0 ? f53365d : Arrays.copyOf(this.f53366b, i10), this.f53367c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        d();
        e(i10);
        double[] dArr = this.f53366b;
        double d10 = dArr[i10];
        int i11 = this.f53367c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f53367c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f53366b;
        System.arraycopy(dArr, i11, dArr, i10, this.f53367c - i11);
        this.f53367c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        d();
        e(i10);
        double[] dArr = this.f53366b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53367c;
    }

    public C4542x6(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f53366b = dArr;
        this.f53367c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        d();
        int i10 = this.f53367c;
        int length = this.f53366b.length;
        if (i10 == length) {
            double[] dArr = new double[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f53366b, 0, dArr, 0, this.f53367c);
            this.f53366b = dArr;
        }
        double[] dArr2 = this.f53366b;
        int i11 = this.f53367c;
        this.f53367c = i11 + 1;
        dArr2[i11] = dDoubleValue;
        return true;
    }
}
