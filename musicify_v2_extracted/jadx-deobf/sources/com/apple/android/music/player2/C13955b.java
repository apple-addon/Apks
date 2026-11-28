package com.apple.android.music.player2;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p803oi.InterfaceC21238q;
import p920w0.C23953M4;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13955b {

    /* JADX INFO: renamed from: a */
    public static final C1852h f48657a = new C1852h(219658699, a.f48658a, false);

    /* JADX INFO: renamed from: com.apple.android.music.player2.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<C23953M4, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f48658a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(C23953M4 c23953m4, InterfaceC25604n interfaceC25604n, Integer num) {
            C23953M4 it = c23953m4;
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
