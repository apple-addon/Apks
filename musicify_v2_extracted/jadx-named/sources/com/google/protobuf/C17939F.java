package com.google.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.google.protobuf.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17939F extends AbstractC17981d<Float> implements C17949K.f, RandomAccess, InterfaceC18014t0 {

    /* JADX INFO: renamed from: d */
    public static final C17939F f57148d;

    /* JADX INFO: renamed from: b */
    public float[] f57149b;

    /* JADX INFO: renamed from: c */
    public int f57150c;

    static {
        C17939F c17939f = new C17939F(new float[0], 0);
        f57148d = c17939f;
        c17939f.f57326a = false;
    }

    public C17939F() {
        this(new float[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        m23429d();
        if (i10 < 0 || i10 > (i11 = this.f57150c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f57150c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        float[] fArr = this.f57149b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f57149b, i10, fArr2, i10 + 1, this.f57150c - i10);
            this.f57149b = fArr2;
        }
        this.f57149b[i10] = fFloatValue;
        this.f57150c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        m23429d();
        Charset charset = C17949K.f57250a;
        collection.getClass();
        if (!(collection instanceof C17939F)) {
            return super.addAll(collection);
        }
        C17939F c17939f = (C17939F) collection;
        int i10 = c17939f.f57150c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f57150c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f57149b;
        if (i12 > fArr.length) {
            this.f57149b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c17939f.f57149b, 0, this.f57149b, this.f57150c, c17939f.f57150c);
        this.f57150c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m23216e(float f10) {
        m23429d();
        int i10 = this.f57150c;
        float[] fArr = this.f57149b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[C2454F.m3863a(i10, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f57149b = fArr2;
        }
        float[] fArr3 = this.f57149b;
        int i11 = this.f57150c;
        this.f57150c = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17939F)) {
            return super.equals(obj);
        }
        C17939F c17939f = (C17939F) obj;
        if (this.f57150c != c17939f.f57150c) {
            return false;
        }
        float[] fArr = c17939f.f57149b;
        for (int i10 = 0; i10 < this.f57150c; i10++) {
            if (Float.floatToIntBits(this.f57149b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m23217f(int i10) {
        if (i10 < 0 || i10 >= this.f57150c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f57150c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m23217f(i10);
        return Float.valueOf(this.f57149b[i10]);
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f57150c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f57149b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f57150c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f57149b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.C17949K.j
    /* JADX INFO: renamed from: k */
    public final C17949K.j<Float> mo23218k(int i10) {
        if (i10 >= this.f57150c) {
            return new C17939F(Arrays.copyOf(this.f57149b, i10), this.f57150c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m23429d();
        m23217f(i10);
        float[] fArr = this.f57149b;
        float f10 = fArr[i10];
        int i11 = this.f57150c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f57150c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m23429d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f57149b;
        System.arraycopy(fArr, i11, fArr, i10, this.f57150c - i11);
        this.f57150c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        m23429d();
        m23217f(i10);
        float[] fArr = this.f57149b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f57150c;
    }

    public C17939F(float[] fArr, int i10) {
        this.f57149b = fArr;
        this.f57150c = i10;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m23216e(((Float) obj).floatValue());
        return true;
    }
}
