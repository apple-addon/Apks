package com.apple.android.music.commerce.activities;

import kotlin.Unit;
import p151H0.C1852h;
import p389Sb.C6024c4;
import p568bc.C9920e;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.commerce.activities.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11264b {

    /* JADX INFO: renamed from: a */
    public static final C1852h f41162a = new C1852h(-140478073, a.f41164a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f41163b = new C1852h(-1472654887, b.f41165a, false);

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f41164a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C6024c4.m8391a(interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f41165a = new b();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C9920e.m14195b(false, C11264b.f41162a, interfaceC25604n2, 48, 1);
            }
            return Unit.f64582a;
        }
    }
}
