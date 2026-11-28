package androidx.datastore.preferences.protobuf;

import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2850x extends AbstractC2830c<Integer> implements RandomAccess, a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f30766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30767c;

    static {
        new C2850x(new int[0], 0, false);
    }

    public C2850x() {
        this(new int[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f30767c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f30767c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        int[] iArr = this.f30766b;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
        } else {
            int[] iArr2 = new int[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f30766b, i10, iArr2, i10 + 1, this.f30767c - i10);
            this.f30766b = iArr2;
        }
        this.f30766b[i10] = iIntValue;
        this.f30767c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        d();
        Charset charset = C2851y.f30768a;
        collection.getClass();
        if (!(collection instanceof C2850x)) {
            return super.addAll(collection);
        }
        C2850x c2850x = (C2850x) collection;
        int i10 = c2850x.f30767c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f30767c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f30766b;
        if (i12 > iArr.length) {
            this.f30766b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c2850x.f30766b, 0, this.f30766b, this.f30767c, c2850x.f30767c);
        this.f30767c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i10) {
        d();
        int i11 = this.f30767c;
        int[] iArr = this.f30766b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f30766b = iArr2;
        }
        int[] iArr3 = this.f30766b;
        int i12 = this.f30767c;
        this.f30767c = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2850x)) {
            return super.equals(obj);
        }
        C2850x c2850x = (C2850x) obj;
        if (this.f30767c != c2850x.f30767c) {
            return false;
        }
        int[] iArr = c2850x.f30766b;
        for (int i10 = 0; i10 < this.f30767c; i10++) {
            if (this.f30766b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f30767c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f30767c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    public final int g(int i10) {
        f(i10);
        return this.f30766b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Integer.valueOf(g(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f30767c; i11++) {
            i10 = (i10 * 31) + this.f30766b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f30767c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f30766b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.C2851y.c
    public final C2851y.c k(int i10) {
        if (i10 >= this.f30767c) {
            return new C2850x(Arrays.copyOf(this.f30766b, i10), this.f30767c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        int[] iArr = this.f30766b;
        int i11 = iArr[i10];
        int i12 = this.f30767c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f30767c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f30766b;
        System.arraycopy(iArr, i11, iArr, i10, this.f30767c - i11);
        this.f30767c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        d();
        f(i10);
        int[] iArr = this.f30766b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f30767c;
    }

    public C2850x(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f30766b = iArr;
        this.f30767c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Integer) obj).intValue());
        return true;
    }
}
