package p430Ub;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p558b0.C9615L0;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p985z1.C25672c;

/* JADX INFO: renamed from: Ub.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6743n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<C25672c> f22888a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f22889b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f22890c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Map<String, C9615L0> f22891d;

    public C6743n(List<C25672c> list, int i10, int i11, Map<String, C9615L0> map) {
        this.f22888a = list;
        this.f22889b = i10;
        this.f22890c = i11;
        this.f22891d = map;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C6745p.m9055f(this.f22888a, this.f22889b, this.f22890c, this.f22891d, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
