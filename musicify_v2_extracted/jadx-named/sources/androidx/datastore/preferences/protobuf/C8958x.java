package androidx.datastore.preferences.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8958x extends AbstractC8920c<Integer> implements RandomAccess, InterfaceC8917a0 {

    /* JADX INFO: renamed from: b */
    public int[] f31222b;

    /* JADX INFO: renamed from: c */
    public int f31223c;

    static {
        new C8958x(new int[0], 0, false);
    }

    public C8958x() {
        this(new int[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        m11805d();
        if (i10 < 0 || i10 > (i11 = this.f31223c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31223c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        int[] iArr = this.f31222b;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
        } else {
            int[] iArr2 = new int[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f31222b, i10, iArr2, i10 + 1, this.f31223c - i10);
            this.f31222b = iArr2;
        }
        this.f31222b[i10] = iIntValue;
        this.f31223c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        m11805d();
        Charset charset = C8959y.f31224a;
        collection.getClass();
        if (!(collection instanceof C8958x)) {
            return super.addAll(collection);
        }
        C8958x c8958x = (C8958x) collection;
        int i10 = c8958x.f31223c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f31223c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f31222b;
        if (i12 > iArr.length) {
            this.f31222b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c8958x.f31222b, 0, this.f31222b, this.f31223c, c8958x.f31223c);
        this.f31223c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m12079e(int i10) {
        m11805d();
        int i11 = this.f31223c;
        int[] iArr = this.f31222b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f31222b = iArr2;
        }
        int[] iArr3 = this.f31222b;
        int i12 = this.f31223c;
        this.f31223c = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8958x)) {
            return super.equals(obj);
        }
        C8958x c8958x = (C8958x) obj;
        if (this.f31223c != c8958x.f31223c) {
            return false;
        }
        int[] iArr = c8958x.f31222b;
        for (int i10 = 0; i10 < this.f31223c; i10++) {
            if (this.f31222b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m12080f(int i10) {
        if (i10 < 0 || i10 >= this.f31223c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31223c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m12081g(int i10) {
        m12080f(i10);
        return this.f31222b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Integer.valueOf(m12081g(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f31223c; i11++) {
            i10 = (i10 * 31) + this.f31222b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f31223c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f31222b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.C8959y.c
    /* JADX INFO: renamed from: k */
    public final C8959y.c mo11733k(int i10) {
        if (i10 >= this.f31223c) {
            return new C8958x(Arrays.copyOf(this.f31222b, i10), this.f31223c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8920c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m11805d();
        m12080f(i10);
        int[] iArr = this.f31222b;
        int i11 = iArr[i10];
        int i12 = this.f31223c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f31223c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m11805d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f31222b;
        System.arraycopy(iArr, i11, iArr, i10, this.f31223c - i11);
        this.f31223c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m11805d();
        m12080f(i10);
        int[] iArr = this.f31222b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31223c;
    }

    public C8958x(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f31222b = iArr;
        this.f31223c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m12079e(((Integer) obj).intValue());
        return true;
    }
}
