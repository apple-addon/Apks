package androidx.glance.appwidget.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9088f extends AbstractC9082c<Boolean> implements RandomAccess, InterfaceC9081b0 {

    /* JADX INFO: renamed from: b */
    public boolean[] f31740b;

    /* JADX INFO: renamed from: c */
    public int f31741c;

    static {
        new C9088f(new boolean[0], 0, false);
    }

    public C9088f() {
        this(new boolean[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m12472d();
        if (i10 < 0 || i10 > (i11 = this.f31741c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31741c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        boolean[] zArr = this.f31740b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f31740b, i10, zArr2, i10 + 1, this.f31741c - i10);
            this.f31740b = zArr2;
        }
        this.f31740b[i10] = zBooleanValue;
        this.f31741c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        m12472d();
        Charset charset = C9123z.f31854a;
        collection.getClass();
        if (!(collection instanceof C9088f)) {
            return super.addAll(collection);
        }
        C9088f c9088f = (C9088f) collection;
        int i10 = c9088f.f31741c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f31741c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f31740b;
        if (i12 > zArr.length) {
            this.f31740b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c9088f.f31740b, 0, this.f31740b, this.f31741c, c9088f.f31741c);
        this.f31741c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m12490e(boolean z10) {
        m12472d();
        int i10 = this.f31741c;
        boolean[] zArr = this.f31740b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[C2454F.m3863a(i10, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f31740b = zArr2;
        }
        boolean[] zArr3 = this.f31740b;
        int i11 = this.f31741c;
        this.f31741c = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9088f)) {
            return super.equals(obj);
        }
        C9088f c9088f = (C9088f) obj;
        if (this.f31741c != c9088f.f31741c) {
            return false;
        }
        boolean[] zArr = c9088f.f31740b;
        for (int i10 = 0; i10 < this.f31741c; i10++) {
            if (this.f31740b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m12491f(int i10) {
        if (i10 < 0 || i10 >= this.f31741c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31741c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m12491f(i10);
        return Boolean.valueOf(this.f31740b[i10]);
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f31741c; i11++) {
            int i12 = i10 * 31;
            boolean z10 = this.f31740b[i11];
            Charset charset = C9123z.f31854a;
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
        int i10 = this.f31741c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f31740b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.glance.appwidget.protobuf.C9123z.e
    /* JADX INFO: renamed from: k */
    public final C9123z.e mo12394k(int i10) {
        if (i10 >= this.f31741c) {
            return new C9088f(Arrays.copyOf(this.f31740b, i10), this.f31741c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m12472d();
        m12491f(i10);
        boolean[] zArr = this.f31740b;
        boolean z10 = zArr[i10];
        int i11 = this.f31741c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f31741c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m12472d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f31740b;
        System.arraycopy(zArr, i11, zArr, i10, this.f31741c - i11);
        this.f31741c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m12472d();
        m12491f(i10);
        boolean[] zArr = this.f31740b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31741c;
    }

    public C9088f(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f31740b = zArr;
        this.f31741c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m12490e(((Boolean) obj).booleanValue());
        return true;
    }
}
