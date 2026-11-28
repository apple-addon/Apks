package com.apple.android.music.settings2.fragment;

import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14972t {

    /* JADX INFO: renamed from: a */
    public static final C1852h f50946a = new C1852h(-588970480, a.f50947a, false);

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f50947a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }
}
