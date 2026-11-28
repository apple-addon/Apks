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
public final class F extends AbstractC4882d<Float> implements K.f, RandomAccess, InterfaceC4914t0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F f55671d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f55672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55673c;

    static {
        F f10 = new F(new float[0], 0);
        f55671d = f10;
        f10.f55848a = false;
    }

    public F() {
        this(new float[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f55673c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55673c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        float[] fArr = this.f55672b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f55672b, i10, fArr2, i10 + 1, this.f55673c - i10);
            this.f55672b = fArr2;
        }
        this.f55672b[i10] = fFloatValue;
        this.f55673c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        d();
        Charset charset = K.f55772a;
        collection.getClass();
        if (!(collection instanceof F)) {
            return super.addAll(collection);
        }
        F f10 = (F) collection;
        int i10 = f10.f55673c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55673c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f55672b;
        if (i12 > fArr.length) {
            this.f55672b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(f10.f55672b, 0, this.f55672b, this.f55673c, f10.f55673c);
        this.f55673c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(float f10) {
        d();
        int i10 = this.f55673c;
        float[] fArr = this.f55672b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[J3.F.a(i10, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f55672b = fArr2;
        }
        float[] fArr3 = this.f55672b;
        int i11 = this.f55673c;
        this.f55673c = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return super.equals(obj);
        }
        F f10 = (F) obj;
        if (this.f55673c != f10.f55673c) {
            return false;
        }
        float[] fArr = f10.f55672b;
        for (int i10 = 0; i10 < this.f55673c; i10++) {
            if (Float.floatToIntBits(this.f55672b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f55673c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55673c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        f(i10);
        return Float.valueOf(this.f55672b[i10]);
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f55673c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f55672b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f55673c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f55672b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.K.j
    public final K.j<Float> k(int i10) {
        if (i10 >= this.f55673c) {
            return new F(Arrays.copyOf(this.f55672b, i10), this.f55673c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        float[] fArr = this.f55672b;
        float f10 = fArr[i10];
        int i11 = this.f55673c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f55673c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f55672b;
        System.arraycopy(fArr, i11, fArr, i10, this.f55673c - i11);
        this.f55673c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        d();
        f(i10);
        float[] fArr = this.f55672b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55673c;
    }

    public F(float[] fArr, int i10) {
        this.f55672b = fArr;
        this.f55673c = i10;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Float) obj).floatValue());
        return true;
    }
}
