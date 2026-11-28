package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o0<E> extends L<E> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object[] f22848j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final o0<Object> f22849k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f22850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f22851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f22852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f22853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f22854h;

    static {
        Object[] objArr = new Object[0];
        f22848j = objArr;
        f22849k = new o0<>(0, 0, 0, objArr, objArr);
    }

    public o0(int i10, int i11, int i12, Object[] objArr, Object[] objArr2) {
        this.f22850d = objArr;
        this.f22851e = i10;
        this.f22852f = objArr2;
        this.f22853g = i11;
        this.f22854h = i12;
    }

    @Override // Uf.L
    public final E<E> A() {
        return E.s(this.f22854h, this.f22850d);
    }

    @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f22852f;
            if (objArr.length != 0) {
                int iO = Bd.c.o(obj);
                while (true) {
                    int i10 = iO & this.f22853g;
                    Object obj2 = objArr[i10];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iO = i10 + 1;
                }
            }
        }
        return false;
    }

    @Override // Uf.C
    public final int e(int i10, Object[] objArr) {
        Object[] objArr2 = this.f22850d;
        int i11 = this.f22854h;
        System.arraycopy(objArr2, 0, objArr, i10, i11);
        return i10 + i11;
    }

    @Override // Uf.C
    public final Object[] f() {
        return this.f22850d;
    }

    @Override // Uf.C
    public final int g() {
        return this.f22854h;
    }

    @Override // Uf.L, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f22851e;
    }

    @Override // Uf.C
    public final int n() {
        return 0;
    }

    @Override // Uf.C
    public final boolean q() {
        return false;
    }

    @Override // Uf.L, Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: r */
    public final z0<E> iterator() {
        return d().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f22854h;
    }
}
