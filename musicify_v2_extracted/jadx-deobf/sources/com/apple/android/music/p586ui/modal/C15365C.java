package com.apple.android.music.p586ui.modal;

import java.util.List;
import kotlin.Unit;
import p089E1.C0953M;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p389Sb.C5930P2;
import p568bc.C9927l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15365C implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C15417b1 f52031a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List<C15426e1> f52032b;

    public C15365C(C15417b1 c15417b1, List<C15426e1> list) {
        this.f52031a = c15417b1;
        this.f52032b = list;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C15417b1 c15417b1 = this.f52031a;
            if (c15417b1 != null) {
                interfaceC25604n2.mo31810P(-2130369711);
                C15367D.m19248b(C5550O0.m8149g(aVar, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36375g, C15375H.f52053a), c15417b1, interfaceC25604n2, 0);
                C15379J.m19251a(null, interfaceC25604n2, 0);
                C15406X c15406x = c15417b1.f52230c;
                if (c15406x != null) {
                    C15367D.m19249c(c15406x, interfaceC25604n2, 0);
                    C15379J.m19251a(null, interfaceC25604n2, 0);
                }
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-2129713968);
                C0953M.m1662c(C5589f1.m8195f(aVar, C15375H.f52061i), interfaceC25604n2);
                interfaceC25604n2.mo31804J();
            }
            List<C15426e1> list = this.f52032b;
            List<C15426e1> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                C5930P2.m8354a(list, interfaceC25604n2, 0);
                C15379J.m19251a(null, interfaceC25604n2, 0);
            }
        }
        return Unit.f64582a;
    }
}
