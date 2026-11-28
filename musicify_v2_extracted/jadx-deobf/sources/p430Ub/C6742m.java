package p430Ub;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p558b0.C9615L0;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p985z1.C25672c;

/* JADX INFO: renamed from: Ub.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6742m implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<C25672c> f22883a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f22884b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f22885c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Map<String, C9615L0> f22886d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25617r0 f22887e;

    public C6742m(List<C25672c> list, int i10, int i11, Map<String, C9615L0> map, InterfaceC25617r0 interfaceC25617r0) {
        this.f22883a = list;
        this.f22884b = i10;
        this.f22885c = i11;
        this.f22886d = map;
        this.f22887e = interfaceC25617r0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C6745p.m9053d(this.f22883a, this.f22887e.mo31950p(), this.f22884b, this.f22885c, this.f22886d, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
