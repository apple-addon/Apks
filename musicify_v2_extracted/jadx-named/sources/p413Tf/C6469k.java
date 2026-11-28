package p413Tf;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: renamed from: Tf.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6469k<T> implements InterfaceC6468j<T>, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    public final List<? extends InterfaceC6468j<? super T>> f21761a;

    public C6469k() {
        throw null;
    }

    public C6469k(List list) {
        this.f21761a = list;
    }

    @Override // p413Tf.InterfaceC6468j
    public final boolean apply(T t9) {
        int i10 = 0;
        while (true) {
            List<? extends InterfaceC6468j<? super T>> list = this.f21761a;
            if (i10 >= list.size()) {
                return true;
            }
            if (!list.get(i10).apply(t9)) {
                return false;
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6469k) {
            return this.f21761a.equals(((C6469k) obj).f21761a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f21761a.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Predicates.and(");
        boolean z10 = true;
        for (T t9 : this.f21761a) {
            if (!z10) {
                sb2.append(',');
            }
            sb2.append(t9);
            z10 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }
}
