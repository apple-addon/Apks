package p488Xb;

import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: Xb.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7786j implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f26602a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25665X f26603b;

    public C7786j(String str, C25665X c25665x) {
        this.f26602a = str;
        this.f26603b = c25665x;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C23995S5.m30325b(this.f26602a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, this.f26603b, interfaceC25604n2, 0, 0, 131070);
        }
        return Unit.f64582a;
    }
}
