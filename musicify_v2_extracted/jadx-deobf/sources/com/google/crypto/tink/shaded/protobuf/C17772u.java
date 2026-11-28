package com.google.crypto.tink.shaded.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17772u extends AbstractC17736c<Float> implements RandomAccess, InterfaceC17731Z {

    /* JADX INFO: renamed from: b */
    public float[] f57004b;

    /* JADX INFO: renamed from: c */
    public int f57005c;

    static {
        new C17772u(new float[0], 0).f56893a = false;
    }

    public C17772u() {
        this(new float[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        m22688d();
        if (i10 < 0 || i10 > (i11 = this.f57005c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f57005c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        float[] fArr = this.f57004b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f57004b, i10, fArr2, i10 + 1, this.f57005c - i10);
            this.f57004b = fArr2;
        }
        this.f57004b[i10] = fFloatValue;
        this.f57005c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        m22688d();
        Charset charset = C17776y.f57012a;
        collection.getClass();
        if (!(collection instanceof C17772u)) {
            return super.addAll(collection);
        }
        C17772u c17772u = (C17772u) collection;
        int i10 = c17772u.f57005c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f57005c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f57004b;
        if (i12 > fArr.length) {
            this.f57004b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c17772u.f57004b, 0, this.f57004b, this.f57005c, c17772u.f57005c);
        this.f57005c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m22995e(float f10) {
        m22688d();
        int i10 = this.f57005c;
        float[] fArr = this.f57004b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[C2454F.m3863a(i10, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f57004b = fArr2;
        }
        float[] fArr3 = this.f57004b;
        int i11 = this.f57005c;
        this.f57005c = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17772u)) {
            return super.equals(obj);
        }
        C17772u c17772u = (C17772u) obj;
        if (this.f57005c != c17772u.f57005c) {
            return false;
        }
        float[] fArr = c17772u.f57004b;
        for (int i10 = 0; i10 < this.f57005c; i10++) {
            if (Float.floatToIntBits(this.f57004b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m22996f(int i10) {
        if (i10 < 0 || i10 >= this.f57005c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f57005c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m22996f(i10);
        return Float.valueOf(this.f57004b[i10]);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f57005c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f57004b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C17776y.d
    /* JADX INFO: renamed from: k */
    public final C17776y.d mo22604k(int i10) {
        if (i10 >= this.f57005c) {
            return new C17772u(Arrays.copyOf(this.f57004b, i10), this.f57005c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m22688d();
        for (int i10 = 0; i10 < this.f57005c; i10++) {
            if (obj.equals(Float.valueOf(this.f57004b[i10]))) {
                float[] fArr = this.f57004b;
                System.arraycopy(fArr, i10 + 1, fArr, i10, (this.f57005c - i10) - 1);
                this.f57005c--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m22688d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f57004b;
        System.arraycopy(fArr, i11, fArr, i10, this.f57005c - i11);
        this.f57005c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        m22688d();
        m22996f(i10);
        float[] fArr = this.f57004b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f57005c;
    }

    public C17772u(float[] fArr, int i10) {
        this.f57004b = fArr;
        this.f57005c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m22688d();
        m22996f(i10);
        float[] fArr = this.f57004b;
        float f10 = fArr[i10];
        int i11 = this.f57005c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f57005c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m22995e(((Float) obj).floatValue());
        return true;
    }
}
