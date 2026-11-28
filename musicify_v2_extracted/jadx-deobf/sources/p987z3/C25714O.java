package p987z3;

import java.util.Collections;
import java.util.List;
import p047C3.C0519d0;
import p434Uf.AbstractC6765E;

/* JADX INFO: renamed from: z3.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25714O {

    /* JADX INFO: renamed from: c */
    public static final String f88477c;

    /* JADX INFO: renamed from: d */
    public static final String f88478d;

    /* JADX INFO: renamed from: a */
    public final C25713N f88479a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6765E<Integer> f88480b;

    static {
        int i10 = C0519d0.f1713a;
        f88477c = Integer.toString(0, 36);
        f88478d = Integer.toString(1, 36);
    }

    public C25714O(C25713N c25713n, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= c25713n.f88472a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f88479a = c25713n;
        this.f88480b = AbstractC6765E.m9125y(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C25714O.class == obj.getClass()) {
            C25714O c25714o = (C25714O) obj;
            if (this.f88479a.equals(c25714o.f88479a) && this.f88480b.equals(c25714o.f88480b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f88480b.hashCode() * 31) + this.f88479a.hashCode();
    }
}
