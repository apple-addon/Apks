package com.google.android.gms.internal.cast;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2507k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.E6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16530E6 extends AbstractC16804l6 implements RandomAccess, InterfaceC16594M6 {

    /* JADX INFO: renamed from: d */
    public static final float[] f54328d;

    /* JADX INFO: renamed from: e */
    public static final C16530E6 f54329e;

    /* JADX INFO: renamed from: b */
    public float[] f54330b;

    /* JADX INFO: renamed from: c */
    public int f54331c;

    static {
        float[] fArr = new float[0];
        f54328d = fArr;
        f54329e = new C16530E6(fArr, 0, false);
    }

    public C16530E6() {
        this(f54328d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        m20596d();
        if (i10 < 0 || i10 > (i11 = this.f54331c)) {
            throw new IndexOutOfBoundsException(C16652U1.m20461a(this.f54331c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        float[] fArr = this.f54330b;
        int length = fArr.length;
        if (i11 < length) {
            System.arraycopy(fArr, i10, fArr, i12, i11 - i10);
        } else {
            float[] fArr2 = new float[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54330b, 0, fArr2, 0, i10);
            System.arraycopy(this.f54330b, i10, fArr2, i12, this.f54331c - i10);
            this.f54330b = fArr2;
        }
        this.f54330b[i10] = fFloatValue;
        this.f54331c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m20596d();
        Charset charset = C16626Q6.f54409a;
        collection.getClass();
        if (!(collection instanceof C16530E6)) {
            return super.addAll(collection);
        }
        C16530E6 c16530e6 = (C16530E6) collection;
        int i10 = c16530e6.f54331c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f54331c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f54330b;
        if (i12 > fArr.length) {
            this.f54330b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c16530e6.f54330b, 0, this.f54330b, this.f54331c, c16530e6.f54331c);
        this.f54331c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m20383e(int i10) {
        if (i10 < 0 || i10 >= this.f54331c) {
            throw new IndexOutOfBoundsException(C16652U1.m20461a(this.f54331c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16530E6)) {
            return super.equals(obj);
        }
        C16530E6 c16530e6 = (C16530E6) obj;
        if (this.f54331c != c16530e6.f54331c) {
            return false;
        }
        float[] fArr = c16530e6.f54330b;
        for (int i10 = 0; i10 < this.f54331c; i10++) {
            if (Float.floatToIntBits(this.f54330b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m20383e(i10);
        return Float.valueOf(this.f54330b[i10]);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f54331c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f54330b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f54331c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f54330b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16618P6
    /* JADX INFO: renamed from: m */
    public final InterfaceC16618P6 mo20384m(int i10) {
        if (i10 >= this.f54331c) {
            return new C16530E6(i10 == 0 ? f54328d : Arrays.copyOf(this.f54330b, i10), this.f54331c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m20596d();
        m20383e(i10);
        float[] fArr = this.f54330b;
        float f10 = fArr[i10];
        int i11 = this.f54331c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f54331c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m20596d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f54330b;
        System.arraycopy(fArr, i11, fArr, i10, this.f54331c - i11);
        this.f54331c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        m20596d();
        m20383e(i10);
        float[] fArr = this.f54330b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54331c;
    }

    public C16530E6(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f54330b = fArr;
        this.f54331c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        m20596d();
        int i10 = this.f54331c;
        int length = this.f54330b.length;
        if (i10 == length) {
            float[] fArr = new float[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54330b, 0, fArr, 0, this.f54331c);
            this.f54330b = fArr;
        }
        float[] fArr2 = this.f54330b;
        int i11 = this.f54331c;
        this.f54331c = i11 + 1;
        fArr2[i11] = fFloatValue;
        return true;
    }
}
