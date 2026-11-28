package p375Ri;

import kotlin.Unit;
import p424U5.C6663x;
import p438V0.C7017y;
import p738kj.C19955d;
import p803oi.InterfaceC21222a;
import p980yi.AbstractC25488p;
import p980yi.C25489p0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ri.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5467j implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18635a;

    /* JADX INFO: renamed from: b */
    public final Object f18636b;

    public /* synthetic */ C5467j(Object obj, int i10) {
        this.f18635a = i10;
        this.f18636b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws Exception {
        switch (this.f18635a) {
            case 0:
                C5471n c5471n = (C5471n) this.f18636b;
                if (C19955d.m26452f(c5471n) != null) {
                    c5471n.f18653g.f16106a.f16093w.getClass();
                }
                return null;
            case 1:
                ((C6663x) this.f18636b).invoke("mli_start");
                return Unit.f64582a;
            case 2:
                return new C7017y(((C7017y) ((InterfaceC25623t0) this.f18636b).getValue()).f23614a);
            default:
                return C25489p0.m31625d(((AbstractC25488p) this.f18636b).mo31588r());
        }
    }
}
