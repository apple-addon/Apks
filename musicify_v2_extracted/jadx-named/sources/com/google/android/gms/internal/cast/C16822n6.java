package com.google.android.gms.internal.cast;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2507k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.n6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16822n6 extends AbstractC16804l6 implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final boolean[] f54655d;

    /* JADX INFO: renamed from: b */
    public boolean[] f54656b;

    /* JADX INFO: renamed from: c */
    public int f54657c;

    static {
        boolean[] zArr = new boolean[0];
        f54655d = zArr;
        new C16822n6(zArr, 0, false);
    }

    public C16822n6() {
        this(f54655d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m20596d();
        if (i10 < 0 || i10 > (i11 = this.f54657c)) {
            throw new IndexOutOfBoundsException(C16652U1.m20461a(this.f54657c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        boolean[] zArr = this.f54656b;
        int length = zArr.length;
        if (i11 < length) {
            System.arraycopy(zArr, i10, zArr, i12, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54656b, 0, zArr2, 0, i10);
            System.arraycopy(this.f54656b, i10, zArr2, i12, this.f54657c - i10);
            this.f54656b = zArr2;
        }
        this.f54656b[i10] = zBooleanValue;
        this.f54657c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m20596d();
        Charset charset = C16626Q6.f54409a;
        collection.getClass();
        if (!(collection instanceof C16822n6)) {
            return super.addAll(collection);
        }
        C16822n6 c16822n6 = (C16822n6) collection;
        int i10 = c16822n6.f54657c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f54657c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f54656b;
        if (i12 > zArr.length) {
            this.f54656b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c16822n6.f54656b, 0, this.f54656b, this.f54657c, c16822n6.f54657c);
        this.f54657c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m20627e(int i10) {
        if (i10 < 0 || i10 >= this.f54657c) {
            throw new IndexOutOfBoundsException(C16652U1.m20461a(this.f54657c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16822n6)) {
            return super.equals(obj);
        }
        C16822n6 c16822n6 = (C16822n6) obj;
        if (this.f54657c != c16822n6.f54657c) {
            return false;
        }
        boolean[] zArr = c16822n6.f54656b;
        for (int i10 = 0; i10 < this.f54657c; i10++) {
            if (this.f54656b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m20627e(i10);
        return Boolean.valueOf(this.f54656b[i10]);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f54657c; i11++) {
            int i12 = i10 * 31;
            boolean z10 = this.f54656b[i11];
            Charset charset = C16626Q6.f54409a;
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
        int i10 = this.f54657c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f54656b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16618P6
    /* JADX INFO: renamed from: m */
    public final InterfaceC16618P6 mo20384m(int i10) {
        if (i10 >= this.f54657c) {
            return new C16822n6(i10 == 0 ? f54655d : Arrays.copyOf(this.f54656b, i10), this.f54657c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m20596d();
        m20627e(i10);
        boolean[] zArr = this.f54656b;
        boolean z10 = zArr[i10];
        int i11 = this.f54657c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f54657c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m20596d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f54656b;
        System.arraycopy(zArr, i11, zArr, i10, this.f54657c - i11);
        this.f54657c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m20596d();
        m20627e(i10);
        boolean[] zArr = this.f54656b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54657c;
    }

    public C16822n6(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f54656b = zArr;
        this.f54657c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m20596d();
        int i10 = this.f54657c;
        int length = this.f54656b.length;
        if (i10 == length) {
            boolean[] zArr = new boolean[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54656b, 0, zArr, 0, this.f54657c);
            this.f54656b = zArr;
        }
        boolean[] zArr2 = this.f54656b;
        int i11 = this.f54657c;
        this.f54657c = i11 + 1;
        zArr2[i11] = zBooleanValue;
        return true;
    }
}
