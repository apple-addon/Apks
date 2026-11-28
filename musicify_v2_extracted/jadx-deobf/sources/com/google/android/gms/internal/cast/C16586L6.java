package com.google.android.gms.internal.cast;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2507k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.L6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16586L6 extends AbstractC16804l6 implements RandomAccess, InterfaceC16602N6 {

    /* JADX INFO: renamed from: d */
    public static final int[] f54383d;

    /* JADX INFO: renamed from: e */
    public static final C16586L6 f54384e;

    /* JADX INFO: renamed from: b */
    public int[] f54385b;

    /* JADX INFO: renamed from: c */
    public int f54386c;

    static {
        int[] iArr = new int[0];
        f54383d = iArr;
        f54384e = new C16586L6(iArr, 0, false);
    }

    public C16586L6() {
        this(f54383d, 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        m20596d();
        if (i10 < 0 || i10 > (i11 = this.f54386c)) {
            throw new IndexOutOfBoundsException(C16652U1.m20461a(this.f54386c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        int[] iArr = this.f54385b;
        int length = iArr.length;
        if (i11 < length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54385b, 0, iArr2, 0, i10);
            System.arraycopy(this.f54385b, i10, iArr2, i12, this.f54386c - i10);
            this.f54385b = iArr2;
        }
        this.f54385b[i10] = iIntValue;
        this.f54386c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m20596d();
        Charset charset = C16626Q6.f54409a;
        collection.getClass();
        if (!(collection instanceof C16586L6)) {
            return super.addAll(collection);
        }
        C16586L6 c16586l6 = (C16586L6) collection;
        int i10 = c16586l6.f54386c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f54386c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f54385b;
        if (i12 > iArr.length) {
            this.f54385b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c16586l6.f54385b, 0, this.f54385b, this.f54386c, c16586l6.f54386c);
        this.f54386c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16618P6
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final C16586L6 mo20384m(int i10) {
        if (i10 >= this.f54386c) {
            return new C16586L6(i10 == 0 ? f54383d : Arrays.copyOf(this.f54385b, i10), this.f54386c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16586L6)) {
            return super.equals(obj);
        }
        C16586L6 c16586l6 = (C16586L6) obj;
        if (this.f54386c != c16586l6.f54386c) {
            return false;
        }
        int[] iArr = c16586l6.f54385b;
        for (int i10 = 0; i10 < this.f54386c; i10++) {
            if (this.f54385b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final int m20434f(int i10) {
        m20436n(i10);
        return this.f54385b[i10];
    }

    /* JADX INFO: renamed from: g */
    public final void m20435g(int i10) {
        m20596d();
        int i11 = this.f54386c;
        int length = this.f54385b.length;
        if (i11 == length) {
            int[] iArr = new int[C2507k.m4006a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f54385b, 0, iArr, 0, this.f54386c);
            this.f54385b = iArr;
        }
        int[] iArr2 = this.f54385b;
        int i12 = this.f54386c;
        this.f54386c = i12 + 1;
        iArr2[i12] = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m20436n(i10);
        return Integer.valueOf(this.f54385b[i10]);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f54386c; i11++) {
            i10 = (i10 * 31) + this.f54385b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f54386c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f54385b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    public final void m20436n(int i10) {
        if (i10 < 0 || i10 >= this.f54386c) {
            throw new IndexOutOfBoundsException(C16652U1.m20461a(this.f54386c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16804l6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m20596d();
        m20436n(i10);
        int[] iArr = this.f54385b;
        int i11 = iArr[i10];
        int i12 = this.f54386c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f54386c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m20596d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f54385b;
        System.arraycopy(iArr, i11, iArr, i10, this.f54386c - i11);
        this.f54386c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m20596d();
        m20436n(i10);
        int[] iArr = this.f54385b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54386c;
    }

    public C16586L6(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f54385b = iArr;
        this.f54386c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m20435g(((Integer) obj).intValue());
        return true;
    }
}
