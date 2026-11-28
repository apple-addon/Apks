package Uf;

import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q0<T> extends j0<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0<? super T> f22858a;

    public q0(j0<? super T> j0Var) {
        this.f22858a = j0Var;
    }

    @Override // Uf.j0
    public final <S extends T> j0<S> a() {
        return this.f22858a;
    }

    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        return this.f22858a.compare(t10, t9);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q0) {
            return this.f22858a.equals(((q0) obj).f22858a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f22858a.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f22858a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 10);
        sb2.append(strValueOf);
        sb2.append(".reverse()");
        return sb2.toString();
    }
}
