package p291o1;

import O0.i;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p252m1.InterfaceC5434a0;
import p308oi.l;
import p308oi.p;
import p506z0.G;

/* JADX INFO: renamed from: o1.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5563g {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final a f66765I = a.f66766a;

    /* JADX INFO: renamed from: o1.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f66766a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final E.a f66767b = E.f66464v0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f f66768c = f.f66779a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f66769d = d.f66777a;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final e f66770e = e.f66778a;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f66771f = c.f66776a;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f66772g = b.f66775a;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0784a f66773h = C0784a.f66774a;

        /* JADX INFO: renamed from: o1.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0784a extends n implements l<InterfaceC5563g, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0784a f66774a = new C0784a(1);

            @Override // p308oi.l
            public final Unit invoke(InterfaceC5563g interfaceC5563g) {
                InterfaceC5563g interfaceC5563g2 = interfaceC5563g;
                E e10 = interfaceC5563g2 instanceof E ? (E) interfaceC5563g2 : null;
                if (e10 == null || !e10.f66507t0) {
                    return Unit.f62964a;
                }
                throw new IllegalStateException("Apply is called on deactivated node " + interfaceC5563g2);
            }
        }

        /* JADX INFO: renamed from: o1.g$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends n implements p<InterfaceC5563g, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f66775a = new b(2);

            @Override // p308oi.p
            public final Unit invoke(InterfaceC5563g interfaceC5563g, Integer num) {
                num.intValue();
                interfaceC5563g.getClass();
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: o1.g$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends n implements p<InterfaceC5563g, InterfaceC5434a0, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f66776a = new c(2);

            @Override // p308oi.p
            public final Unit invoke(InterfaceC5563g interfaceC5563g, InterfaceC5434a0 interfaceC5434a0) {
                interfaceC5563g.d(interfaceC5434a0);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: o1.g$a$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends n implements p<InterfaceC5563g, i, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f66777a = new d(2);

            @Override // p308oi.p
            public final Unit invoke(InterfaceC5563g interfaceC5563g, i iVar) {
                interfaceC5563g.j(iVar);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: o1.g$a$e */
        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends n implements p<InterfaceC5563g, G, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final e f66778a = new e(2);

            @Override // p308oi.p
            public final Unit invoke(InterfaceC5563g interfaceC5563g, G g10) {
                interfaceC5563g.l(g10);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: o1.g$a$f */
        /* JADX INFO: compiled from: MusicApp */
        public static final class f extends n implements p308oi.a<E> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final f f66779a = new f(0);

            @Override // p308oi.a
            public final E invoke() {
                return new E(2);
            }
        }
    }

    void d(InterfaceC5434a0 interfaceC5434a0);

    void j(i iVar);

    void l(G g10);
}
