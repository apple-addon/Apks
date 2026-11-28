package p434Uf;

import java.io.Serializable;

/* JADX INFO: renamed from: Uf.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6819q0<T> extends AbstractC6805j0<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    public final AbstractC6805j0<? super T> f23150a;

    public C6819q0(AbstractC6805j0<? super T> abstractC6805j0) {
        this.f23150a = abstractC6805j0;
    }

    @Override // p434Uf.AbstractC6805j0
    /* JADX INFO: renamed from: a */
    public final <S extends T> AbstractC6805j0<S> mo9188a() {
        return this.f23150a;
    }

    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        return this.f23150a.compare(t10, t9);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6819q0) {
            return this.f23150a.equals(((C6819q0) obj).f23150a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f23150a.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f23150a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 10);
        sb2.append(strValueOf);
        sb2.append(".reverse()");
        return sb2.toString();
    }
}
