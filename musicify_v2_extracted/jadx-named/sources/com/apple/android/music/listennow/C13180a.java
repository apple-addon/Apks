package com.apple.android.music.listennow;

import kotlin.Unit;
import p032Ba.C0280C;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.listennow.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13180a {

    /* JADX INFO: renamed from: a */
    public static final C1852h f46448a = new C1852h(-1925047983, a.f46449a, false);

    /* JADX INFO: renamed from: com.apple.android.music.listennow.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f46449a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0280C.f970a.m535i(null, interfaceC25604n2, 48, 1);
            }
            return Unit.f64582a;
        }
    }
}
