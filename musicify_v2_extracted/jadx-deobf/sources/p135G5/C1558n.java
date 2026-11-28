package p135G5;

import bi.C10083v;
import java.util.List;

/* JADX INFO: renamed from: G5.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1558n {

    /* JADX INFO: renamed from: a */
    public final Object f5090a;

    public C1558n(List<Object> list) {
        this.f5090a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C1558n.class.equals(obj.getClass())) {
            return false;
        }
        return this.f5090a.equals(((C1558n) obj).f5090a);
    }

    public final int hashCode() {
        return this.f5090a.hashCode();
    }

    public final String toString() {
        return C10083v.m14454j0((Iterable) this.f5090a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
