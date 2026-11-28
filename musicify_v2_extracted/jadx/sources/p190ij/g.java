package p190ij;

import Ei.D;
import kotlin.jvm.internal.l;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f59905a;

    public g(T t9) {
        this.f59905a = t9;
    }

    public abstract AbstractC6333z a(D d10);

    public T b() {
        return this.f59905a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        T tB = b();
        g gVar = obj instanceof g ? (g) obj : null;
        return l.c(tB, gVar != null ? gVar.b() : null);
    }

    public final int hashCode() {
        T tB = b();
        if (tB != null) {
            return tB.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(b());
    }
}
