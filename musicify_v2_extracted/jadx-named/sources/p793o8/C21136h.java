package p793o8;

import java.util.List;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: o8.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21136h<T> {

    /* JADX INFO: renamed from: a */
    public final String f68767a;

    /* JADX INFO: renamed from: b */
    public final List<AbstractC21129a<T>> f68768b;

    /* JADX WARN: Multi-variable type inference failed */
    public C21136h(String id2, List<? extends AbstractC21129a<T>> operations) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(operations, "operations");
        this.f68767a = id2;
        this.f68768b = operations;
        if (operations.isEmpty()) {
            throw new IllegalArgumentException("Revision must contain at least one operation");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21136h)) {
            return false;
        }
        C21136h c21136h = (C21136h) obj;
        return C19981l.m26521c(this.f68767a, c21136h.f68767a) && C19981l.m26521c(this.f68768b, c21136h.f68768b);
    }

    public final int hashCode() {
        return this.f68768b.hashCode() + (this.f68767a.hashCode() * 31);
    }

    public final String toString() {
        return "Revision(id=" + this.f68767a + ", operations=" + this.f68768b + ")";
    }
}
