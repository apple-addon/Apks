package com.google.android.gms.internal.cast;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import p195J3.C2507k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.p7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16841p7 extends AbstractC16804l6 implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final Object[] f54683d;

    /* JADX INFO: renamed from: e */
    public static final C16841p7 f54684e;

    /* JADX INFO: renamed from: b */
    public Object[] f54685b;

    /* JADX INFO: renamed from: c */
    public int f54686c;

    static {
        Object[] objArr = new Object[0];
        f54683d = objArr;
        f54684e = new C16841p7(objArr, 0, false);
    }

    public C16841p7() {
        this(f54683d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        m20596d();
        if (i10 < 0 || i10 > (i11 = this.f54686c)) {
            throw new IndexOutOfBoundsException(C16652U1.m20461a(this.f54686c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f54685b;
        int length = objArr.length;
        if (i11 < length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54685b, 0, objArr2, 0, i10);
            System.arraycopy(this.f54685b, i10, objArr2, i12, this.f54686c - i10);
            this.f54685b = objArr2;
        }
        this.f54685b[i10] = obj;
        this.f54686c++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: e */
    public final void m20636e(int i10) {
        if (i10 < 0 || i10 >= this.f54686c) {
            throw new IndexOutOfBoundsException(C16652U1.m20461a(this.f54686c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m20636e(i10);
        return this.f54685b[i10];
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16618P6
    /* JADX INFO: renamed from: m */
    public final /* bridge */ /* synthetic */ InterfaceC16618P6 mo20384m(int i10) {
        if (i10 >= this.f54686c) {
            return new C16841p7(i10 == 0 ? f54683d : Arrays.copyOf(this.f54685b, i10), this.f54686c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m20596d();
        m20636e(i10);
        Object[] objArr = this.f54685b;
        Object obj = objArr[i10];
        int i11 = this.f54686c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f54686c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        m20596d();
        m20636e(i10);
        Object[] objArr = this.f54685b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54686c;
    }

    public C16841p7(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f54685b = objArr;
        this.f54686c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m20596d();
        int i10 = this.f54686c;
        int length = this.f54685b.length;
        if (i10 == length) {
            this.f54685b = Arrays.copyOf(this.f54685b, C2507k.m4006a(length, 3, 2, 1, 10));
        }
        Object[] objArr = this.f54685b;
        int i11 = this.f54686c;
        this.f54686c = i11 + 1;
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
