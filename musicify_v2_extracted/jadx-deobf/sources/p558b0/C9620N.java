package p558b0;

import kotlin.Unit;
import p757m1.InterfaceC20458A;
import p785o0.C20945o;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b0.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9620N implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34843a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f34844b;

    public /* synthetic */ C9620N(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f34843a = i10;
        this.f34844b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f34843a) {
            case 0:
                C20945o.a aVar = (C20945o.a) obj;
                this.f34844b.setValue(aVar.f68087c ? aVar.f68086b : aVar.f68085a);
                break;
            default:
                this.f34844b.setValue((InterfaceC20458A) obj);
                break;
        }
        return Unit.f64582a;
    }
}
