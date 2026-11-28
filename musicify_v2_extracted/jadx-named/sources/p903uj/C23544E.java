package p903uj;

import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p918vj.AbstractC23843g;
import tj.C23360c;
import tj.InterfaceC23366i;

/* JADX INFO: renamed from: uj.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23544E extends AbstractC23598q0 {

    /* JADX INFO: renamed from: b */
    public final C23360c f78755b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21222a<AbstractC23607z> f78756c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC23366i<AbstractC23607z> f78757d;

    public C23544E(C23360c storageManager, InterfaceC21222a interfaceC21222a) {
        C19981l.m26525g(storageManager, "storageManager");
        this.f78755b = storageManager;
        this.f78756c = interfaceC21222a;
        this.f78757d = new C23360c.h(storageManager, interfaceC21222a);
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: J0 */
    public final AbstractC23607z mo29875R0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C23544E(this.f78755b, new C23543D(kotlinTypeRefiner, this));
    }

    @Override // p903uj.AbstractC23598q0
    /* JADX INFO: renamed from: L0 */
    public final AbstractC23607z mo29873L0() {
        return this.f78757d.invoke();
    }

    @Override // p903uj.AbstractC23598q0
    /* JADX INFO: renamed from: M0 */
    public final boolean mo29874M0() {
        C23360c.f fVar = (C23360c.f) this.f78757d;
        return (fVar.f78054c == C23360c.l.NOT_COMPUTED || fVar.f78054c == C23360c.l.COMPUTING) ? false : true;
    }
}
