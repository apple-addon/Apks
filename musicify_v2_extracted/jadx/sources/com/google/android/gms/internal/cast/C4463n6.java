package com.google.android.gms.internal.cast;

import J3.C1346k;
import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.n6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4463n6 extends AbstractC4447l6 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean[] f53216d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f53217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53218c;

    static {
        boolean[] zArr = new boolean[0];
        f53216d = zArr;
        new C4463n6(zArr, 0, false);
    }

    public C4463n6() {
        this(f53216d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d();
        if (i10 < 0 || i10 > (i11 = this.f53218c)) {
            throw new IndexOutOfBoundsException(U1.a(this.f53218c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        boolean[] zArr = this.f53217b;
        int length = zArr.length;
        if (i11 < length) {
            System.arraycopy(zArr, i10, zArr, i12, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f53217b, 0, zArr2, 0, i10);
            System.arraycopy(this.f53217b, i10, zArr2, i12, this.f53218c - i10);
            this.f53217b = zArr2;
        }
        this.f53217b[i10] = zBooleanValue;
        this.f53218c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        Charset charset = Q6.f52973a;
        collection.getClass();
        if (!(collection instanceof C4463n6)) {
            return super.addAll(collection);
        }
        C4463n6 c4463n6 = (C4463n6) collection;
        int i10 = c4463n6.f53218c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f53218c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f53217b;
        if (i12 > zArr.length) {
            this.f53217b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c4463n6.f53217b, 0, this.f53217b, this.f53218c, c4463n6.f53218c);
        this.f53218c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 >= this.f53218c) {
            throw new IndexOutOfBoundsException(U1.a(this.f53218c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4463n6)) {
            return super.equals(obj);
        }
        C4463n6 c4463n6 = (C4463n6) obj;
        if (this.f53218c != c4463n6.f53218c) {
            return false;
        }
        boolean[] zArr = c4463n6.f53217b;
        for (int i10 = 0; i10 < this.f53218c; i10++) {
            if (this.f53217b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        e(i10);
        return Boolean.valueOf(this.f53217b[i10]);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f53218c; i11++) {
            int i12 = i10 * 31;
            boolean z10 = this.f53217b[i11];
            Charset charset = Q6.f52973a;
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
        int i10 = this.f53218c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f53217b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.cast.P6
    public final P6 m(int i10) {
        if (i10 >= this.f53218c) {
            return new C4463n6(i10 == 0 ? f53216d : Arrays.copyOf(this.f53217b, i10), this.f53218c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        d();
        e(i10);
        boolean[] zArr = this.f53217b;
        boolean z10 = zArr[i10];
        int i11 = this.f53218c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f53218c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f53217b;
        System.arraycopy(zArr, i11, zArr, i10, this.f53218c - i11);
        this.f53218c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d();
        e(i10);
        boolean[] zArr = this.f53217b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53218c;
    }

    public C4463n6(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f53217b = zArr;
        this.f53218c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d();
        int i10 = this.f53218c;
        int length = this.f53217b.length;
        if (i10 == length) {
            boolean[] zArr = new boolean[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f53217b, 0, zArr, 0, this.f53218c);
            this.f53217b = zArr;
        }
        boolean[] zArr2 = this.f53217b;
        int i11 = this.f53218c;
        this.f53218c = i11 + 1;
        zArr2[i11] = zBooleanValue;
        return true;
    }
}
