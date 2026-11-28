package com.apple.android.music.browse;

import kotlin.Unit;
import p032Ba.C0280C;
import p151H0.C1852h;
import p361R4.C5005b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.browse.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10638b {

    /* JADX INFO: renamed from: a */
    public static final C1852h f39528a = new C1852h(-1563848506, a.f39530a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f39529b = new C1852h(-334666044, b.f39531a, false);

    /* JADX INFO: renamed from: com.apple.android.music.browse.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f39530a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0280C c0280c = C0280C.f970a;
                interfaceC25604n2.mo31810P(-1121760821);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C5005b(3);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                c0280c.m527a(null, (InterfaceC21222a) objMo31795A, null, null, interfaceC25604n2, 24624, 13);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.browse.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f39531a = new b();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C10649m.f39549a.m15255b(interfaceC25604n2, 6);
            }
            return Unit.f64582a;
        }
    }
}
