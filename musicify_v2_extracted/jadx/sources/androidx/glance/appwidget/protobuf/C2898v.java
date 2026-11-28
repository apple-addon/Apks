package androidx.glance.appwidget.protobuf;

import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2898v extends AbstractC2880c<Float> implements RandomAccess, b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f31381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31382c;

    static {
        new C2898v(new float[0], 0, false);
    }

    public C2898v() {
        this(new float[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f31382c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f31382c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        float[] fArr = this.f31381b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f31381b, i10, fArr2, i10 + 1, this.f31382c - i10);
            this.f31381b = fArr2;
        }
        this.f31381b[i10] = fFloatValue;
        this.f31382c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        d();
        Charset charset = C2902z.f31389a;
        collection.getClass();
        if (!(collection instanceof C2898v)) {
            return super.addAll(collection);
        }
        C2898v c2898v = (C2898v) collection;
        int i10 = c2898v.f31382c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f31382c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f31381b;
        if (i12 > fArr.length) {
            this.f31381b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c2898v.f31381b, 0, this.f31381b, this.f31382c, c2898v.f31382c);
        this.f31382c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(float f10) {
        d();
        int i10 = this.f31382c;
        float[] fArr = this.f31381b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[J3.F.a(i10, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f31381b = fArr2;
        }
        float[] fArr3 = this.f31381b;
        int i11 = this.f31382c;
        this.f31382c = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2898v)) {
            return super.equals(obj);
        }
        C2898v c2898v = (C2898v) obj;
        if (this.f31382c != c2898v.f31382c) {
            return false;
        }
        float[] fArr = c2898v.f31381b;
        for (int i10 = 0; i10 < this.f31382c; i10++) {
            if (Float.floatToIntBits(this.f31381b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f31382c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f31382c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        f(i10);
        return Float.valueOf(this.f31381b[i10]);
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f31382c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f31381b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f31382c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f31381b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.glance.appwidget.protobuf.C2902z.e
    public final C2902z.e k(int i10) {
        if (i10 >= this.f31382c) {
            return new C2898v(Arrays.copyOf(this.f31381b, i10), this.f31382c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        float[] fArr = this.f31381b;
        float f10 = fArr[i10];
        int i11 = this.f31382c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f31382c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f31381b;
        System.arraycopy(fArr, i11, fArr, i10, this.f31382c - i11);
        this.f31382c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        d();
        f(i10);
        float[] fArr = this.f31381b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31382c;
    }

    public C2898v(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f31381b = fArr;
        this.f31382c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Float) obj).floatValue());
        return true;
    }
}
