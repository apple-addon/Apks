package p434Uf;

import java.io.Serializable;
import p422U3.C6587d;

/* JADX INFO: renamed from: Uf.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6826u<T> extends AbstractC6805j0<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    public final C6587d f23184a;

    public C6826u(C6587d c6587d) {
        this.f23184a = c6587d;
    }

    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        return this.f23184a.compare(t9, t10);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6826u) {
            return this.f23184a.equals(((C6826u) obj).f23184a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f23184a.hashCode();
    }

    public final String toString() {
        return this.f23184a.toString();
    }
}
