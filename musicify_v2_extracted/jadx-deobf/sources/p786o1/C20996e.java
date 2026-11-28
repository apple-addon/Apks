package p786o1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: o1.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20996e {

    /* JADX INFO: renamed from: a */
    public static final b f68423a = b.f68425a;

    /* JADX INFO: renamed from: b */
    public static final c f68424b = c.f68426a;

    /* JADX INFO: renamed from: o1.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: renamed from: o1.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<C20992c, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f68425a = new b(1);

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(C20992c c20992c) {
            C20992c c20992c2 = c20992c;
            c20992c2.f68366M = true;
            C21024s.m27795a(c20992c2);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: o1.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21233l<C20992c, Unit> {

        /* JADX INFO: renamed from: a */
        public static final c f68426a = new c(1);

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(C20992c c20992c) {
            c20992c.m27715t2();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m27754a(C20992c c20992c) {
        C20965I0 c20965i0 = C21008k.m27770g(c20992c).f68163i0.f68353e;
        C19981l.m26523e(c20965i0, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return c20965i0.f68198L;
    }
}
