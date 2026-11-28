package androidx.datastore.preferences.protobuf;

import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2847u extends AbstractC2830c<Float> implements RandomAccess, a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f30761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30762c;

    static {
        new C2847u(new float[0], 0, false);
    }

    public C2847u() {
        this(new float[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f30762c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f30762c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        float[] fArr = this.f30761b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f30761b, i10, fArr2, i10 + 1, this.f30762c - i10);
            this.f30761b = fArr2;
        }
        this.f30761b[i10] = fFloatValue;
        this.f30762c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        d();
        Charset charset = C2851y.f30768a;
        collection.getClass();
        if (!(collection instanceof C2847u)) {
            return super.addAll(collection);
        }
        C2847u c2847u = (C2847u) collection;
        int i10 = c2847u.f30762c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f30762c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f30761b;
        if (i12 > fArr.length) {
            this.f30761b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c2847u.f30761b, 0, this.f30761b, this.f30762c, c2847u.f30762c);
        this.f30762c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(float f10) {
        d();
        int i10 = this.f30762c;
        float[] fArr = this.f30761b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[J3.F.a(i10, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f30761b = fArr2;
        }
        float[] fArr3 = this.f30761b;
        int i11 = this.f30762c;
        this.f30762c = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2847u)) {
            return super.equals(obj);
        }
        C2847u c2847u = (C2847u) obj;
        if (this.f30762c != c2847u.f30762c) {
            return false;
        }
        float[] fArr = c2847u.f30761b;
        for (int i10 = 0; i10 < this.f30762c; i10++) {
            if (Float.floatToIntBits(this.f30761b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f30762c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f30762c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        f(i10);
        return Float.valueOf(this.f30761b[i10]);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f30762c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f30761b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f30762c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f30761b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.C2851y.c
    public final C2851y.c k(int i10) {
        if (i10 >= this.f30762c) {
            return new C2847u(Arrays.copyOf(this.f30761b, i10), this.f30762c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        float[] fArr = this.f30761b;
        float f10 = fArr[i10];
        int i11 = this.f30762c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f30762c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f30761b;
        System.arraycopy(fArr, i11, fArr, i10, this.f30762c - i11);
        this.f30762c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        d();
        f(i10);
        float[] fArr = this.f30761b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f30762c;
    }

    public C2847u(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f30761b = fArr;
        this.f30762c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Float) obj).floatValue());
        return true;
    }
}
