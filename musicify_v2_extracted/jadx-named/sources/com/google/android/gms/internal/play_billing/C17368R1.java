package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import p195J3.C2507k;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.R1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17368R1 extends AbstractC17344L0 implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final Object[] f55468d;

    /* JADX INFO: renamed from: e */
    public static final C17368R1 f55469e;

    /* JADX INFO: renamed from: b */
    public Object[] f55470b;

    /* JADX INFO: renamed from: c */
    public int f55471c;

    static {
        Object[] objArr = new Object[0];
        f55468d = objArr;
        f55469e = new C17368R1(objArr, 0, false);
    }

    public C17368R1() {
        this(f55468d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        m21844a();
        if (i10 < 0 || i10 > (i11 = this.f55471c)) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55471c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f55470b;
        int length = objArr.length;
        if (i11 < length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f55470b, 0, objArr2, 0, i10);
            System.arraycopy(this.f55470b, i10, objArr2, i12, this.f55471c - i10);
            this.f55470b = objArr2;
        }
        this.f55470b[i10] = obj;
        this.f55471c++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: d */
    public final void m21931d(int i10) {
        if (i10 < 0 || i10 >= this.f55471c) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, this.f55471c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractList, java.util.Collection, java.util.List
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
        int i10 = this.f55471c;
        if (i10 != list.size()) {
            return false;
        }
        if (!(obj instanceof C17368R1)) {
            for (int i11 = 0; i11 < i10; i11++) {
                if (!this.f55470b[i11].equals(list.get(i11))) {
                    return false;
                }
            }
            return true;
        }
        C17368R1 c17368r1 = (C17368R1) obj;
        for (int i12 = 0; i12 < i10; i12++) {
            if (!this.f55470b[i12].equals(c17368r1.f55470b[i12])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m21931d(i10);
        return this.f55470b[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = this.f55471c;
        int iHashCode = 1;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + this.f55470b[i11].hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17502u1
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ InterfaceC17502u1 mo21819p(int i10) {
        if (i10 >= this.f55471c) {
            return new C17368R1(i10 == 0 ? f55468d : Arrays.copyOf(this.f55470b, i10), this.f55471c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17344L0, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m21844a();
        m21931d(i10);
        Object[] objArr = this.f55470b;
        Object obj = objArr[i10];
        int i11 = this.f55471c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f55471c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        m21844a();
        m21931d(i10);
        Object[] objArr = this.f55470b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55471c;
    }

    public C17368R1(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f55470b = objArr;
        this.f55471c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m21844a();
        int i10 = this.f55471c;
        int length = this.f55470b.length;
        if (i10 == length) {
            this.f55470b = Arrays.copyOf(this.f55470b, C2507k.m4006a(length, 3, 2, 1, 10));
        }
        Object[] objArr = this.f55470b;
        int i11 = this.f55471c;
        this.f55471c = i11 + 1;
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
