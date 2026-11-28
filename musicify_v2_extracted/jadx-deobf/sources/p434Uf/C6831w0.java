package p434Uf;

import p000A.C0002c;

/* JADX INFO: renamed from: Uf.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6831w0<E> extends AbstractC6772L<E> {

    /* JADX INFO: renamed from: d */
    public final transient E f23192d;

    public C6831w0(E e10) {
        e10.getClass();
        this.f23192d = e10;
    }

    @Override // p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f23192d.equals(obj);
    }

    @Override // p434Uf.AbstractC6772L, p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: d */
    public final AbstractC6765E<E> mo9104d() {
        return AbstractC6765E.m9119E(this.f23192d);
    }

    @Override // p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: e */
    public final int mo9105e(int i10, Object[] objArr) {
        objArr[i10] = this.f23192d;
        return i10 + 1;
    }

    @Override // p434Uf.AbstractC6772L, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f23192d.hashCode();
    }

    @Override // p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: q */
    public final boolean mo9109q() {
        return false;
    }

    @Override // p434Uf.AbstractC6772L, p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: r */
    public final AbstractC6837z0<E> iterator() {
        return new C6776P(this.f23192d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.f23192d.toString();
        StringBuilder sb2 = new StringBuilder(C0002c.m9c(2, string));
        sb2.append('[');
        sb2.append(string);
        sb2.append(']');
        return sb2.toString();
    }
}
