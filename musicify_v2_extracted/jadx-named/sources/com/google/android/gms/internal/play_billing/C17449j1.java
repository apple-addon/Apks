package com.google.android.gms.internal.play_billing;

import com.google.android.exoplayer2.util.Log;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2507k;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17449j1 extends AbstractC17344L0 implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final float[] f55560d;

    /* JADX INFO: renamed from: b */
    public float[] f55561b;

    /* JADX INFO: renamed from: c */
    public int f55562c;

    static {
        float[] fArr = new float[0];
        f55560d = fArr;
        new C17449j1(fArr, 0, false);
    }

    public C17449j1() {
        this(f55560d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        m21844a();
        if (i10 < 0 || i10 > (i11 = this.f55562c)) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55562c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        float[] fArr = this.f55561b;
        int length = fArr.length;
        if (i11 < length) {
            System.arraycopy(fArr, i10, fArr, i12, i11 - i10);
        } else {
            float[] fArr2 = new float[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f55561b, 0, fArr2, 0, i10);
            System.arraycopy(this.f55561b, i10, fArr2, i12, this.f55562c - i10);
            this.f55561b = fArr2;
        }
        this.f55561b[i10] = fFloatValue;
        this.f55562c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m21844a();
        collection.getClass();
        if (!(collection instanceof C17449j1)) {
            return super.addAll(collection);
        }
        C17449j1 c17449j1 = (C17449j1) collection;
        int i10 = c17449j1.f55562c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55562c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f55561b;
        if (i12 > fArr.length) {
            this.f55561b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c17449j1.f55561b, 0, this.f55561b, this.f55562c, c17449j1.f55562c);
        this.f55562c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m22084d(float f10) {
        m21844a();
        int i10 = this.f55562c;
        int length = this.f55561b.length;
        if (i10 == length) {
            float[] fArr = new float[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f55561b, 0, fArr, 0, this.f55562c);
            this.f55561b = fArr;
        }
        float[] fArr2 = this.f55561b;
        int i11 = this.f55562c;
        this.f55562c = i11 + 1;
        fArr2[i11] = f10;
    }

    /* JADX INFO: renamed from: e */
    public final void m22085e(int i10) {
        if (i10 < 0 || i10 >= this.f55562c) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55562c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17449j1)) {
            return super.equals(obj);
        }
        C17449j1 c17449j1 = (C17449j1) obj;
        if (this.f55562c != c17449j1.f55562c) {
            return false;
        }
        float[] fArr = c17449j1.f55561b;
        for (int i10 = 0; i10 < this.f55562c; i10++) {
            if (Float.floatToIntBits(this.f55561b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m22085e(i10);
        return Float.valueOf(this.f55561b[i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f55562c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f55561b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f55562c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f55561b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17502u1
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ InterfaceC17502u1 mo21819p(int i10) {
        if (i10 >= this.f55562c) {
            return new C17449j1(i10 == 0 ? f55560d : Arrays.copyOf(this.f55561b, i10), this.f55562c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m21844a();
        m22085e(i10);
        float[] fArr = this.f55561b;
        float f10 = fArr[i10];
        int i11 = this.f55562c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f55562c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m21844a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f55561b;
        System.arraycopy(fArr, i11, fArr, i10, this.f55562c - i11);
        this.f55562c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        m21844a();
        m22085e(i10);
        float[] fArr = this.f55561b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55562c;
    }

    public C17449j1(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f55561b = fArr;
        this.f55562c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m22084d(((Float) obj).floatValue());
        return true;
    }
}
