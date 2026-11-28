package androidx.datastore.preferences.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8924e extends AbstractC8920c<Boolean> implements RandomAccess, InterfaceC8917a0 {

    /* JADX INFO: renamed from: b */
    public boolean[] f31110b;

    /* JADX INFO: renamed from: c */
    public int f31111c;

    static {
        new C8924e(new boolean[0], 0, false);
    }

    public C8924e() {
        this(new boolean[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m11805d();
        if (i10 < 0 || i10 > (i11 = this.f31111c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31111c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        boolean[] zArr = this.f31110b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f31110b, i10, zArr2, i10 + 1, this.f31111c - i10);
            this.f31110b = zArr2;
        }
        this.f31110b[i10] = zBooleanValue;
        this.f31111c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        m11805d();
        Charset charset = C8959y.f31224a;
        collection.getClass();
        if (!(collection instanceof C8924e)) {
            return super.addAll(collection);
        }
        C8924e c8924e = (C8924e) collection;
        int i10 = c8924e.f31111c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f31111c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f31110b;
        if (i12 > zArr.length) {
            this.f31110b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c8924e.f31110b, 0, this.f31110b, this.f31111c, c8924e.f31111c);
        this.f31111c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m11811e(boolean z10) {
        m11805d();
        int i10 = this.f31111c;
        boolean[] zArr = this.f31110b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[C2454F.m3863a(i10, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f31110b = zArr2;
        }
        boolean[] zArr3 = this.f31110b;
        int i11 = this.f31111c;
        this.f31111c = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8924e)) {
            return super.equals(obj);
        }
        C8924e c8924e = (C8924e) obj;
        if (this.f31111c != c8924e.f31111c) {
            return false;
        }
        boolean[] zArr = c8924e.f31110b;
        for (int i10 = 0; i10 < this.f31111c; i10++) {
            if (this.f31110b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m11812f(int i10) {
        if (i10 < 0 || i10 >= this.f31111c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31111c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m11812f(i10);
        return Boolean.valueOf(this.f31110b[i10]);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f31111c; i11++) {
            int i12 = i10 * 31;
            boolean z10 = this.f31110b[i11];
            Charset charset = C8959y.f31224a;
            i10 = i12 + (z10 ? 1231 : 1237);
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i10 = this.f31111c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f31110b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.C8959y.c
    /* JADX INFO: renamed from: k */
    public final C8959y.c mo11733k(int i10) {
        if (i10 >= this.f31111c) {
            return new C8924e(Arrays.copyOf(this.f31110b, i10), this.f31111c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m11805d();
        m11812f(i10);
        boolean[] zArr = this.f31110b;
        boolean z10 = zArr[i10];
        int i11 = this.f31111c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f31111c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m11805d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f31110b;
        System.arraycopy(zArr, i11, zArr, i10, this.f31111c - i11);
        this.f31111c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m11805d();
        m11812f(i10);
        boolean[] zArr = this.f31110b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31111c;
    }

    public C8924e(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f31110b = zArr;
        this.f31111c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m11811e(((Boolean) obj).booleanValue());
        return true;
    }
}
