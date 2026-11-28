package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17737c0<E> extends AbstractC17736c<E> implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final C17737c0<Object> f56894d;

    /* JADX INFO: renamed from: b */
    public E[] f56895b;

    /* JADX INFO: renamed from: c */
    public int f56896c;

    static {
        C17737c0<Object> c17737c0 = new C17737c0<>(0, new Object[0]);
        f56894d = c17737c0;
        c17737c0.f56893a = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C17737c0(int i10, Object[] objArr) {
        this.f56895b = objArr;
        this.f56896c = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e10) {
        m22688d();
        int i10 = this.f56896c;
        E[] eArr = this.f56895b;
        if (i10 == eArr.length) {
            this.f56895b = (E[]) Arrays.copyOf(eArr, ((i10 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f56895b;
        int i11 = this.f56896c;
        this.f56896c = i11 + 1;
        eArr2[i11] = e10;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m22691e(int i10) {
        if (i10 < 0 || i10 >= this.f56896c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f56896c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        m22691e(i10);
        return this.f56895b[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C17776y.d
    /* JADX INFO: renamed from: k */
    public final C17776y.d mo22604k(int i10) {
        if (i10 < this.f56896c) {
            throw new IllegalArgumentException();
        }
        return new C17737c0(this.f56896c, Arrays.copyOf(this.f56895b, i10));
    }

    @Override // java.util.AbstractList, java.util.List
    public final E remove(int i10) {
        m22688d();
        m22691e(i10);
        E[] eArr = this.f56895b;
        E e10 = eArr[i10];
        int i11 = this.f56896c;
        if (i10 < i11 - 1) {
            System.arraycopy(eArr, i10 + 1, eArr, i10, (i11 - i10) - 1);
        }
        this.f56896c--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        m22688d();
        m22691e(i10);
        E[] eArr = this.f56895b;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f56896c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        int i11;
        m22688d();
        if (i10 >= 0 && i10 <= (i11 = this.f56896c)) {
            E[] eArr = this.f56895b;
            if (i11 < eArr.length) {
                System.arraycopy(eArr, i10, eArr, i10 + 1, i11 - i10);
            } else {
                E[] eArr2 = (E[]) new Object[C2454F.m3863a(i11, 3, 2, 1)];
                System.arraycopy(eArr, 0, eArr2, 0, i10);
                System.arraycopy(this.f56895b, i10, eArr2, i10 + 1, this.f56896c - i10);
                this.f56895b = eArr2;
            }
            this.f56895b[i10] = e10;
            this.f56896c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
        sbM3981c.append(this.f56896c);
        throw new IndexOutOfBoundsException(sbM3981c.toString());
    }
}
