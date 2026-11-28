package com.google.android.gms.internal.play_billing;

import J3.C1346k;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class R1 extends L0 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object[] f54023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final R1 f54024e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f54025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54026c;

    static {
        Object[] objArr = new Object[0];
        f54023d = objArr;
        f54024e = new R1(objArr, 0, false);
    }

    public R1() {
        this(f54023d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        a();
        if (i10 < 0 || i10 > (i11 = this.f54026c)) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f54026c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f54025b;
        int length = objArr.length;
        if (i11 < length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[C1346k.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54025b, 0, objArr2, 0, i10);
            System.arraycopy(this.f54025b, i10, objArr2, i12, this.f54026c - i10);
            this.f54025b = objArr2;
        }
        this.f54025b[i10] = obj;
        this.f54026c++;
        ((AbstractList) this).modCount++;
    }

    public final void d(int i10) {
        if (i10 < 0 || i10 >= this.f54026c) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, this.f54026c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int i10 = this.f54026c;
        if (i10 != list.size()) {
            return false;
        }
        if (!(obj instanceof R1)) {
            for (int i11 = 0; i11 < i10; i11++) {
                if (!this.f54025b[i11].equals(list.get(i11))) {
                    return false;
                }
            }
            return true;
        }
        R1 r10 = (R1) obj;
        for (int i12 = 0; i12 < i10; i12++) {
            if (!this.f54025b[i12].equals(r10.f54025b[i12])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        d(i10);
        return this.f54025b[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = this.f54026c;
        int iHashCode = 1;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + this.f54025b[i11].hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4821u1
    public final /* bridge */ /* synthetic */ InterfaceC4821u1 p(int i10) {
        if (i10 >= this.f54026c) {
            return new R1(i10 == 0 ? f54023d : Arrays.copyOf(this.f54025b, i10), this.f54026c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        a();
        d(i10);
        Object[] objArr = this.f54025b;
        Object obj = objArr[i10];
        int i11 = this.f54026c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f54026c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        a();
        d(i10);
        Object[] objArr = this.f54025b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54026c;
    }

    public R1(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f54025b = objArr;
        this.f54026c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i10 = this.f54026c;
        int length = this.f54025b.length;
        if (i10 == length) {
            this.f54025b = Arrays.copyOf(this.f54025b, C1346k.a(length, 3, 2, 1, 10));
        }
        Object[] objArr = this.f54025b;
        int i11 = this.f54026c;
        this.f54026c = i11 + 1;
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
