package Uf;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l0<E> extends E<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l0 f22820e = new l0(0, new Object[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f22821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f22822d;

    public l0(int i10, Object[] objArr) {
        this.f22821c = objArr;
        this.f22822d = i10;
    }

    @Override // Uf.E, Uf.C
    public final int e(int i10, Object[] objArr) {
        Object[] objArr2 = this.f22821c;
        int i11 = this.f22822d;
        System.arraycopy(objArr2, 0, objArr, i10, i11);
        return i10 + i11;
    }

    @Override // Uf.C
    public final Object[] f() {
        return this.f22821c;
    }

    @Override // Uf.C
    public final int g() {
        return this.f22822d;
    }

    @Override // java.util.List
    public final E get(int i10) {
        F3.m.s(i10, this.f22822d);
        E e10 = (E) this.f22821c[i10];
        Objects.requireNonNull(e10);
        return e10;
    }

    @Override // Uf.C
    public final int n() {
        return 0;
    }

    @Override // Uf.C
    public final boolean q() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22822d;
    }
}
