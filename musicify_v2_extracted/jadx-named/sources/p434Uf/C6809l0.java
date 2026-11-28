package p434Uf;

import java.util.Objects;
import p112F3.C1255m;

/* JADX INFO: renamed from: Uf.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6809l0<E> extends AbstractC6765E<E> {

    /* JADX INFO: renamed from: e */
    public static final C6809l0 f23112e = new C6809l0(0, new Object[0]);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f23113c;

    /* JADX INFO: renamed from: d */
    public final transient int f23114d;

    public C6809l0(int i10, Object[] objArr) {
        this.f23113c = objArr;
        this.f23114d = i10;
    }

    @Override // p434Uf.AbstractC6765E, p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: e */
    public final int mo9105e(int i10, Object[] objArr) {
        Object[] objArr2 = this.f23113c;
        int i11 = this.f23114d;
        System.arraycopy(objArr2, 0, objArr, i10, i11);
        return i10 + i11;
    }

    @Override // p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: f */
    public final Object[] mo9106f() {
        return this.f23113c;
    }

    @Override // p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: g */
    public final int mo9107g() {
        return this.f23114d;
    }

    @Override // java.util.List
    public final E get(int i10) {
        C1255m.m2205s(i10, this.f23114d);
        E e10 = (E) this.f23113c[i10];
        Objects.requireNonNull(e10);
        return e10;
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f23114d;
    }
}
