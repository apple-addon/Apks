package p437V;

import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: V.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6947s implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23456a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f23457b;

    public /* synthetic */ C6947s(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f23456a = i10;
        this.f23457b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f23456a) {
            case 0:
                return new C6941m((InterfaceC21233l) this.f23457b.getValue());
            default:
                this.f23457b.setValue(Boolean.FALSE);
                return Unit.f64582a;
        }
    }
}
