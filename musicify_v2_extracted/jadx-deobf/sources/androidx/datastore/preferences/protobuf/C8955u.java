package androidx.datastore.preferences.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8955u extends AbstractC8920c<Float> implements RandomAccess, InterfaceC8917a0 {

    /* JADX INFO: renamed from: b */
    public float[] f31217b;

    /* JADX INFO: renamed from: c */
    public int f31218c;

    static {
        new C8955u(new float[0], 0, false);
    }

    public C8955u() {
        this(new float[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        m11805d();
        if (i10 < 0 || i10 > (i11 = this.f31218c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31218c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        float[] fArr = this.f31217b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f31217b, i10, fArr2, i10 + 1, this.f31218c - i10);
            this.f31217b = fArr2;
        }
        this.f31217b[i10] = fFloatValue;
        this.f31218c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        m11805d();
        Charset charset = C8959y.f31224a;
        collection.getClass();
        if (!(collection instanceof C8955u)) {
            return super.addAll(collection);
        }
        C8955u c8955u = (C8955u) collection;
        int i10 = c8955u.f31218c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f31218c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f31217b;
        if (i12 > fArr.length) {
            this.f31217b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c8955u.f31217b, 0, this.f31217b, this.f31218c, c8955u.f31218c);
        this.f31218c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m12067e(float f10) {
        m11805d();
        int i10 = this.f31218c;
        float[] fArr = this.f31217b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[C2454F.m3863a(i10, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f31217b = fArr2;
        }
        float[] fArr3 = this.f31217b;
        int i11 = this.f31218c;
        this.f31218c = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8955u)) {
            return super.equals(obj);
        }
        C8955u c8955u = (C8955u) obj;
        if (this.f31218c != c8955u.f31218c) {
            return false;
        }
        float[] fArr = c8955u.f31217b;
        for (int i10 = 0; i10 < this.f31218c; i10++) {
            if (Float.floatToIntBits(this.f31217b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m12068f(int i10) {
        if (i10 < 0 || i10 >= this.f31218c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31218c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m12068f(i10);
        return Float.valueOf(this.f31217b[i10]);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f31218c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f31217b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f31218c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f31217b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.C8959y.c
    /* JADX INFO: renamed from: k */
    public final C8959y.c mo11733k(int i10) {
        if (i10 >= this.f31218c) {
            return new C8955u(Arrays.copyOf(this.f31217b, i10), this.f31218c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m11805d();
        m12068f(i10);
        float[] fArr = this.f31217b;
        float f10 = fArr[i10];
        int i11 = this.f31218c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f31218c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m11805d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f31217b;
        System.arraycopy(fArr, i11, fArr, i10, this.f31218c - i11);
        this.f31218c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        m11805d();
        m12068f(i10);
        float[] fArr = this.f31217b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31218c;
    }

    public C8955u(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f31217b = fArr;
        this.f31218c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m12067e(((Float) obj).floatValue());
        return true;
    }
}
