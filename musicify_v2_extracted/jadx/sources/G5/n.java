package G5;

import java.util.List;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5052a;

    public n(List<Object> list) {
        this.f5052a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !n.class.equals(obj.getClass())) {
            return false;
        }
        return this.f5052a.equals(((n) obj).f5052a);
    }

    public final int hashCode() {
        return this.f5052a.hashCode();
    }

    public final String toString() {
        return v.j0((Iterable) this.f5052a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
