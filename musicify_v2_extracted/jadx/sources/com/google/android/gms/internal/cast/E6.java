package com.google.android.gms.internal.cast;

import J3.C1346k;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E6 extends AbstractC4447l6 implements RandomAccess, M6 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f52892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final E6 f52893e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f52894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f52895c;

    static {
        float[] fArr = new float[0];
        f52892d = fArr;
        f52893e = new E6(fArr, 0, false);
    }

    public E6() {
        this(f52892d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f52895c)) {
            throw new IndexOutOfBoundsException(U1.a(this.f52895c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        float[] fArr = this.f52894b;
        int length = fArr.length;
        if (i11 < length) {
            System.arraycopy(fArr, i10, fArr, i12, i11 - i10);
        } else {
            float[] fArr2 = new float[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f52894b, 0, fArr2, 0, i10);
            System.arraycopy(this.f52894b, i10, fArr2, i12, this.f52895c - i10);
            this.f52894b = fArr2;
        }
        this.f52894b[i10] = fFloatValue;
        this.f52895c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        Charset charset = Q6.f52973a;
        collection.getClass();
        if (!(collection instanceof E6)) {
            return super.addAll(collection);
        }
        E6 e10 = (E6) collection;
        int i10 = e10.f52895c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f52895c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f52894b;
        if (i12 > fArr.length) {
            this.f52894b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(e10.f52894b, 0, this.f52894b, this.f52895c, e10.f52895c);
        this.f52895c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 >= this.f52895c) {
            throw new IndexOutOfBoundsException(U1.a(this.f52895c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E6)) {
            return super.equals(obj);
        }
        E6 e10 = (E6) obj;
        if (this.f52895c != e10.f52895c) {
            return false;
        }
        float[] fArr = e10.f52894b;
        for (int i10 = 0; i10 < this.f52895c; i10++) {
            if (Float.floatToIntBits(this.f52894b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        e(i10);
        return Float.valueOf(this.f52894b[i10]);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f52895c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f52894b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f52895c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f52894b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.cast.P6
    public final P6 m(int i10) {
        if (i10 >= this.f52895c) {
            return new E6(i10 == 0 ? f52892d : Arrays.copyOf(this.f52894b, i10), this.f52895c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        d();
        e(i10);
        float[] fArr = this.f52894b;
        float f10 = fArr[i10];
        int i11 = this.f52895c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f52895c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f52894b;
        System.arraycopy(fArr, i11, fArr, i10, this.f52895c - i11);
        this.f52895c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        d();
        e(i10);
        float[] fArr = this.f52894b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f52895c;
    }

    public E6(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f52894b = fArr;
        this.f52895c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        d();
        int i10 = this.f52895c;
        int length = this.f52894b.length;
        if (i10 == length) {
            float[] fArr = new float[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f52894b, 0, fArr, 0, this.f52895c);
            this.f52894b = fArr;
        }
        float[] fArr2 = this.f52894b;
        int i11 = this.f52895c;
        this.f52895c = i11 + 1;
        fArr2[i11] = fFloatValue;
        return true;
    }
}
