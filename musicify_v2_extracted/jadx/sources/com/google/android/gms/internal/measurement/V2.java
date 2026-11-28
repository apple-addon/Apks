package com.google.android.gms.internal.measurement;

import J3.C1346k;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V2 extends S2<Boolean> implements InterfaceC4571b4, RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean[] f53621d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f53622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53623c;

    static {
        boolean[] zArr = new boolean[0];
        f53621d = zArr;
        new V2(zArr, 0, false);
    }

    public V2() {
        this(f53621d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f53623c)) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f53623c, "Index:", ", Size:"));
        }
        boolean[] zArr = this.f53622b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[C1346k.a(zArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f53622b, 0, zArr2, 0, i10);
            System.arraycopy(this.f53622b, i10, zArr2, i10 + 1, this.f53623c - i10);
            this.f53622b = zArr2;
        }
        this.f53622b[i10] = zBooleanValue;
        this.f53623c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        a();
        Charset charset = C4709v3.f53901a;
        collection.getClass();
        if (!(collection instanceof V2)) {
            return super.addAll(collection);
        }
        V2 v9 = (V2) collection;
        int i10 = v9.f53623c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f53623c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f53622b;
        if (i12 > zArr.length) {
            this.f53622b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(v9.f53622b, 0, this.f53622b, this.f53623c, v9.f53623c);
        this.f53623c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(boolean z10) {
        a();
        int i10 = this.f53623c;
        boolean[] zArr = this.f53622b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[C1346k.a(zArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f53622b, 0, zArr2, 0, this.f53623c);
            this.f53622b = zArr2;
        }
        boolean[] zArr3 = this.f53622b;
        int i11 = this.f53623c;
        this.f53623c = i11 + 1;
        zArr3[i11] = z10;
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 >= this.f53623c) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f53623c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V2)) {
            return super.equals(obj);
        }
        V2 v9 = (V2) obj;
        if (this.f53623c != v9.f53623c) {
            return false;
        }
        boolean[] zArr = v9.f53622b;
        for (int i10 = 0; i10 < this.f53623c; i10++) {
            if (this.f53622b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        e(i10);
        return Boolean.valueOf(this.f53622b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f53623c; i11++) {
            int i12 = i10 * 31;
            boolean z10 = this.f53622b[i11];
            Charset charset = C4709v3.f53901a;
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
        int i10 = this.f53623c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f53622b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.C3
    public final /* synthetic */ C3 l(int i10) {
        if (i10 >= this.f53623c) {
            return new V2(i10 == 0 ? f53621d : Arrays.copyOf(this.f53622b, i10), this.f53623c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i10) {
        a();
        e(i10);
        boolean[] zArr = this.f53622b;
        boolean z10 = zArr[i10];
        int i11 = this.f53623c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f53623c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f53622b;
        System.arraycopy(zArr, i11, zArr, i10, this.f53623c - i11);
        this.f53623c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        e(i10);
        boolean[] zArr = this.f53622b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53623c;
    }

    public V2(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f53622b = zArr;
        this.f53623c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        d(((Boolean) obj).booleanValue());
        return true;
    }
}
