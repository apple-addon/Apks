package nc;

import java.util.ArrayList;
import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: nc.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20790i implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f67492a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f67493b;

    public C20790i(String str, ArrayList arrayList) {
        this.f67492a = str;
        this.f67493b = arrayList;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else if (this.f67492a == null) {
            C20791j.m27371b(this.f67493b, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
