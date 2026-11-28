package com.apple.android.music.p586ui.modal;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.InterfaceC5577b1;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15396S {

    /* JADX INFO: renamed from: a */
    public static final C1852h f52142a = new C1852h(647230264, a.f52143a, false);

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.S$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f52143a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5577b1 TextButton = interfaceC5577b1;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(TextButton, "$this$TextButton");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23995S5.m30325b(C4303q.m6520s(interfaceC25604n2, R.string.cancel), null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36170J, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36266t.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131066);
            }
            return Unit.f64582a;
        }
    }
}
