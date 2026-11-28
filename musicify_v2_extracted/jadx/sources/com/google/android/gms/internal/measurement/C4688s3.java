package com.google.android.gms.internal.measurement;

import J3.C1346k;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4688s3 extends S2<Float> implements InterfaceC4571b4, RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f53875d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f53876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53877c;

    static {
        float[] fArr = new float[0];
        f53875d = fArr;
        new C4688s3(fArr, 0, false);
    }

    public C4688s3() {
        this(f53875d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f53877c)) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f53877c, "Index:", ", Size:"));
        }
        float[] fArr = this.f53876b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[C1346k.a(fArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f53876b, 0, fArr2, 0, i10);
            System.arraycopy(this.f53876b, i10, fArr2, i10 + 1, this.f53877c - i10);
            this.f53876b = fArr2;
        }
        this.f53876b[i10] = fFloatValue;
        this.f53877c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        a();
        Charset charset = C4709v3.f53901a;
        collection.getClass();
        if (!(collection instanceof C4688s3)) {
            return super.addAll(collection);
        }
        C4688s3 c4688s3 = (C4688s3) collection;
        int i10 = c4688s3.f53877c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f53877c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f53876b;
        if (i12 > fArr.length) {
            this.f53876b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c4688s3.f53876b, 0, this.f53876b, this.f53877c, c4688s3.f53877c);
        this.f53877c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(float f10) {
        a();
        int i10 = this.f53877c;
        float[] fArr = this.f53876b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[C1346k.a(fArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f53876b, 0, fArr2, 0, this.f53877c);
            this.f53876b = fArr2;
        }
        float[] fArr3 = this.f53876b;
        int i11 = this.f53877c;
        this.f53877c = i11 + 1;
        fArr3[i11] = f10;
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 >= this.f53877c) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f53877c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4688s3)) {
            return super.equals(obj);
        }
        C4688s3 c4688s3 = (C4688s3) obj;
        if (this.f53877c != c4688s3.f53877c) {
            return false;
        }
        float[] fArr = c4688s3.f53876b;
        for (int i10 = 0; i10 < this.f53877c; i10++) {
            if (Float.floatToIntBits(this.f53876b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        e(i10);
        return Float.valueOf(this.f53876b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f53877c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f53876b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f53877c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f53876b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.C3
    public final /* synthetic */ C3 l(int i10) {
        if (i10 >= this.f53877c) {
            return new C4688s3(i10 == 0 ? f53875d : Arrays.copyOf(this.f53876b, i10), this.f53877c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i10) {
        a();
        e(i10);
        float[] fArr = this.f53876b;
        float f10 = fArr[i10];
        int i11 = this.f53877c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f53877c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f53876b;
        System.arraycopy(fArr, i11, fArr, i10, this.f53877c - i11);
        this.f53877c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        a();
        e(i10);
        float[] fArr = this.f53876b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53877c;
    }

    public C4688s3(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f53876b = fArr;
        this.f53877c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        d(((Float) obj).floatValue());
        return true;
    }
}
