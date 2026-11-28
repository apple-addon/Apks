package com.google.android.gms.internal.play_billing;

import J3.C1346k;
import com.google.android.exoplayer2.util.Log;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P0 extends L0 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean[] f54008d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f54009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54010c;

    static {
        boolean[] zArr = new boolean[0];
        f54008d = zArr;
        new P0(zArr, 0, false);
    }

    public P0() {
        this(f54008d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f54010c)) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f54010c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        boolean[] zArr = this.f54009b;
        int length = zArr.length;
        if (i11 < length) {
            System.arraycopy(zArr, i10, zArr, i12, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54009b, 0, zArr2, 0, i10);
            System.arraycopy(this.f54009b, i10, zArr2, i12, this.f54010c - i10);
            this.f54009b = zArr2;
        }
        this.f54009b[i10] = zBooleanValue;
        this.f54010c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        collection.getClass();
        if (!(collection instanceof P0)) {
            return super.addAll(collection);
        }
        P0 p8 = (P0) collection;
        int i10 = p8.f54010c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f54010c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f54009b;
        if (i12 > zArr.length) {
            this.f54009b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(p8.f54009b, 0, this.f54009b, this.f54010c, p8.f54010c);
        this.f54010c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(boolean z10) {
        a();
        int i10 = this.f54010c;
        int length = this.f54009b.length;
        if (i10 == length) {
            boolean[] zArr = new boolean[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54009b, 0, zArr, 0, this.f54010c);
            this.f54009b = zArr;
        }
        boolean[] zArr2 = this.f54009b;
        int i11 = this.f54010c;
        this.f54010c = i11 + 1;
        zArr2[i11] = z10;
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 >= this.f54010c) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f54010c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P0)) {
            return super.equals(obj);
        }
        P0 p8 = (P0) obj;
        if (this.f54010c != p8.f54010c) {
            return false;
        }
        boolean[] zArr = p8.f54009b;
        for (int i10 = 0; i10 < this.f54010c; i10++) {
            if (this.f54009b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        e(i10);
        return Boolean.valueOf(this.f54009b[i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f54010c; i11++) {
            int i12 = i10 * 31;
            boolean z10 = this.f54009b[i11];
            byte[] bArr = C4825v1.f54174a;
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
        int i10 = this.f54010c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f54009b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4821u1
    public final /* bridge */ /* synthetic */ InterfaceC4821u1 p(int i10) {
        if (i10 >= this.f54010c) {
            return new P0(i10 == 0 ? f54008d : Arrays.copyOf(this.f54009b, i10), this.f54010c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        e(i10);
        boolean[] zArr = this.f54009b;
        boolean z10 = zArr[i10];
        int i11 = this.f54010c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f54010c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f54009b;
        System.arraycopy(zArr, i11, zArr, i10, this.f54010c - i11);
        this.f54010c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        e(i10);
        boolean[] zArr = this.f54009b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54010c;
    }

    public P0(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f54009b = zArr;
        this.f54010c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Boolean) obj).booleanValue());
        return true;
    }
}
