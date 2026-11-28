package p426uj;

import Fi.b;
import java.util.Iterator;
import p042bi.v;
import p130fj.n;
import p484xj.h;
import p484xj.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class H extends o0 implements h, i {
    @Override // p426uj.o0
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public abstract H L0(boolean z10);

    @Override // p426uj.o0
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public abstract H N0(W w);

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<b> it = getAnnotations().iterator();
        while (it.hasNext()) {
            String[] strArr = {"[", n.f58191c.x(it.next(), null), "] "};
            for (int i10 = 0; i10 < 3; i10++) {
                sb2.append(strArr[i10]);
            }
        }
        sb2.append(n0());
        if (!y().isEmpty()) {
            v.h0(y(), sb2, ", ", "<", ">", null, 112);
        }
        if (I0()) {
            sb2.append("?");
        }
        return sb2.toString();
    }
}
