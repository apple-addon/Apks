package com.google.crypto.tink.shaded.protobuf;

import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4869u extends AbstractC4852c<Float> implements RandomAccess, Z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f55530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55531c;

    static {
        new C4869u(new float[0], 0).f55419a = false;
    }

    public C4869u() {
        this(new float[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f55531c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55531c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        float[] fArr = this.f55530b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f55530b, i10, fArr2, i10 + 1, this.f55531c - i10);
            this.f55530b = fArr2;
        }
        this.f55530b[i10] = fFloatValue;
        this.f55531c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        d();
        Charset charset = C4873y.f55538a;
        collection.getClass();
        if (!(collection instanceof C4869u)) {
            return super.addAll(collection);
        }
        C4869u c4869u = (C4869u) collection;
        int i10 = c4869u.f55531c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55531c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f55530b;
        if (i12 > fArr.length) {
            this.f55530b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c4869u.f55530b, 0, this.f55530b, this.f55531c, c4869u.f55531c);
        this.f55531c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void e(float f10) {
        d();
        int i10 = this.f55531c;
        float[] fArr = this.f55530b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[J3.F.a(i10, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f55530b = fArr2;
        }
        float[] fArr3 = this.f55530b;
        int i11 = this.f55531c;
        this.f55531c = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4869u)) {
            return super.equals(obj);
        }
        C4869u c4869u = (C4869u) obj;
        if (this.f55531c != c4869u.f55531c) {
            return false;
        }
        float[] fArr = c4869u.f55530b;
        for (int i10 = 0; i10 < this.f55531c; i10++) {
            if (Float.floatToIntBits(this.f55530b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f55531c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55531c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        f(i10);
        return Float.valueOf(this.f55530b[i10]);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f55531c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f55530b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C4873y.d
    public final C4873y.d k(int i10) {
        if (i10 >= this.f55531c) {
            return new C4869u(Arrays.copyOf(this.f55530b, i10), this.f55531c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        d();
        for (int i10 = 0; i10 < this.f55531c; i10++) {
            if (obj.equals(Float.valueOf(this.f55530b[i10]))) {
                float[] fArr = this.f55530b;
                System.arraycopy(fArr, i10 + 1, fArr, i10, (this.f55531c - i10) - 1);
                this.f55531c--;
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
        float[] fArr = this.f55530b;
        System.arraycopy(fArr, i11, fArr, i10, this.f55531c - i11);
        this.f55531c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        d();
        f(i10);
        float[] fArr = this.f55530b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55531c;
    }

    public C4869u(float[] fArr, int i10) {
        this.f55530b = fArr;
        this.f55531c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        float[] fArr = this.f55530b;
        float f10 = fArr[i10];
        int i11 = this.f55531c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f55531c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Float) obj).floatValue());
        return true;
    }
}
