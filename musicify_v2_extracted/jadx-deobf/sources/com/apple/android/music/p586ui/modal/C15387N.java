package com.apple.android.music.p586ui.modal;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15387N {

    /* JADX INFO: renamed from: a */
    public static final C1852h f52115a = new C1852h(-1796839905, a.f52116a, false);

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.N$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f52116a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C15379J.m19251a(null, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }
}
