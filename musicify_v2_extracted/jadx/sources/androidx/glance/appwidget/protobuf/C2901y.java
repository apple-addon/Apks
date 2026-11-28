package androidx.glance.appwidget.protobuf;

import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2901y extends AbstractC2880c<Integer> implements C2902z.d, RandomAccess, b0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2901y f31386d = new C2901y(new int[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f31387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31388c;

    public C2901y() {
        this(new int[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f31388c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f31388c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        int[] iArr = this.f31387b;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
        } else {
            int[] iArr2 = new int[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f31387b, i10, iArr2, i10 + 1, this.f31388c - i10);
            this.f31387b = iArr2;
        }
        this.f31387b[i10] = iIntValue;
        this.f31388c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        d();
        Charset charset = C2902z.f31389a;
        collection.getClass();
        if (!(collection instanceof C2901y)) {
            return super.addAll(collection);
        }
        C2901y c2901y = (C2901y) collection;
        int i10 = c2901y.f31388c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f31388c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f31387b;
        if (i12 > iArr.length) {
            this.f31387b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c2901y.f31387b, 0, this.f31387b, this.f31388c, c2901y.f31388c);
        this.f31388c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i10) {
        d();
        int i11 = this.f31388c;
        int[] iArr = this.f31387b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f31387b = iArr2;
        }
        int[] iArr3 = this.f31387b;
        int i12 = this.f31388c;
        this.f31388c = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2901y)) {
            return super.equals(obj);
        }
        C2901y c2901y = (C2901y) obj;
        if (this.f31388c != c2901y.f31388c) {
            return false;
        }
        int[] iArr = c2901y.f31387b;
        for (int i10 = 0; i10 < this.f31388c; i10++) {
            if (this.f31387b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f31388c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f31388c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    public final int g(int i10) {
        f(i10);
        return this.f31387b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Integer.valueOf(g(i10));
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f31388c; i11++) {
            i10 = (i10 * 31) + this.f31387b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f31388c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f31387b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.glance.appwidget.protobuf.C2902z.e
    public final C2902z.e<Integer> k(int i10) {
        if (i10 >= this.f31388c) {
            return new C2901y(Arrays.copyOf(this.f31387b, i10), this.f31388c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        int[] iArr = this.f31387b;
        int i11 = iArr[i10];
        int i12 = this.f31388c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f31388c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f31387b;
        System.arraycopy(iArr, i11, iArr, i10, this.f31388c - i11);
        this.f31388c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        d();
        f(i10);
        int[] iArr = this.f31387b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31388c;
    }

    public C2901y(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f31387b = iArr;
        this.f31388c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Integer) obj).intValue());
        return true;
    }
}
