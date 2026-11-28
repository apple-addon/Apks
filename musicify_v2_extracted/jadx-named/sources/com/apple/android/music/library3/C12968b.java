package com.apple.android.music.library3;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p437V.InterfaceC6950v;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12968b {

    /* JADX INFO: renamed from: a */
    public static final C1852h f45795a = new C1852h(1603699537, a.f45796a, false);

    /* JADX INFO: renamed from: com.apple.android.music.library3.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC6950v, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f45796a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6950v interfaceC6950v, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6950v item = interfaceC6950v;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, C0953M.m1665f(interfaceC25604n2, R.dimen.library_section_list_bottom_margin)), interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }
}
