package com.apple.android.music.p586ui.modal;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5589f1;
import p377S.InterfaceC5555R0;
import p568bc.C9916a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15398T {

    /* JADX INFO: renamed from: a */
    public static final C1852h f52152a = new C1852h(1132821704, a.f52154a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f52153b = new C1852h(-1054611752, b.f52155a, false);

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.T$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f52154a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C15458p0.m19262b(6, 0, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36164D, C5589f1.m8195f(InterfaceC4280i.a.f14547a, C15388N0.f52117a), interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.T$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC5555R0, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f52155a = new b();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5555R0 interfaceC5555R0, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5555R0 it = interfaceC5555R0;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(it, "it");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }
}
