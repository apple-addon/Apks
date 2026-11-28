package androidx.glance.appwidget.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9087e0<E> extends AbstractC9082c<E> implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final C9087e0<Object> f31737d = new C9087e0<>(new Object[0], 0, false);

    /* JADX INFO: renamed from: b */
    public E[] f31738b;

    /* JADX INFO: renamed from: c */
    public int f31739c;

    public C9087e0(E[] eArr, int i10, boolean z10) {
        super(z10);
        this.f31738b = eArr;
        this.f31739c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e10) {
        m12472d();
        int i10 = this.f31739c;
        E[] eArr = this.f31738b;
        if (i10 == eArr.length) {
            this.f31738b = (E[]) Arrays.copyOf(eArr, ((i10 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f31738b;
        int i11 = this.f31739c;
        this.f31739c = i11 + 1;
        eArr2[i11] = e10;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m12489e(int i10) {
        if (i10 < 0 || i10 >= this.f31739c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31739c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        m12489e(i10);
        return this.f31738b[i10];
    }

    @Override // androidx.glance.appwidget.protobuf.C9123z.e
    /* JADX INFO: renamed from: k */
    public final C9123z.e mo12394k(int i10) {
        if (i10 >= this.f31739c) {
            return new C9087e0(Arrays.copyOf(this.f31738b, i10), this.f31739c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractList, java.util.List
    public final E remove(int i10) {
        m12472d();
        m12489e(i10);
        E[] eArr = this.f31738b;
        E e10 = eArr[i10];
        int i11 = this.f31739c;
        if (i10 < i11 - 1) {
            System.arraycopy(eArr, i10 + 1, eArr, i10, (i11 - i10) - 1);
        }
        this.f31739c--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        m12472d();
        m12489e(i10);
        E[] eArr = this.f31738b;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31739c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        int i11;
        m12472d();
        if (i10 >= 0 && i10 <= (i11 = this.f31739c)) {
            E[] eArr = this.f31738b;
            if (i11 < eArr.length) {
                System.arraycopy(eArr, i10, eArr, i10 + 1, i11 - i10);
            } else {
                E[] eArr2 = (E[]) new Object[C2454F.m3863a(i11, 3, 2, 1)];
                System.arraycopy(eArr, 0, eArr2, 0, i10);
                System.arraycopy(this.f31738b, i10, eArr2, i10 + 1, this.f31739c - i10);
                this.f31738b = eArr2;
            }
            this.f31738b[i10] = e10;
            this.f31739c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
        sbM3981c.append(this.f31739c);
        throw new IndexOutOfBoundsException(sbM3981c.toString());
    }
}
