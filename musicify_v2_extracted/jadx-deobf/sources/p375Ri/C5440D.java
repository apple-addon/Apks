package p375Ri;

import kotlin.jvm.internal.C19964F;
import p435Ui.InterfaceC6853n;
import p803oi.InterfaceC21222a;
import tj.C23360c;

/* JADX INFO: renamed from: Ri.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5440D implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final AbstractC5448L f18558a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6853n f18559b;

    /* JADX INFO: renamed from: c */
    public final C19964F f18560c;

    public C5440D(AbstractC5448L abstractC5448L, InterfaceC6853n interfaceC6853n, C19964F c19964f) {
        this.f18558a = abstractC5448L;
        this.f18559b = interfaceC6853n;
        this.f18560c = c19964f;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        AbstractC5448L abstractC5448L = this.f18558a;
        C23360c c23360c = abstractC5448L.f18574b.f16106a.f16071a;
        C5441E c5441e = new C5441E(abstractC5448L, this.f18559b, this.f18560c);
        c23360c.getClass();
        return new C23360c.f(c23360c, c5441e);
    }
}
