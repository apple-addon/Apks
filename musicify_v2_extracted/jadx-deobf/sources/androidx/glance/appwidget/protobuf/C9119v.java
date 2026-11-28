package androidx.glance.appwidget.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9119v extends AbstractC9082c<Float> implements RandomAccess, InterfaceC9081b0 {

    /* JADX INFO: renamed from: b */
    public float[] f31846b;

    /* JADX INFO: renamed from: c */
    public int f31847c;

    static {
        new C9119v(new float[0], 0, false);
    }

    public C9119v() {
        this(new float[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        m12472d();
        if (i10 < 0 || i10 > (i11 = this.f31847c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31847c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        float[] fArr = this.f31846b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f31846b, i10, fArr2, i10 + 1, this.f31847c - i10);
            this.f31846b = fArr2;
        }
        this.f31846b[i10] = fFloatValue;
        this.f31847c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        m12472d();
        Charset charset = C9123z.f31854a;
        collection.getClass();
        if (!(collection instanceof C9119v)) {
            return super.addAll(collection);
        }
        C9119v c9119v = (C9119v) collection;
        int i10 = c9119v.f31847c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f31847c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f31846b;
        if (i12 > fArr.length) {
            this.f31846b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c9119v.f31846b, 0, this.f31846b, this.f31847c, c9119v.f31847c);
        this.f31847c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m12746e(float f10) {
        m12472d();
        int i10 = this.f31847c;
        float[] fArr = this.f31846b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[C2454F.m3863a(i10, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f31846b = fArr2;
        }
        float[] fArr3 = this.f31846b;
        int i11 = this.f31847c;
        this.f31847c = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9119v)) {
            return super.equals(obj);
        }
        C9119v c9119v = (C9119v) obj;
        if (this.f31847c != c9119v.f31847c) {
            return false;
        }
        float[] fArr = c9119v.f31846b;
        for (int i10 = 0; i10 < this.f31847c; i10++) {
            if (Float.floatToIntBits(this.f31846b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m12747f(int i10) {
        if (i10 < 0 || i10 >= this.f31847c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31847c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m12747f(i10);
        return Float.valueOf(this.f31846b[i10]);
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f31847c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f31846b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f31847c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f31846b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.glance.appwidget.protobuf.C9123z.e
    /* JADX INFO: renamed from: k */
    public final C9123z.e mo12394k(int i10) {
        if (i10 >= this.f31847c) {
            return new C9119v(Arrays.copyOf(this.f31846b, i10), this.f31847c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m12472d();
        m12747f(i10);
        float[] fArr = this.f31846b;
        float f10 = fArr[i10];
        int i11 = this.f31847c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f31847c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m12472d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f31846b;
        System.arraycopy(fArr, i11, fArr, i10, this.f31847c - i11);
        this.f31847c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        m12472d();
        m12747f(i10);
        float[] fArr = this.f31846b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31847c;
    }

    public C9119v(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f31846b = fArr;
        this.f31847c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m12746e(((Float) obj).floatValue());
        return true;
    }
}
