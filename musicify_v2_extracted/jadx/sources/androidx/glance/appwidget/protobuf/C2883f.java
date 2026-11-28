package androidx.glance.appwidget.protobuf;

import J3.C1334e;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2883f extends AbstractC2880c<Boolean> implements RandomAccess, b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f31276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31277c;

    static {
        new C2883f(new boolean[0], 0, false);
    }

    public C2883f() {
        this(new boolean[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f31277c)) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f31277c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        boolean[] zArr = this.f31276b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[J3.F.a(i11, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f31276b, i10, zArr2, i10 + 1, this.f31277c - i10);
            this.f31276b = zArr2;
        }
        this.f31276b[i10] = zBooleanValue;
        this.f31277c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        d();
        Charset charset = C2902z.f31389a;
        collection.getClass();
        if (!(collection instanceof C2883f)) {
            return super.addAll(collection);
        }
        C2883f c2883f = (C2883f) collection;
        int i10 = c2883f.f31277c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f31277c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f31276b;
        if (i12 > zArr.length) {
            this.f31276b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c2883f.f31276b, 0, this.f31276b, this.f31277c, c2883f.f31277c);
        this.f31277c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(boolean z10) {
        d();
        int i10 = this.f31277c;
        boolean[] zArr = this.f31276b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[J3.F.a(i10, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f31276b = zArr2;
        }
        boolean[] zArr3 = this.f31276b;
        int i11 = this.f31277c;
        this.f31277c = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2883f)) {
            return super.equals(obj);
        }
        C2883f c2883f = (C2883f) obj;
        if (this.f31277c != c2883f.f31277c) {
            return false;
        }
        boolean[] zArr = c2883f.f31276b;
        for (int i10 = 0; i10 < this.f31277c; i10++) {
            if (this.f31276b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.f31277c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f31277c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        f(i10);
        return Boolean.valueOf(this.f31276b[i10]);
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f31277c; i11++) {
            int i12 = i10 * 31;
            boolean z10 = this.f31276b[i11];
            Charset charset = C2902z.f31389a;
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
        int i10 = this.f31277c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f31276b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.glance.appwidget.protobuf.C2902z.e
    public final C2902z.e k(int i10) {
        if (i10 >= this.f31277c) {
            return new C2883f(Arrays.copyOf(this.f31276b, i10), this.f31277c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        f(i10);
        boolean[] zArr = this.f31276b;
        boolean z10 = zArr[i10];
        int i11 = this.f31277c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f31277c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f31276b;
        System.arraycopy(zArr, i11, zArr, i10, this.f31277c - i11);
        this.f31277c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d();
        f(i10);
        boolean[] zArr = this.f31276b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31277c;
    }

    public C2883f(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f31276b = zArr;
        this.f31277c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e(((Boolean) obj).booleanValue());
        return true;
    }
}
