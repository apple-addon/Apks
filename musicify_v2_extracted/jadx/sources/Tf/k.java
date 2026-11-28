package Tf;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k<T> implements j<T>, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<? extends j<? super T>> f21495a;

    public k() {
        throw null;
    }

    public k(List list) {
        this.f21495a = list;
    }

    @Override // Tf.j
    public final boolean apply(T t9) {
        int i10 = 0;
        while (true) {
            List<? extends j<? super T>> list = this.f21495a;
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
        if (obj instanceof k) {
            return this.f21495a.equals(((k) obj).f21495a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f21495a.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Predicates.and(");
        boolean z10 = true;
        for (T t9 : this.f21495a) {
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
