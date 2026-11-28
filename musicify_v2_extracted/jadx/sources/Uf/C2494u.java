package Uf;

import java.io.Serializable;

/* JADX INFO: renamed from: Uf.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2494u<T> extends j0<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U3.d f22892a;

    public C2494u(U3.d dVar) {
        this.f22892a = dVar;
    }

    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        return this.f22892a.compare(t9, t10);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2494u) {
            return this.f22892a.equals(((C2494u) obj).f22892a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f22892a.hashCode();
    }

    public final String toString() {
        return this.f22892a.toString();
    }
}
