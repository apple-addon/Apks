package com.google.crypto.tink.shaded.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17742f extends AbstractC17736c<Boolean> implements RandomAccess, InterfaceC17731Z {

    /* JADX INFO: renamed from: b */
    public boolean[] f56907b;

    /* JADX INFO: renamed from: c */
    public int f56908c;

    static {
        new C17742f(new boolean[0], 0).f56893a = false;
    }

    public C17742f() {
        this(new boolean[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m22688d();
        if (i10 < 0 || i10 > (i11 = this.f56908c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f56908c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        boolean[] zArr = this.f56907b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f56907b, i10, zArr2, i10 + 1, this.f56908c - i10);
            this.f56907b = zArr2;
        }
        this.f56907b[i10] = zBooleanValue;
        this.f56908c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        m22688d();
        Charset charset = C17776y.f57012a;
        collection.getClass();
        if (!(collection instanceof C17742f)) {
            return super.addAll(collection);
        }
        C17742f c17742f = (C17742f) collection;
        int i10 = c17742f.f56908c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f56908c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f56907b;
        if (i12 > zArr.length) {
            this.f56907b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c17742f.f56907b, 0, this.f56907b, this.f56908c, c17742f.f56908c);
        this.f56908c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m22746e(boolean z10) {
        m22688d();
        int i10 = this.f56908c;
        boolean[] zArr = this.f56907b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[C2454F.m3863a(i10, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f56907b = zArr2;
        }
        boolean[] zArr3 = this.f56907b;
        int i11 = this.f56908c;
        this.f56908c = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17742f)) {
            return super.equals(obj);
        }
        C17742f c17742f = (C17742f) obj;
        if (this.f56908c != c17742f.f56908c) {
            return false;
        }
        boolean[] zArr = c17742f.f56907b;
        for (int i10 = 0; i10 < this.f56908c; i10++) {
            if (this.f56907b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m22747f(int i10) {
        if (i10 < 0 || i10 >= this.f56908c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f56908c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m22747f(i10);
        return Boolean.valueOf(this.f56907b[i10]);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f56908c; i11++) {
            int i12 = i10 * 31;
            boolean z10 = this.f56907b[i11];
            Charset charset = C17776y.f57012a;
            i10 = i12 + (z10 ? 1231 : 1237);
        }
        return i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C17776y.d
    /* JADX INFO: renamed from: k */
    public final C17776y.d mo22604k(int i10) {
        if (i10 >= this.f56908c) {
            return new C17742f(Arrays.copyOf(this.f56907b, i10), this.f56908c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m22688d();
        for (int i10 = 0; i10 < this.f56908c; i10++) {
            if (obj.equals(Boolean.valueOf(this.f56907b[i10]))) {
                boolean[] zArr = this.f56907b;
                System.arraycopy(zArr, i10 + 1, zArr, i10, (this.f56908c - i10) - 1);
                this.f56908c--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m22688d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f56907b;
        System.arraycopy(zArr, i11, zArr, i10, this.f56908c - i11);
        this.f56908c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m22688d();
        m22747f(i10);
        boolean[] zArr = this.f56907b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f56908c;
    }

    public C17742f(boolean[] zArr, int i10) {
        this.f56907b = zArr;
        this.f56908c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m22688d();
        m22747f(i10);
        boolean[] zArr = this.f56907b;
        boolean z10 = zArr[i10];
        int i11 = this.f56908c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f56908c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m22746e(((Boolean) obj).booleanValue());
        return true;
    }
}
