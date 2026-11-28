package com.apple.android.music.settings2.fragment;

import ac.C8478e;
import ac.C8480g;
import com.apple.android.music.R;
import kotlin.Unit;
import p151H0.C1852h;
import p295O1.C4303q;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14966n {

    /* JADX INFO: renamed from: a */
    public static final C1852h f50926a = new C1852h(190126222, a.f50928a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f50927b = new C1852h(-672177939, b.f50929a, false);

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f50928a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C8480g.m10975a(null, C4303q.m6520s(interfaceC25604n2, R.string.logout_confirmation_dialog_title), null, 0L, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f50929a = new b();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C8478e.m10974a(null, C4303q.m6520s(interfaceC25604n2, R.string.logout_confirmation_dialog_message), null, 0L, 0, interfaceC25604n2, 0, 29);
            }
            return Unit.f64582a;
        }
    }
}
