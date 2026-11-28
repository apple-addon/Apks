package p434Uf;

import p035Bd.C0354c;

/* JADX INFO: renamed from: Uf.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6815o0<E> extends AbstractC6772L<E> {

    /* JADX INFO: renamed from: j */
    public static final Object[] f23140j;

    /* JADX INFO: renamed from: k */
    public static final C6815o0<Object> f23141k;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f23142d;

    /* JADX INFO: renamed from: e */
    public final transient int f23143e;

    /* JADX INFO: renamed from: f */
    public final transient Object[] f23144f;

    /* JADX INFO: renamed from: g */
    public final transient int f23145g;

    /* JADX INFO: renamed from: h */
    public final transient int f23146h;

    static {
        Object[] objArr = new Object[0];
        f23140j = objArr;
        f23141k = new C6815o0<>(0, 0, 0, objArr, objArr);
    }

    public C6815o0(int i10, int i11, int i12, Object[] objArr, Object[] objArr2) {
        this.f23142d = objArr;
        this.f23143e = i10;
        this.f23144f = objArr2;
        this.f23145g = i11;
        this.f23146h = i12;
    }

    @Override // p434Uf.AbstractC6772L
    /* JADX INFO: renamed from: A */
    public final AbstractC6765E<E> mo9154A() {
        return AbstractC6765E.m9123s(this.f23146h, this.f23142d);
    }

    @Override // p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f23144f;
            if (objArr.length != 0) {
                int iM571o = C0354c.m571o(obj);
                while (true) {
                    int i10 = iM571o & this.f23145g;
                    Object obj2 = objArr[i10];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iM571o = i10 + 1;
                }
            }
        }
        return false;
    }

    @Override // p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: e */
    public final int mo9105e(int i10, Object[] objArr) {
        Object[] objArr2 = this.f23142d;
        int i11 = this.f23146h;
        System.arraycopy(objArr2, 0, objArr, i10, i11);
        return i10 + i11;
    }

    @Override // p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: f */
    public final Object[] mo9106f() {
        return this.f23142d;
    }

    @Override // p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: g */
    public final int mo9107g() {
        return this.f23146h;
    }

    @Override // p434Uf.AbstractC6772L, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f23143e;
    }

    @Override // p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: n */
    public final int mo9108n() {
        return 0;
    }

    @Override // p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: q */
    public final boolean mo9109q() {
        return false;
    }

    @Override // p434Uf.AbstractC6772L, p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: r */
    public final AbstractC6837z0<E> iterator() {
        return mo9104d().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f23146h;
    }
}
