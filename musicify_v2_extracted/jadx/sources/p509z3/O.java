package p509z3;

import C3.d0;
import Uf.E;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f86555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f86556d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f86557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E<Integer> f86558b;

    static {
        int i10 = d0.f1720a;
        f86555c = Integer.toString(0, 36);
        f86556d = Integer.toString(1, 36);
    }

    public O(N n10, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= n10.f86550a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f86557a = n10;
        this.f86558b = E.y(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && O.class == obj.getClass()) {
            O o10 = (O) obj;
            if (this.f86557a.equals(o10.f86557a) && this.f86558b.equals(o10.f86558b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f86558b.hashCode() * 31) + this.f86557a.hashCode();
    }
}
