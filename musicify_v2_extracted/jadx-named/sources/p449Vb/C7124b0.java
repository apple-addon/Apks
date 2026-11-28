package p449Vb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p419U0.C6544d;
import p503Y5.C7919b;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Vb.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7124b0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24172a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f24173b;

    public /* synthetic */ C7124b0(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f24172a = i10;
        this.f24173b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f24172a) {
            case 0:
                C19981l.m26525g((C7919b.b.C26068b) obj, "it");
                this.f24173b.setValue(Boolean.TRUE);
                break;
            case 1:
                String it = (String) obj;
                C19981l.m26525g(it, "it");
                this.f24173b.setValue(it);
                break;
            default:
                C6544d bounds = (C6544d) obj;
                C19981l.m26525g(bounds, "bounds");
                this.f24173b.setValue(bounds);
                break;
        }
        return Unit.f64582a;
    }
}
