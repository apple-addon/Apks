package p782nj;

import p803oi.InterfaceC21222a;
import p980yi.C25455X;

/* JADX INFO: renamed from: nj.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20894i implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f67789a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21222a f67790b;

    public /* synthetic */ C20894i(int i10, InterfaceC21222a interfaceC21222a) {
        this.f67789a = i10;
        this.f67790b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f67789a) {
            case 0:
                InterfaceC20897l interfaceC20897l = (InterfaceC20897l) this.f67790b.invoke();
                return interfaceC20897l instanceof AbstractC20886a ? ((AbstractC20886a) interfaceC20897l).m27456h() : interfaceC20897l;
            default:
                return new C25455X.a((C25455X) this.f67790b);
        }
    }
}
