package p903uj;

import bi.C10083v;
import fj.AbstractC18496n;
import java.util.Iterator;
import p127Fi.InterfaceC1436b;
import p960xj.InterfaceC25197h;
import p960xj.InterfaceC25198i;

/* JADX INFO: renamed from: uj.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23547H extends AbstractC23594o0 implements InterfaceC25197h, InterfaceC25198i {
    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC23547H mo8493L0(boolean z10);

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC23547H mo8495N0(C23561W c23561w);

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<InterfaceC1436b> it = getAnnotations().iterator();
        while (it.hasNext()) {
            String[] strArr = {"[", AbstractC18496n.f59739c.m24698x(it.next(), null), "] "};
            for (int i10 = 0; i10 < 3; i10++) {
                sb2.append(strArr[i10]);
            }
        }
        sb2.append(mo25157n0());
        if (!mo25158y().isEmpty()) {
            C10083v.m14452h0(mo25158y(), sb2, ", ", "<", ">", null, 112);
        }
        if (mo9719I0()) {
            sb2.append("?");
        }
        return sb2.toString();
    }
}
