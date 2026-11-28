package p354Qi;

import p375Ri.C5483z;
import p435Ui.InterfaceC6859t;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Qi.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4817g implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C4818h f16102a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6859t f16103b;

    public C4817g(C4818h c4818h, InterfaceC6859t interfaceC6859t) {
        this.f16102a = c4818h;
        this.f16103b = interfaceC6859t;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        return new C5483z(this.f16102a.f16104a, this.f16103b);
    }
}
