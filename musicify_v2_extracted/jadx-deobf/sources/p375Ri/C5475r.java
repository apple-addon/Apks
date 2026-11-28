package p375Ri;

import bi.C10083v;
import dj.C18167f;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p106Ei.InterfaceC1131a0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ri.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5475r implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1131a0 f18668a;

    /* JADX INFO: renamed from: b */
    public final C5479v f18669b;

    public C5475r(InterfaceC1131a0 interfaceC1131a0, C5479v c5479v) {
        this.f18668a = interfaceC1131a0;
        this.f18669b = c5479v;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C18167f accessorName = (C18167f) obj;
        C19981l.m26525g(accessorName, "accessorName");
        InterfaceC1131a0 interfaceC1131a0 = this.f18668a;
        if (C19981l.m26521c(interfaceC1131a0.getName(), accessorName)) {
            return C0354c.m568l(interfaceC1131a0);
        }
        C5479v c5479v = this.f18669b;
        return C10083v.m14465u0(c5479v.m8107O(accessorName), c5479v.m8106N(accessorName));
    }
}
