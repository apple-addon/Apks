package com.google.android.gms.internal.play_billing;

import com.google.android.exoplayer2.util.Log;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2507k;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.P0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17360P0 extends AbstractC17344L0 implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final boolean[] f55453d;

    /* JADX INFO: renamed from: b */
    public boolean[] f55454b;

    /* JADX INFO: renamed from: c */
    public int f55455c;

    static {
        boolean[] zArr = new boolean[0];
        f55453d = zArr;
        new C17360P0(zArr, 0, false);
    }

    public C17360P0() {
        this(f55453d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m21844a();
        if (i10 < 0 || i10 > (i11 = this.f55455c)) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55455c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        boolean[] zArr = this.f55454b;
        int length = zArr.length;
        if (i11 < length) {
            System.arraycopy(zArr, i10, zArr, i12, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f55454b, 0, zArr2, 0, i10);
            System.arraycopy(this.f55454b, i10, zArr2, i12, this.f55455c - i10);
            this.f55454b = zArr2;
        }
        this.f55454b[i10] = zBooleanValue;
        this.f55455c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m21844a();
        collection.getClass();
        if (!(collection instanceof C17360P0)) {
            return super.addAll(collection);
        }
        C17360P0 c17360p0 = (C17360P0) collection;
        int i10 = c17360p0.f55455c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f55455c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f55454b;
        if (i12 > zArr.length) {
            this.f55454b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c17360p0.f55454b, 0, this.f55454b, this.f55455c, c17360p0.f55455c);
        this.f55455c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m21919d(boolean z10) {
        m21844a();
        int i10 = this.f55455c;
        int length = this.f55454b.length;
        if (i10 == length) {
            boolean[] zArr = new boolean[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f55454b, 0, zArr, 0, this.f55455c);
            this.f55454b = zArr;
        }
        boolean[] zArr2 = this.f55454b;
        int i11 = this.f55455c;
        this.f55455c = i11 + 1;
        zArr2[i11] = z10;
    }

    /* JADX INFO: renamed from: e */
    public final void m21920e(int i10) {
        if (i10 < 0 || i10 >= this.f55455c) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55455c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17360P0)) {
            return super.equals(obj);
        }
        C17360P0 c17360p0 = (C17360P0) obj;
        if (this.f55455c != c17360p0.f55455c) {
            return false;
        }
        boolean[] zArr = c17360p0.f55454b;
        for (int i10 = 0; i10 < this.f55455c; i10++) {
            if (this.f55454b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m21920e(i10);
        return Boolean.valueOf(this.f55454b[i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f55455c; i11++) {
            int i12 = i10 * 31;
            boolean z10 = this.f55454b[i11];
            byte[] bArr = C17506v1.f55619a;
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
        int i10 = this.f55455c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f55454b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17502u1
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ InterfaceC17502u1 mo21819p(int i10) {
        if (i10 >= this.f55455c) {
            return new C17360P0(i10 == 0 ? f55453d : Arrays.copyOf(this.f55454b, i10), this.f55455c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m21844a();
        m21920e(i10);
        boolean[] zArr = this.f55454b;
        boolean z10 = zArr[i10];
        int i11 = this.f55455c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f55455c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m21844a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f55454b;
        System.arraycopy(zArr, i11, zArr, i10, this.f55455c - i11);
        this.f55455c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m21844a();
        m21920e(i10);
        boolean[] zArr = this.f55454b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55455c;
    }

    public C17360P0(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f55454b = zArr;
        this.f55455c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m21919d(((Boolean) obj).booleanValue());
        return true;
    }
}
