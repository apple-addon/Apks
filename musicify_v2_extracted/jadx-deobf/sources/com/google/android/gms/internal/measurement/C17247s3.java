package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2507k;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17247s3 extends AbstractC17058S2<Float> implements InterfaceC17124b4, RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final float[] f55320d;

    /* JADX INFO: renamed from: b */
    public float[] f55321b;

    /* JADX INFO: renamed from: c */
    public int f55322c;

    static {
        float[] fArr = new float[0];
        f55320d = fArr;
        new C17247s3(fArr, 0, false);
    }

    public C17247s3() {
        this(f55320d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        m21285a();
        if (i10 < 0 || i10 > (i11 = this.f55322c)) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55322c, "Index:", ", Size:"));
        }
        float[] fArr = this.f55321b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[C2507k.m4006a(fArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f55321b, 0, fArr2, 0, i10);
            System.arraycopy(this.f55321b, i10, fArr2, i10 + 1, this.f55322c - i10);
            this.f55321b = fArr2;
        }
        this.f55321b[i10] = fFloatValue;
        this.f55322c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        m21285a();
        Charset charset = C17268v3.f55346a;
        collection.getClass();
        if (!(collection instanceof C17247s3)) {
            return super.addAll(collection);
        }
        C17247s3 c17247s3 = (C17247s3) collection;
        int i10 = c17247s3.f55322c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55322c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f55321b;
        if (i12 > fArr.length) {
            this.f55321b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c17247s3.f55321b, 0, this.f55321b, this.f55322c, c17247s3.f55322c);
        this.f55322c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m21686d(float f10) {
        m21285a();
        int i10 = this.f55322c;
        float[] fArr = this.f55321b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[C2507k.m4006a(fArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f55321b, 0, fArr2, 0, this.f55322c);
            this.f55321b = fArr2;
        }
        float[] fArr3 = this.f55321b;
        int i11 = this.f55322c;
        this.f55322c = i11 + 1;
        fArr3[i11] = f10;
    }

    /* JADX INFO: renamed from: e */
    public final void m21687e(int i10) {
        if (i10 < 0 || i10 >= this.f55322c) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55322c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17247s3)) {
            return super.equals(obj);
        }
        C17247s3 c17247s3 = (C17247s3) obj;
        if (this.f55322c != c17247s3.f55322c) {
            return false;
        }
        float[] fArr = c17247s3.f55321b;
        for (int i10 = 0; i10 < this.f55322c; i10++) {
            if (Float.floatToIntBits(this.f55321b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m21687e(i10);
        return Float.valueOf(this.f55321b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f55322c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f55321b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f55322c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f55321b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC16948C3
    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC16948C3 mo20759l(int i10) {
        if (i10 >= this.f55322c) {
            return new C17247s3(i10 == 0 ? f55320d : Arrays.copyOf(this.f55321b, i10), this.f55322c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i10) {
        m21285a();
        m21687e(i10);
        float[] fArr = this.f55321b;
        float f10 = fArr[i10];
        int i11 = this.f55322c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f55322c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m21285a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f55321b;
        System.arraycopy(fArr, i11, fArr, i10, this.f55322c - i11);
        this.f55322c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        m21285a();
        m21687e(i10);
        float[] fArr = this.f55321b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55322c;
    }

    public C17247s3(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f55321b = fArr;
        this.f55322c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m21686d(((Float) obj).floatValue());
        return true;
    }
}
