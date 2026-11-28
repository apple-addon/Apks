package com.apple.android.music.p586ui.modal;

import kotlin.Unit;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p377S.C5605l;
import p438V0.C7017y;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15389O {

    /* JADX INFO: renamed from: a */
    public static final C1852h f52118a = new C1852h(1606706775, a.f52120a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f52119b = new C1852h(1349834414, b.f52121a, false);

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.O$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f52120a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C15458p0.m19262b(54, 0, C7017y.f23611h, C5589f1.m8195f(InterfaceC4280i.a.f14547a, C15383L.f52097l), interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.O$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f52121a = new b();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C5605l.m8222a(C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f), interfaceC25604n2, 6);
            }
            return Unit.f64582a;
        }
    }
}
