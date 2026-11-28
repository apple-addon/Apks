package D7;

import L0.w;
import java.util.List;
import p507z1.C7015c;
import p507z1.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2707a;

    public /* synthetic */ k(int i10) {
        this.f2707a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2707a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                List groupRowIds = (List) obj2;
                kotlin.jvm.internal.l.g(groupRowIds, "groupRowIds");
                return new j.a(iIntValue, groupRowIds);
            default:
                C7015c c7015c = (C7015c) obj2;
                String str = c7015c.f86347b;
                L0.u uVar = H.f86248b;
                return p042bi.o.p(str, H.a(c7015c.f86346a, uVar, (w) obj));
        }
    }
}
