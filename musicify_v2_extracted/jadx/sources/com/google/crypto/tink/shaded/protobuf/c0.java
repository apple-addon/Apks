package com.google.crypto.tink.shaded.protobuf;

import J3.C1334e;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c0<E> extends AbstractC4852c<E> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c0<Object> f55420d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E[] f55421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55422c;

    static {
        c0<Object> c0Var = new c0<>(0, new Object[0]);
        f55420d = c0Var;
        c0Var.f55419a = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c0(int i10, Object[] objArr) {
        this.f55421b = objArr;
        this.f55422c = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e10) {
        d();
        int i10 = this.f55422c;
        E[] eArr = this.f55421b;
        if (i10 == eArr.length) {
            this.f55421b = (E[]) Arrays.copyOf(eArr, ((i10 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f55421b;
        int i11 = this.f55422c;
        this.f55422c = i11 + 1;
        eArr2[i11] = e10;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 >= this.f55422c) {
            StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
            sbC.append(this.f55422c);
            throw new IndexOutOfBoundsException(sbC.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        e(i10);
        return this.f55421b[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C4873y.d
    public final C4873y.d k(int i10) {
        if (i10 < this.f55422c) {
            throw new IllegalArgumentException();
        }
        return new c0(this.f55422c, Arrays.copyOf(this.f55421b, i10));
    }

    @Override // java.util.AbstractList, java.util.List
    public final E remove(int i10) {
        d();
        e(i10);
        E[] eArr = this.f55421b;
        E e10 = eArr[i10];
        int i11 = this.f55422c;
        if (i10 < i11 - 1) {
            System.arraycopy(eArr, i10 + 1, eArr, i10, (i11 - i10) - 1);
        }
        this.f55422c--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        d();
        e(i10);
        E[] eArr = this.f55421b;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55422c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        int i11;
        d();
        if (i10 >= 0 && i10 <= (i11 = this.f55422c)) {
            E[] eArr = this.f55421b;
            if (i11 < eArr.length) {
                System.arraycopy(eArr, i10, eArr, i10 + 1, i11 - i10);
            } else {
                E[] eArr2 = (E[]) new Object[J3.F.a(i11, 3, 2, 1)];
                System.arraycopy(eArr, 0, eArr2, 0, i10);
                System.arraycopy(this.f55421b, i10, eArr2, i10 + 1, this.f55422c - i10);
                this.f55421b = eArr2;
            }
            this.f55421b[i10] = e10;
            this.f55422c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbC = C1334e.c(i10, "Index:", ", Size:");
        sbC.append(this.f55422c);
        throw new IndexOutOfBoundsException(sbC.toString());
    }
}
