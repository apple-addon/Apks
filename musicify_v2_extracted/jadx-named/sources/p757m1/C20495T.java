package p757m1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25582f1;

/* JADX INFO: renamed from: m1.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20495T extends AbstractC19983n implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20488P.b f66565a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20495T(C20488P.b bVar) {
        super(0);
        this.f66565a = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        InterfaceC25582f1 interfaceC25582f1;
        C20488P.b bVar = this.f66565a;
        if (!((Boolean) bVar.f66537g.getValue()).booleanValue() && (interfaceC25582f1 = bVar.f66533c) != null) {
            interfaceC25582f1.mo31673w();
        }
        return Unit.f64582a;
    }
}
