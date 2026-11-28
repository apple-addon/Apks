package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2507k;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.V2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17079V2 extends AbstractC17058S2<Boolean> implements InterfaceC17124b4, RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final boolean[] f55064d;

    /* JADX INFO: renamed from: b */
    public boolean[] f55065b;

    /* JADX INFO: renamed from: c */
    public int f55066c;

    static {
        boolean[] zArr = new boolean[0];
        f55064d = zArr;
        new C17079V2(zArr, 0, false);
    }

    public C17079V2() {
        this(f55064d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m21285a();
        if (i10 < 0 || i10 > (i11 = this.f55066c)) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55066c, "Index:", ", Size:"));
        }
        boolean[] zArr = this.f55065b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[C2507k.m4006a(zArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f55065b, 0, zArr2, 0, i10);
            System.arraycopy(this.f55065b, i10, zArr2, i10 + 1, this.f55066c - i10);
            this.f55065b = zArr2;
        }
        this.f55065b[i10] = zBooleanValue;
        this.f55066c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        m21285a();
        Charset charset = C17268v3.f55346a;
        collection.getClass();
        if (!(collection instanceof C17079V2)) {
            return super.addAll(collection);
        }
        C17079V2 c17079v2 = (C17079V2) collection;
        int i10 = c17079v2.f55066c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55066c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f55065b;
        if (i12 > zArr.length) {
            this.f55065b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c17079v2.f55065b, 0, this.f55065b, this.f55066c, c17079v2.f55066c);
        this.f55066c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m21338d(boolean z10) {
        m21285a();
        int i10 = this.f55066c;
        boolean[] zArr = this.f55065b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[C2507k.m4006a(zArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f55065b, 0, zArr2, 0, this.f55066c);
            this.f55065b = zArr2;
        }
        boolean[] zArr3 = this.f55065b;
        int i11 = this.f55066c;
        this.f55066c = i11 + 1;
        zArr3[i11] = z10;
    }

    /* JADX INFO: renamed from: e */
    public final void m21339e(int i10) {
        if (i10 < 0 || i10 >= this.f55066c) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55066c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17079V2)) {
            return super.equals(obj);
        }
        C17079V2 c17079v2 = (C17079V2) obj;
        if (this.f55066c != c17079v2.f55066c) {
            return false;
        }
        boolean[] zArr = c17079v2.f55065b;
        for (int i10 = 0; i10 < this.f55066c; i10++) {
            if (this.f55065b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m21339e(i10);
        return Boolean.valueOf(this.f55065b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f55066c; i11++) {
            int i12 = i10 * 31;
            boolean z10 = this.f55065b[i11];
            Charset charset = C17268v3.f55346a;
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
        int i10 = this.f55066c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f55065b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC16948C3
    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC16948C3 mo20759l(int i10) {
        if (i10 >= this.f55066c) {
            return new C17079V2(i10 == 0 ? f55064d : Arrays.copyOf(this.f55065b, i10), this.f55066c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17058S2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i10) {
        m21285a();
        m21339e(i10);
        boolean[] zArr = this.f55065b;
        boolean z10 = zArr[i10];
        int i11 = this.f55066c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f55066c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m21285a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f55065b;
        System.arraycopy(zArr, i11, zArr, i10, this.f55066c - i11);
        this.f55066c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m21285a();
        m21339e(i10);
        boolean[] zArr = this.f55065b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55066c;
    }

    public C17079V2(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f55065b = zArr;
        this.f55066c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m21338d(((Boolean) obj).booleanValue());
        return true;
    }
}
