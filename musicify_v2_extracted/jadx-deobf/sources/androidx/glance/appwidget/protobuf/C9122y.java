package androidx.glance.appwidget.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9122y extends AbstractC9082c<Integer> implements C9123z.d, RandomAccess, InterfaceC9081b0 {

    /* JADX INFO: renamed from: d */
    public static final C9122y f31851d = new C9122y(new int[0], 0, false);

    /* JADX INFO: renamed from: b */
    public int[] f31852b;

    /* JADX INFO: renamed from: c */
    public int f31853c;

    public C9122y() {
        this(new int[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        m12472d();
        if (i10 < 0 || i10 > (i11 = this.f31853c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31853c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        int[] iArr = this.f31852b;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
        } else {
            int[] iArr2 = new int[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f31852b, i10, iArr2, i10 + 1, this.f31853c - i10);
            this.f31852b = iArr2;
        }
        this.f31852b[i10] = iIntValue;
        this.f31853c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        m12472d();
        Charset charset = C9123z.f31854a;
        collection.getClass();
        if (!(collection instanceof C9122y)) {
            return super.addAll(collection);
        }
        C9122y c9122y = (C9122y) collection;
        int i10 = c9122y.f31853c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f31853c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f31852b;
        if (i12 > iArr.length) {
            this.f31852b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c9122y.f31852b, 0, this.f31852b, this.f31853c, c9122y.f31853c);
        this.f31853c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m12761e(int i10) {
        m12472d();
        int i11 = this.f31853c;
        int[] iArr = this.f31852b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f31852b = iArr2;
        }
        int[] iArr3 = this.f31852b;
        int i12 = this.f31853c;
        this.f31853c = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9122y)) {
            return super.equals(obj);
        }
        C9122y c9122y = (C9122y) obj;
        if (this.f31853c != c9122y.f31853c) {
            return false;
        }
        int[] iArr = c9122y.f31852b;
        for (int i10 = 0; i10 < this.f31853c; i10++) {
            if (this.f31852b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m12762f(int i10) {
        if (i10 < 0 || i10 >= this.f31853c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31853c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m12763g(int i10) {
        m12762f(i10);
        return this.f31852b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Integer.valueOf(m12763g(i10));
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f31853c; i11++) {
            i10 = (i10 * 31) + this.f31852b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f31853c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f31852b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.glance.appwidget.protobuf.C9123z.e
    /* JADX INFO: renamed from: k */
    public final C9123z.e<Integer> mo12394k(int i10) {
        if (i10 >= this.f31853c) {
            return new C9122y(Arrays.copyOf(this.f31852b, i10), this.f31853c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m12472d();
        m12762f(i10);
        int[] iArr = this.f31852b;
        int i11 = iArr[i10];
        int i12 = this.f31853c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f31853c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m12472d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f31852b;
        System.arraycopy(iArr, i11, iArr, i10, this.f31853c - i11);
        this.f31853c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m12472d();
        m12762f(i10);
        int[] iArr = this.f31852b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31853c;
    }

    public C9122y(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f31852b = iArr;
        this.f31853c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m12761e(((Integer) obj).intValue());
        return true;
    }
}
