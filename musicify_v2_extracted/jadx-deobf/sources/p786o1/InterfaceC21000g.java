package p786o1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p294O0.InterfaceC4280i;
import p757m1.InterfaceC20508a0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25523G;

/* JADX INFO: renamed from: o1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC21000g {

    /* JADX INFO: renamed from: I */
    public static final a f68439I = a.f68440a;

    /* JADX INFO: renamed from: o1.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f68440a = new a();

        /* JADX INFO: renamed from: b */
        public static final C20956E.a f68441b = C20956E.f68133v0;

        /* JADX INFO: renamed from: c */
        public static final f f68442c = f.f68453a;

        /* JADX INFO: renamed from: d */
        public static final d f68443d = d.f68451a;

        /* JADX INFO: renamed from: e */
        public static final e f68444e = e.f68452a;

        /* JADX INFO: renamed from: f */
        public static final c f68445f = c.f68450a;

        /* JADX INFO: renamed from: g */
        public static final b f68446g = b.f68449a;

        /* JADX INFO: renamed from: h */
        public static final C26255a f68447h = C26255a.f68448a;

        /* JADX INFO: renamed from: o1.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26255a extends AbstractC19983n implements InterfaceC21233l<InterfaceC21000g, Unit> {

            /* JADX INFO: renamed from: a */
            public static final C26255a f68448a = new C26255a(1);

            @Override // p803oi.InterfaceC21233l
            public final Unit invoke(InterfaceC21000g interfaceC21000g) {
                InterfaceC21000g interfaceC21000g2 = interfaceC21000g;
                C20956E c20956e = interfaceC21000g2 instanceof C20956E ? (C20956E) interfaceC21000g2 : null;
                if (c20956e == null || !c20956e.f68177t0) {
                    return Unit.f64582a;
                }
                throw new IllegalStateException("Apply is called on deactivated node " + interfaceC21000g2);
            }
        }

        /* JADX INFO: renamed from: o1.g$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends AbstractC19983n implements InterfaceC21237p<InterfaceC21000g, Integer, Unit> {

            /* JADX INFO: renamed from: a */
            public static final b f68449a = new b(2);

            @Override // p803oi.InterfaceC21237p
            public final Unit invoke(InterfaceC21000g interfaceC21000g, Integer num) {
                num.intValue();
                interfaceC21000g.getClass();
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: o1.g$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends AbstractC19983n implements InterfaceC21237p<InterfaceC21000g, InterfaceC20508a0, Unit> {

            /* JADX INFO: renamed from: a */
            public static final c f68450a = new c(2);

            @Override // p803oi.InterfaceC21237p
            public final Unit invoke(InterfaceC21000g interfaceC21000g, InterfaceC20508a0 interfaceC20508a0) {
                interfaceC21000g.mo27584d(interfaceC20508a0);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: o1.g$a$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends AbstractC19983n implements InterfaceC21237p<InterfaceC21000g, InterfaceC4280i, Unit> {

            /* JADX INFO: renamed from: a */
            public static final d f68451a = new d(2);

            @Override // p803oi.InterfaceC21237p
            public final Unit invoke(InterfaceC21000g interfaceC21000g, InterfaceC4280i interfaceC4280i) {
                interfaceC21000g.mo27589j(interfaceC4280i);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: o1.g$a$e */
        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends AbstractC19983n implements InterfaceC21237p<InterfaceC21000g, InterfaceC25523G, Unit> {

            /* JADX INFO: renamed from: a */
            public static final e f68452a = new e(2);

            @Override // p803oi.InterfaceC21237p
            public final Unit invoke(InterfaceC21000g interfaceC21000g, InterfaceC25523G interfaceC25523G) {
                interfaceC21000g.mo27592l(interfaceC25523G);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: o1.g$a$f */
        /* JADX INFO: compiled from: MusicApp */
        public static final class f extends AbstractC19983n implements InterfaceC21222a<C20956E> {

            /* JADX INFO: renamed from: a */
            public static final f f68453a = new f(0);

            @Override // p803oi.InterfaceC21222a
            public final C20956E invoke() {
                return new C20956E(2);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    void mo27584d(InterfaceC20508a0 interfaceC20508a0);

    /* JADX INFO: renamed from: j */
    void mo27589j(InterfaceC4280i interfaceC4280i);

    /* JADX INFO: renamed from: l */
    void mo27592l(InterfaceC25523G interfaceC25523G);
}
