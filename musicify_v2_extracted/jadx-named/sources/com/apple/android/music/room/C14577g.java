package com.apple.android.music.room;

import kotlin.Unit;
import p032Ba.C0280C;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.room.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14577g {

    /* JADX INFO: renamed from: a */
    public static final C1852h f49992a = new C1852h(1981044595, a.f49993a, false);

    /* JADX INFO: renamed from: com.apple.android.music.room.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f49993a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0280C.f970a.m527a(null, null, null, null, interfaceC25604n2, 24576, 15);
            }
            return Unit.f64582a;
        }
    }
}
