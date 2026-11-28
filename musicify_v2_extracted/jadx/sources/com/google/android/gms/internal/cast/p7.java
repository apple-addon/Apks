package com.google.android.gms.internal.cast;

import J3.C1346k;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p7 extends AbstractC4447l6 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object[] f53244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p7 f53245e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f53246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53247c;

    static {
        Object[] objArr = new Object[0];
        f53244d = objArr;
        f53245e = new p7(objArr, 0, false);
    }

    public p7() {
        this(f53244d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        d();
        if (i10 < 0 || i10 > (i11 = this.f53247c)) {
            throw new IndexOutOfBoundsException(U1.a(this.f53247c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f53246b;
        int length = objArr.length;
        if (i11 < length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f53246b, 0, objArr2, 0, i10);
            System.arraycopy(this.f53246b, i10, objArr2, i12, this.f53247c - i10);
            this.f53246b = objArr2;
        }
        this.f53246b[i10] = obj;
        this.f53247c++;
        ((AbstractList) this).modCount++;
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 >= this.f53247c) {
            throw new IndexOutOfBoundsException(U1.a(this.f53247c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        e(i10);
        return this.f53246b[i10];
    }

    @Override // com.google.android.gms.internal.cast.P6
    public final /* bridge */ /* synthetic */ P6 m(int i10) {
        if (i10 >= this.f53247c) {
            return new p7(i10 == 0 ? f53244d : Arrays.copyOf(this.f53246b, i10), this.f53247c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        e(i10);
        Object[] objArr = this.f53246b;
        Object obj = objArr[i10];
        int i11 = this.f53247c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f53247c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        d();
        e(i10);
        Object[] objArr = this.f53246b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53247c;
    }

    public p7(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f53246b = objArr;
        this.f53247c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        d();
        int i10 = this.f53247c;
        int length = this.f53246b.length;
        if (i10 == length) {
            this.f53246b = Arrays.copyOf(this.f53246b, C1346k.a(length, 3, 2, 1, 10));
        }
        Object[] objArr = this.f53246b;
        int i11 = this.f53247c;
        this.f53247c = i11 + 1;
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
