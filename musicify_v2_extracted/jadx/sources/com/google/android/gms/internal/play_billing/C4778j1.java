package com.google.android.gms.internal.play_billing;

import J3.C1346k;
import com.google.android.exoplayer2.util.Log;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4778j1 extends L0 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f54115d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f54116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54117c;

    static {
        float[] fArr = new float[0];
        f54115d = fArr;
        new C4778j1(fArr, 0, false);
    }

    public C4778j1() {
        this(f54115d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f54117c)) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f54117c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        float[] fArr = this.f54116b;
        int length = fArr.length;
        if (i11 < length) {
            System.arraycopy(fArr, i10, fArr, i12, i11 - i10);
        } else {
            float[] fArr2 = new float[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54116b, 0, fArr2, 0, i10);
            System.arraycopy(this.f54116b, i10, fArr2, i12, this.f54117c - i10);
            this.f54116b = fArr2;
        }
        this.f54116b[i10] = fFloatValue;
        this.f54117c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        collection.getClass();
        if (!(collection instanceof C4778j1)) {
            return super.addAll(collection);
        }
        C4778j1 c4778j1 = (C4778j1) collection;
        int i10 = c4778j1.f54117c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f54117c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f54116b;
        if (i12 > fArr.length) {
            this.f54116b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c4778j1.f54116b, 0, this.f54116b, this.f54117c, c4778j1.f54117c);
        this.f54117c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(float f10) {
        a();
        int i10 = this.f54117c;
        int length = this.f54116b.length;
        if (i10 == length) {
            float[] fArr = new float[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54116b, 0, fArr, 0, this.f54117c);
            this.f54116b = fArr;
        }
        float[] fArr2 = this.f54116b;
        int i11 = this.f54117c;
        this.f54117c = i11 + 1;
        fArr2[i11] = f10;
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 >= this.f54117c) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f54117c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4778j1)) {
            return super.equals(obj);
        }
        C4778j1 c4778j1 = (C4778j1) obj;
        if (this.f54117c != c4778j1.f54117c) {
            return false;
        }
        float[] fArr = c4778j1.f54116b;
        for (int i10 = 0; i10 < this.f54117c; i10++) {
            if (Float.floatToIntBits(this.f54116b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        e(i10);
        return Float.valueOf(this.f54116b[i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f54117c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f54116b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f54117c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f54116b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4821u1
    public final /* bridge */ /* synthetic */ InterfaceC4821u1 p(int i10) {
        if (i10 >= this.f54117c) {
            return new C4778j1(i10 == 0 ? f54115d : Arrays.copyOf(this.f54116b, i10), this.f54117c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        e(i10);
        float[] fArr = this.f54116b;
        float f10 = fArr[i10];
        int i11 = this.f54117c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f54117c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f54116b;
        System.arraycopy(fArr, i11, fArr, i10, this.f54117c - i11);
        this.f54117c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        a();
        e(i10);
        float[] fArr = this.f54116b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54117c;
    }

    public C4778j1(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f54116b = fArr;
        this.f54117c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Float) obj).floatValue());
        return true;
    }
}
