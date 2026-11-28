package p298o8;

import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f67093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<a<T>> f67094b;

    /* JADX WARN: Multi-variable type inference failed */
    public h(String id2, List<? extends a<T>> operations) {
        l.g(id2, "id");
        l.g(operations, "operations");
        this.f67093a = id2;
        this.f67094b = operations;
        if (operations.isEmpty()) {
            throw new IllegalArgumentException("Revision must contain at least one operation");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return l.c(this.f67093a, hVar.f67093a) && l.c(this.f67094b, hVar.f67094b);
    }

    public final int hashCode() {
        return this.f67094b.hashCode() + (this.f67093a.hashCode() * 31);
    }

    public final String toString() {
        return "Revision(id=" + this.f67093a + ", operations=" + this.f67094b + ")";
    }
}
